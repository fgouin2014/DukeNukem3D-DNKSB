import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
ITEMS_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\items"

os.makedirs(ITEMS_DIR, exist_ok=True)

# Définition des Items
ITEMS = {
    # Pickups Statiques (1 frame Clean)
    "pickup_shotgun": [28],
    "pickup_chaingun": [22],
    "pickup_rpg": [23],
    "pickup_freezer": [24],
    "pickup_shrinker": [25],
    "pickup_devastator": [29],
    "pickup_tripbomb": [27],
    "pickup_health_box": [30],
    "pickup_medkit": [53],
    "pickup_armor": [54],
    "pickup_steroids": [55],
    "pickup_scuba": [56],
    "pickup_jetpack": [57],
    "pickup_nightvision": [59],
    "pickup_access_card": [60],
    "pickup_boots": [61],
    "pickup_atomic_health": list(range(100, 111)), # Shimmer animation
    
    # Animations spéciales
    "spinning_nuke": list(range(2813, 2820)),
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_item(name, tile_list, duration=800):
    frames = [load_tile(t) for t in tile_list]
    valid = [f for f in frames if f is not None]
    if not valid: return
    
    slot_w = max(img.width for img in valid)
    slot_h = max(img.height for img in valid)
    sheet = Image.new("RGBA", (slot_w * len(valid), slot_h), (0, 0, 0, 0))
    
    for i, img in enumerate(valid):
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)
    
    sheet.save(os.path.join(ITEMS_DIR, f"{name}.png"))
    with open(os.path.join(ITEMS_DIR, f"{name}.json"), "w") as f:
        json.dump({
            "frame_count": len(valid),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": duration
        }, f, indent=4)

print("Génération des Items Duke3D...")
for name, tiles in ITEMS.items():
    save_item(name, tiles)

# Cas spécial : Rotation de l'extincteur
ext_base = 916
angles = [load_tile(ext_base + a) for a in range(5)]
if all(angles):
    spin = [angles[0], angles[1], angles[2], angles[3], angles[4], 
            ImageOps.mirror(angles[3]), ImageOps.mirror(angles[2]), ImageOps.mirror(angles[1])]
    save_item("fire_extinguisher_spin", [0]*8) # Dummy call to get json/png boilerplate
    # Overwrite with real spin
    slot_w = max(img.width for img in spin)
    slot_h = max(img.height for img in spin)
    sheet = Image.new("RGBA", (slot_w * 8, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(spin):
        sheet.paste(img, (i * slot_w + (slot_w - img.width) // 2, slot_h - img.height), img)
    sheet.save(os.path.join(ITEMS_DIR, "fire_extinguisher_spin.png"))
    with open(os.path.join(ITEMS_DIR, "fire_extinguisher_spin.json"), "w") as f:
        json.dump({"frame_count": 8, "frame_width": slot_w, "frame_height": slot_h, "duration": 1200}, f, indent=4)

print("Items générés dans assets/animations/items.")
