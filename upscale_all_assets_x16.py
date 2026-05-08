"""
Upscale ALL animation assets x16 using Nearest-Neighbor (pixel perfect).
Updates the matching .json metadata (frame_width, frame_height).
Creates a BACKUP of originals before touching anything.

Folders processed:
  animations/        (root)
  animations/monsters/
"""
import os
import json
import shutil
from PIL import Image

SCALE    = 16
ANIM_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations"
BACKUP   = r"C:\androidProject\lastchance\animations_backup_original"

def backup_folder(src, dst):
    if os.path.exists(dst):
        print(f"  Backup already exists at {dst}, skipping.")
        return
    print(f"  Backing up {src} -> {dst}")
    shutil.copytree(src, dst)
    print(f"  Backup done.")

def upscale_folder(folder):
    pngs = [f for f in os.listdir(folder) if f.endswith(".png")]
    print(f"\n  Processing {len(pngs)} PNG(s) in: {folder}")

    for fname in sorted(pngs):
        png_path  = os.path.join(folder, fname)
        json_name = fname.replace(".png", ".json")
        json_path = os.path.join(folder, json_name)

        # --- Scale PNG ---
        img = Image.open(png_path).convert("RGBA")
        w, h = img.size
        new_w, new_h = w * SCALE, h * SCALE
        scaled = img.resize((new_w, new_h), Image.NEAREST)
        scaled.save(png_path)
        print(f"    PNG  {fname:45s}  {w}x{h} -> {new_w}x{new_h}")

        # --- Update JSON ---
        if os.path.exists(json_path):
            with open(json_path, "r") as f:
                data = json.load(f)

            old_fw = data.get("frame_width",  w)
            old_fh = data.get("frame_height", h)
            data["frame_width"]  = old_fw * SCALE
            data["frame_height"] = old_fh * SCALE

            with open(json_path, "w") as f:
                json.dump(data, f, indent=2)
            print(f"    JSON {json_name:45s}  frame {old_fw}x{old_fh} -> {data['frame_width']}x{data['frame_height']}")
        else:
            print(f"    JSON {json_name:45s}  (not found, skipped)")

# -------------------------------------------------------
print("=" * 60)
print(f"  Pixel-Perfect x{SCALE} Upscaler for Duke Soundboard assets")
print("=" * 60)

# 1. Backup first
print("\n[1/3] Backup originals...")
backup_folder(ANIM_DIR, BACKUP)

# 2. Root animations/
print("\n[2/3] Upscaling root animations/...")
upscale_folder(ANIM_DIR)

# 3. animations/monsters/
monsters_dir = os.path.join(ANIM_DIR, "monsters")
if os.path.isdir(monsters_dir):
    print("\n[3/3] Upscaling animations/monsters/...")
    upscale_folder(monsters_dir)

print("\n" + "=" * 60)
print("  DONE. All assets are now x16 pixel-perfect.")
print(f"  Originals backed up at: {BACKUP}")
print("=" * 60)
