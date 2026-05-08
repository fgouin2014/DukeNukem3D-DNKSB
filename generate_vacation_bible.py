import re
import os

def categorize_definition(name):
    # Sounds
    if name.endswith("_SND") or name.endswith("_SPEECH") or "MUSIC" in name or "VOC" in name or "SSNORM" in name or "SSTAUNT" in name:
        return "Sons & Ambiances"
    
    # Babes
    if "BABE" in name or "TAN" in name or "LANI" in name or "MUSCLE" in name or "CHEER" in name:
        return "Babes & PNJ"
        
    # Enemies
    if "GULL" in name or "DRAG" in name or "DRAGON" in name or "SHARK" in name:
        return "Ennemis (Nouveaux)"
        
    # Props / World
    if "BALL" in name or "BEACH" in name or "CONCH" in name or "BOAT" in name or "RADIO" in name or "COCOANUT" in name:
        return "Objets & Décors Plage"
        
    return "Autres Définitions"

def generate_vacation_bible():
    vacation_dir = r"C:\androidProject\lastchance\vacation_extracted"
    output_file = r"C:\androidProject\lastchance\duke3d_vacation_reference.md"
    
    con_files = [f for f in os.listdir(vacation_dir) if f.endswith(".CON")]
    
    categories = {}
    actions = []
    
    action_regex = re.compile(r"^action\s+([A-Z0-9_]+)\s+(-?\d+)\s+(\d+)\s*(.*)", re.IGNORECASE)

    # Parser les fichiers CON de l'extension
    for con_name in con_files:
        filepath = os.path.join(vacation_dir, con_name)
        with open(filepath, 'r', encoding='utf-8', errors='ignore') as f:
            for line in f:
                line = line.strip()
                
                # Defs
                match_def = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line)
                if match_def:
                    name, val = match_def.groups()
                    cat = categorize_definition(name)
                    if cat not in categories:
                        categories[cat] = []
                    categories[cat].append((name, val, con_name))
                    continue
                    
                # Actions
                if line.lower().startswith("action "):
                    match_act = action_regex.match(line)
                    if match_act:
                        name, start, frames, rest = match_act.groups()
                        rest_parts = rest.split()
                        viewtype = rest_parts[0] if len(rest_parts) > 0 else "-"
                        incval = rest_parts[1] if len(rest_parts) > 1 else "-"
                        delay = rest_parts[2] if len(rest_parts) > 2 else "-"
                        actions.append({
                            "name": name,
                            "start": start,
                            "frames": frames,
                            "viewtype": viewtype,
                            "delay": delay,
                            "file": con_name
                        })

    # Générer le fichier MD
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("# 🌴 Duke Caribbean: Life's a Beach - La Bible\n\n")
        f.write("> **Référence extraite des fichiers .CON de l'extension Vacation**\n")
        f.write("> Ces ID viennent en complément (ou remplacement) du jeu de base.\n\n")
        
        f.write("## 🏝️ Nouveaux Sprites & Sons\n\n")
        for cat in sorted(categories.keys()):
            f.write(f"### {cat}\n\n")
            f.write("| Nom | ID | Fichier Source |\n")
            f.write("|---|---|---|\n")
            for name, val, file in sorted(categories[cat]):
                f.write(f"| `{name}` | **{val}** | {file} |\n")
            f.write("\n")
            
        f.write("---\n\n")
        f.write("## 🎬 Nouvelles Animations (Actions)\n\n")
        f.write("| Action (Nom) | Offset | Frames | Vues | Délai | Fichier Source |\n")
        f.write("|---|---|---|---|---|---|\n")
        for act in sorted(actions, key=lambda x: x["name"]):
            f.write(f"| `{act['name']}` | {act['start']} | **{act['frames']}** | {act['viewtype']} | {act['delay']} | {act['file']} |\n")

if __name__ == "__main__":
    generate_vacation_bible()
    print("Bible Vacation générée avec succès !")
