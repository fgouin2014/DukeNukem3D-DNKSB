import os
import json
from PIL import Image

src_dir = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\PNG"
out_dir = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

os.makedirs(out_dir, exist_ok=True)

# List of targets based on the user's specific request
# Action: (offset, frame_count, view) -> Tile lists manually calculated based on DEFS.CON
targets = {
    "aboss2walk":    [2710, 2715, 2720, 2725],
    "aboss2shoot":   [2730, 2735],
    "aboss3dying":   [2800, 2801, 2802, 2803, 2804, 2805, 2806, 2807],
    "aboss3lobbing": [2790, 2795],
    "aboss3run":     [2760, 2765, 2770, 2775],
    "aboss3walk":    [2760, 2765, 2770, 2775],
    "aboss4dying":   [4780, 4781, 4782, 4783, 4784, 4785, 4786, 4787, 4788],
    "aboss4shoot":   [4765, 4770],
    "aboss4walk":    [4740, 4745, 4750, 4755],
    "alizshooting":  [1750, 1755]
}

def load_tile(tile_num):
    path = os.path.join(src_dir, f"tile_{tile_num:04d}.png")
    if os.path.exists(path):
        return Image.open(path).convert("RGBA")
    return None

results = []

for name, tile_nums in targets.items():
    print(f"Processing {name} (tiles: {tile_nums})...")
    images = []
    missing = []
    
    for t in tile_nums:
        img = load_tile(t)
        if img:
            images.append(img)
        else:
            missing.append(t)
            
    if missing:
        print(f"  [ERROR] {name} is missing tiles: {missing}")
        continue
        
    if images:
        slot_w = max(img.width for img in images)
        slot_h = max(img.height for img in images)
        total_w = slot_w * len(images)
        
        sheet = Image.new('RGBA', (total_w, slot_h), (0, 0, 0, 0))
        for i, img in enumerate(images):
            # Center horizontally, align to bottom
            x = i * slot_w + (slot_w - img.width) // 2
            y = slot_h - img.height
            sheet.paste(img, (x, y), img)
            
        png_path = os.path.join(out_dir, f"{name}.png")
        json_path = os.path.join(out_dir, f"{name}.json")
        
        sheet.save(png_path)
        
        # Determine a reasonable duration
        duration = 1000 if len(images) <= 4 else 1750
        meta = {
            "frame_count": len(images),
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": duration
        }
        with open(json_path, 'w') as f:
            json.dump(meta, f, indent=4)
            
        results.append(f"Fixed {name}: {len(images)} frames, slot size {slot_w}x{slot_h}")

print("\n--- RESULTS ---")
for r in results:
    print(r)
