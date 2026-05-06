import os
import struct
import argparse
from PIL import Image

def extract_all_arts(base_dir, pal_path, out_dir):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    with open(pal_path, 'rb') as f: pal_data = f.read(768)
    palette = []
    for i in range(256): palette.extend([pal_data[i*3]*4, pal_data[i*3+1]*4, pal_data[i*3+2]*4])
    art_files = sorted([f for f in os.listdir(base_dir) if f.startswith('TILES') and f.endswith('.ART')])
    for art_file in art_files:
        art_path = os.path.join(base_dir, art_file)
        with open(art_path, 'rb') as f:
            f.seek(4)
            num_tiles = struct.unpack('<I', f.read(4))[0]
            local_start = struct.unpack('<I', f.read(4))[0]
            local_end = struct.unpack('<I', f.read(4))[0]
            count = local_end - local_start + 1
            sizes_x = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            sizes_y = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            f.seek(4 * count, 1)
            for i in range(count):
                w, h = sizes_x[i], sizes_y[i]
                tile_idx = local_start + i
                if w <= 0 or h <= 0: continue
                pixel_data = f.read(w * h)
                # Specific extraction for Babe/Sprites zones
                is_babe_zone = (tile_idx >= 700 and tile_idx <= 1000)
                if is_babe_zone or i % 100 == 0:
                    img = Image.new('P', (w, h))
                    img.putpalette(palette)
                    for x in range(w):
                        for y in range(h): img.putpixel((x, y), pixel_data[x * h + y])
                    img = img.convert("RGBA")
                    # Index 255 is transparent in Duke 3D
                    pix = img.load()
                    for x in range(w):
                        for y in range(h):
                            if pixel_data[x * h + y] == 255: pix[x, y] = (0, 0, 0, 0)
                    img.save(os.path.join(out_dir, f"tile_{tile_idx:04d}.png"))
        print(f"Finished {art_file}")

if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("--src_dir", help="Source directory")
    parser.add_argument("--out_dir", help="Output directory")
    args = parser.parse_args()
    src = args.src_dir or r"C:\androidProject\lastchance\grp_extracted"
    out = args.out_dir or r"C:\androidProject\lastchance\extracted_sprites"
    pal = r"C:\androidProject\lastchance\grp_extracted\PALETTE.DAT"
    extract_all_arts(src, pal, out)
