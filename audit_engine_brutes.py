from PIL import Image
import os, json

base = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

files = [f.replace('.json','') for f in os.listdir(base) if f.endswith('.json')]
files.sort()

issues = []
report = []

for f in files:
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
        is_grid = rows > 1
        layout = "GRID" if is_grid else "HORIZONTAL"
        ok = fc <= total_cells
        flag = "OK" if ok else "PROBLEM: fc > cells!"
        line = f"[{flag}] {f}: img={img.width}x{img.height} fw={fw} fh={fh} fc={fc} cols={cols} rows={rows} cells={total_cells} [{layout}]"
        report.append(line)
        if not ok or is_grid:
            issues.append(line)
    except Exception as e:
        line = f"[ERROR] {f}: {e}"
        report.append(line)
        issues.append(line)

print("=== FULL AUDIT ===")
for r in report:
    print(r)

print("\n=== ISSUES (GRID or PROBLEMS) ===")
for i in issues:
    print(i)
