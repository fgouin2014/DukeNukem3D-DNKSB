import os
import shutil
import re

def refresh_all_sprites():
    source_dir = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION"
    dest_dir = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION_NAMED"
    defs_file = r"C:\androidProject\lastchance\defs_all_sorted.txt"
    
    if not os.path.exists(dest_dir):
        os.makedirs(dest_dir)
        
    # 1. Charger le dictionnaire des definitions
    tile_names = {}
    with open(defs_file, 'r', encoding='utf-8') as f:
        for line in f:
            match = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line.strip(), re.IGNORECASE)
            if match:
                name, tile_id = match.group(1), int(match.group(2))
                # Ne garder que le premier nom defini pour un tile donné (eviter d'ecraser PIGCOP par PIGCOPDIVE si meme ID)
                if tile_id not in tile_names:
                    tile_names[tile_id] = name.upper()
                    
    # 2. Copier et renommer
    stats = {"Renamed": 0, "Kept_Original": 0}
    
    for filename in os.listdir(source_dir):
        if not filename.endswith(".png"): continue
        
        # Extraire l'ID du fichier (ex: duke_0123.png -> 123)
        match_id = re.search(r"(\d+)\.png", filename)
        if match_id:
            tile_id = int(match_id.group(1))
            tile_id_str = match_id.group(1) # la version avec les zeros "0123"
            
            new_filename = filename
            if tile_id in tile_names:
                official_name = tile_names[tile_id]
                new_filename = f"{official_name}_{tile_id_str}.png"
                stats["Renamed"] += 1
            else:
                new_filename = f"TILE_{tile_id_str}.png"
                stats["Kept_Original"] += 1
                
            src_path = os.path.join(source_dir, filename)
            dst_path = os.path.join(dest_dir, new_filename)
            
            if not os.path.exists(dst_path):
                shutil.copy2(src_path, dst_path)

    print("=== RAFRAICHISSEMENT TERMINE ===")
    print(f"Dossier source intact : {source_dir}")
    print(f"Nouveau dossier : {dest_dir}")
    print(f"Fichiers renommés selon le DEFS : {stats['Renamed']}")
    print(f"Fichiers gardés sous TILE_XXXX : {stats['Kept_Original']}")

if __name__ == "__main__":
    refresh_all_sprites()
