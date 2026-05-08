import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# Suppression des anciens fichiers cryptiques
for f in os.listdir(OUTPUT_DIR):
    if any(suffix in f for suffix in ["_f2l", "_l2b", "_b2r", "_r2f", "_front", "_back", "_left", "_right"]):
        try:
            os.remove(os.path.join(OUTPUT_DIR, f))
        except: pass

# Mapping des marches (nom, base_tile, num_frames)
WALKS = {
    "apig": (2000, 4),
    "atroop": (1680, 4),
    "aliz": (2120, 4),
    "aocta": (1820, 3), # Octabrain a 3 frames
    "anewbeast": (4620, 4),
    "aboss1": (2630, 4), # On utilise la marche corrigée [0, 10, 15, 25] ? 
    # Pour simplifier on va utiliser les offsets standard si possible ou mapper manuellement
}

# Pour les Bosses, on a des sauts non-linéaires, on définit les offsets de frames
WALK_FRAMES = {
    "apig": [0, 5, 10, 15],
    "atroop": [0, 5, 10, 15],
    "aliz": [0, 5, 10, 15],
    "aocta": [0, 5, 10],
    "anewbeast": [0, 5, 10, 15],
    "aboss1": [0, 10, 15, 25], # Battlelord
    "aboss2": [0, 5, 10, 15],
    "aboss3": [0, 5, 10, 15],
    "aboss4": [0, 5, 10, 15],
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
        json.dump({
            "frame_count": len(frames),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": 800
        }, f, indent=4)

# Bases des Bosses
BOSS_BASES = {"aboss1": 2630, "aboss2": 2710, "aboss3": 2760, "aboss4": 4740}
for b, val in BOSS_BASES.items():
    if b not in WALKS: WALKS[b] = (val, 4)

for name, (base_tile, num_f) in WALKS.items():
    offsets = WALK_FRAMES.get(name, [i*5 for i in range(num_f)])
    
    # Pré-chargement des angles pour chaque frame de marche
    # angles_by_frame[frame_idx] = [a1, a2, a3, a4, a5]
    angles_by_frame = []
    for off in offsets:
        row = []
        for a in range(5):
            img = load_tile(base_tile + off + a)
            row.append(img)
        angles_by_frame.append(row)

    # 1. Front to Left (Angles 1 -> 2M -> 3M -> 3M)
    f2l = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = row[0] # Front
        elif i == 1: img = ImageOps.mirror(row[1]) if row[1] else row[0] # Front-Left
        else: img = ImageOps.mirror(row[2]) if row[2] else row[0] # Left
        f2l.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, f2l, "front_left")

    # 2. Left to Back (Angles 3M -> 4M -> 5 -> 5)
    l2b = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = ImageOps.mirror(row[2]) if row[2] else row[0]
        elif i == 1: img = ImageOps.mirror(row[3]) if row[3] else row[0]
        else: img = row[4] if row[4] else row[0]
        l2b.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, l2b, "left_back")

    # 3. Back to Right (Angles 5 -> 4 -> 3 -> 3)
    b2r = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = row[4] if row[4] else row[0]
        elif i == 1: img = row[3] if row[3] else row[0]
        else: img = row[2] if row[2] else row[0]
        b2r.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, b2r, "back_right")

    # 4. Right to Front (Angles 3 -> 2 -> 1 -> 1)
    r2f = []
    for i in range(len(offsets)):
        row = angles_by_frame[i]
        if i == 0: img = row[2] if row[2] else row[0]
        elif i == 1: img = row[1] if row[1] else row[0]
        else: img = row[0] if row[0] else row[0]
        r2f.append(img if img else Image.new("RGBA", (1,1)))
    save_walking_turn(name, r2f, "right_front")

print("Generated Walking Turns for all monsters.")
