"""
engine_brutes_rebuild.py
========================
Reconstruit de ZÉRO les spritesheets engine_brutes depuis les tuiles sources.

Règle d'or (comme duke_4866_4870 qui FONCTIONNE) :
  - Chaque frame occupe un slot de largeur UNIFORME = max(tile_widths)
  - frame_width dans le JSON = ce max = total_width / frame_count
  - Les tuiles plus petites sont CENTRÉES HORIZONTALEMENT + alignées en BAS (bottom-align)

Script entièrement autonome. Lire la section ACTIONS pour ajouter/modifier des animations.
"""

import os
import json
from PIL import Image

# ============================================================
# CHEMINS
# ============================================================
SOURCE_DIR  = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION_NAMED"
OUTPUT_DIR  = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\engine_brutes"

# Vérifie que le dossier source existe
if not os.path.exists(SOURCE_DIR):
    raise FileNotFoundError(f"Source not found: {SOURCE_DIR}")
os.makedirs(OUTPUT_DIR, exist_ok=True)

# ============================================================
# HELPER : charge une tuile par son numéro (cherche dans SOURCE_DIR)
# ============================================================
def load_tile(tile_num: int) -> Image.Image | None:
    tile_str = f"{tile_num:04d}" if tile_num < 10000 else str(tile_num)
    for filename in os.listdir(SOURCE_DIR):
        if filename.endswith(f"_{tile_str}.png"):
            path = os.path.join(SOURCE_DIR, filename)
            return Image.open(path).convert("RGBA")
    return None

# ============================================================
# HELPER : construit un spritesheet UNIFORME et son JSON
# ============================================================
def build_sheet(name: str, tiles: list[int], duration_ms: int, dry_run=False) -> dict:
    """
    tiles       : liste ordonnée des numéros de tuiles
    duration_ms : durée totale de l'animation en ms
    Retourne un dict avec les stats (pour le rapport)
    """
    images = []
    missing = []

    for t in tiles:
        img = load_tile(t)
        if img is None:
            missing.append(t)
        else:
            images.append(img)

    if missing:
        print(f"  [SKIP] {name}: tuiles manquantes {missing}")
        return {"name": name, "status": "MISSING", "missing": missing}

    frame_count = len(images)
    slot_w = max(img.width for img in images)   # slot uniforme = MAX
    slot_h = max(img.height for img in images)  # hauteur uniforme = MAX

    # Vérification : total_width doit être divisible exactement
    total_w = slot_w * frame_count

    sheet = Image.new("RGBA", (total_w, slot_h), (0, 0, 0, 0))
    for i, img in enumerate(images):
        # Centre horizontalement, aligne en bas (bottom-align = standard Duke3D)
        x = i * slot_w + (slot_w - img.width) // 2
        y = slot_h - img.height
        sheet.paste(img, (x, y), img)

    if not dry_run:
        out_png = os.path.join(OUTPUT_DIR, f"{name}.png")
        sheet.save(out_png)

        meta = {
            "frame_count": frame_count,
            "frame_width": slot_w,
            "frame_height": slot_h,
            "duration": duration_ms
        }
        out_json = os.path.join(OUTPUT_DIR, f"{name}.json")
        with open(out_json, "w") as f:
            json.dump(meta, f, indent=4)

    print(f"  [OK] {name}: {frame_count}f × {slot_w}×{slot_h}px | total={total_w}x{slot_h}")
    return {
        "name": name, "status": "OK",
        "frame_count": frame_count, "slot_w": slot_w, "slot_h": slot_h,
        "total_w": total_w
    }

