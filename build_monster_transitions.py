import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

ANIMATIONS = {
    "apigwalk": 2000, "atroopwalking": 1680, "alizwalking": 2120,
    "aoctawalk": 1820, "anewbeastwalking": 4620, "aboss1walk": 2630,
    "aboss2walk": 2710, "aboss3walk": 2760, "aboss4walk": 4740,
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_anim(name, frames, suffix):
    full_name = f"{name}_{suffix}"
    slot_w = max(img.width for img in frames)
    slot_h = max(img.height for img in frames)
    total_w = slot_w * len(frames)
    
    sheet = Image.new("RGBA", (total_w, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(frames):
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)
        
    sheet.save(os.path.join(OUTPUT_DIR, f"{full_name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{full_name}.json"), "w") as f:
        json.dump({
            "frame_count": len(frames),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": 600
        }, f, indent=4)

for name, base_tile in ANIMATIONS.items():
    # Load all 5 base angles
    a1 = load_tile(base_tile)
    a2 = load_tile(base_tile + 1)
    a3 = load_tile(base_tile + 2)
    a4 = load_tile(base_tile + 3)
    a5 = load_tile(base_tile + 4)
    
    if not (a1 and a2 and a3 and a4 and a5): continue
    
    # Mirror versions
    a2m = ImageOps.mirror(a2)
    a3m = ImageOps.mirror(a3)
    a4m = ImageOps.mirror(a4)
    
    # 1. Front to Left (1 -> 2M -> 3M)
    save_anim(name, [a1, a2m, a3m], "f2l")
    
    # 2. Left to Back (3M -> 4M -> 5)
    save_anim(name, [a3m, a4m, a5], "l2b")
    
    # 3. Back to Right (5 -> 4 -> 3)
    save_anim(name, [a5, a4, a3], "b2r")
    
    # 4. Right to Front (3 -> 2 -> 1)
    save_anim(name, [a3, a2, a1], "r2f")

print("Generated transition turns (f2l, l2b, b2r, r2f) for main monsters.")
