import os
import struct
from PIL import Image

def extract_ani_to_png(src_dir, base_out_dir):
    ani_files = [f for f in os.listdir(src_dir) if f.endswith('.ani')]
    for ani_name in ani_files:
        ani_path = os.path.join(src_dir, ani_name)
        out_folder = os.path.join(base_out_dir, ani_name.replace('.ani', ''))
        if not os.path.exists(out_folder): os.makedirs(out_folder)
        
        with open(ani_path, 'rb') as f:
            data = f.read()
        
        pos = 0
        frame_idx = 0
        while True:
            pos = data.find(b'icon', pos)
            if pos == -1: break
            
            size = int.from_bytes(data[pos+4:pos+8], byteorder='little')
            icon_data = data[pos+8:pos+8+size]
            
            # Reconstruct a valid .ico file
            # Header: 00 00 01 00 01 00 (1 icon)
            # Entry: w, h, colors, res, planes, bpp, size, offset
            # We can guess 32x32 for these retro cursors
            ico_header = b'\x00\x00\x01\x00\x01\x00'
            w = 32
            h = 32
            colors = 0
            res = 0
            planes = 1
            bpp = 32 # Usually
            ico_entry = struct.pack('BBBBHHII', w, h, colors, res, planes, bpp, size, 22)
            
            full_ico = ico_header + ico_entry + icon_data
            
            ico_temp = os.path.join(out_folder, f"temp_{frame_idx}.ico")
            with open(ico_temp, 'wb') as f_tmp:
                f_tmp.write(full_ico)
            
            try:
                img = Image.open(ico_temp)
                img.save(os.path.join(out_folder, f"frame_{frame_idx:03d}.png"), 'PNG')
                print(f"Saved {ani_name} frame {frame_idx}")
            except Exception as e:
                print(f"Error {ani_name} frame {frame_idx}: {e}")
            
            if os.path.exists(ico_temp): os.remove(ico_temp)
            frame_idx += 1
            pos += 8 + size

src = r"C:\androidProject\lastchance\Plus!\Themes\Duke3d"
out = r"C:\androidProject\lastchance\extracted_assets"
extract_ani_to_png(src, out)
