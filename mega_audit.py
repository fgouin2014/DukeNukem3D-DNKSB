import re
import os

def categorize_definition(name):
    name = name.upper()
    if name.endswith("_SND") or name.endswith("_SPEECH") or "MUSIC" in name or "VOC" in name or "SSNORM" in name or "SSTAUNT" in name or "AMBIENCE" in name:
        return "Sons & Ambiances"
    if "BABE" in name or "TAN" in name or "LANI" in name or "FEM" in name or "STRIPPER" in name or "WOMAN" in name or "PENTHOUS" in name:
        return "Babes & PNJ"
    if "GULL" in name or "DRAG" in name or "SHARK" in name or "PIG" in name or "LIZ" in name or "OCTA" in name or "BOSS" in name:
        return "Ennemis & Boss"
    if "DUKE" in name or "PLAYER" in name or "FIST" in name or "KNEE" in name:
        return "Duke & HUD"
    if "WEAPON" in name or "AMMO" in name or "HEALTH" in name:
        return "Armes & Objets"
    return "Décor & Divers"

def run_mega_audit():
    # Définition des sources
    sources = {
        "1_BASE_GAME": [
            r"C:\androidProject\lastchance\grp_extracted\DEFS.CON",
            r"C:\androidProject\lastchance\grp_extracted\USER.CON",
            r"C:\androidProject\lastchance\grp_extracted\GAME.CON"
        ],
        "2_VACATION": [
            r"C:\androidProject\lastchance\vacation_extracted\BEACHBAB.CON",
            r"C:\androidProject\lastchance\vacation_extracted\BEACHBAL.CON",
            r"C:\androidProject\lastchance\vacation_extracted\BEACHBTH.CON",
            r"C:\androidProject\lastchance\vacation_extracted\DRAGON.CON",
            r"C:\androidProject\lastchance\vacation_extracted\SEAGULL.CON",
            r"C:\androidProject\lastchance\vacation_extracted\SOUNDS.CON"
        ],
        "3_PENTHOUSE": [
            r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted\pdefs.con",
            r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted\pgame.con",
            r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted\puser.con"
        ]
    }
    
    output_file = r"C:\androidProject\lastchance\duke3d_MEGA_GIGA_AUDIT.md"
    
    all_defs = {}
    all_actions = {}
    
    action_regex = re.compile(r"^action\s+([A-Z0-9_]+)\s+(-?\d+)\s+(\d+)", re.IGNORECASE)

    for source_name, files in sources.items():
        all_defs[source_name] = []
        all_actions[source_name] = []
        
        for filepath in files:
            if not os.path.exists(filepath):
                continue
                
            with open(filepath, 'r', encoding='utf-8', errors='ignore') as f:
                for line in f:
                    line = line.strip()
                    if line.startswith("//"): continue
                    
                    # Defs
                    match_def = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line, re.IGNORECASE)
                    if match_def:
                        name, val = match_def.groups()
                        all_defs[source_name].append((name.upper(), val))
                        continue
                        
                    # Actions
                    if line.lower().startswith("action "):
                        match_act = action_regex.match(line)
                        if match_act:
                            name, start, frames = match_act.groups()
                            all_actions[source_name].append((name.upper(), start, frames))

    # Nettoyage doublons
    for source in sources.keys():
        all_defs[source] = list(set(all_defs[source]))
        all_actions[source] = list(set(all_actions[source]))

    # Génération du Markdown
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("# ☢️ DUKE NUKEM 3D : MEGA GIGA AUDIT A-Z\n\n")
        f.write("> **Inventaire exhaustif de TOUS les assets disponibles dans votre projet.**\n\n")
        
        f.write("## 📊 Statistiques Globales\n")
        total_defs = sum(len(d) for d in all_defs.values())
        total_acts = sum(len(a) for a in all_actions.values())
        f.write(f"- **Total Définitions (Sprites/Sons) :** {total_defs}\n")
        f.write(f"- **Total Actions (Animations) :** {total_acts}\n\n")
        f.write("---\n\n")
        
        for source in sorted(sources.keys()):
            friendly_name = source.split("_", 1)[1].replace("_", " ")
            f.write(f"## 📦 PACK : {friendly_name}\n\n")
            
            # Catégorisation des defs pour ce pack
            cat_defs = {}
            for name, val in all_defs[source]:
                cat = categorize_definition(name)
                if cat not in cat_defs: cat_defs[cat] = []
                cat_defs[cat].append((name, val))
                
            f.write("### 🖼️ Sprites et Sons\n")
            for cat in sorted(cat_defs.keys()):
                f.write(f"<details><summary><b>{cat}</b> ({len(cat_defs[cat])} items)</summary>\n\n")
                f.write("| Nom | ID Base |\n")
                f.write("|---|---|\n")
                for name, val in sorted(cat_defs[cat]):
                    f.write(f"| `{name}` | {val} |\n")
                f.write("\n</details>\n\n")
                
            f.write("### 🎬 Animations (Actions)\n")
            f.write(f"<details><summary><b>Voir les {len(all_actions[source])} animations</b></summary>\n\n")
            f.write("| Nom | Offset | Frames |\n")
            f.write("|---|---|---|\n")
            for name, start, frames in sorted(all_actions[source]):
                f.write(f"| `{name}` | {start} | {frames} |\n")
            f.write("\n</details>\n\n")
            f.write("---\n\n")

if __name__ == "__main__":
    run_mega_audit()
    print("Mega Audit terminee !")
