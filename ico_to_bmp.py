import os
import struct

def convert_ico_to_png_or_bmp(ico_path, out_path):
    with open(ico_path, 'rb') as f:
        data = f.read()
    
    # ICO Header: 00 00 01 00 <count_low> <count_high>
    count = struct.unpack('<H', data[4:6])[0]
    if count == 0: return False
    
    # First Entry (16 bytes): w, h, colors, res, planes, bpp, size, offset
    size = struct.unpack('<I', data[14:18])[0]
    offset = struct.unpack('<I', data[18:22])[0]
    
    image_data = data[offset:offset+size]
    
    # If it's a DIB (starts with 40), we need to add a BMP file header
    if image_data.startswith(b'\x28\x00\x00\x00'):
        # BITMAPFILEHEADER (14 bytes) + DIB data
        # 'BM', size, 0, 0, offset_to_pixels
        # For ICO, the mask follows the color data. We'll just take the color part for now.
        # This is complex, so let's try to just save as .bmp first and see
        with open(out_path.replace(".png", ".bmp"), 'wb') as f_out:
            f_out.write(b'BM')
            f_out.write(struct.pack('<I', 14 + size))
            f_out.write(b'\x00\x00\x00\x00')
            f_out.write(struct.pack('<I', 14 + 40)) # Offset to pixels (approx)
            f_out.write(image_data)
        return True
    return False

input_dir = r"C:\androidProject\lastchance\extracted_ani"
output_dir = r"C:\androidProject\lastchance\extracted_bmp"
if not os.path.exists(output_dir):
    os.makedirs(output_dir)

for file in os.listdir(input_dir):
    if file.endswith(".ico"):
        convert_ico_to_png_or_bmp(os.path.join(input_dir, file), os.path.join(output_dir, file.replace(".ico", ".png")))

print("DIB extraction finished.")
