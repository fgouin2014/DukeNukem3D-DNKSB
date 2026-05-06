import os
import json
from PIL import Image, ImageOps

# Configuration
SOURCE_DIR = r"C:\androidProject\lastchance\SPRITE_ENEMY"
OUTPUT_DIR = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations\monsters"

ANIMATIONS = {
    # FRONT VIEWS
    "pig_cop_walk": {"base_tile": 2000, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 0},
    "pig_cop_shoot": {"base_tile": 2000, "offset": 30, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 0},
    "pig_cop_spin": {"base_tile": 2000, "offset": 0, "type": "spin", "duration": 1800},
    
    "liztroop_walk": {"base_tile": 1680, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 0},
    "liztroop_shoot": {"base_tile": 1680, "offset": 35, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 0},
    "liztroop_spin": {"base_tile": 1680, "offset": 0, "type": "spin", "duration": 1800},
    
    "lizman_walk": {"base_tile": 2120, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 0},
    "lizman_shoot": {"base_tile": 2120, "offset": 30, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 0},
    "lizman_spin": {"base_tile": 2120, "offset": 0, "type": "spin", "duration": 1800},
    
    "octabrain_walk": {"base_tile": 1820, "offset": 0, "frames": 3, "angles": 5, "duration": 500, "angle_offset": 0},
    "octabrain_shoot": {"base_tile": 1820, "offset": 20, "frames": 1, "angles": 5, "duration": 200, "angle_offset": 0},
    "octabrain_spin": {"base_tile": 1820, "offset": 0, "type": "spin", "duration": 1800},
    
    "commander_walk": {"base_tile": 1920, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 0},
    "commander_shoot": {"base_tile": 1920, "offset": 20, "frames": 1, "angles": 5, "duration": 300, "angle_offset": 0},
    "commander_spin": {"base_tile": 1920, "offset": 0, "type": "spin", "duration": 1800},
    
    # SIDE VIEWS (Angle 3)
    "pig_cop_walk_side": {"base_tile": 2000, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "pig_cop_shoot_side": {"base_tile": 2000, "offset": 30, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 2},
    
    "liztroop_walk_side": {"base_tile": 1680, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "liztroop_shoot_side": {"base_tile": 1680, "offset": 35, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 2},
    
    "lizman_walk_side": {"base_tile": 2120, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "lizman_shoot_side": {"base_tile": 2120, "offset": 30, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 2},
    
    "octabrain_walk_side": {"base_tile": 1820, "offset": 0, "frames": 3, "angles": 5, "duration": 500, "angle_offset": 2},
    "octabrain_shoot_side": {"base_tile": 1820, "offset": 20, "frames": 1, "angles": 5, "duration": 200, "angle_offset": 2},

    "commander_walk_side": {"base_tile": 1920, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "commander_shoot_side": {"base_tile": 1920, "offset": 20, "frames": 1, "angles": 5, "duration": 300, "angle_offset": 2},

    "boss1_walk_side": {"base_tile": 2630, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "boss1_shoot_side": {"base_tile": 2630, "offset": 30, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 2},

    "boss2_walk_side": {"base_tile": 2710, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "boss2_shoot_side": {"base_tile": 2710, "offset": 20, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 2},

    "boss3_walk_side": {"base_tile": 2760, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "boss3_shoot_side": {"base_tile": 2760, "offset": 20, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},

    "boss4_walk_side": {"base_tile": 4740, "offset": 0, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "boss4_shoot_side": {"base_tile": 4740, "offset": 25, "frames": 2, "angles": 5, "duration": 300, "angle_offset": 2},

    "newbeast_walk_side": {"base_tile": 4610, "offset": 10, "frames": 4, "angles": 5, "duration": 600, "angle_offset": 2},
    "newbeast_shoot_side": {"base_tile": 4610, "offset": 30, "frames": 3, "angles": 5, "duration": 450, "angle_offset": 2},

    # INDIVIDUAL ANGLE POSES (For composing sequences)
    "pig_cop_front": {"base_tile": 2000, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 0},
    "pig_cop_fr": {"base_tile": 2000, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 1},
    "pig_cop_br": {"base_tile": 2000, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 3},
    "pig_cop_back": {"base_tile": 2000, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 4},

    "liztroop_front": {"base_tile": 1680, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 0},
    "liztroop_fr": {"base_tile": 1680, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 1},
    "liztroop_br": {"base_tile": 1680, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 3},
    "liztroop_back": {"base_tile": 1680, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 4},

    "lizman_front": {"base_tile": 2120, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 0},
    "lizman_fr": {"base_tile": 2120, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 1},
    "lizman_br": {"base_tile": 2120, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 3},
    "lizman_back": {"base_tile": 2120, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 4},

    "boss1_front": {"base_tile": 2630, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 0},
    "boss1_fr": {"base_tile": 2630, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 1},
    "boss1_br": {"base_tile": 2630, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 3},
    "boss1_back": {"base_tile": 2630, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 4},

    "newbeast_front": {"base_tile": 4610, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 0},
    "newbeast_fr": {"base_tile": 4610, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 1},
    "newbeast_br": {"base_tile": 4610, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 3},
    "newbeast_back": {"base_tile": 4610, "offset": 0, "frames": 1, "angles": 5, "duration": 1000, "angle_offset": 4},

    # DEATH ANIMATIONS (Angle 1 only)
    "pig_cop_die": {"base_tile": 2000, "offset": 40, "frames": 5, "angles": 1, "duration": 800},
    "liztroop_die": {"base_tile": 1680, "offset": 50, "frames": 5, "angles": 1, "duration": 800},
    "lizman_die": {"base_tile": 2120, "offset": 45, "frames": 5, "angles": 1, "duration": 800},
    "octabrain_die": {"base_tile": 1820, "offset": 30, "frames": 6, "angles": 1, "duration": 900},
    "commander_die": {"base_tile": 1920, "offset": 30, "frames": 7, "angles": 1, "duration": 1000},
}

def create_sprite_sheet(name, config):
    start_tile = config["base_tile"] + config["offset"]
    angle_offset = config.get("angle_offset", 0)
    anim_type = config.get("type", "action")
    
    images = []
    num_frames = config.get("frames", 1)
    num_angles = config.get("angles", 1)

    if anim_type == "action":
        num_frames = config["frames"]
        num_angles = config["angles"]
        
        # Identifier les tuiles exactes pour l'angle demandé
        frame_tiles = []
        for i in range(num_frames):
            tile_num = start_tile + (i * num_angles) + angle_offset
            frame_tiles.append(tile_num)
            
        print(f"[{name}] Extracting tiles (angle={angle_offset}): {frame_tiles}")
        
        any_real_angle = False
        for t in frame_tiles:
            img_path = os.path.join(SOURCE_DIR, f"duke_{t}.png")
            if not os.path.exists(img_path):
                # Fallback to angle 0 if the specific angle is missing
                fallback_tile = t - angle_offset
                img_path = os.path.join(SOURCE_DIR, f"duke_{fallback_tile}.png")
                if not os.path.exists(img_path):
                    print(f"ERROR: Tile {t} and fallback {fallback_tile} missing for {name}.")
                    return
                print(f"[{name}] Using fallback tile {fallback_tile} for missing angle tile {t}")
            else:
                if angle_offset != 0:
                    any_real_angle = True
            
            img = Image.open(img_path).convert("RGBA")
            images.append(img)
            
        # Si c'est une vue de profil (angle_offset != 0) et qu'on n'a trouvé AUCUNE vraie tuile d'angle
        # Alors on annule la création pour éviter les clones de la vue de face
        if angle_offset != 0 and not any_real_angle:
            print(f"[{name}] SKIP: No unique tiles for this angle. Avoiding clone of front view.")
            return
            
    elif anim_type == "spin":
        # Pour le spin, on prend la premiere frame de la marche (ou stand)
        # Et on recupere ses 5 angles: start_tile a start_tile + 4
        print(f"[{name}] Generating 360 spin from base tile {start_tile}")
        
        base_imgs = []
        for i in range(5):
            t = start_tile + i
            img_path = os.path.join(SOURCE_DIR, f"duke_{t}.png")
            if not os.path.exists(img_path):
                print(f"WARNING: Tile {t} missing for {name}.")
                return
            img = Image.open(img_path).convert("RGBA")
            base_imgs.append(img)
            
        # Séquence : [Idlex4, Face, F-Right, Right, B-Right, Back, B-Left(M), Left(M), F-Left(M)]
        # Total = 12 frames
        # index 0: Front
        # index 1: Front-Right
        # index 2: Right
        # index 3: Back-Right
        # index 4: Back
        
        # Idle
        images.extend([base_imgs[0]] * 4)
        
        # Spin 360
        images.append(base_imgs[0]) # Face
        images.append(base_imgs[1]) # Face-Droite
        images.append(base_imgs[2]) # Droite
        images.append(base_imgs[3]) # Dos-Droite
        images.append(base_imgs[4]) # Dos
        images.append(ImageOps.mirror(base_imgs[3])) # Dos-Gauche (Miroir de Dos-Droite)
        images.append(ImageOps.mirror(base_imgs[2])) # Gauche (Miroir de Droite)
        images.append(ImageOps.mirror(base_imgs[1])) # Face-Gauche (Miroir de Face-Droite)
        
        num_frames = 12

    if not images:
        return
        
    # Calculate dimensions
    max_width = max(img.width for img in images)
    max_height = max(img.height for img in images)
    total_width = max_width * len(images)
    
    # Create combined sprite sheet
    sheet = Image.new("RGBA", (total_width, max_height), (0, 0, 0, 0))
    for i, img in enumerate(images):
        x_offset = i * max_width
        # Align to bottom if height varies (typical for Duke)
        y_offset = max_height - img.height
        sheet.paste(img, (x_offset, y_offset), img)
        
    # Save the sprite sheet
    out_png = os.path.join(OUTPUT_DIR, f"{name}.png")
    sheet.save(out_png)
    
    # Generate JSON
    meta = {
        "frame_count": num_frames,
        "frame_width": max_width,
        "frame_height": max_height,
        "duration": config["duration"]
    }
    out_json = os.path.join(OUTPUT_DIR, f"{name}.json")
    with open(out_json, "w") as f:
        json.dump(meta, f, indent=4)
        
    print(f"Created {name}.png and {name}.json in {OUTPUT_DIR}")

def main():
    if not os.path.exists(OUTPUT_DIR):
        os.makedirs(OUTPUT_DIR)
        
    for anim_name, config in ANIMATIONS.items():
        create_sprite_sheet(anim_name, config)

if __name__ == "__main__":
    main()
