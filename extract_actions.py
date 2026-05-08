import re
import os

def extract_actions(con_files):
    actions = []
    
    # regex for action lines: action NAME start numframes viewtype inc delay
    # Note: some actions have fewer parameters depending on the CON version, but typically:
    # action NAME <startframe> <numframes> <viewtype> <incval> <delay>
    action_regex = re.compile(r"^action\s+([A-Z0-9_]+)\s+(-?\d+)\s+(\d+)\s*(.*)", re.IGNORECASE)

    for con_file in con_files:
        if not os.path.exists(con_file):
            continue
            
        with open(con_file, 'r', encoding='utf-8', errors='ignore') as f:
            for line in f:
                line = line.strip()
                if line.lower().startswith("action "):
                    match = action_regex.match(line)
                    if match:
                        name, start, frames, rest = match.groups()
                        # Clean up rest
                        rest_parts = rest.split()
                        viewtype = rest_parts[0] if len(rest_parts) > 0 else "-"
                        incval = rest_parts[1] if len(rest_parts) > 1 else "-"
                        delay = rest_parts[2] if len(rest_parts) > 2 else "-"
                        
                        # Fix formatting for some lines that might end early
                        actions.append({
                            "name": name,
                            "start": start,
                            "frames": frames,
                            "viewtype": viewtype,
                            "incval": incval,
                            "delay": delay,
                            "file": os.path.basename(con_file)
                        })

    return actions

def generate_markdown(actions, output_file):
    # Sort alphabetically
    actions = sorted(actions, key=lambda x: x["name"])
    
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("# 🎬 Duke Nukem 3D - La Bible des Animations (Actions)\n\n")
        f.write("> **Référence complète extraite de USER.CON et GAME.CON**\n")
        f.write("> Ce fichier définit les comportements d'animation (Frames, Vitesse, Vues).\n\n")
        f.write("### Comprendre le format :\n")
        f.write("- **Offset** : L'écart à ajouter à l'ID de base de l'acteur (Défini dans `DEFS.CON`).\n")
        f.write("- **Frames** : Le nombre d'images de l'animation.\n")
        f.write("- **Vues (ViewType)** : `1` (Face), `5` (5 angles), `8` (8 angles multijoueur).\n")
        f.write("- **Délai** : La vitesse de l'animation.\n\n")
        f.write("---\n\n")
        
        f.write("| Action (Nom) | Offset (Start) | Frames | Vues | Incrément | Délai | Fichier Source |\n")
        f.write("|---|---|---|---|---|---|---|\n")
        for act in actions:
            f.write(f"| `{act['name']}` | {act['start']} | **{act['frames']}** | {act['viewtype']} | {act['incval']} | {act['delay']} | {act['file']} |\n")

if __name__ == "__main__":
    con_files = [
        r"C:\androidProject\lastchance\grp_extracted\USER.CON",
        r"C:\androidProject\lastchance\grp_extracted\GAME.CON"
    ]
    actions = extract_actions(con_files)
    generate_markdown(actions, r"C:\androidProject\lastchance\duke3d_actions_reference.md")
    print(f"Généré {len(actions)} actions d'animation !")
