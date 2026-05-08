"""
Scale tiles 1312-1316 x16 using Nearest-Neighbor (pixel perfect)
and assemble them into a single spritesheet PNG.
"""
from PIL import Image
import os

SCALE   = 16
SRC_DIR = r"C:\androidProject\lastchance\raw_tiles_1312_1316"
OUT_DIR = r"C:\androidProject\lastchance\raw_tiles_1312_1316"
TILES   = [1312, 1313, 1314, 1315, 1316]

frames = []
for tid in TILES:
    path = os.path.join(SRC_DIR, f"tile_{tid:04d}_rgba.png")
    img  = Image.open(path).convert("RGBA")
    w, h = img.size
    scaled = img.resize((w * SCALE, h * SCALE), Image.NEAREST)
    frames.append(scaled)
    out = os.path.join(OUT_DIR, f"tile_{tid:04d}_x{SCALE}.png")
    scaled.save(out)
    print(f"  tile {tid}  {w}x{h} -> {w*SCALE}x{h*SCALE}  saved: {out}")

# ---- Build spritesheet (all frames side by side) ----
sheet_w = sum(f.width  for f in frames)
sheet_h = max(f.height for f in frames)
sheet   = Image.new("RGBA", (sheet_w, sheet_h), (0, 0, 0, 0))

x = 0
for f in frames:
    sheet.paste(f, (x, sheet_h - f.height))   # bottom-align
    x += f.width

out_sheet = os.path.join(OUT_DIR, f"duke_1312_1316_x{SCALE}_spritesheet.png")
sheet.save(out_sheet)
print(f"\nSpritesheet  {sheet_w}x{sheet_h}px  ->  {out_sheet}")
