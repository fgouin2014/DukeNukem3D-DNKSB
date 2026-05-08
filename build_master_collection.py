import os
import shutil

def categorize_filename(filename):
    name = filename.upper()
    
    # Ignore Python scripts and markdown
    if name.endswith(".PY") or name.endswith(".MD") or name.endswith(".JSON") or name.endswith(".BAT"):
        return None
        
    if name.endswith(".MID") or name.endswith(".OGG"):
        return "Musics"
    if "DUKE" in name or "LANI" in name or "GRUNT" in name or "SCREAM" in name and not "GIRL" in name:
        return "Duke"
    if "FEM" in name or "BABE" in name or "SWEET" in name or "STRIP" in name or "TAN" in name or "GIRL" in name or "PENTHOUS" in name or "VACA" in name:
        return "Babes"
    if "PIG" in name or "LIZ" in name or "OCTA" in name or "BOSS" in name or "DRAG" in name or "GULL" in name or "ROAR" in name or "BATTLELORD" in name or "RECON" in name:
        return "Aliens"
    if "ITEM" in name or "WEAPON" in name or "HEALTH" in name or "AMMO" in name or "GUN" in name or "SHOT" in name or "EXPL" in name or "ALIEN_EGG" in name:
        return "Items_Powerups"
    
    # Par defaut pour l'audio c'est SndFx, pour les images c'est Divers
    if name.endswith(".VOC") or name.endswith(".WAV"):
        return "SndFx"
    elif name.endswith(".PNG") or name.endswith(".GIF") or name.endswith(".BMP"):
        return "Decors_Divers"
        
    return None

def build_master_collection():
    source_dirs = [
        r"C:\androidProject\lastchance\AUDIO_COLLECTION",
        r"C:\androidProject\lastchance\ANIM_SPRITES_COLLECTION",
        r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION",
        r"C:\androidProject\lastchance\SPRITE_ENEMY",
        r"C:\androidProject\lastchance\FINAL_SHOWROOM",
        r"C:\androidProject\lastchance\SHOWROOM_ANIMATIONS",
        r"C:\androidProject\lastchance\raw_tiles_1312_1316",
        r"C:\androidProject\lastchance\SPRITE_SHEETS"
    ]
    
    master_root = r"C:\androidProject\lastchance\MASTER_ASSET_COLLECTION"
    
    if not os.path.exists(master_root):
        os.makedirs(master_root)
        
    stats = {"Copied": 0, "Ignored": 0}

    for path in source_dirs:
        if not os.path.exists(path): continue
        
        for root, _, files in os.walk(path):
            for file in files:
                cat = categorize_filename(file)
                if not cat:
                    stats["Ignored"] += 1
                    continue
                
                ext = os.path.splitext(file)[1].upper()
                is_audio = ext in [".VOC", ".WAV", ".MID", ".OGG"]
                
                # Sous-dossier type
                subfolder = "Sounds" if is_audio else "Sprites"
                
                dest_dir = os.path.join(master_root, cat, subfolder)
                if not os.path.exists(dest_dir):
                    os.makedirs(dest_dir)
                    
                src_path = os.path.join(root, file)
                
                # Pour eviter d'ecraser, on ajoute le nom du dossier source parent
                parent_folder = os.path.basename(root)
                base, extension = os.path.splitext(file)
                new_filename = f"{base}_{parent_folder}{extension.lower()}"
                
                dst_path = os.path.join(dest_dir, file.lower())
                
                if not os.path.exists(dst_path):
                    try:
                        shutil.copy2(src_path, dst_path)
                        stats["Copied"] += 1
                    except Exception as e:
                        pass
                else:
                    # Si deja present avec le meme nom exact
                    dst_path = os.path.join(dest_dir, new_filename.lower())
                    if not os.path.exists(dst_path):
                        try:
                            shutil.copy2(src_path, dst_path)
                            stats["Copied"] += 1
                        except Exception as e:
                            pass

    print("=== CREATION DE LA MASTER COLLECTION ===")
    print(f"Fichiers regroupés : {stats['Copied']}")
    print(f"Destination : {master_root}")

if __name__ == "__main__":
    build_master_collection()
