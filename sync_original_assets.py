import os
import shutil

src_dir = r"C:\androidProject\lastchance\extracted\assets"
dst_dir = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\raw"

os.makedirs(dst_dir, exist_ok=True)

copied_count = 0
for filename in os.listdir(src_dir):
    if filename.endswith(".mp3") or filename.endswith(".mp4"):
        src_path = os.path.join(src_dir, filename)
        
        # Determine destination filename
        name_part = os.path.splitext(filename)[0]
        ext = os.path.splitext(filename)[1].lower()
        
        if name_part[0].isdigit():
            # starts with digit -> s_lowercase.mp3
            new_name = f"s_{name_part.lower()}{ext}"
        else:
            # named -> lowercase.mp3
            new_name = f"{name_part.lower()}{ext}"
            
        dst_path = os.path.join(dst_dir, new_name)
        
        shutil.copy2(src_path, dst_path)
        copied_count += 1

print(f"Done! Copied {copied_count} files to {dst_dir}")
