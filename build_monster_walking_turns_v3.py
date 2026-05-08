import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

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

    # 1. Front to Left (1 -> 2 -> 3 -> 3) - Original tiles
    save_walking_turn(name, [angles_by_frame[0][0], angles_by_frame[1][1], angles_by_frame[2][2], angles_by_frame[3][2] if num_f > 3 else angles_by_frame[2][2]], "front_left")
    
    # 2. Left to Back (3 -> 4 -> 5 -> 5) - Original tiles
    save_walking_turn(name, [angles_by_frame[0][2], angles_by_frame[1][3], angles_by_frame[2][4], angles_by_frame[3][4] if num_f > 3 else angles_by_frame[2][4]], "left_back")
    
    # 3. Back to Right (5 -> 4M -> 3M -> 3M) - Mirror tiles
    save_walking_turn(name, [angles_by_frame[0][4], ImageOps.mirror(angles_by_frame[1][3]), ImageOps.mirror(angles_by_frame[2][2]), ImageOps.mirror(angles_by_frame[3][2]) if num_f > 3 else ImageOps.mirror(angles_by_frame[2][2])], "back_right")
    
    # 4. Right to Front (3M -> 2M -> 1 -> 1) - Mirror tiles
    save_walking_turn(name, [ImageOps.mirror(angles_by_frame[0][2]), ImageOps.mirror(angles_by_frame[1][1]), angles_by_frame[2][0], angles_by_frame[3][0] if num_f > 3 else angles_by_frame[2][0]], "right_front")

    # 5. Front to Right (1 -> 2M -> 3M -> 3M) - Mirror tiles (Inverse circle)
    save_walking_turn(name, [angles_by_frame[0][0], ImageOps.mirror(angles_by_frame[1][1]), ImageOps.mirror(angles_by_frame[2][2]), ImageOps.mirror(angles_by_frame[3][2]) if num_f > 3 else ImageOps.mirror(angles_by_frame[2][2])], "front_right")
    
    # 6. Right to Back (3M -> 4M -> 5 -> 5) - Mirror tiles
    save_walking_turn(name, [ImageOps.mirror(angles_by_frame[0][2]), ImageOps.mirror(angles_by_frame[1][3]), angles_by_frame[2][4], angles_by_frame[3][4] if num_f > 3 else angles_by_frame[2][4]], "right_back")
    
    # 7. Back to Left (5 -> 4 -> 3 -> 3) - Original tiles
    save_walking_turn(name, [angles_by_frame[0][4], angles_by_frame[1][3], angles_by_frame[2][2], angles_by_frame[3][2] if num_f > 3 else angles_by_frame[2][2]], "back_left")
    
    # 8. Left to Front (3 -> 2 -> 1 -> 1) - Original tiles
    save_walking_turn(name, [angles_by_frame[0][2], angles_by_frame[1][1], angles_by_frame[2][0], angles_by_frame[3][0] if num_f > 3 else angles_by_frame[2][0]], "left_front")

print("Generated ALL 8 Walking Turns (4 CCW, 4 CW).")
