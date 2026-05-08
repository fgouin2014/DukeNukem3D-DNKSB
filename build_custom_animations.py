import os
import re
from PIL import Image

def get_sequence_from_name(filename):
    name = os.path.splitext(filename)[0]
    # Extraire toutes les parties numeriques
    parts = name.split('_')
    nums = []
    for p in parts:
        try:
            nums.append(int(p))
        except ValueError:
            pass
            
    if not nums:
        return None
        
    # Cas 1: ex: duke_1395_1398 -> [1395, 1396, 1397, 1398]
    # Sauf si c'est vaca_3281_background -> juste [3281]
    if len(nums) == 2:
        if nums[1] > nums[0] and (nums[1] - nums[0]) < 200: # Heuristique pour range valide
            return list(range(nums[0], nums[1] + 1))
        
    # Cas 2: sequence complexe ex: duke_1395_1398_1397_1396_1395 ou duke_1312_1316_1314
    # Si on a plus de 2 nombres, c'est probablement une liste explicite ou un mix.
    # Dans les anciens scripts, "1395_1398" dans un nom a rallonge pouvait dire (1395 à 1398) puis 1397, etc.
    # Mais generalement, si on a plus de 2 nombres, c'est une sequence lineaire puis boomerang.
    # Ex: duke_1395_1398_1397_1396_1395
    if len(nums) > 2:
        # On essaie de decoder si les deux premiers forment un range
        if nums[1] > nums[0] and (nums[1] - nums[0]) < 20:
            seq = list(range(nums[0], nums[1] + 1))
            seq.extend(nums[2:])
            return seq
        else:
            return nums # Juste les nombres explicites
            
    # S'il n'y a qu'un nombre (ex: penthous_3600)
    if len(nums) == 1:
        return nums

    return None

def build_custom_animations():
    assets_dirs = [
        r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations",
        r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\monsters"
    ]
    source_named_dir = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION_NAMED"
    out_dir = r"C:\androidProject\lastchance\MASTER_ASSET_COLLECTION\Animations\Custom_App_Blueprints"
    
    if not os.path.exists(out_dir):
        os.makedirs(out_dir)
        
    stats = {"Success": 0, "Failed": 0, "Ignored_Non_Numeric": 0}
    
    # Parcourir le Blueprint
    for adir in assets_dirs:
        if not os.path.exists(adir): continue
        for file in os.listdir(adir):
            if file.endswith(".png"):
                seq = get_sequence_from_name(file)
                if not seq:
                    stats["Ignored_Non_Numeric"] += 1
                    continue
                    
                # Assembler la sequence
                images = []
                for tile_idx in seq:
                    tile_str = f"{tile_idx:04d}" if tile_idx < 10000 else str(tile_idx)
                    img_path = None
                    for src_file in os.listdir(source_named_dir):
                        if src_file.endswith(f"_{tile_str}.png"):
                            img_path = os.path.join(source_named_dir, src_file)
                            break
                            
                    if img_path and os.path.exists(img_path):
                        try:
                            images.append(Image.open(img_path).convert("RGBA"))
                        except:
                            pass
                            
                if len(images) == len(seq) and len(images) > 0:
                    widths, heights = zip(*(i.size for i in images))
                    total_width = sum(widths)
                    max_height = max(heights)
                    
                    spritesheet = Image.new('RGBA', (total_width, max_height))
                    x_offset = 0
                    for img in images:
                        y_offset = max_height - img.size[1]
                        spritesheet.paste(img, (x_offset, y_offset))
                        x_offset += img.size[0]
                        
                    out_path = os.path.join(out_dir, file) # Garder le meme nom
                    spritesheet.save(out_path)
                    stats["Success"] += 1
                else:
                    stats["Failed"] += 1

    print("=== RECONSTRUCTION DES CUSTOM ANIMATIONS TERMINÉE ===")
    print(f"Séquences restaurées avec succès : {stats['Success']}")
    print(f"Séquences ignorées (noms non numériques ex: pig_cop) : {stats['Ignored_Non_Numeric']}")
    print(f"Échecs (tuiles manquantes) : {stats['Failed']}")

if __name__ == "__main__":
    build_custom_animations()
