"""
Auto-fix script for engine_brutes JSON files.
Strategy: if frame_width * frame_count doesn't match image width exactly,
recalculate frame_width = image_width / frame_count (rounded).
"""
from PIL import Image
import os, json

base = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

# Files that need their frame_width corrected (from audit: fc > cells)
problems = [
    "aboss1dying",
    "aboss1lob",
    "aboss2dying",
    "aboss3lobbing",
    "alizshooting",
    "aoctascratch",
    "apigdying",
    "atroopduckshoot",
    "atroopsufferdead",
    "atroopwalking",
    "shrinkerframes",
    "toiletwaterframes",
]

for f in problems:
    json_path = os.path.join(base, f'{f}.json')
    png_path = os.path.join(base, f'{f}.png')
    try:
        img = Image.open(png_path)
        with open(json_path) as jf:
            meta = json.load(jf)
        
        fc = meta['frame_count']
        old_fw = meta['frame_width']
        old_fh = meta['frame_height']
        
        # Recalculate: true frame_width = img_width / frame_count
        new_fw = img.width // fc
        remainder = img.width - (new_fw * fc)
        
        print(f"{f}:")
        print(f"  Image: {img.width}x{img.height}")
        print(f"  Old fw={old_fw}, new fw={new_fw} (remainder={remainder}px)")
        
        # Update JSON
        meta['frame_width'] = new_fw
        with open(json_path, 'w') as jf:
            json.dump(meta, jf, indent=4)
        print(f"  -> FIXED")
    except Exception as e:
        print(f"{f}: ERROR {e}")

print("\nDone. Re-running audit to verify...")

# Verify
print("\n=== VERIFICATION ===")
files = [f.replace('.json','') for f in os.listdir(base) if f.endswith('.json')]
for f in sorted(files):
    json_path = os.path.join(base, f'{f}.json')
    png_path = os.path.join(base, f'{f}.png')
    try:
        img = Image.open(png_path)
        with open(json_path) as jf:
            meta = json.load(jf)
        fw = meta['frame_width']
        fh = meta['frame_height']
        fc = meta['frame_count']
        cols = img.width // fw
        rows = img.height // fh
        total_cells = cols * rows
        ok = fc <= total_cells
        flag = "OK" if ok else "STILL BROKEN"
        print(f"[{flag}] {f}: img={img.width}x{img.height} fw={fw} fh={fh} fc={fc}")
    except Exception as e:
        print(f"[ERROR] {f}: {e}")
