import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\monsters"

os.makedirs(OUTPUT_DIR, exist_ok=True)

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def build_shark_variant(name, duration):
    all_frames = []
    base = 1550
    for f in range(8):
        angles = [load_tile(base + f*5 + a) for a in range(5)]
        if not all(angles): continue
        spin_f = [angles[0], angles[1], angles[2], angles[3], angles[4], 
                  ImageOps.mirror(angles[3]), ImageOps.mirror(angles[2]), ImageOps.mirror(angles[1])]
        all_frames.extend(spin_f)

    if not all_frames: return

    slot_w = max(img.width for img in all_frames)
    slot_h = max(img.height for img in all_frames)
    sheet = Image.new("RGBA", (slot_w * 8, slot_h * 8), (0, 0, 0, 0))
    
    for row in range(8):
        for col in range(8):
            img = all_frames[row * 8 + col]
            x = col * slot_w + (slot_w - img.width) // 2
            y = row * slot_h + (slot_h - img.height) // 2
            sheet.paste(img, (x, y), img)
            
    sheet.save(os.path.join(OUTPUT_DIR, f"{name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{name}.json"), "w") as f:
        json.dump({
            "frame_count": 64,
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": duration,
            "is_360_grid": True,
            "frames_per_cycle": 8,
            "angles_per_frame": 8
        }, f, indent=4)

print("Génération des variantes du Shark...")
build_shark_variant("shark_swim_calm", 10000)
build_shark_variant("shark_swim_frenzy", 1000)
print("Terminé.")
