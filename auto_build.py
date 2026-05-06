import re
import json
import os
from PIL import Image

# Configuration des dossiers
SOURCE_FOLDERS = ["ALL_SPRITES_COLLECTION", "SPRITE_ENEMY", "FINAL_SHOWROOM", "ANIM_SPRITES_COLLECTION"]
OUTPUT_SPRITES = "SPRITE_SHEETS"
ASSETS_DIR = "DukeSoundboard/app/src/main/assets/animations"
MAPPING_MD = "sound_animation_mapping.md"
JSON_OUT = "DukeSoundboard/app/src/main/assets/sound_mapping.json"

def find_frame(prefix, tile_id):
    """Cherche l'image prefix_####.png dans les dossiers sources."""
    for folder in SOURCE_FOLDERS:
        path = os.path.join(folder, f"{prefix}_{tile_id}.png")
        if os.path.exists(path):
            return path
    return None

def get_all_frames_for_prefix(prefix):
    """Trouve toutes les tuiles disponibles pour un prfixe donn."""
    tiles = []
    pattern = re.compile(rf"^{re.escape(prefix)}_(\d+)\.png$")
    for folder in SOURCE_FOLDERS:
        if not os.path.exists(folder): continue
        for filename in os.listdir(folder):
            match = pattern.match(filename)
            if match:
                tiles.append(int(match.group(1)))
    return sorted(list(set(tiles)))

def create_spritesheet_from_sequence(name, prefix, sequence):
    """Gnre une Sprite Sheet  partir d'une liste ordonne de tuiles."""
    frames = []
    print(f"  -> Squence: {sequence}")
    for tile_id in sequence:
        path = find_frame(prefix, tile_id)
        if path:
            frames.append(Image.open(path))
        else:
            print(f"  [AVERTISSEMENT] Frame manquante: {prefix}_{tile_id}")
    
    if not frames:
        return False

    max_w = max(f.width for f in frames)
    max_h = max(f.height for f in frames)
    
    sheet = Image.new("RGBA", (max_w * len(frames), max_h))
    for i, frame in enumerate(frames):
        off_x = (max_w - frame.width) // 2
        off_y = (max_h - frame.height) // 2
        sheet.paste(frame, (i * max_w + off_x, off_y))
    
    png_name = f"{name}.png"
    sheet.save(os.path.join(OUTPUT_SPRITES, png_name))
    sheet.save(os.path.join(ASSETS_DIR, png_name))
    
    metadata = {
        "name": name,
        "frame_count": len(frames),
        "frame_width": max_w,
        "frame_height": max_h,
        "total_width": max_w * len(frames),
        "total_height": max_h
    }
    with open(os.path.join(OUTPUT_SPRITES, f"{name}.json"), "w") as f:
        json.dump(metadata, f, indent=4)
    with open(os.path.join(ASSETS_DIR, f"{name}.json"), "w") as f:
        json.dump(metadata, f, indent=4)
        
    return True

def parse_animation_string(anim_str):
    """Analyse la chane (prefix_1000-1005, 1002) et retourne (prefix, sequence)."""
    # 1. Extraire le prfixe (tout ce qui est avant le premier chiffre ou tiret/virgule)
    match = re.match(r"^([a-zA-Z_]+)", anim_str)
    if not match: return None, []
    
    prefix = match.group(1).rstrip("_")
    rest = anim_str[len(match.group(0)):].lstrip("_")
    
    # Mode Auto : si rien aprs le prfixe
    if not rest:
        return prefix, get_all_frames_for_prefix(prefix)
    
    # Mode Sequence/Range
    sequence = []
    # On spare par les virgules
    parts = [p.strip() for p in rest.split(",")]
    for part in parts:
        if "-" in part:
            # C'est un range
            range_match = re.match(r"(\d+)-(\d+)", part)
            if range_match:
                start, end = map(int, range_match.groups())
                sequence.extend(range(start, end + 1))
        elif part.isdigit():
            # C'est une tuile unique
            sequence.append(int(part))
            
    return prefix, sequence

def run():
    if not os.path.exists(OUTPUT_SPRITES): os.makedirs(OUTPUT_SPRITES)
    if not os.path.exists(ASSETS_DIR): os.makedirs(ASSETS_DIR)

    mappings = {}
    # Matches both 5-col (# | Text | ID | Animation | Loop) 
    # and 6-col (# | Text | ID | Category | Animation | Loop) formats
    md_pattern = re.compile(r"\|\s*\d+\s*\|[^|]+\|\s*([^|]+?)\s*\|(?:[^|]+\|)?\s*([^|]*?)\s*\|\s*([^|]*?)\s*\|")

    print("=== Dmarrage de l'Auto-Build (V2 - Squences) ===")
    
    with open(MAPPING_MD, "r", encoding="utf-8") as f:
        for line in f:
            match = md_pattern.search(line)
            if match:
                sound_id = match.group(1).strip()
                anim_str = match.group(2).strip()
                is_loop = match.group(3).strip().lower() in ["oui", "yes", "true", "y"]
                
                if anim_str:
                    prefix, sequence = parse_animation_string(anim_str)
                    if prefix and sequence:
                        # On utilise l'ID de l'anim tel qu'crit dans le MD (en remplaant caractres spciaux)
                        safe_name = anim_str.replace("-", "_").replace(",", "_").replace(" ", "")
                        print(f"Traitement de {anim_str}...")
                        if create_spritesheet_from_sequence(safe_name, prefix, sequence):
                            print(f"  [OK] -> {safe_name}")
                            mappings[sound_id] = {
                                "animation": safe_name,
                                "isLooping": is_loop
                            }
                        else:
                            print(f"  [AVIS] Squence non trouvable, utilisation du nom tel quel : {anim_str}")
                            mappings[sound_id] = {
                                "animation": anim_str,
                                "isLooping": is_loop
                            }
                    else:
                        # Cas prfixe seul sans chiffres (ex: duke_classic)
                        mappings[sound_id] = {
                            "animation": anim_str,
                            "isLooping": is_loop
                        }

    with open(JSON_OUT, "w", encoding="utf-8") as f:
        json.dump(mappings, f, indent=4)
    
    print(f"Termin ! {len(mappings)} sons configurs.")
    fix_all_jsons()

def fix_all_jsons():
    # (Mme logique que prcdemment pour s'assurer du snake_case)
    for filename in os.listdir(ASSETS_DIR):
        if filename.endswith(".json"):
            path = os.path.join(ASSETS_DIR, filename)
            try:
                with open(path, "r") as f: data = json.load(f)
                updates = {"frames": "frame_count", "frameWidth": "frame_width", "frameHeight": "frame_height"}
                changed = False
                for old, new in updates.items():
                    if old in data:
                        data[new] = data.pop(old)
                        changed = True
                if changed:
                    with open(path, "w") as f: json.dump(data, f, indent=4)
            except: pass

if __name__ == "__main__":
    run()
