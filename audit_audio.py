import os
import re

def categorize_sound(filename):
    name = filename.upper()
    
    # Musics
    if name.endswith(".MID") or name.endswith(".OGG"):
        return "Musics"
        
    # Duke
    if "DUKE" in name or "LANI" in name or "GRUNT" in name or "SCREAM" in name and not "GIRL" in name:
        return "Duke"
        
    # Babes
    if "FEM" in name or "BABE" in name or "SWEET" in name or "STRIP" in name or "TAN" in name or "GIRL" in name:
        return "Babes"
        
    # Aliens / Enemies
    if "PIG" in name or "LIZ" in name or "OCTA" in name or "BOSS" in name or "DRAG" in name or "GULL" in name or "ROAR" in name:
        return "Aliens"
        
    # Items / Powerups
    if "ITEM" in name or "WEAPON" in name or "HEALTH" in name or "AMMO" in name or "GUN" in name or "SHOT" in name or "EXPL" in name:
        return "Items & Powerups"
        
    # SndFx (Default for everything else)
    return "SndFx"

def scan_audio_resources():
    directories = {
        "Base Game": r"C:\androidProject\lastchance\grp_extracted",
        "Vacation": r"C:\androidProject\lastchance\vacation_extracted",
        "Penthouse": r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted"
    }
    
    output_file = r"C:\androidProject\lastchance\duke3d_AUDIO_RESOURCES_AUDIT.md"
    catalog = {
        "Musics": [],
        "Duke": [],
        "Babes": [],
        "Aliens": [],
        "Items & Powerups": [],
        "SndFx": []
    }
    
    # 1. Lire les DEFS pour essayer de trouver les vrais noms des sons (optionnel mais cool)
    sound_mappings = {}
    for pack, path in directories.items():
        for root, _, files in os.walk(path):
            for file in files:
                if file.upper().endswith(".CON"):
                    with open(os.path.join(root, file), 'r', encoding='utf-8', errors='ignore') as f:
                        for line in f:
                            match = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line.strip(), re.IGNORECASE)
                            if match:
                                sound_mappings[match.group(2)] = match.group(1)

    # 2. Scanner les vrais fichiers .VOC, .WAV, .MID
    for pack, path in directories.items():
        if not os.path.exists(path): continue
        for file in os.listdir(path):
            ext = os.path.splitext(file)[1].upper()
            if ext in [".VOC", ".WAV", ".MID", ".OGG"]:
                cat = categorize_sound(file)
                size_kb = os.path.getsize(os.path.join(path, file)) // 1024
                catalog[cat].append((file, pack, f"{size_kb} KB"))

    # 3. Ecrire le fichier MD
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("# 🎧 DUKE NUKEM 3D : AUDIO RESOURCES AUDIT\n\n")
        f.write("> **Inventaire de tous les fichiers audio physiques (.VOC, .WAV, .MID) extraits.**\n\n")
        
        total_files = sum(len(v) for v in catalog.values())
        f.write(f"**Total des fichiers audio extraits :** {total_files}\n\n")
        f.write("---\n\n")
        
        # Ordre demandé par l'utilisateur
        order = ["Duke", "Babes", "Aliens", "Items & Powerups", "SndFx", "Musics"]
        
        for cat in order:
            items = catalog.get(cat, [])
            f.write(f"## 🔊 {cat} ({len(items)} fichiers)\n\n")
            
            if not items:
                f.write("*Aucun fichier classé ici.*\n\n")
                continue
                
            f.write("<details><summary>Voir la liste des fichiers</summary>\n\n")
            f.write("| Fichier | Pack Source | Taille |\n")
            f.write("|---|---|---|\n")
            
            # Trier par pack puis par nom
            for file, pack, size in sorted(items, key=lambda x: (x[1], x[0])):
                f.write(f"| `{file}` | {pack} | {size} |\n")
                
            f.write("\n</details>\n\n")

if __name__ == "__main__":
    scan_audio_resources()
    print("Audit Audio termine !")
