import os
import shutil

def fix_master():
    master_dir = r"C:\androidProject\lastchance\MASTER_ASSET_COLLECTION"
    source_named_dir = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION_NAMED"
    
    app_anim_dirs = [
        r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations",
        r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\monsters"
    ]
    
    # 1. Nettoyer et importer les animations intuitives
    anim_out_dir = os.path.join(master_dir, "Animations")
    if os.path.exists(anim_out_dir):
        shutil.rmtree(anim_out_dir)
    os.makedirs(anim_out_dir)
    
    stats = {"Anim_App_Copied": 0, "Raw_Tiles_Copied": 0}
    
    for adir in app_anim_dirs:
        if not os.path.exists(adir): continue
        for file in os.listdir(adir):
            if file.endswith(".png") or file.endswith(".json"):
                src_path = os.path.join(adir, file)
                dst_path = os.path.join(anim_out_dir, file)
                shutil.copy2(src_path, dst_path)
                stats["Anim_App_Copied"] += 1
                
    # 2. Remplacer Sprites_Statiques par Toutes_Les_Tuiles_Brutes
    old_static = os.path.join(master_dir, "Sprites_Statiques")
    if os.path.exists(old_static):
        shutil.rmtree(old_static)
        
    raw_out_dir = os.path.join(master_dir, "Toutes_Les_Tuiles_Brutes")
    if os.path.exists(raw_out_dir):
        shutil.rmtree(raw_out_dir)
    os.makedirs(raw_out_dir)
    
    # Copier l'intégralité des 4590 images brutes
    for file in os.listdir(source_named_dir):
        if file.endswith(".png"):
            src_path = os.path.join(source_named_dir, file)
            dst_path = os.path.join(raw_out_dir, file)
            shutil.copy2(src_path, dst_path)
            stats["Raw_Tiles_Copied"] += 1

    print("=== REPARATION TERMINEE ===")
    print(f"Animations intuitives importées (PNG + JSON) : {stats['Anim_App_Copied']}")
    print(f"Tuiles brutes restaurées (sans aucun filtre) : {stats['Raw_Tiles_Copied']}")

if __name__ == "__main__":
    fix_master()
