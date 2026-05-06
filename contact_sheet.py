import os
from PIL import Image

def create_contact_sheet(base_dir, out_path):
    files = sorted([f for f in os.listdir(base_dir) if f.endswith('.png')])
    if not files: return
    
    # Grid of 10xN
    cols = 10
    rows = (len(files) + cols - 1) // cols
    
    # Cell size (max width/height)
    cell_w, cell_h = 128, 128
    
    sheet = Image.new('RGBA', (cols * cell_w, rows * cell_h), (50, 50, 50, 255))
    
    for idx, file in enumerate(files):
        try:
            img = Image.open(os.path.join(base_dir, file))
            # Resize while maintaining aspect ratio
            img.thumbnail((cell_w, cell_h))
            
            x = (idx % cols) * cell_w
            y = (idx // cols) * cell_h
            
            # Center in cell
            offset_x = (cell_w - img.width) // 2
            offset_y = (cell_h - img.height) // 2
            
            sheet.paste(img, (x + offset_x, y + offset_y), img if img.mode == 'RGBA' else None)
        except: pass
    
    sheet.save(out_path)
    print(f"Contact sheet saved to {out_path}")

create_contact_sheet(r"C:\androidProject\lastchance\extracted_sprites_heur", 
                     r"C:\androidProject\lastchance\vacation_contact_sheet.png")
