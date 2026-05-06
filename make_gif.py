import os
from PIL import Image

def create_gif(base_dir, start, end, prefix, out_path):
    frames = []
    for i in range(start, end + 1):
        fpath = os.path.join(base_dir, f"{prefix}_{i:04d}.png")
        if os.path.exists(fpath):
            img = Image.open(fpath).convert("RGBA")
            # Create a background to see transparency
            bg = Image.new("RGBA", (200, 200), (80, 80, 80, 255))
            # Center image
            x = (200 - img.width) // 2
            y = (200 - img.height) // 2
            bg.paste(img, (x, y), img)
            frames.append(bg)
    
    if frames:
        frames[0].save(out_path, save_all=True, append_images=frames[1:], duration=200, loop=0)
        print(f"GIF saved to {out_path}")

base = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION"
create_gif(base, 3585, 3625, "vaca", r"C:\androidProject\lastchance\preview_beach_items.gif")