# ============================================================
# DÉFINITIONS DES ACTIONS engine_brutes
# Format: "nom_animation": ([tile1, tile2, ...], duration_ms)
#
# Source : duke3d_actions_reference.md + duke3d_con_reference.md
# Base IDs (DEFS.CON) :
#   PIGCOP=2000, LIZTROOPER=1680, OCTABRAIN=1820, NEWBEAST=4610
#   BOSS1=2630, BOSS2=2710, BOSS3=2760, BOSS4=3280 (CAPTAINSTRENGTH=4740)
#   SHARK=1334, TOUGHGAL=4860, COMMANDER=1920, DRONE=1880
#   PLAYER=2497, ALIZ=2390 (CaptainD), TANK=1975
# ============================================================
ANIMATIONS = {
    # ---- PIG COP ----
    # APIGWALK: offset=0, frames=4, viewtype=5 → tuile frontale = base+0,+5,+10,+15
    "apigwalk":        ([2000, 2005, 2010, 2015], 600),
    # APIGRUN: même tiles que walk (sprint)
    "apigrun":         ([2000, 2005, 2010, 2015], 400),
    # APIGSHOOT: offset=20, frames=3
    "apigshoot":       ([2020, 2021, 2022], 450),
    # APIGDYING: offset=40, frames=5
    "apigdying":       ([2040, 2041, 2042, 2043, 2044], 800),
    # APIGDIVE: offset=50, frames=2 (plonge dans l'eau)
    "apigdive":        ([2050, 2051], 400),
    # APIGDIVESHOOT: offset=52, frames=2
    "apigdiveshoot":   ([2052, 2053], 300),

    # ---- LIZ TROOP (ATROOP) ----
    # ATROOPWALKING: offset=0, frames=4
    "atroopwalking":   ([1680, 1685, 1690, 1695], 600),
    # ATROOPRUNNING: offset=35, frames=4
    "atrooprunning":   ([1715, 1720, 1725, 1730], 400),
    # ATROOPDYING: offset=50, frames=5
    "atroopdying":     ([1730, 1731, 1732, 1733, 1734], 800),
    # ATROOPDUCKSHOOT: offset=45, frames=2
    "atroopduckshoot": ([1725, 1726], 300),
    # ATROOPSUFFERING: offset=55, frames=2
    "atroopsuffering": ([1735, 1736], 500),
    # ATROOPSUFFERDEAD: offset=57, frames=2
    "atroopsufferdead":([1737, 1738], 480),

    # ---- OCTABRAIN ----
    # AOCTAWALK: offset=0, frames=3
    "aoctawalk":       ([1820, 1821, 1822], 500),
    # AOCTASCRATCH: offset=15, frames=4
    "aoctascratch":    ([1835, 1836, 1837, 1838], 600),

    # ---- NEW BEAST ----
    # ANEWBEASTWALKING: offset=10, frames=4
    "anewbeastwalking":   ([4620, 4625, 4630, 4635], 600),
    # ANEWBEASTRUNNING: offset=10, frames=4
    "anewbeastrunning":   ([4620, 4625, 4630, 4635], 400),
    # ANEWBEASTSCRATCHING: offset=30, frames=3
    "anewbeastscratching":([4640, 4641, 4642], 450),
    # ANEWBEASTTHINK: offset=25, frames=2
    "anewbeastthink":     ([4635, 4636], 600),
    # ANEWBEASTSCREAM: offset=35, frames=2
    "anewbeastscream":    ([4645, 4646], 400),
    # ANEWBEASTJUMP: offset=40, frames=2
    "anewbeastjump":      ([4650, 4651], 300),
    # ANEWBEASTDYING: offset=45, frames=8
    "anewbeastdying":     ([4655, 4656, 4657, 4658, 4659, 4660, 4661, 4662], 1200),

    # ---- BOSS 1 (BATTLELORD) ----
    # ABOSS1WALK: offset=0, frames=4
    "aboss1walk":     ([2630, 2631, 2632, 2633], 600),
    # ABOSS1LOB: offset=20, frames=2
    "aboss1lob":      ([2650, 2651], 400),
    # ABOSS1DYING: offset=40, frames=5
    "aboss1dying":    ([2670, 2671, 2672, 2673, 2674], 875),

    # ---- BOSS 2 (OVERLORD) ----
    # ABOSS2WALK: offset=0, frames=4
    "aboss2walk":     ([2710, 2711, 2712, 2713], 600),
    # ABOSS2RUN: offset=4, frames=4
    "aboss2run":      ([2714, 2715, 2716, 2717], 400),
    # ABOSS2SHOOT: offset=8, frames=2
    "aboss2shoot":    ([2718, 2719], 300),
    # ABOSS2LOB: offset=10, frames=2
    "aboss2lob":      ([2720, 2721], 400),
    # ABOSS2DYING: offset=20, frames=8
    "aboss2dying":    ([2730, 2731, 2732, 2733, 2734, 2735, 2736, 2737], 1400),

    # ---- BOSS 3 (CYCLOID) ----
    # ABOSS3WALK: offset=0, frames=4
    "aboss3walk":     ([2760, 2761, 2762, 2763], 600),
    # ABOSS3RUN: offset=4, frames=4
    "aboss3run":      ([2764, 2765, 2766, 2767], 400),
    # ABOSS3LOBBING: offset=8, frames=2
    "aboss3lobbing":  ([2768, 2769], 400),
    # ABOSS3DYING: offset=20, frames=8
    "aboss3dying":    ([2780, 2781, 2782, 2783, 2784, 2785, 2786, 2787], 1400),

    # ---- BOSS 4 (MECH BATTLELORD) ----
    # ABOSS4WALK: offset=0, frames=4
    "aboss4walk":     ([4740, 4741, 4742, 4743], 600),
    # ABOSS4SHOOT: offset=10, frames=2
    "aboss4shoot":    ([4750, 4751], 300),
    # ABOSS4LAYIT: offset=15, frames=3
    "aboss4layit":    ([4755, 4756, 4757], 450),
    # ABOSS4DYING: offset=25, frames=9
    "aboss4dying":    ([4765, 4766, 4767, 4768, 4769, 4770, 4771, 4772, 4773], 1600),

    # ---- SHARK ----
    # Note: SHARK tiles 1334-1341 = 8 tiles pour 5 animations différentes (même spritesheet réutilisé)
    # Cruising: 8 frames à 45°
    "asharkcruzing":  ([1334, 1335, 1336, 1337, 1338, 1339, 1340, 1341], 1920),
    "asharkflee":     ([1334, 1335, 1336, 1337, 1338, 1339, 1340, 1341], 1200),
    "asharkatack":    ([1334, 1335, 1336, 1337, 1338, 1339, 1340, 1341], 800),
    "asharkgrow":     ([1334, 1335, 1336, 1337, 1338, 1339, 1340, 1341], 1600),
    "asharkshrunk":   ([1334, 1335, 1336, 1337, 1338, 1339, 1340, 1341], 1600),

    # ---- TOUGHGAL (FEM NPC) ----
    # TOUGHGALANIM: offset=0, frames=5
    "toughgalanim":   ([4860, 4861, 4862, 4863, 4864], 1250),

    # ---- FEMANIMATESLOW (autre NPC féminin) ----
    # FEMANIMATESLOW: frames=2, offset=0 (FEM variante)
    "femanimateslow": ([4866, 4867], 600),

    # ---- ALIZÉE (Captain D - boss féminin) ----
    # ALIZWALKING: 4 frames
    "alizwalking":    ([2390, 2391, 2392, 2393], 600),
    # ALIZRUNNING: 4 frames
    "alizrunning":    ([2394, 2395, 2396, 2397], 400),
    # ALIZSHOOTING: 2 frames
    "alizshooting":   ([2398, 2399], 300),
    # ALIZTHINK: 2 frames
    "alizthink":      ([2400, 2401], 600),
    # ALIZJUMP: 3 frames
    "alizjump":       ([2402, 2403, 2404], 450),

    # ---- HOLODUKE ----
    # HOLODUKE_FRAMES: 4 frames
    "holoduke_frames":([1348, 1349, 1350, 1351], 600),

    # ---- TANK ----
    # ATANKSHOOTING: 2 frames
    "atankshooting":  ([1975, 1976], 300),

    # ---- MYENEMY (user CON enemy) ----
    # MYENEMY_ANIMATIONS: 3 frames génériques
    "myenemy_animations": ([3590, 3591, 3592], 600),

    # ---- PLAYER JUMPING ----
    # PJUMPING: 4 frames (vue face uniquement)
    "pjumping":       ([2497, 2498, 2499, 2500], 400),

    # ---- EFFETS ENVIRONNEMENTAUX ----
    # BURNING_FLAME: 12 frames
    "burning_flame":  ([2271, 2272, 2273, 2274, 2275, 2276, 2277, 2278, 2279, 2280, 2281, 2282], 800),
    # FIRE_FRAMES: 14 frames (fire2)
    "fire_frames":    ([2311, 2312, 2313, 2314, 2315, 2316, 2317, 2318, 2319, 2320, 2321, 2322, 2323, 2324], 900),
    # BLOODFRAMES: 4 frames
    "bloodframes":    ([1620, 1621, 1622, 1623], 400),
    # STEAMFRAMES: 5 frames
    "steamframes":    ([1255, 1256, 1257, 1258, 1259], 500),
    # ALAVABUBBLEANIM: 5 frames
    "alavabubbleanim":([4340, 4341, 4342, 4343, 4344], 600),
    # TOILETWATERFRAMES: 4 frames (splash)
    "toiletwaterframes": ([975, 976, 977, 978], 400),
    # SHRINKERFRAMES: 4 frames (crystal glow)
    "shrinkerframes": ([2548, 2549, 2550, 2551], 400),
}

