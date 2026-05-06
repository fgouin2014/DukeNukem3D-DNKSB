import os
import struct
from PIL import Image

def dib_to_png(dib_data, out_path):
    # BITMAPINFOHEADER is at the start (40 bytes)
    # width at offset 4, height at offset 8
    width, height = struct.unpack('<ii', dib_data[4:12])
    
    # In ICO/ANI, height is often doubled (color + mask)
    real_height = height // 2
    
    # DIB data usually starts after the header + palette
    # For a 32x32 4-bit (16 colors) or 8-bit icon:
    # Header(40) + Palette (depends on bpp)
    bpp = struct.unpack('<H', dib_data[14:16])[0]
    
    # This is getting complex manually. Let's try to use Pillow's BmpImagePlugin logic
    # but with a proper BMP header.
    # BMP Header: 'BM' + size + 0 + 0 + offset
    palette_size = 0
    if bpp <= 8:
        palette_size = (2**bpp) * 4
    
    pixel_offset = 14 + 40 + palette_size
    # Note: real BMP height is positive, ICO height is doubled
    # We need to fix the height in the DIB header for a standard BMP
    fixed_dib = dib_data[:8] + struct.pack('<i', real_height) + dib_data[12:]
    
    bmp_header = b'BM' + struct.pack('<I', 14 + len(fixed_dib)) + b'\x00\x00\x00\x00' + struct.pack('<I', 14 + 40 + palette_size)
    
    full_bmp = bmp_header + fixed_dib
    
    temp_bmp = out_path + ".bmp"
    with open(temp_bmp, 'wb') as f:
        f.write(full_bmp)
    
    try:
        img = Image.open(temp_bmp)
        # Convert to RGBA to ensure compatibility
        img = img.convert("RGBA")
        img.save(out_path, 'PNG')
        res = True
    except:
        res = False
    
    if os.path.exists(temp_bmp): os.remove(temp_bmp)
    return res

def process_all(base_dir):
    for root, dirs, files in os.walk(base_dir):
        for file in files:
            if file.endswith('.png'): # Those are currently my fake PNGs
                path = os.path.join(root, file)
                with open(path, 'rb') as f:
                    # Skip the 'BM' header I added earlier if present
                    data = f.read()
                    if data.startswith(b'BM'):
                        dib_data = data[14:]
                    else:
                        dib_data = data
                
                if dib_to_png(dib_data, path):
                    print(f"Success: {path}")
                else:
                    print(f"Failed: {path}")

process_all(r"C:\androidProject\lastchance\extracted_assets")
