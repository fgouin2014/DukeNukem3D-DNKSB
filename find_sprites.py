import os
import struct
from PIL import Image

def find_sprites(base_dir, pal_path, out_dir):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    with open(pal_path, 'rb') as f: pal_data = f.read(768)
    palette = []
    for i in range(256): palette.extend([pal_data[i*3]*4, pal_data[i*3+1]*4, pal_data[i*3+2]*4])
    
    art_files = [f for f in os.listdir(base_dir) if f.startswith('TILES') and f.endswith('.ART')]
    for art_file in art_files:
        path = os.path.join(base_dir, art_file)
        with open(path, 'rb') as f:
            f.seek(4)
            num_tiles = struct.unpack('<I', f.read(4))[0]
            local_start = struct.unpack('<I', f.read(4))[0]
            local_end = struct.unpack('<I', f.read(4))[0]
            count = local_end - local_start + 1
            sizes_x = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            sizes_y = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            f.seek(4 * count, 1) # picanm
            
            for i in range(count):
                w, h = sizes_x[i], sizes_y[i]
                if w <= 0 or h <= 0: continue
                pixel_data = f.read(w * h)
                
                # HEURISTIC: sprites are usually not square and taller than wide
                # or have specific dimensions like 32x32 cursors (already saw those)
                # Let's look for tiles where h > w * 1.5 or specific small/odd sizes
                is_likely_sprite = (h > w * 1.2) or (w > h * 1.2) or (w < 64 and h < 64 and w != h)
                
                if is_likely_sprite:
                    img = Image.new('P', (w, h))
                    img.putpalette(palette)
                    for x in range(w):
                        for y in range(h): img.putpixel((x, y), pixel_data[x * h + y])
                    img = img.convert("RGBA")
                    pix = img.load()
                    for x in range(w):
                        for y in range(h):
                            if pixel_data[x * h + y] == 255: pix[x, y] = (0, 0, 0, 0)
                    img.save(os.path.join(out_dir, f"sprite_{local_start+i:04d}.png"))

find_sprites(r"C:\androidProject\lastchance\vacation_extracted", 
             r"C:\androidProject\lastchance\grp_extracted\PALETTE.DAT", 
             r"C:\androidProject\lastchance\extracted_sprites_heur")
