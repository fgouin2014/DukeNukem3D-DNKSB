import os
import re
import shutil
from PIL import Image

def get_base_id(action_name, defs):
    # Heuristiques simples pour lier une action à un ID de base
    action_name = action_name.upper()
    
    # Remplacements courants
    if action_name.startswith("A"):
        action_name = action_name[1:] # enlever le A initial (APIGSHOOT -> PIGSHOOT)
        
    for def_name, def_id in defs.items():
        # Si le nom de l'action contient le nom de la def (ex: LIZSHOOT contient LIZ)
        # On essaie de matcher le plus long
        if def_name in action_name or action_name.startswith(def_name.replace("COP", "").replace("TROOP", "")):
            return def_id
            
    # Cas spécifiques écrits en dur si l'heuristique échoue
    hardcoded = {
        "BOSS1": 2630, "BOSS2": 2710, "BOSS3": 2760, "BOSS4": 3280,
        "PIG": 2000, "LIZ": 1680, "OCTA": 1820, "DRONE": 1880, "COMMANDER": 1920,
        "BRAIN": 2810, "TROOP": 1680, "PLAYER": 2497, "DUKE": 2497,
        "NEWBEAST": 4610, "SHARK": 1334, "GULL": 4516
    }
    for key, val in hardcoded.items():
        if key in action_name:
            return val
            
    return None

def build_phase3():
    source_named_dir = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION_NAMED"
    master_dir = r"C:\androidProject\lastchance\MASTER_ASSET_COLLECTION"
    
    actions_md = r"C:\androidProject\lastchance\duke3d_actions_reference.md"
    defs_txt = r"C:\androidProject\lastchance\defs_all_sorted.txt"
    
    if not os.path.exists(master_dir):
        os.makedirs(master_dir)
        
    anim_out_dir = os.path.join(master_dir, "Animations")
    static_out_dir = os.path.join(master_dir, "Sprites_Statiques")
    os.makedirs(anim_out_dir, exist_ok=True)
    os.makedirs(static_out_dir, exist_ok=True)
    
    # 1. Charger les definitions
    defs = {}
    with open(defs_txt, 'r', encoding='utf-8') as f:
        for line in f:
            match = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line.strip(), re.IGNORECASE)
            if match:
                defs[match.group(1).upper()] = int(match.group(2))
                
    # 2. Charger les actions
    actions = []
    with open(actions_md, 'r', encoding='utf-8') as f:
        for line in f:
            if line.startswith("| `"):
                parts = line.split("|")
                if len(parts) >= 4:
                    name = parts[1].replace("`", "").strip()
                    try:
                        offset = int(parts[2].strip())
                        frames = int(parts[3].replace("**", "").strip())
                        if frames > 1: # On ne crée des spritesheets que s'il y a plus d'1 frame
                            actions.append({"name": name, "offset": offset, "frames": frames})
                    except:
                        pass
                        
    # 3. Assembler les animations
    stats = {"Anim_Success": 0, "Anim_Failed": 0, "Static_Copied": 0}
    used_tiles = set()
    
    for act in actions:
        base_id = get_base_id(act["name"], defs)
        if base_id is not None:
            start_tile = base_id + act["offset"]
            num_frames = act["frames"]
            
            # Assembler les images
            images = []
            for i in range(num_frames):
                tile_idx = start_tile + i
                # Chercher l'image correspondante dans le dossier named
                # Le format est NOM_ID.png ou TILE_ID.png
                tile_str = f"{tile_idx:04d}" if tile_idx < 10000 else str(tile_idx)
                
                # Trouver le fichier qui finit par _ID.png
                img_path = None
                for file in os.listdir(source_named_dir):
                    if file.endswith(f"_{tile_str}.png"):
                        img_path = os.path.join(source_named_dir, file)
                        break
                        
                if img_path and os.path.exists(img_path):
                    try:
                        images.append(Image.open(img_path).convert("RGBA"))
                        used_tiles.add(tile_idx)
                    except:
                        pass
                        
            if len(images) == num_frames and len(images) > 0:
                # Creer le spritesheet horizontal
                widths, heights = zip(*(i.size for i in images))
                total_width = sum(widths)
                max_height = max(heights)
                
                spritesheet = Image.new('RGBA', (total_width, max_height))
                x_offset = 0
                for img in images:
                    # Centrer verticalement au besoin (Bottom align souvent utilise dans Duke)
                    y_offset = max_height - img.size[1] 
                    spritesheet.paste(img, (x_offset, y_offset))
                    x_offset += img.size[0]
                    
                out_path = os.path.join(anim_out_dir, f"{act['name']}.png")
                spritesheet.save(out_path)
                stats["Anim_Success"] += 1
            else:
                stats["Anim_Failed"] += 1
        else:
            stats["Anim_Failed"] += 1
            
    # 4. Copier les sprites statiques (ceux non utilises dans les actions)
    for file in os.listdir(source_named_dir):
        if not file.endswith(".png"): continue
        match_id = re.search(r"_(\d+)\.png", file)
        if match_id:
            tile_id = int(match_id.group(1))
            if tile_id not in used_tiles:
                # Ne copier que ceux qui ont un nom (pas les simples TILE_XXXX)
                if not file.startswith("TILE_"):
                    shutil.copy2(os.path.join(source_named_dir, file), os.path.join(static_out_dir, file))
                    stats["Static_Copied"] += 1
                    
    # 5. Organiser l'Audio (Reprise de la logique d'avant)
    audio_out_dir = os.path.join(master_dir, "Audio")
    os.makedirs(os.path.join(audio_out_dir, "Musics"), exist_ok=True)
    os.makedirs(os.path.join(audio_out_dir, "SndFx"), exist_ok=True)
    
    for pack in [r"C:\androidProject\lastchance\grp_extracted", r"C:\androidProject\lastchance\vacation_extracted", r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted"]:
        if not os.path.exists(pack): continue
        pack_name = os.path.basename(pack)
        for root, _, files in os.walk(pack):
            for file in files:
                ext = os.path.splitext(file)[1].upper()
                if ext in [".VOC", ".WAV", ".MID", ".OGG"]:
                    cat = "Musics" if ext in [".MID", ".OGG"] else "SndFx"
                    src_path = os.path.join(root, file)
                    base, ex = os.path.splitext(file)
                    dst_path = os.path.join(audio_out_dir, cat, f"{base}_{pack_name}{ex.lower()}")
                    if not os.path.exists(dst_path):
                        try:
                            shutil.copy2(src_path, dst_path)
                        except: pass

    print("=== MASTER ASSET COLLECTION GENEREE ===")
    print(f"Animations assemblées : {stats['Anim_Success']}")
    print(f"Animations ignorées (heuristique/1 frame) : {stats['Anim_Failed']}")
    print(f"Sprites statiques nommés ajoutés : {stats['Static_Copied']}")

if __name__ == "__main__":
    build_phase3()
