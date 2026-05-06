import os
import re

def parse_con_files(dir_path):
    catalog = []
    defines = {}
    
    # Priority order for parsing
    files = ["DEFS.CON", "GAME.CON", "USER.CON"] + [f for f in os.listdir(dir_path) if f.endswith(".CON")]
    
    for filename in files:
        path = os.path.join(dir_path, filename)
        if not os.path.exists(path): continue
        
        with open(path, 'r', errors='ignore') as f:
            content = f.read()
            
            # Find defines: define <NAME> <VALUE>
            for match in re.finditer(r'define\s+([A-Z0-9_]+)\s+(\d+)', content, re.IGNORECASE):
                defines[match.group(1).upper()] = int(match.group(2))
            
            # Find actions: action <NAME> <START> <FRAMES> <ANGLES> <INC> <DELAY>
            # Start can be a number or a defined name
            for match in re.finditer(r'action\s+([A-Z0-9_]+)\s+([A-Z0-9_]+|\d+)\s+(\d+)', content, re.IGNORECASE):
                name = match.group(1)
                start_val = match.group(2)
                num_frames = int(match.group(3))
                
                try:
                    start_idx = int(start_val)
                except ValueError:
                    start_idx = defines.get(start_val.upper(), 0)
                
                if start_idx > 0:
                    catalog.append({
                        "name": name,
                        "start": start_idx,
                        "frames": num_frames,
                        "source": filename
                    })
    return catalog

def create_catalog_artifact():
    duke_cat = parse_con_files(r"C:\androidProject\lastchance\grp_extracted")
    vaca_cat = parse_con_files(r"C:\androidProject\lastchance\vacation_extracted")
    
    output = "# 📖 Catalogue des Animations Duke Nukem\n\n"
    
    output += "## 🏝️ Extension Caribbean (Vacation)\n"
    output += "| Animation | Début | Frames | Source |\n|---|---|---|---|\n"
    for item in sorted(vaca_cat, key=lambda x: x['start']):
        output += f"| {item['name']} | {item['start']} | {item['frames']} | {item['source']} |\n"
        
    output += "\n## ☢️ Jeu Original (Duke3D)\n"
    output += "| Animation | Début | Frames | Source |\n|---|---|---|---|\n"
    # Filter out redundant or too small animations for the original game
    for item in sorted(duke_cat, key=lambda x: x['start']):
        if item['frames'] > 1:
            output += f"| {item['name']} | {item['start']} | {item['frames']} | {item['source']} |\n"
            
    with open(r"C:\androidProject\lastchance\sprite_catalog.md", 'w', encoding='utf-8') as f:
        f.write(output)
    print("Catalog generated!")

create_catalog_artifact()
