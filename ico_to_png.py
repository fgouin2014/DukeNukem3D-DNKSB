import os

def ico_to_png(ico_path, png_path):
    with open(ico_path, 'rb') as f:
        data = f.read()
    
    # An ICO file header is 6 bytes
    # Then entries of 16 bytes each
    # For a simple 32x32 icon, the image data starts after the first entry
    # This is a hacky way to find the PNG/BMP start
    # Most modern/simple icons have the PNG data at some offset
    # Let's look for the PNG header \x89PNG
    png_start = data.find(b'\x89PNG')
    if png_start != -1:
        with open(png_path, 'wb') as f_out:
            f_out.write(data[png_start:])
        return True
    
    # If not PNG, it might be a BMP (DIB)
    # We'd need to add a BMP header, but let's see if we find PNG first
    return False

input_dir = r"C:\androidProject\lastchance\extracted_ani"
output_dir = r"C:\androidProject\lastchance\extracted_png"
if not os.path.exists(output_dir):
    os.makedirs(output_dir)

for file in os.listdir(input_dir):
    if file.endswith(".ico"):
        ico_to_png(os.path.join(input_dir, file), os.path.join(output_dir, file.replace(".ico", ".png")))

print("Conversion attempt finished.")
