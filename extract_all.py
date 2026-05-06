import os
import struct
from PIL import Image

def extract_sprites_full(src_dir, pal_path, out_dir, prefix):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    with open(pal_path, 'rb') as f: pal_data = f.read(768)
    palette = []
    for i in range(256): palette.extend([pal_data[i*3]*4, pal_data[i*3+1]*4, pal_data[i*3+2]*4])
    
    art_files = sorted([f for f in os.listdir(src_dir) if f.startswith('TILES') and f.endswith('.ART')])
    for art_file in art_files:
        path = os.path.join(src_dir, art_file)
        with open(path, 'rb') as f:
            f.seek(4)
            num_tiles = struct.unpack('<I', f.read(4))[0]
            local_start = struct.unpack('<I', f.read(4))[0]
            local_end = struct.unpack('<I', f.read(4))[0]
            count = local_end - local_start + 1
            sizes_x = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            sizes_y = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            f.seek(4 * count, 1) # skip picanm
            
            for i in range(count):
                w, h = sizes_x[i], sizes_y[i]
                if w <= 0 or h <= 0: continue
                pixel_data = f.read(w * h)
                
                # HEURISTIC: Contains transparency index (255) OR non-square
                has_transparency = (255 in pixel_data)
                is_non_square = (w != h)
                
                if has_transparency or is_non_square:
                    img = Image.new('P', (w, h))
                    img.putpalette(palette)
                    for x in range(w):
                        for y in range(h): img.putpixel((x, y), pixel_data[x * h + y])
                    img = img.convert("RGBA")
                    pix = img.load()
                    for x in range(w):
                        for y in range(h):
                            if pixel_data[x * h + y] == 255: pix[x, y] = (0, 0, 0, 0)
                    img.save(os.path.join(out_dir, f"{prefix}_{local_start+i:04d}.png"))
        print(f"Finished {prefix} - {art_file}")

out = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION"
pal = r"C:\androidProject\lastchance\grp_extracted\PALETTE.DAT"

# Extract both
extract_sprites_full(r"C:\androidProject\lastchance\grp_extracted", pal, out, "duke")
extract_sprites_full(r"C:\androidProject\lastchance\vacation_extracted", pal, out, "vaca")
