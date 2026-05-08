import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# Dictionnaire COMPLET cette fois pour ne rien oublier
MONSTERS = {
    "apig": {
        "base": 2000, 
        "walk": [0, 5, 10, 15], "run": [0, 5, 10, 15], "shoot": [30, 35], 
        "dying": [55, 56, 57, 58, 59], "dive": [40, 45], "diveshoot": [45, 50]
    },
    "atroop": {
        "base": 1680, 
        "walk": [0, 5, 10, 15], "run": [0, 5, 10, 15], "shoot": [35], 
        "dying": [50, 51, 52, 53, 54], "duck": [64], "duckshoot": [64, 69],
        "suffering": [59, 60], "agony": [58, 59], "sufferdead": [58]
    },
    "aliz": {
        "base": 2120, 
        "walk": [0, 5, 10, 15], "run": [0, 5, 10, 15], "shoot": [70, 75], 
        "dying": [60, 61, 62, 63, 64, 65], "think": [20, 25], "jump": [45, 50, 55], "scream": [30]
    },
    "aocta": {
        "base": 1820, 
        "walk": [0, 5, 10], "scratch": [0, 5, 10, 15], "shoot": [20], 
        "dying": [30, 31, 32, 33, 34, 35]
    },
    "anewbeast": {
        "base": 4610, 
        "walk": [10, 15, 20, 25], "run": [10, 15, 20, 25], "shoot": [30, 35, 40], 
        "scratching": [30, 35, 40], "think": [0, 5], "scream": [50, 55], "jump": [80, 85],
        "dying": [72, 73, 74, 75, 76, 77, 78, 79]
    },
    "aboss1": {
        "base": 2630, 
        "walk": [0, 10, 15, 25], "lob": [40, 45], "dying": [50, 51, 52, 53, 54]
    },
    "aboss2": {
        "base": 2710, 
        "walk": [0, 5, 10, 15], "run": [0, 5, 10, 15], "shoot": [20, 25], 
        "lob": [30, 35], "dying": [40, 41, 42, 43, 44, 45, 46, 47]
    },
    "aboss3": {
        "base": 2760, 
        "walk": [0, 5, 10, 15], "run": [0, 5, 10, 15], "lobbing": [30, 35], 
        "dying": [40, 41, 42, 43, 44, 45, 46, 47]
    },
    "aboss4": {
        "base": 4740, 
        "walk": [0, 5, 10, 15], "shoot": [25, 30], "layit": [50, 55, 60], 
        "dying": [40, 41, 42, 43, 44, 45, 46, 47, 48]
    },
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_anim(name, frames, duration=800):
    if not frames: return
    valid = [f for f in frames if f is not None]
    if not valid: return
    slot_w = max(img.width for img in valid)
    slot_h = max(img.height for img in valid)
    sheet = Image.new("RGBA", (slot_w * len(valid), slot_h), (0, 0, 0, 0))
    for i, img in enumerate(valid):
        sheet.paste(img, (i * slot_w + (slot_w - img.width) // 2, slot_h - img.height), img)
    sheet.save(os.path.join(OUTPUT_DIR, f"{name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{name}.json"), "w") as f:
        json.dump({"frame_count": len(valid), "frame_width": slot_w, "frame_height": slot_h, "duration": duration}, f, indent=4)

for m_name, cfg in MONSTERS.items():
    base = cfg["base"]
    for action, offsets in cfg.items():
        if action == "base": continue
        frames = [load_tile(base + off) for off in offsets]
        save_anim(f"{m_name}{action}", frames)
        
        # SPIN (Sauf pour les morts et souffrances qui sont en vue 1)
        if action not in ["dying", "suffering", "agony", "sufferdead"]:
            first_off = offsets[0]
            a2 = load_tile(base + first_off + 1)
            if a2:
                a1 = load_tile(base + first_off)
                a3 = load_tile(base + first_off + 2)
                a4 = load_tile(base + first_off + 3)
                a5 = load_tile(base + first_off + 4)
                if a1 and a3 and a4 and a5:
                    spin_frames = [a1, a2, a3, a4, a5, ImageOps.mirror(a4), ImageOps.mirror(a3), ImageOps.mirror(a2)]
                    save_anim(f"{m_name}{action}_spin", spin_frames, 1200)

print("RESTAURATION DES ANIMATIONS MANQUANTES TERMINÉE.")
