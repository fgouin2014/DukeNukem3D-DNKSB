import os
import re
import shutil
import json
from PIL import Image

def get_base_id(action_name, defs):
    action_name = action_name.upper()
    if action_name.startswith("A"):
        action_name = action_name[1:]
        
    # Heuristique : match le plus long
    best_match = None
    max_len = 0
    for def_name, def_id in defs.items():
        if def_name in action_name:
            if len(def_name) > max_len:
                max_len = len(def_name)
                best_match = def_id
    
    if best_match: return best_match
            
    hardcoded = {
        "BOSS1": 2630, "BOSS2": 2710, "BOSS3": 2760, "BOSS4": 3280,
        "PIG": 2000, "LIZ": 1680, "OCTA": 1820, "DRONE": 1880, "COMMANDER": 1920,
        "BRAIN": 2810, "TROOP": 1680, "PLAYER": 2497, "DUKE": 2497,
        "NEWBEAST": 4610, "SHARK": 1334, "GULL": 4516, "EXPLOSION": 1150
    }
    for key, val in hardcoded.items():
        if key in action_name:
            return val
    return None

def run_reconciliation():
    base_path = r"C:\androidProject\lastchance"
    source_named_dir = os.path.join(base_path, "ALL_SPRITES_COLLECTION_NAMED")
    master_dir = os.path.join(base_path, "MASTER_ASSET_COLLECTION")
    out_dir = os.path.join(master_dir, "Animations", "Actions_Brutes")
    
    actions_md = os.path.join(base_path, "duke3d_actions_reference.md")
    defs_txt = os.path.join(base_path, "defs_all_sorted.txt")
    
    os.makedirs(out_dir, exist_ok=True)
    
    # 1. Charger defs
    defs = {}
    if os.path.exists(defs_txt):
        with open(defs_txt, 'r', encoding='utf-8') as f:
            for line in f:
                match = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line.strip(), re.IGNORECASE)
                if match: defs[match.group(1).upper()] = int(match.group(2))

    # 2. Charger actions
    actions = []
    with open(actions_md, 'r', encoding='utf-8') as f:
        for line in f:
            if line.startswith("| `"):
                parts = [p.strip() for p in line.split("|")]
                if len(parts) >= 6:
                    name = parts[1].replace("`", "")
                    try:
                        offset = int(parts[2])
                        frames = int(parts[3].replace("**", ""))
                        delay = int(parts[6]) if parts[6].isdigit() else 15
                        if frames > 1:
                            actions.append({"name": name, "offset": offset, "frames": frames, "delay": delay})
                    except: pass

    # 3. Générer
    stats = {"Success": 0, "Failed": 0}
    for act in actions:
        base_id = get_base_id(act["name"], defs)
        if base_id is None:
            stats["Failed"] += 1
            continue
            
        start_tile = base_id + act["offset"]
        images = []
        valid = True
        for i in range(act["frames"]):
            tile_idx = start_tile + i
            tile_str = f"{tile_idx:04d}" if tile_idx < 10000 else str(tile_idx)
            
            img_path = None
            # Chercher dans ALL_SPRITES_COLLECTION_NAMED
            for file in os.listdir(source_named_dir):
                if file.endswith(f"_{tile_str}.png"):
                    img_path = os.path.join(source_named_dir, file)
                    break
            
            if img_path and os.path.exists(img_path):
                images.append(Image.open(img_path).convert("RGBA"))
            else:
                valid = False
                break
        
        if valid and images:
            widths, heights = zip(*(i.size for i in images))
            total_width = sum(widths)
            max_height = max(heights)
            
            # Spritesheet
            sheet = Image.new('RGBA', (total_width, max_height))
            x = 0
            for img in images:
                sheet.paste(img, (x, max_height - img.size[1]))
                x += img.size[0]
            
            name_low = act["name"].lower()
            png_path = os.path.join(out_dir, f"{name_low}.png")
            json_path = os.path.join(out_dir, f"{name_low}.json")
            
            sheet.save(png_path)
            
            # JSON Metadata (Calculated duration: frames * delay * 30ms approx)
            metadata = {
                "frame_count": act["frames"],
                "frame_width": widths[0], # On assume des frames uniformes pour les brutes
                "frame_height": max_height,
                "duration": act["frames"] * act["delay"] * 10 # Estimation
            }
            with open(json_path, 'w') as f:
                json.dump(metadata, f, indent=4)
                
            stats["Success"] += 1
        else:
            stats["Failed"] += 1

    print(f"TERMINÉ : {stats['Success']} animations générées dans Actions_Brutes.")
    print(f"ÉCHECS : {stats['Failed']} (ID non trouvé ou images manquantes).")

if __name__ == "__main__":
    run_reconciliation()
