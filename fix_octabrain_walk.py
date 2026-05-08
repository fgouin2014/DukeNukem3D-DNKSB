import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

# On se concentre sur l'Octabrain pour cette correction
MONSTERS = {
    "aocta": {"base": 1820, "walk": [0, 5, 10, 15]}, # Forcé à 4 frames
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
    w_off = cfg["walk"]
    w_angles = []
    for off in w_off:
        w_angles.append([load_tile(base + off + a) for a in range(5)])

    def get_wf(f_idx, a_idx, mirror=False):
        f_idx = min(f_idx, len(w_angles)-1)
        img = w_angles[f_idx][a_idx]
        if img is None:
            # Fallback intelligent : même angle, frame 0
            img = w_angles[0][a_idx]
        if img is None:
            # Fallback de secours : face, frame 0
            img = w_angles[0][0]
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

print("CORRECTION OCTABRAIN TERMINÉE.")
