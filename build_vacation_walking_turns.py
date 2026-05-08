import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\VACATION\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\vacation\engine_brutes"

os.makedirs(OUTPUT_DIR, exist_ok=True)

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
    valid_frames = [f for f in frames if f is not None]
    if len(valid_frames) != len(frames): return # Skip if missing any frames
    
    full_name = f"{monster_name}_walk_{turn_name}"
    slot_w = max(img.width for img in valid_frames)
    slot_h = max(img.height for img in valid_frames)
    total_w = slot_w * len(valid_frames)
    
    sheet = Image.new("RGBA", (total_w, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(valid_frames):
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)
    
    sheet.save(os.path.join(OUTPUT_DIR, f"{full_name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{full_name}.json"), "w") as f:
        json.dump({"frame_count": len(valid_frames), "frame_width": slot_w, "frame_height": slot_h, "duration": 800}, f, indent=4)

missing_monsters = []

for name, (base_tile, num_f) in WALKS.items():
    if load_tile(base_tile) is None:
        missing_monsters.append(name)
        continue

    offsets = WALK_FRAMES.get(name, [i*5 for i in range(num_f)])
    angles_by_frame = []
    for off in offsets:
        row = [load_tile(base_tile + off + a) for a in range(5)]
        angles_by_frame.append(row)

    def get_f(f_idx, a_idx, mirror=False):
        f_idx = min(f_idx, len(angles_by_frame) - 1)
        img = angles_by_frame[f_idx][a_idx]
        if img is None: img = angles_by_frame[0][0] # Fallback to front idle
        if img is None: return None
        if mirror: return ImageOps.mirror(img)
        return img

    # Circle CCW
    save_walking_turn(name, [get_f(0,0), get_f(1,1), get_f(2,2), get_f(3,2)], "front_left")
    save_walking_turn(name, [get_f(0,2), get_f(1,3), get_f(2,4), get_f(3,4)], "left_back")
    save_walking_turn(name, [get_f(0,4), get_f(1,3,True), get_f(2,2,True), get_f(3,2,True)], "back_right")
    save_walking_turn(name, [get_f(0,2,True), get_f(1,1,True), get_f(2,0), get_f(3,0)], "right_front")

    # Circle CW
    save_walking_turn(name, [get_f(0,0), get_f(1,1,True), get_f(2,2,True), get_f(3,2,True)], "front_right")
    save_walking_turn(name, [get_f(0,2,True), get_f(1,3,True), get_f(2,4), get_f(3,4)], "right_back")
    save_walking_turn(name, [get_f(0,4), get_f(1,3), get_f(2,2), get_f(3,2)], "back_left")
    save_walking_turn(name, [get_f(0,2), get_f(1,1), get_f(2,0), get_f(3,0)], "left_front")

print("Generated Corrected Walking Turns for Vacation.")
if missing_monsters:
    print(f"Skipped missing monsters: {missing_monsters}")
