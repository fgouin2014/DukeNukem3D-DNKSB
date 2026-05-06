import os
import re

def clean_folder(path, prefix_digit=False):
    for filename in os.listdir(path):
        old_path = os.path.join(path, filename)
        if os.path.isdir(old_path):
            continue
            
        base, ext = os.path.splitext(filename)
        # 1. Lowercase and replace invalid chars
        new_base = base.lower().replace("-", "_").replace(" ", "_").replace(".", "_")
        # 2. Remove multiple underscores
        new_base = re.sub(r'_+', '_', new_base)
        # 3. Prefix if starts with digit
        if prefix_digit and new_base[0].isdigit():
            new_base = "s_" + new_base
            
        new_filename = new_base + ext.lower()
        new_path = os.path.join(path, new_filename)
        
        if old_path != new_path:
            print(f"Renaming {filename} to {new_filename}")
            if os.path.exists(new_path):
                os.remove(new_path)
            os.rename(old_path, new_path)

raw_path = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\raw"
drawable_path = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\drawable"

clean_folder(raw_path, prefix_digit=True)
clean_folder(drawable_path, prefix_digit=True)
print("Finished cleaning.")
