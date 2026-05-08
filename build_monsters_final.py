import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# 1. GRAND MÉNAGE
print("Nettoyage du dossier engine_brutes...")
for f in os.listdir(OUTPUT_DIR):
    if f.endswith(".png") or f.endswith(".json"):
        try: os.remove(os.path.join(OUTPUT_DIR, f))
        except: pass

# 2. CONFIGURATION DES MONSTRES
MONSTERS = {
    "apig": {"base": 2000, "walk": [0, 5, 10, 15], "shoot": [30, 35], "dying": [55, 56, 57, 58, 59], "dive": [40, 45]},
    "atroop": {"base": 1680, "walk": [0, 5, 10, 15], "shoot": [35], "dying": [50, 51, 52, 53, 54], "duck": [64, 69]},
    "aliz": {"base": 2120, "walk": [0, 5, 10, 15], "shoot": [70, 75], "dying": [60, 61, 62, 63, 64, 65], "jump": [45, 50, 55]},
    "aocta": {"base": 1820, "walk": [0, 5, 10], "shoot": [20], "dying": [30, 31, 32, 33, 34, 35]},
    "anewbeast": {"base": 4610, "walk": [10, 15, 20, 25], "shoot": [30, 35, 40], "dying": [72, 73, 74, 75, 76, 77, 78, 79]},
    "aboss1": {"base": 2630, "walk": [0, 10, 15, 25], "shoot": [30, 35], "dying": [50, 51, 52, 53, 54]},
    "aboss2": {"base": 2710, "walk": [0, 5, 10, 15], "shoot": [20, 25], "dying": [40, 41, 42, 43, 44, 45, 46, 47]},
    "aboss3": {"base": 2760, "walk": [0, 5, 10, 15], "shoot": [30, 35], "dying": [40, 41, 42, 43, 44, 45, 46, 47]},
    "aboss4": {"base": 4740, "walk": [0, 5, 10, 15], "shoot": [25, 30], "dying": [40, 41, 42, 43, 44, 45, 46, 47, 48]},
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
    
    # 1. STANDARD ANIMATIONS
    for action, offsets in cfg.items():
        if action == "base": continue
        frames = [load_tile(base + off) for off in offsets]
        save_anim(f"{m_name}{action}", frames)
        
        # 2. SPIN (Only if action has angles)
        # On vérifie si l'angle 2 existe pour la première frame de l'action
        first_off = offsets[0]
        a2 = load_tile(base + first_off + 1)
        if a2:
            a1 = load_tile(base + first_off)
            a3 = load_tile(base + first_off + 2)
            a4 = load_tile(base + first_off + 3)
            a5 = load_tile(base + first_off + 4)
            if a1 and a3 and a4 and a5:
                # CCW Spin: 1, 2, 3, 4, 5, 4M, 3M, 2M
                spin_frames = [a1, a2, a3, a4, a5, ImageOps.mirror(a4), ImageOps.mirror(a3), ImageOps.mirror(a2)]
                save_anim(f"{m_name}{action}_spin", spin_frames, 1200)

    # 3. WALKING TURNS (Basé sur l'état 'walk')
    w_off = cfg["walk"]
    # Pré-charge les 5 angles pour chaque frame de marche
    w_angles = []
    for off in w_off:
        w_angles.append([load_tile(base + off + a) for a in range(5)])

    def get_wf(f_idx, a_idx, mirror=False):
        f_idx = min(f_idx, len(w_angles)-1)
        img = w_angles[f_idx][a_idx]
        if not img: img = w_angles[0][0]
        return ImageOps.mirror(img) if mirror else img

    # Circle CCW (Left = Original)
    save_anim(f"{m_name}_walk_front_left", [get_wf(0,0), get_wf(1,1), get_wf(2,2), get_wf(3,2)])
    save_anim(f"{m_name}_walk_left_back", [get_wf(0,2), get_wf(1,3), get_wf(2,4), get_wf(3,4)])
    save_anim(f"{m_name}_walk_back_right", [get_wf(0,4), get_wf(1,3,True), get_wf(2,2,True), get_wf(3,2,True)])
    save_anim(f"{m_name}_walk_right_front", [get_wf(0,2,True), get_wf(1,1,True), get_wf(2,0), get_wf(3,0)])
    
    # Circle CW
    save_anim(f"{m_name}_walk_front_right", [get_wf(0,0), get_wf(1,1,True), get_wf(2,2,True), get_wf(3,2,True)])
    save_anim(f"{m_name}_walk_right_back", [get_wf(0,2,True), get_wf(1,3,True), get_wf(2,4), get_wf(3,4)])
    save_anim(f"{m_name}_walk_back_left", [get_wf(0,4), get_wf(1,3), get_wf(2,2), get_wf(3,2)])
    save_anim(f"{m_name}_walk_left_front", [get_wf(0,2), get_wf(1,1), get_wf(2,0), get_wf(3,0)])

print("CONSOLIDATION TERMINÉE.")
