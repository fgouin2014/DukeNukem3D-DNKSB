import os
from PIL import Image, ImageDraw, ImageFont

def create_mega_map(base_dir, out_path):
    files = sorted([f for f in os.listdir(base_dir) if f.endswith('.png')])
    if not files: return
    
    cols = 10
    rows = (len(files) + cols - 1) // cols
    cell_w, cell_h = 128, 160 # Added height for text
    
    sheet = Image.new('RGBA', (cols * cell_w, rows * cell_h), (30, 30, 30, 255))
    draw = ImageDraw.Draw(sheet)
    
    # Try to get a font, fallback to default
    try:
        font = ImageFont.truetype("arial.ttf", 16)
    except:
        font = ImageFont.load_default()
    
    for idx, file in enumerate(files):
        try:
            img = Image.open(os.path.join(base_dir, file))
            # Extract index from filename sprite_XXXX.png
            tile_index = file.replace('sprite_', '').replace('.png', '')
            
            img.thumbnail((cell_w, cell_h - 40))
            
            x = (idx % cols) * cell_w
            y = (idx // cols) * cell_h
            
            # Center image
            offset_x = (cell_w - img.width) // 2
            offset_y = (cell_h - 40 - img.height) // 2
            
            sheet.paste(img, (x + offset_x, y + offset_y), img if img.mode == 'RGBA' else None)
            
            # Draw Index text
            text_x = x + (cell_w // 2) - 20
            text_y = y + cell_h - 30
            draw.text((text_x, text_y), f"#{tile_index}", fill=(255, 255, 0, 255), font=font)
        except: pass
    
    sheet.save(out_path)
    print(f"Mega Map saved to {out_path}")

create_mega_map(r"C:\androidProject\lastchance\extracted_sprites_heur", 
                r"C:\androidProject\lastchance\duke_mega_map.png")
