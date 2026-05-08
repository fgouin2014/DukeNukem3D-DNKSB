import os
import json
from PIL import Image

SOURCE_DIR = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\effects"

os.makedirs(OUTPUT_DIR, exist_ok=True)

def build_effect(name, start_tile, count, duration=800):
    frames = []
    for i in range(start_tile, start_tile + count):
        path = os.path.join(SOURCE_DIR, f"tile_{i:04d}.png")
        if os.path.exists(path):
            frames.append(Image.open(path).convert("RGBA"))
    
    if not frames:
        print(f"Erreur: Aucune tuile trouvée pour {name} à {start_tile}")
        return

    max_w = max(f.width for f in frames)
    max_h = max(f.height for f in frames)
    
    # Create a horizontal strip
    sheet = Image.new("RGBA", (max_w * len(frames), max_h), (0, 0, 0, 0))
    for i, f in enumerate(frames):
        x = i * max_w + (max_w - f.width) // 2
        y = (max_h - f.height) // 2
        sheet.paste(f, (x, y), f)
        
    sheet.save(os.path.join(OUTPUT_DIR, f"{name}.png"))
    with open(os.path.join(OUTPUT_DIR, f"{name}.json"), "w") as jf:
        json.dump({
            "frame_count": len(frames),
            "frame_width": max_w,
            "frame_height": max_h,
            "duration": duration
        }, jf, indent=4)
    print(f"Effet {name} généré ({len(frames)} frames).")

# Certified Effects
build_effect("blood", 2290, 12, 600)
build_effect("explosion_big", 2270, 14, 800)
build_effect("explosion_small", 2260, 9, 500)
build_effect("smoke", 2235, 10, 800)
# Candidates to verify
build_effect("fire", 2286, 12, 800) 
# I will use a different range for Water Splash if I find it
