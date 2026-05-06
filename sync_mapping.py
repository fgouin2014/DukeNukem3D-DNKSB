import re
import json
import os

def sync():
    md_path = "sound_animation_mapping.md"
    json_path = "DukeSoundboard/app/src/main/assets/sound_mapping.json"
    
    if not os.path.exists(md_path):
        print(f"Erreur: {md_path} non trouvé.")
        return

    mappings = {}
    
    # Regex pour extraire les lignes de tableau Markdown
    # | # | Texte | ID | Cat | Anim | Loop |
    pattern = re.compile(r"\|\s*\d+\s*\|.*?\|\s*([^|]+?)\s*\|\s*[^|]+?\s*\|\s*([^|]*?)\s*\|\s*([^|]*?)\s*\|")

    with open(md_path, "r", encoding="utf-8") as f:
        for line in f:
            match = pattern.search(line)
            if match:
                sound_id = match.group(1).strip()
                anim_name = match.group(2).strip()
                is_loop = match.group(3).strip().lower() in ["oui", "yes", "true", "y"]
                
                if anim_name: # On n'ajoute que si une animation est spécifiée
                    mappings[sound_id] = {
                        "animation": anim_name,
                        "isLooping": is_loop
                    }

    with open(json_path, "w", encoding="utf-8") as f:
        json.dump(mappings, f, indent=4)
    
    print(f"Succès ! {len(mappings)} mappings exportés vers {json_path}")

if __name__ == "__main__":
    sync()
