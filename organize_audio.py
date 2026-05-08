import os
import shutil

def categorize_sound(filename):
    name = filename.upper()
    
    if name.endswith(".MID") or name.endswith(".OGG"):
        return "Musics"
    if "DUKE" in name or "LANI" in name or "GRUNT" in name or "SCREAM" in name and not "GIRL" in name:
        return "Duke"
    if "FEM" in name or "BABE" in name or "SWEET" in name or "STRIP" in name or "TAN" in name or "GIRL" in name:
        return "Babes"
    if "PIG" in name or "LIZ" in name or "OCTA" in name or "BOSS" in name or "DRAG" in name or "GULL" in name or "ROAR" in name:
        return "Aliens"
    if "ITEM" in name or "WEAPON" in name or "HEALTH" in name or "AMMO" in name or "GUN" in name or "SHOT" in name or "EXPL" in name:
        return "Items_Powerups" # Pas d'esperluette pour les dossiers
    return "SndFx"

def organize_audio_files():
    directories = {
        "BaseGame": r"C:\androidProject\lastchance\grp_extracted",
        "Vacation": r"C:\androidProject\lastchance\vacation_extracted",
        "Penthouse": r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted"
    }
    
    target_root = r"C:\androidProject\lastchance\AUDIO_COLLECTION"
    
    # Creer le dossier racine
    if not os.path.exists(target_root):
        os.makedirs(target_root)
        
    stats = {"Duke": 0, "Babes": 0, "Aliens": 0, "Items_Powerups": 0, "SndFx": 0, "Musics": 0}

    for pack, path in directories.items():
        if not os.path.exists(path): continue
        
        for file in os.listdir(path):
            ext = os.path.splitext(file)[1].upper()
            if ext in [".VOC", ".WAV", ".MID", ".OGG"]:
                
                cat = categorize_sound(file)
                cat_dir = os.path.join(target_root, cat)
                
                if not os.path.exists(cat_dir):
                    os.makedirs(cat_dir)
                
                # Gerer les doublons de nom entre les packs
                src_path = os.path.join(path, file)
                filename_base = os.path.splitext(file)[0]
                new_name = f"{filename_base}_{pack}{ext.lower()}"
                
                # Pour BaseGame, on garde le nom propre si possible
                if pack == "BaseGame":
                    dst_path = os.path.join(cat_dir, file.lower())
                else:
                    dst_path = os.path.join(cat_dir, new_name.lower())
                
                # Ne pas ecraser si on a deja copie ce fichier (sauf pour les extensions)
                if not os.path.exists(dst_path):
                    shutil.copy2(src_path, dst_path)
                    stats[cat] += 1

    print("=== COPIE ET ORGANISATION TERMINEES ===")
    print(f"Dossier cible : {target_root}")
    for cat, count in stats.items():
        print(f" - {cat} : {count} fichiers")

if __name__ == "__main__":
    organize_audio_files()
