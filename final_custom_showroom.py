import os
from PIL import Image

def create_custom_gif(base_dir, frames_list, out_dir, gif_name):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    frames = []
    for f in frames_list:
        fpath = os.path.join(base_dir, f)
        if os.path.exists(fpath):
            img = Image.open(fpath).convert("RGBA")
            size = max(img.width, img.height, 128)
            bg = Image.new("RGBA", (size, size), (40, 40, 40, 255))
            bg.paste(img, ((size - img.width) // 2, (size - img.height) // 2), img)
            frames.append(bg)
    
    if frames:
        frames[0].save(os.path.join(out_dir, gif_name), save_all=True, append_images=frames[1:], duration=200, loop=0)
        print(f"Generated {gif_name}")

base = r"C:\androidProject\lastchance\ANIM_SPRITES_COLLECTION"
out = r"C:\androidProject\lastchance\FINAL_SHOWROOM"

# Define the custom requests
requests = [
    (["duke_0753.png", "duke_0869.png"], "anim_0753_0869.gif"),
    ([f"duke_{i:04d}.png" for i in range(963, 966)], "anim_0963_0965.gif"),
    ([f"duke_{i:04d}.png" for i in range(1312, 1317)], "anim_1312_1316.gif"),
    ([f"duke_{i:04d}.png" for i in range(1317, 1321)], "anim_1317_1320.gif"),
    (["duke_1321.png", "duke_1322.png"], "anim_1321_1322.gif"),
    (["duke_1323.png", "duke_1336.png", "duke_1324.png"], "anim_custom_1323_1336_1324.gif"),
    ([f"duke_{i:04d}.png" for i in range(1325, 1331)], "anim_1325_1330.gif"),
    ([f"duke_{i:04d}.png" for i in range(1331, 1334)], "anim_1331_1333.gif"),
    (["duke_1334.png"], "static_1334.gif"),
    ([f"duke_{i:04d}.png" for i in range(1395, 1399)], "anim_1395_1398.gif"),
    ([f"duke_{i:04d}.png" for i in range(3330, 3341)], "anim_3330_3340.gif"),
    ([f"duke_{i:04d}.png" for i in range(3450, 3456)], "anim_3450_3455.gif"),
    (["duke_4510.png", "duke_4511.png"], "anim_4510_4511.gif"),
    (["duke_4512.png", "duke_4513.png"], "anim_4512_4513.gif"),
    (["duke_4514.png", "duke_4515.png"], "anim_4514_4515.gif"),
    (["duke_4516.png", "duke_4517.png"], "anim_4516_4517.gif"),
    (["duke_4864.png", "duke_4865.png"], "anim_4864_4865.gif"),
    ([f"duke_{i:04d}.png" for i in range(4866, 4871)], "anim_4866_4870.gif"),
    ([f"duke_{i:04d}.png" for i in range(4871, 4874)], "anim_4871_4873.gif"),
    ([f"duke_{i:04d}.png" for i in range(4874, 4877)], "anim_4874_4876.gif"),
    ([f"vaca_{i:04d}.png" for i in range(1395, 1399)], "anim_vaca_1395_1398.gif"),
]

for frames, name in requests:
    create_custom_gif(base, frames, out, name)
