import os
import json
from PIL import Image

def create_spritesheet(name, frame_paths, out_dir):
    """
    Crée une Sprite Sheet (bande horizontale) et son fichier JSON de métadonnées.
    Pour ajouter une animation : ajouter une ligne create_spritesheet() dans le bloc __main__.
    Pour modifier : changer les indices de range() ou la liste de chemins.
    """
    valid_paths = [p for p in frame_paths if os.path.exists(p)]
    if not valid_paths:
        print(f"SKIP {name} : aucun fichier trouvé.")
        return
    if not os.path.exists(out_dir): os.makedirs(out_dir)

    frames = [Image.open(p).convert("RGBA") for p in valid_paths]
    max_w = max(f.width for f in frames)
    max_h = max(f.height for f in frames)
    count = len(frames)

    # Bande horizontale
    sheet = Image.new("RGBA", (max_w * count, max_h), (0, 0, 0, 0))
    for i, f in enumerate(frames):
        x_off = (max_w - f.width) // 2
        y_off = (max_h - f.height) // 2
        sheet.paste(f, (i * max_w + x_off, y_off), f)

    png_path = os.path.join(out_dir, f"{name}.png")
    sheet.save(png_path)

    meta = {
        "name": name,
        "frame_width": max_w,
        "frame_height": max_h,
        "frame_count": count,
        "total_width": max_w * count,
        "total_height": max_h
    }
    json_path = os.path.join(out_dir, f"{name}.json")
    with open(json_path, 'w') as jf:
        json.dump(meta, jf, indent=4)

    print(f"[OK] {name}.png  ({count} frames, {max_w}x{max_h}px chacune)")


if __name__ == "__main__":
    base = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION"
    output = r"C:\androidProject\lastchance\SPRITE_SHEETS"

    def duke(*indices):
        return [os.path.join(base, f"duke_{i:04d}.png") for i in indices]

    def vaca(*indices):
        return [os.path.join(base, f"vaca_{i:04d}.png") for i in indices]

    def duke_r(start, end):
        return duke(*range(start, end + 1))

    def vaca_r(start, end):
        return vaca(*range(start, end + 1))

    print("=== Génération des Sprite Sheets ===\n")

    # ── DUKE ORIGINAL ──────────────────────────────────────────────
    create_spritesheet("duke_0753_0869",            duke(753, 869),                         output)
    create_spritesheet("duke_0963_0965",            duke_r(963, 965),                       output)
    create_spritesheet("duke_1312_1316",            duke_r(1312, 1316),                     output)
    create_spritesheet("duke_1317_1320",            duke_r(1317, 1320),                     output)
    create_spritesheet("duke_1321_1322",            duke(1321, 1322),                       output)
    create_spritesheet("duke_1323_1336_1324",       duke(1323, 1336, 1324),                 output)  # ordre spécial
    create_spritesheet("duke_1325_1330",            duke_r(1325, 1330),                     output)
    create_spritesheet("duke_1331_1333",            duke_r(1331, 1333),                     output)
    create_spritesheet("duke_1334",                 duke(1334),                             output)
    create_spritesheet("duke_1395_1398",            duke_r(1395, 1398),                     output)
    create_spritesheet("duke_3330_3340",            duke_r(3330, 3340),                     output)
    create_spritesheet("duke_3450_3455",            duke_r(3450, 3455),                     output)
    create_spritesheet("duke_4510_4511",            duke(4510, 4511),                       output)
    create_spritesheet("duke_4512_4513",            duke(4512, 4513),                       output)
    create_spritesheet("duke_4514_4515",            duke(4514, 4515),                       output)
    create_spritesheet("duke_4516_4517",            duke(4516, 4517),                       output)
    create_spritesheet("duke_4864_4865",            duke(4864, 4865),                       output)
    create_spritesheet("duke_4866_4870",            duke_r(4866, 4870),                     output)
    create_spritesheet("duke_4871_4873",            duke_r(4871, 4873),                     output)
    create_spritesheet("duke_4874_4876",            duke_r(4874, 4876),                     output)

    # ── VACATION CARIBBEAN ─────────────────────────────────────────
    create_spritesheet("vaca_1395_1398",            vaca_r(1395, 1398),                     output)
    create_spritesheet("vaca_3190_3196",            vaca_r(3190, 3196),                     output)
    create_spritesheet("vaca_3200_3206",            vaca_r(3200, 3206),                     output)
    create_spritesheet("vaca_3281_background",      vaca(3281),                             output)  # fond de plage
    create_spritesheet("vaca_3650_3658",            vaca_r(3650, 3658),                     output)
    create_spritesheet("vaca_3660_3667",            vaca_r(3660, 3667),                     output)
    create_spritesheet("vaca_3670_3684",            vaca_r(3670, 3684),                     output)

    # ── NOUVELLES ANIMATIONS POUR SHOWROOM ─────────────────────────
    create_spritesheet("duke_classic_walk",         duke_r(1405, 1409),                     output)
    create_spritesheet("pig_cop_walk",              duke_r(2000, 2004),                     output)
    create_spritesheet("pig_cop_shoot",             duke_r(2030, 2032),                     output)
    create_spritesheet("pig_cop_die",               duke_r(2120, 2125),                     output)
    create_spritesheet("octabrain_fly",             duke_r(1820, 1824),                     output)
    create_spritesheet("octabrain_die",             duke_r(1850, 1855),                     output)
    create_spritesheet("recon_patrol",              duke_r(1915, 1919),                     output)
    create_spritesheet("battlelord_walk",           duke_r(2630, 2634),                     output)
    create_spritesheet("battlelord_die",            duke_r(2680, 2684),                     output)
    create_spritesheet("explosion_nuke",            duke_r(1670, 1689),                     output)
    create_spritesheet("explosion_2",               duke_r(1890, 1899),                     output)
    create_spritesheet("director_chair",            duke_r(680, 684),                       output)
    create_spritesheet("movie_props",               duke_r(685, 688),                       output)

    print("\n=== Terminé ! Fichiers dans SPRITE_SHEETS/ ===")
