import os
import re
from PIL import Image

def get_series(files):
    # Sort files by prefix and number
    # Regex to handle duke_XXXX.png or vaca_XXXX.png
    parsed = []
    for f in files:
        m = re.match(r'(duke|vaca)_(\d+)\.png', f)
        if m: parsed.append((m.group(1), int(m.group(2)), f))
    
    parsed.sort()
    
    series = []
    if not parsed: return series
    
    current_series = [parsed[0]]
    for i in range(1, len(parsed)):
        prev_p, prev_n, _ = parsed[i-1]
        curr_p, curr_n, _ = parsed[i]
        
        # If same prefix and consecutive number
        if curr_p == prev_p and curr_n == prev_n + 1:
            current_series.append(parsed[i])
        else:
            series.append(current_series)
            current_series = [parsed[i]]
    series.append(current_series)
    return series

def create_showroom(src_dir, out_dir):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    files = [f for f in os.listdir(src_dir) if f.endswith('.png')]
    groups = get_series(files)
    
    for group in groups:
        prefix = group[0][0]
        start_n = group[0][1]
        end_n = group[-1][1]
        
        frames = []
        for p, n, f in group:
            img = Image.open(os.path.join(src_dir, f)).convert("RGBA")
            # Pad to square for better GIF display
            size = max(img.width, img.height, 128)
            bg = Image.new("RGBA", (size, size), (40, 40, 40, 255))
            bg.paste(img, ((size - img.width) // 2, (size - img.height) // 2), img)
            frames.append(bg)
        
        if len(frames) > 1:
            gif_name = f"anim_{prefix}_{start_n:04d}_to_{end_n:04d}.gif"
            frames[0].save(os.path.join(out_dir, gif_name), save_all=True, append_images=frames[1:], duration=150, loop=0)
            print(f"Generated {gif_name}")
        else:
            # For single frames, just copy or ignore (ignoring for showroom of animations)
            pass

create_showroom(r"C:\androidProject\lastchance\ANIM_SPRITES_COLLECTION", 
                r"C:\androidProject\lastchance\SHOWROOM_ANIMATIONS")
