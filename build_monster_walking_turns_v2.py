import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# Nettoyage des fichiers précédents
for f in os.listdir(OUTPUT_DIR):
    if any(suffix in f for suffix in ["_front_left", "_left_back", "_back_right", "_right_front"]):
        try: os.remove(os.path.join(OUTPUT_DIR, f))
        except: pass

WALKS = {
    "apig": (2000, 4), "atroop": (1680, 4), "aliz": (2120, 4),
    "aocta": (1820, 3), "anewbeast": (4620, 4),
    "aboss1": (2630, 4), "aboss2": (2710, 4), "aboss3": (2760, 4), "aboss4": (4740, 4),
}

WALK_FRAMES = {
    "apig": [0, 5, 10, 15], "atroop": [0, 5, 10, 15], "aliz": [0, 5, 10, 15],
    "aocta": [0, 5, 10], "anewbeast": [0, 5, 10, 15], "aboss1": [0, 10, 15, 25],
    "aboss2": [0, 5, 10, 15], "aboss3": [0, 5, 10, 15], "aboss4": [0, 5, 10, 15],
}

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def save_walking_turn(monster_name, frames, turn_name):
    full_name = f"{monster_name}_walk_{turn_name}"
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
        json.dump({"frame_count": len(frames), "frame_width": slot_w, "frame_height": slot_h, "duration": 800}, f, indent=4)

for name, (base_tile, num_f) in WALKS.items():
    offsets = WALK_FRAMES.get(name, [i*5 for i in range(num_f)])
    angles_by_frame = []
    for off in offsets:
        row = [load_tile(base_tile + off + a) for a in range(5)]
        angles_by_frame.append(row)

    # Selon l'instruction USER : 
    # GAUCHE (Left) = Tuiles de base (Angle 2, 3, 4)
    # DROITE (Right) = Tuiles miroirs (Angle 2m, 3m, 4m)

    # 1. Front to Left (1 -> 2 -> 3 -> 3)
    f2l = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = row[0]
        elif i == 1: img = row[1] if row[1] else row[0]
        else: img = row[2] if row[2] else row[0]
        f2l.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, f2l, "front_left")

    # 2. Left to Back (3 -> 4 -> 5 -> 5)
    l2b = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = row[2] if row[2] else row[0]
        elif i == 1: img = row[3] if row[3] else row[0]
        else: img = row[4] if row[4] else row[0]
        l2b.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, l2b, "left_back")

    # 3. Back to Right (5 -> 4M -> 3M -> 3M)
    b2r = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = row[4] if row[4] else row[0]
        elif i == 1: img = ImageOps.mirror(row[3]) if row[3] else row[0]
        else: img = ImageOps.mirror(row[2]) if row[2] else row[0]
        b2r.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, b2r, "back_right")

    # 4. Right to Front (3M -> 2M -> 1 -> 1)
    r2f = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = ImageOps.mirror(row[2]) if row[2] else row[0]
        elif i == 1: img = ImageOps.mirror(row[1]) if row[1] else row[0]
        else: img = row[0] if row[0] else row[0]
        r2f.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, r2f, "right_front")

print("Generated Corrected Walking Turns (Left=Original, Right=Mirror).")
