import os
import json
from PIL import Image

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# Corrected mapping based on GAME.CON and DEFS.CON
ANIMATIONS = {
    # ---- PIG COP (Base 2000) ----
    "apigwalk":        ([2000, 2005, 2010, 2015], 600),
    "apigrun":         ([2000, 2005, 2010, 2015], 400),
    "apigshoot":       ([2030, 2035], 450), # Offset 30, frames 2, view 5 -> 2030, 2035
    "apigdying":       ([2055, 2056, 2057, 2058, 2059], 800), # Offset 55, frames 5, view 1 -> 2055-2059
    "apigdive":        ([2040, 2045], 400), # Offset 40, frames 2, view 5
    "apigdiveshoot":   ([2045, 2050], 300), # Offset 45, frames 2, view 5

    # ---- LIZ TROOP (Base 1680) ----
    "atroopwalking":   ([1680, 1685, 1690, 1695], 600),
    "atrooprunning":   ([1680, 1685, 1690, 1695], 400),
    "atroopdying":     ([1730, 1731, 1732, 1733, 1734], 800), # Offset 50, view 1
    "atroopduckshoot": ([1744, 1749], 300), # Offset 64, view 5
    "atroopsuffering": ([1739, 1740], 500), # Offset 59, view 1
    "atroopsufferdead":([1738, 1739], 480), # Offset 58, view 1

    # ---- LIZMAN / ENFORCER (Base 2120) (Called ALIZ in GAME.CON) ----
    "alizwalking":     ([2120, 2125, 2130, 2135], 600),
    "alizrunning":     ([2120, 2125, 2130, 2135], 400),
    "alizshooting":    ([2190, 2195], 300), # Offset 70, view 5
    "alizthink":       ([2140, 2145], 600), # Offset 20, view 5
    "alizjump":        ([2165, 2170, 2175], 450), # Offset 45, view 5
    "alizdying":       ([2180, 2181, 2182, 2183, 2184, 2185], 800), # Offset 60, view 1
    "alizscream":      ([2150], 300), # Spitting, offset 30, view 5

    # ---- OCTABRAIN (Base 1820) ----
    "aoctawalk":       ([1820, 1825, 1830], 500), # Offset 0, frames 3, view 5
    "aoctascratch":    ([1820, 1825, 1830, 1835], 600), # Offset 0, frames 4, view 5
    "aoctashoot":      ([1840], 300), # Offset 20, view 5
    "aoctadying":      ([1850, 1851, 1852, 1853, 1854, 1855], 1000), # Adjusted to 6 frames available

    # ---- NEW BEAST (Base 4610) ----
    "anewbeastwalking":   ([4620, 4625, 4630, 4635], 600), # Offset 10, frames 4, view 5
    "anewbeastrunning":   ([4620, 4625, 4630, 4635], 400),
    "anewbeastscratching":([4640, 4645, 4650], 450), # Offset 30, frames 3, view 5
    "anewbeastthink":     ([4610, 4610], 600), # 4615 missing, using 4610 twice
    "anewbeastscream":    ([4660, 4665], 400), # Offset 50, frames 2, view 5
    "anewbeastjump":      ([4690, 4695], 300), # Offset 80, frames 2, view 5
    "anewbeastdying":     ([4682, 4683, 4684, 4685, 4686, 4687, 4688, 4689], 1200), # Offset 72, frames 8, view 1

    # ---- BOSS 1 (Base 2630) ----
    "aboss1walk":     ([2630, 2640, 2645, 2655], 600), # Corrected jumps for Battlelord walking
    "aboss1lob":      ([2670, 2675], 400),
    "aboss1dying":    ([2680, 2681, 2682, 2683, 2684], 875),

    # ---- BOSS 2 (Base 2710) ----
    "aboss2walk":     ([2710, 2715, 2720, 2725], 600),
    "aboss2run":      ([2710, 2715, 2720, 2725], 400),
    "aboss2shoot":    ([2730, 2735], 300),
    "aboss2lob":      ([2740, 2745], 400),
    "aboss2dying":    ([2750, 2751, 2752, 2753, 2754, 2755, 2756, 2757], 1400),

    # ---- BOSS 3 (Base 2760) ----
    "aboss3walk":     ([2760, 2765, 2770, 2775], 600),
    "aboss3run":      ([2760, 2765, 2770, 2775], 400),
    "aboss3lobbing":  ([2790, 2795], 400),
    "aboss3dying":    ([2800, 2801, 2802, 2803, 2804, 2805, 2806, 2807], 1400),

    # ---- BOSS 4 (Base 4740) ----
    "aboss4walk":     ([4740, 4745, 4750, 4755], 600),
    "aboss4shoot":    ([4765, 4770], 300),
    "aboss4layit":    ([4790, 4795, 4800], 450), # Offset 50, frames 3, view 5
    "aboss4dying":    ([4780, 4781, 4782, 4783, 4784, 4785, 4786, 4787, 4788], 1600),
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

results = {"OK": [], "MISSING": []}

for name, (tiles, duration) in ANIMATIONS.items():
    images = []
    missing = []
    for t in tiles:
        img = load_tile(t)
        if img: images.append(img)
        else: missing.append(t)
        
    if missing:
        print(f"[SKIP] {name}: missing {missing}")
        results["MISSING"].append(name)
        continue
        
    slot_w = max(img.width for img in images)
    slot_h = max(img.height for img in images)
    total_w = slot_w * len(images)
    
    sheet = Image.new("RGBA", (total_w, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(images):
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)
        
    sheet.save(os.path.join(OUTPUT_DIR, f"{name}.png"))
    
    with open(os.path.join(OUTPUT_DIR, f"{name}.json"), "w") as f:
        json.dump({
            "frame_count": len(images),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": duration
        }, f, indent=4)
        
    results["OK"].append(name)

print(f"\nRebuilt {len(results['OK'])} animations successfully.")
if results['MISSING']: print(f"Missing: {results['MISSING']}")
