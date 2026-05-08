import os
import struct
from PIL import Image

def convert_art_to_png(art_path, out_dir):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    art_filename = os.path.basename(art_path)
    art_num = int(art_filename[5:8])
    
    with open(art_path, 'rb') as f:
        art_version = struct.unpack('<I', f.read(4))[0]
        num_tiles = struct.unpack('<I', f.read(4))[0] # This is a dummy in some versions
        local_start_tile = struct.unpack('<I', f.read(4))[0]
        local_end_tile = struct.unpack('<I', f.read(4))[0]
        
        num_tiles = local_end_tile - local_start_tile + 1
        
        tile_widths = struct.unpack(f'<{num_tiles}H', f.read(num_tiles * 2))
        tile_heights = struct.unpack(f'<{num_tiles}H', f.read(num_tiles * 2))
        tile_files = struct.unpack(f'<{num_tiles}I', f.read(num_tiles * 4)) # This is P_Attribute in some
        
        # In Build engine ART files, the actual pixels follow
        for i in range(num_tiles):
            w, h = tile_widths[i], tile_heights[i]
            tile_index = local_start_tile + i
            if w == 0 or h == 0: continue
            
            # Read pixels (column major)
            pixel_data = f.read(w * h)
            if len(pixel_data) < w * h: break
            
            # Since I don't have the palette easily accessible (it's in the GRP as palette.dat usually),
            # I will use a placeholder grayscale palette or attempt to find PALETTE.DAT in the folder.
            # BUT for audit, even grayscale is better than nothing.
            # Actually, I'll try to find PALETTE.DAT in the same folder.
            palette_path = os.path.join(os.path.dirname(art_path), "PALETTE.DAT")
            palette = None
            if os.path.exists(palette_path):
                with open(palette_path, 'rb') as pf:
                    palette = list(pf.read(768))
                    # Convert 6-bit to 8-bit
                    palette = [c * 4 for c in palette]
            
            img = Image.new('L', (w, h))
            img.putdata(pixel_data)
            
            if palette:
                img.putpalette(palette)
                img = img.convert('RGBA')
                # Index 255 is usually transparent in Duke3D
                data = img.getdata()
                new_data = []
                for item in data:
                    if item[0] == palette[255*3] and item[1] == palette[255*3+1] and item[2] == palette[255*3+2]:
                        new_data.append((0, 0, 0, 0))
                    else:
                        new_data.append(item)
                img.putdata(new_data)
            
            img.save(os.path.join(out_dir, f"tile_{tile_index:04d}.png"))

BASE_DIR = r"C:\androidProject\lastchance\EXTRACT_VACATION_CLEAN"
PNG_DIR = os.path.join(BASE_DIR, "PNG")

art_files = [f for f in os.listdir(BASE_DIR) if f.upper().endswith(".ART")]
for art in sorted(art_files):
    print(f"Converting {art}...")
    convert_art_to_png(os.path.join(BASE_DIR, art), PNG_DIR)

print("\nConversion terminée.")
