import os
from PIL import Image, ImageDraw, ImageFont

def create_mega_map_prefix(base_dir, out_path, prefix):
    files = sorted([f for f in os.listdir(base_dir) if f.startswith(prefix) and f.endswith('.png')])
    if not files: return
    
    cols = 20 # More columns for the final maps
    rows = (len(files) + cols - 1) // cols
    cell_w, cell_h = 96, 120 # Smaller cells for high density
    
    sheet = Image.new('RGBA', (cols * cell_w, rows * cell_h), (20, 20, 20, 255))
    draw = ImageDraw.Draw(sheet)
    try: font = ImageFont.truetype("arial.ttf", 12)
    except: font = ImageFont.load_default()
    
    for idx, file in enumerate(files):
        try:
            img = Image.open(os.path.join(base_dir, file))
            # Extract index (duke_XXXX.png or vaca_XXXX.png)
            tile_index = file.split('_')[1].replace('.png', '')
            
            img.thumbnail((cell_w, cell_h - 30))
            x = (idx % cols) * cell_w
            y = (idx // cols) * cell_h
            offset_x = (cell_w - img.width) // 2
            offset_y = (cell_h - 30 - img.height) // 2
            sheet.paste(img, (x + offset_x, y + offset_y), img if img.mode == 'RGBA' else None)
            draw.text((x + 10, y + cell_h - 25), f"#{tile_index}", fill=(200, 200, 0, 255), font=font)
        except: pass
    
    sheet.save(out_path)
    print(f"Map saved to {out_path}")

base = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION"
create_mega_map_prefix(base, r"C:\androidProject\lastchance\mega_map_duke_original.png", "duke")
create_mega_map_prefix(base, r"C:\androidProject\lastchance\mega_map_vacation_caribbean.png", "vaca")
