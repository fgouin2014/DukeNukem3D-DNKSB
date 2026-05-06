import os
from PIL import Image

def create_double_gif(base_dir, out_path):
    # EGG: 675-678, PODFEM: 1294-1300
    ranges = [(675, 678, "duke"), (1294, 1300, "duke")]
    frames = []
    
    for start, end, prefix in ranges:
        for i in range(start, end + 1):
            fpath = os.path.join(base_dir, f"{prefix}_{i:04d}.png")
            if os.path.exists(fpath):
                img = Image.open(fpath).convert("RGBA")
                bg = Image.new("RGBA", (200, 256), (30, 30, 30, 255))
                x = (200 - img.width) // 2
                y = (256 - img.height) // 2
                bg.paste(img, (x, y), img)
                frames.append(bg)
        # Add some empty frames as separator
        for _ in range(3): frames.append(Image.new("RGBA", (200, 256), (0,0,0,255)))

    if frames:
        frames[0].save(out_path, save_all=True, append_images=frames[1:], duration=250, loop=0)
        print(f"Alien GIF saved to {out_path}")

base = r"C:\androidProject\lastchance\ALL_SPRITES_COLLECTION"
create_double_gif(base, r"C:\androidProject\lastchance\preview_alien_anims.gif")
