import os
import json
from PIL import Image, ImageOps

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\monsters"

os.makedirs(OUTPUT_DIR, exist_ok=True)

def load_tile(tile_num):
    path = os.path.join(SOURCE_DIR, f"tile_{tile_num:04d}.png")
    if os.path.exists(path): return Image.open(path).convert("RGBA")
    return None

def build_shark_swim():
    # 8 frames, each has 5 angles
    # Frame 0: 1550-1554
    # Frame 1: 1555-1559
    # ...
    # Frame 7: 1585-1589
    
    all_frames = []
    base = 1550
    for f in range(8):
        angles = [load_tile(base + f*5 + a) for a in range(5)]
        if not all(angles): continue
        # Create 8-angle spin for this specific frame
        spin_f = [angles[0], angles[1], angles[2], angles[3], angles[4], 
                  ImageOps.mirror(angles[3]), ImageOps.mirror(angles[2]), ImageOps.mirror(angles[1])]
        all_frames.extend(spin_f)

    if not all_frames: return

    slot_w = max(img.width for img in all_frames)
    slot_h = max(img.height for img in all_frames)
    
    # We create a sheet where each frame is a 360 spin
    # 8 frames * 8 angles = 64 slots
    sheet = Image.new("RGBA", (slot_w * 8, slot_h * 8), (0, 0, 0, 0))
    
    for row in range(8): # Frame index
        for col in range(8): # Angle index
            img = all_frames[row * 8 + col]
            x = col * slot_w + (slot_w - img.width) // 2
            y = row * slot_h + (slot_h - img.height) // 2
            sheet.paste(img, (x, y), img)
            
    name = "shark_swim_360"
    sheet.save(os.path.join(OUTPUT_DIR, f"{name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{name}.json"), "w") as f:
        json.dump({
            "frame_count": 64, # 8x8
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": 2000,
            "is_360_grid": True,
            "frames_per_cycle": 8,
            "angles_per_frame": 8
        }, f, indent=4)

print("Génération du Shark (Nage 360°)...")
build_shark_swim()
print("Terminé.")
