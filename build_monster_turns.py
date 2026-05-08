import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

ANIMATIONS = {
    "apigwalk": 2000, "apigshoot": 2030, "apigdying": 2055,
    "atroopwalking": 1680, "atroopdying": 1730,
    "alizwalking": 2120, "alizshooting": 2190, "alizdying": 2180,
    "aoctawalk": 1820, "aoctadying": 1850,
    "anewbeastwalking": 4620, "anewbeastdying": 4682,
    "aboss1walk": 2630, "aboss1dying": 2680,
    "aboss2walk": 2710, "aboss2dying": 2750,
    "aboss3walk": 2760, "aboss3dying": 2800,
    "aboss4walk": 4740, "aboss4dying": 4780,
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_turn(name, img, suffix):
    full_name = f"{name}_{suffix}"
    img.save(os.path.join(OUTPUT_DIR, f"{full_name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{full_name}.json"), "w") as f:
        json.dump({
            "frame_count": 1,
            "frame_width": img.width,
            "frame_height": img.height,
            "duration": 1000
        }, f, indent=4)

for name, base_tile in ANIMATIONS.items():
    # Angle 1: Front
    front = load_tile(base_tile)
    if front: save_turn(name, front, "front")
    
    # Check if it has multiple angles
    side = load_tile(base_tile + 2) # Angle 3: Side
    if side:
        save_turn(name, side, "right")
        save_turn(name, ImageOps.mirror(side), "left")
        
    back = load_tile(base_tile + 4) # Angle 5: Back
    if back: save_turn(name, back, "back")

print("Generated turns (front/back/left/right) for main monster actions.")
