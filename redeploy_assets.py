import os
import shutil
import re

source_assets = r"C:\androidProject\lastchance\src_recovered\resources\assets"
target_raw = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\raw"
target_drawable = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\drawable"

def deploy_assets():
    for filename in os.listdir(source_assets):
        old_path = os.path.join(source_assets, filename)
        if os.path.isdir(old_path):
            continue
            
        base, ext = os.path.splitext(filename)
        ext = ext.lower()
        
        # Clean name
        new_base = base.lower().replace("-", "_").replace(" ", "_").replace(".", "_")
        new_base = re.sub(r'_+', '_', new_base)
        
        # Prefix if starts with digit
        if new_base[0].isdigit():
            new_base = "s_" + new_base
            
        new_filename = new_base + ext
        
        if ext == ".mp3":
            target_path = os.path.join(target_raw, new_filename)
            shutil.copy2(old_path, target_path)
        elif ext in [".jpg", ".png"]:
            target_path = os.path.join(target_drawable, new_filename)
            shutil.copy2(old_path, target_path)

deploy_assets()
print("Assets deployed and renamed successfully.")
