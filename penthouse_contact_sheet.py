import os
from PIL import Image, ImageDraw, ImageFont

SPRITES_DIR = r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted_sprites"
OUT_FILE    = r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\penthouse_contact_sheet.png"

# Names from pdefs.con
TILE_NAMES = {
    3584: "tile_3584", 3585: "tile_3585", 3586: "tile_3586", 3587: "tile_3587",
    3588: "tile_3588", 3589: "tile_3589", 3590: "tile_3590", 3591: "tile_3591",
    3592: "tile_3592", 3593: "tile_3593", 3594: "tile_3594", 3595: "tile_3595",
    3596: "tile_3596",
    3600: "SCHONE05",  3601: "JOANNE3",   3602: "JOANNE2",  3603: "SCHONE04",
    3604: "TS01",      3605: "KJ04GTE",   3606: "SCHONE01", 3607: "SCHONE07",
    3608: "JOANNE",    3609: "KJ06GTE",   3610: "SCHONE10", 3611: "SCHONE06",
    3612: "SCHONE03",
    3628: "tile_3628", 3629: "tile_3629",
    3630: "tile_3630", 3631: "tile_3631", 3632: "tile_3632", 3633: "tile_3633",
    3634: "tile_3634", 3635: "tile_3635", 3636: "tile_3636", 3637: "tile_3637",
    3640: "tile_3640", 3641: "tile_3641", 3642: "tile_3642", 3643: "tile_3643",
    3644: "tile_3644", 3645: "tile_3645", 3646: "tile_3646", 3647: "tile_3647",
    3650: "tile_3650", 3651: "tile_3651", 3652: "tile_3652", 3653: "tile_3653",
    3654: "tile_3654", 3655: "tile_3655", 3656: "tile_3656", 3657: "tile_3657",
    3658: "tile_3658", 3659: "tile_3659", 3660: "tile_3660", 3661: "tile_3661",
    3662: "tile_3662", 3663: "tile_3663", 3664: "tile_3664", 3665: "tile_3665",
    3670: "tile_3670", 3671: "tile_3671", 3672: "tile_3672", 3673: "tile_3673",
    3674: "tile_3674", 3675: "tile_3675", 3676: "tile_3676", 3677: "tile_3677",
    3680: "tile_3680", 3681: "tile_3681", 3682: "tile_3682", 3683: "tile_3683",
    3684: "tile_3684", 3685: "tile_3685", 3686: "tile_3686", 3687: "tile_3687",
    3688: "tile_3688",
    3692: "tile_3692", 3693: "tile_3693",
    3701: "FOOTPRINT",
}

# Load all available sprites
sprites = []
for filename in sorted(os.listdir(SPRITES_DIR)):
    if not filename.endswith(".png"):
        continue
    try:
        num = int(filename.replace("tile_", "").replace(".png", ""))
    except ValueError:
        continue
    path = os.path.join(SPRITES_DIR, filename)
    img = Image.open(path).convert("RGBA")
    # Skip completely empty (all transparent) tiles
    if img.getbbox() is None:
        continue
    name = TILE_NAMES.get(num, f"#{num}")
    sprites.append((num, name, img))

print(f"Sprites visibles : {len(sprites)}")

THUMB = 200       # max thumbnail size
PADDING = 8
LABEL_H = 36
COLS = 8
BG = (30, 30, 30, 255)
FONT_SIZE = 13

try:
    font = ImageFont.truetype("C:\\Windows\\Fonts\\consola.ttf", FONT_SIZE)
    font_small = ImageFont.truetype("C:\\Windows\\Fonts\\consola.ttf", 11)
except:
    font = ImageFont.load_default()
    font_small = font

CELL_W = THUMB + PADDING * 2
CELL_H = THUMB + LABEL_H + PADDING * 2

rows = (len(sprites) + COLS - 1) // COLS
sheet_w = COLS * CELL_W
sheet_h = rows * CELL_H

sheet = Image.new("RGBA", (sheet_w, sheet_h), BG)
draw  = ImageDraw.Draw(sheet)

for idx, (num, name, img) in enumerate(sprites):
    col = idx % COLS
    row = idx // COLS
    cell_x = col * CELL_W + PADDING
    cell_y = row * CELL_H + PADDING

    # Thumbnail with white checkerboard bg (shows transparency)
    checker = Image.new("RGBA", (THUMB, THUMB), (60, 60, 60, 255))
    for cy in range(0, THUMB, 20):
        for cx in range(0, THUMB, 20):
            if (cx // 20 + cy // 20) % 2 == 0:
                for py in range(cy, min(cy+20, THUMB)):
                    for px in range(cx, min(cx+20, THUMB)):
                        checker.putpixel((px, py), (80, 80, 80, 255))

    # Scale to fit
    img_copy = img.copy()
    img_copy.thumbnail((THUMB, THUMB), Image.LANCZOS)
    tw, th = img_copy.size
    off_x = (THUMB - tw) // 2
    off_y = (THUMB - th) // 2
    checker.paste(img_copy, (off_x, off_y), img_copy)

    sheet.paste(checker, (cell_x, cell_y))

    # Label
    label_y = cell_y + THUMB + 4
    draw.text((cell_x, label_y),      f"#{num}", fill=(255, 200, 80), font=font_small)
    draw.text((cell_x, label_y + 14), name,     fill=(200, 230, 255), font=font)

    # Border
    draw.rectangle(
        [cell_x - 1, cell_y - 1, cell_x + THUMB, cell_y + THUMB],
        outline=(80, 80, 120), width=1
    )

sheet.save(OUT_FILE)
print(f"Contact sheet sauvegardé : {OUT_FILE}")

# Open it automatically
import subprocess
subprocess.Popen(["start", "", OUT_FILE], shell=True)
