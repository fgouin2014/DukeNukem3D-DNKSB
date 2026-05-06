import os
import struct
from PIL import Image

def extract_art_file(art_path, pal_path, out_dir):
    if not os.path.exists(out_dir):
        os.makedirs(out_dir)
        
    with open(pal_path, 'rb') as f:
        pal_data = f.read(768)
        
    palette = []
    for i in range(256):
        palette.extend([pal_data[i*3]*4, pal_data[i*3+1]*4, pal_data[i*3+2]*4])
        
    with open(art_path, 'rb') as f:
        f.seek(4)
        num_tiles = struct.unpack('<I', f.read(4))[0]
        local_start = struct.unpack('<I', f.read(4))[0]
        local_end = struct.unpack('<I', f.read(4))[0]
        count = local_end - local_start + 1
        
        sizes_x = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
        sizes_y = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
        
        f.seek(4 * count, 1) # Skip picanm
        
        print(f"Extracting {count} tiles from {art_path}...")
        for i in range(count):
            w, h = sizes_x[i], sizes_y[i]
            tile_idx = local_start + i
            
            if w <= 0 or h <= 0:
                continue
                
            pixel_data = f.read(w * h)
            
            img = Image.new('P', (w, h))
            img.putpalette(palette)
            
            # Duke 3D stores pixels column by column (y then x)
            for x in range(w):
                for y in range(h):
                    img.putpixel((x, y), pixel_data[x * h + y])
                    
            img = img.convert("RGBA")
            pix = img.load()
            
            # Index 255 is transparent
            for x in range(w):
                for y in range(h):
                    if pixel_data[x * h + y] == 255:
                        pix[x, y] = (0, 0, 0, 0)
                        
            out_file = os.path.join(out_dir, f"tile_{tile_idx:04d}.png")
            img.save(out_file)
            
    print(f"Extraction complete. Files saved in {out_dir}")

if __name__ == "__main__":
    src_art = r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted\TILES014.art"
    pal = r"C:\androidProject\lastchance\grp_extracted\PALETTE.DAT"
    out = r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted_sprites"
    extract_art_file(src_art, pal, out)