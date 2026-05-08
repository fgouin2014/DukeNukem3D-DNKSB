import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# Re-using the dictionary from build_all_duke3d_monsters.py
# We only care about the FIRST tile of each action to generate the spin.
# Angle mapping for 360 rotation: 1, 2, 3, 4, 5, 4(M), 3(M), 2(M)
ANIMATIONS = {
    "apigwalk": 2000, "apigrun": 2000, "apigshoot": 2030, "apigdying": 2055, "apigdive": 2040, "apigdiveshoot": 2045,
    "atroopwalking": 1680, "atrooprunning": 1680, "atroopdying": 1730, "atroopduckshoot": 1744, "atroopsuffering": 1739, "atroopsufferdead": 1738,
    "alizwalking": 2120, "alizrunning": 2120, "alizshooting": 2190, "alizthink": 2140, "alizjump": 2165, "alizdying": 2180, "alizscream": 2150,
    "aoctawalk": 1820, "aoctascratch": 1820, "aoctashoot": 1840, "aoctadying": 1850,
    "anewbeastwalking": 4620, "anewbeastrunning": 4620, "anewbeastscratching": 4640, "anewbeastthink": 4610, "anewbeastscream": 4660, "anewbeastjump": 4690, "anewbeastdying": 4682,
    "aboss1walk": 2630, "aboss1lob": 2670, "aboss1dying": 2680,
    "aboss2walk": 2710, "aboss2run": 2710, "aboss2shoot": 2730, "aboss2lob": 2740, "aboss2dying": 2750,
    "aboss3walk": 2760, "aboss3run": 2760, "aboss3lobbing": 2790, "aboss3dying": 2800,
    "aboss4walk": 4740, "aboss4shoot": 4765, "aboss4layit": 4790, "aboss4dying": 4780,
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

results = {"OK": [], "MISSING": []}

for name, base_tile in ANIMATIONS.items():
    spin_name = f"{name}_spin"
    # Angles sequence: 1, 2, 3, 4, 5, 4M, 3M, 2M
    # Note: Angle 1 is at base_tile. Angle 2 at base_tile+1, etc.
    # UNLESS it's a view=1 actor (Dying actions often are).
    # We check if Angle 2 exists. If not, it's a view=1 spin (static rotation).
    
    angles = []
    is_view_5 = os.path.exists(os.path.join(SOURCE_DIR, f"tile_{base_tile+1:04d}.png"))
    
    if is_view_5:
        # Standard View 5 logic
        for a in range(5):
            img = load_tile(base_tile + a)
            if img: angles.append(img)
        
        if len(angles) < 5:
            print(f"[SKIP] {spin_name}: incomplete angles for view 5")
            results["MISSING"].append(spin_name)
            continue
            
        # Add mirrors for 6, 7, 8
        angles.append(ImageOps.mirror(angles[3])) # Angle 4 Mirrored
        angles.append(ImageOps.mirror(angles[2])) # Angle 3 Mirrored
        angles.append(ImageOps.mirror(angles[1])) # Angle 2 Mirrored
    else:
        # View 1 logic: just repeat the same frame 8 times (boring spin)
        img = load_tile(base_tile)
        if img:
            angles = [img] * 8
        else:
            print(f"[SKIP] {spin_name}: base tile {base_tile} missing")
            results["MISSING"].append(spin_name)
            continue

    slot_w = max(img.width for img in angles)
    slot_h = max(img.height for img in angles)
    total_w = slot_w * len(angles)
    
    sheet = Image.new("RGBA", (total_w, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(angles):
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)
        
    sheet.save(os.path.join(OUTPUT_DIR, f"{spin_name}.png"))
    
    with open(os.path.join(OUTPUT_DIR, f"{spin_name}.json"), "w") as f:
        json.dump({
            "frame_count": len(angles),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": 1200 # Constant speed for spin
        }, f, indent=4)
        
    results["OK"].append(spin_name)

print(f"\nRebuilt {len(results['OK'])} SPIN animations successfully.")
if results['MISSING']: print(f"Missing: {results['MISSING']}")
