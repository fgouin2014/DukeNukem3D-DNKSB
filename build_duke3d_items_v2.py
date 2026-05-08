import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
ITEMS_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\items"

os.makedirs(ITEMS_DIR, exist_ok=True)

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_simple_anim(name, tiles, duration=800):
    frames = [load_tile(t) for t in tiles]
    valid = [f for f in frames if f is not None]
    if not valid: return
    
    slot_w = max(img.width for img in valid)
    slot_h = max(img.height for img in valid)
    sheet = Image.new("RGBA", (slot_w * len(valid), slot_h), (0, 0, 0, 0))
    for i, img in enumerate(valid):
        sheet.paste(img, (i * slot_w + (slot_w - img.width) // 2, slot_h - img.height), img)
    
    sheet.save(os.path.join(ITEMS_DIR, f"{name}.png"))
    with open(os.path.join(ITEMS_DIR, f"{name}.json"), "w") as f:
        json.dump({"frame_count": len(valid), "frame_width": slot_w, "frame_height": slot_h, "duration": duration}, f, indent=4)

def save_spin(name, base_tile, duration=1200):
    angles = [load_tile(base_tile + a) for a in range(5)]
    if not all(angles):
        # Fallback to single frame if angles are missing
        save_simple_anim(name, [base_tile])
        return
        
    spin = [angles[0], angles[1], angles[2], angles[3], angles[4], 
            ImageOps.mirror(angles[3]), ImageOps.mirror(angles[2]), ImageOps.mirror(angles[1])]
    
    slot_w = max(img.width for img in spin)
    slot_h = max(img.height for img in spin)
    sheet = Image.new("RGBA", (slot_w * 8, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(spin):
        sheet.paste(img, (i * slot_w + (slot_w - img.width) // 2, slot_h - img.height), img)
    
    sheet.save(os.path.join(ITEMS_DIR, f"{name}.png"))
    with open(os.path.join(ITEMS_DIR, f"{name}.json"), "w") as f:
        json.dump({"frame_count": 8, "frame_width": slot_w, "frame_height": slot_h, "duration": duration}, f, indent=4)

# 1. GENERATION DES SPINS (360°)
print("Génération des Spins Items...")
save_spin("atomic_health", 100)
save_spin("fire_extinguisher", 916)
save_simple_anim("spinning_nuke", list(range(2813, 2820)))

# 2. GENERATION DES ITEMS STATIQUES (S'assurer que les noms collent aux images)
STATIC_ITEMS = {
    "shotgun": [28],
    "chaingun": [22],
    "rpg": [23],
    "freezer": [24],
    "shrinker": [25],
    "devastator": [29],
    "tripbomb": [27],
    "pipebomb": [47],
    "health_box": [30],
    "medkit": [53],
    "armor": [54],
    "steroids": [55],
    "scuba_gear": [56],
    "jetpack": [57],
    "night_vision": [59],
    "access_card": [60],
    "boots": [61],
    "ammo_pistol": [40],
    "ammo_shotgun": [49],
    "ammo_chaingun": [48],
    "ammo_rpg": [44],
    "ammo_battery": [41],
    "ammo_devastator": [42],
    "ammo_freezer": [37],
}

print("Génération des Items Statiques...")
for name, tiles in STATIC_ITEMS.items():
    save_simple_anim(name, tiles)

print("Items corrigés et générés.")
