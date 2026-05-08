import os
import json
from PIL import Image

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
EFFECTS_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\effects"
ITEMS_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\items"

os.makedirs(EFFECTS_DIR, exist_ok=True)
os.makedirs(ITEMS_DIR, exist_ok=True)

# Définition des Effets Duke3D
EFFECTS = {
    "explosion_big": list(range(1196, 1216)),
    "explosion_small": list(range(1184, 1194)),
    "explosion_rocket": list(range(1630, 1642)),
    "smoke": list(range(1216, 1220)),
    "fire": list(range(1220, 1230)),
    "water_splash": list(range(1180, 1184)),
    "blood": list(range(1111, 1121)),
    "bubbles": [661, 662],
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_effect(name, tile_list, duration=800):
    frames = [load_tile(t) for t in tile_list]
    valid = [f for f in frames if f is not None]
    if not valid: return
    
    slot_w = max(img.width for img in valid)
    slot_h = max(img.height for img in valid)
    sheet = Image.new("RGBA", (slot_w * len(valid), slot_h), (0, 0, 0, 0))
    
    for i, img in enumerate(valid):
        # Alignement centre-bas pour les explosions et effets au sol
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)
    
    sheet.save(os.path.join(EFFECTS_DIR, f"{name}.png"))
    with open(os.path.join(EFFECTS_DIR, f"{name}.json"), "w") as f:
        json.dump({
            "frame_count": len(valid),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": duration
        }, f, indent=4)

print("Génération des Effets Duke3D...")
for name, tiles in EFFECTS.items():
    save_effect(name, tiles, duration=1000 if "explosion" in name else 600)

print("Effets générés dans assets/animations/effects.")