# ============================================================
# MAIN
# ============================================================
def main():
    print(f"Source: {SOURCE_DIR}")
    print(f"Output: {OUTPUT_DIR}")
    print(f"Total animations à générer: {len(ANIMATIONS)}\n")

    results = {"OK": [], "MISSING": [], "SKIPPED": []}

    for name, (tiles, duration) in ANIMATIONS.items():
        r = build_sheet(name, tiles, duration)
        results[r["status"]].append(r)

    print(f"\n{'='*60}")
    print(f"RÉSULTATS:")
    print(f"  ✅ Succès   : {len(results['OK'])}")
    print(f"  ❌ Manquants: {len(results['MISSING'])}")

    if results["MISSING"]:
        print("\nDétail des animations avec tuiles manquantes:")
        for r in results["MISSING"]:
            print(f"  - {r['name']}: tuiles {r['missing']}")

    # Audit final de vérification
    print(f"\n{'='*60}")
    print("AUDIT FINAL (frame_width == img.width / frame_count):")
    all_ok = True
    for f in sorted(os.listdir(OUTPUT_DIR)):
        if not f.endswith(".json"):
            continue
        name = f[:-5]
        jpath = os.path.join(OUTPUT_DIR, f)
        ppath = os.path.join(OUTPUT_DIR, f"{name}.png")
        if not os.path.exists(ppath):
            print(f"  [NO PNG] {name}")
            continue
        with open(jpath) as jf:
            meta = json.load(jf)
        img = Image.open(ppath)
        fw = meta["frame_width"]
        fc = meta["frame_count"]
        expected_fw = img.width // fc
        remainder = img.width - (fw * fc)
        if fw != expected_fw or remainder != 0:
            print(f"  [BROKEN] {name}: fw={fw} mais attendu={expected_fw}, remainder={remainder}px, img={img.width}x{img.height}")
            all_ok = False
        else:
            pass  # Silencieux si OK

    if all_ok:
        print("  Tout est correct ✅")
    print()

if __name__ == "__main__":
    main()
