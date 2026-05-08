"""
Extract tiles 1312-1316 from Duke Nukem 3D .ART files.
Exports in 3 formats for pixel comparison:
  - PNG (8-bit palettised, closest to ART original)
  - BMP (uncompressed, lossless bitmap)
  - TGA (lossless, professional format)
"""
import os
import struct
from PIL import Image

SRC_DIR  = r"C:\androidProject\lastchance\grp_extracted"
PAL_FILE = r"C:\androidProject\lastchance\grp_extracted\PALETTE.DAT"
OUT_DIR  = r"C:\androidProject\lastchance\raw_tiles_1312_1316"
TILES    = range(1312, 1317)   # 1312, 1313, 1314, 1315, 1316

def load_palette(pal_path):
    with open(pal_path, 'rb') as f:
        pal_data = f.read(768)
    palette = []
    for i in range(256):
        # Duke palette values are 0-63, shift to 0-255
        r = min(255, pal_data[i * 3    ] * 4)
        g = min(255, pal_data[i * 3 + 1] * 4)
        b = min(255, pal_data[i * 3 + 2] * 4)
        palette.extend([r, g, b])
    return palette

def extract_tiles(tile_ids, src_dir, pal_path, out_dir):
    os.makedirs(out_dir, exist_ok=True)
    palette  = load_palette(pal_path)
    tile_set = set(tile_ids)
    found    = {}

    art_files = sorted(f for f in os.listdir(src_dir)
                       if f.upper().startswith('TILES') and f.upper().endswith('.ART'))

    for art_file in art_files:
        if not tile_set - found.keys():
            break  # All tiles found

        art_path = os.path.join(src_dir, art_file)
        with open(art_path, 'rb') as f:
            version     = struct.unpack('<I', f.read(4))[0]
            num_tiles   = struct.unpack('<I', f.read(4))[0]
            local_start = struct.unpack('<I', f.read(4))[0]
            local_end   = struct.unpack('<I', f.read(4))[0]
            count       = local_end - local_start + 1

            sizes_x     = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            sizes_y     = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            f.seek(4 * count, 1)  # Skip animation data

            for i in range(count):
                tile_idx = local_start + i
                w, h     = sizes_x[i], sizes_y[i]

                if w <= 0 or h <= 0:
                    continue

                pixel_data = f.read(w * h)

                if tile_idx not in tile_set:
                    continue

                print(f"  Found tile {tile_idx}  ({w} x {h} pixels)  in {art_file}")

                # --- Build RGBA image (with transparency) ---
                # Duke ART is stored column-major (x * h + y)
                img_rgba = Image.new('RGBA', (w, h))
                pix      = img_rgba.load()
                for x in range(w):
                    for y in range(h):
                        idx = pixel_data[x * h + y]
                        if idx == 255:         # Transparent colour in Duke palette
                            pix[x, y] = (0, 0, 0, 0)
                        else:
                            r = palette[idx * 3]
                            g = palette[idx * 3 + 1]
                            b = palette[idx * 3 + 2]
                            pix[x, y] = (r, g, b, 255)

                # --- 1. PNG 8-bit palettised (closest to ART original) ---
                img_p = Image.new('P', (w, h))
                img_p.putpalette(palette)
                for x in range(w):
                    for y in range(h):
                        img_p.putpixel((x, y), pixel_data[x * h + y])
                img_p.save(os.path.join(out_dir, f"tile_{tile_idx:04d}_8bit.png"))

                # --- 2. PNG 32-bit RGBA (reference, current app format) ---
                img_rgba.save(os.path.join(out_dir, f"tile_{tile_idx:04d}_rgba.png"))

                # --- 3. BMP (uncompressed, lossless) ---
                img_rgba.save(os.path.join(out_dir, f"tile_{tile_idx:04d}.bmp"))

                # --- 4. TGA (lossless, professional) ---
                img_rgba.save(os.path.join(out_dir, f"tile_{tile_idx:04d}.tga"))

                found[tile_idx] = (w, h)

    return found

if __name__ == "__main__":
    print(f"Extracting tiles: {list(TILES)}")
    print(f"Source : {SRC_DIR}")
    print(f"Output : {OUT_DIR}\n")

    found = extract_tiles(TILES, SRC_DIR, PAL_FILE, OUT_DIR)

    print(f"\nExtraction complete  ({len(found)}/{len(list(TILES))} tiles found)")
    for tid, (w, h) in sorted(found.items()):
        out_base = os.path.join(OUT_DIR, f"tile_{tid:04d}")
        print(f"  Tile {tid}  {w}x{h}px")
        print(f"    {out_base}_8bit.png   (8-bit palettised)")
        print(f"    {out_base}_rgba.png   (32-bit RGBA)")
        print(f"    {out_base}.bmp        (uncompressed BMP)")
        print(f"    {out_base}.tga        (lossless TGA)")

    missing = set(TILES) - set(found.keys())
    if missing:
        print(f"\n⚠️  Not found: {sorted(missing)}")
