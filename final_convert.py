import os
from PIL import Image

def convert_to_real_png(base_dir):
    for root, dirs, files in os.walk(base_dir):
        for file in files:
            if file.endswith('.png'):
                path = os.path.join(root, file)
                try:
                    img = Image.open(path)
                    # For retro icons, the first color is often intended as transparent
                    # but for now let's just do a clean conversion
                    img.save(path, 'PNG')
                    print(f"Converted {path}")
                except Exception as e:
                    print(f"Failed {path}: {e}")

base = r"C:\androidProject\lastchance\extracted_assets"
convert_to_real_png(base)
