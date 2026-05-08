import re

def categorize_definition(name):
    # Sounds
    if name.endswith("_SND") or name.endswith("_SPEECH") or "_AMBIENCE" in name:
        return "Sons & Ambiances"
    if name.startswith("DUKE_") and not any(x in name for x in ["WEAPON", "ICON"]):
        return "Sons & États de Duke"
    
    # Weapons / HUD
    if "_WEAPON" in name or name in ["FIST", "KNEE", "HAND", "DUKEGUN", "BOOTS"]:
        return "Armes & HUD"
    
    # Bosses / Enemies
    if name.startswith("BOS") or name.startswith("BOSS"):
        return "Boss"
    if name.startswith("PIG") or name.startswith("LIZ") or name.startswith("OCTA") or name.startswith("DRON"):
        return "Ennemis"
    if name.startswith("NEWBEAST") or name.startswith("PRED") or name.startswith("CAPT"):
        return "Ennemis"
        
    # Pickups / Items
    if "AMMO" in name or "HEALTH" in name or name in ["SHIELD", "STEROIDS", "JETPACK", "HOLODUKE", "ACCESSCARD"]:
        return "Objets & Bonus"
        
    # Player / MP
    if name in ["DUKENUKEM", "DUKETORSO", "DUKELYINGDEAD", "APLAYER"]:
        return "Duke (Vue 3ème personne)"
        
    # Babes
    if name.startswith("FEM") or "STRIPPER" in name or name in ["TOUGHGAL", "WOMAN", "NAKED1"]:
        return "Babes & PNJ"
        
    # Effects / Decals
    if "BLOOD" in name or "JIB" in name or "EXPLOSION" in name or "CRACK" in name:
        return "Effets & Gore"
        
    # Environment
    if "DOOR" in name or "SWITCH" in name or "GLASS" in name or "WATER" in name:
        return "Environnement & Interactivité"
        
    return "Autres Objets (Props)"

def generate_markdown(input_file, output_file):
    categories = {}
    
    with open(input_file, 'r', encoding='utf-8') as f:
        for line in f:
            match = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line.strip())
            if match:
                name, val = match.groups()
                cat = categorize_definition(name)
                if cat not in categories:
                    categories[cat] = []
                categories[cat].append((name, val))
                
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("# 📖 Duke Nukem 3D - La Bible des .CON\n\n")
        f.write("> **Référence complète extraite de DEFS.CON**\n")
        f.write("> Utilisez ces ID/Noms pour mapper vos sprites et sons.\n\n")
        
        # Table of contents
        f.write("## 📑 Sommaire\n")
        for cat in sorted(categories.keys()):
            anchor = cat.lower().replace(" ", "-").replace("&", "").replace("é", "e").replace("è", "e").replace("(", "").replace(")", "").replace("3ème", "3eme")
            anchor = re.sub(r"-+", "-", anchor)
            f.write(f"- [{cat}](#{anchor})\n")
        f.write("\n---\n\n")
        
        # Content
        for cat in sorted(categories.keys()):
            f.write(f"## {cat}\n\n")
            f.write("| Nom (ID CON) | Valeur (Tile / Sound ID) |\n")
            f.write("|--------------|--------------------------|\n")
            for name, val in sorted(categories[cat]):
                f.write(f"| `{name}` | **{val}** |\n")
            f.write("\n")

if __name__ == "__main__":
    generate_markdown(r"C:\androidProject\lastchance\defs_all_sorted.txt", r"C:\androidProject\lastchance\duke3d_con_reference.md")
    print("Markdown généré avec succès !")
