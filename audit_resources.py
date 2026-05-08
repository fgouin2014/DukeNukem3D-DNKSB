import os
import re

main_activity_path = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\java\com\lastchance\dukesoundboard\MainActivity.kt"
res_raw_dir = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\raw"
res_drawable_dir = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\drawable"
assets_animations_dir = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations"

def audit():
    with open(main_activity_path, "r", encoding="utf-8") as f:
        content = f.read()

    # Find SoundQuote(text, resName, imageName, ...)
    # Pattern: SoundQuote\(".*?",\s*"(.*?)",\s*"(.*?)",
    sound_quotes = re.findall(r'SoundQuote\(".*?",\s*"(.*?)",\s*"(.*?)",', content)
    
    # Find TestSpec(text, animation, isLoop, staticImage, resName)
    # Pattern: TestSpec\(".*?",\s*"(.*?)",\s*.*?,\s*"(.*?)",\s*"(.*?)"\)
    test_specs = re.findall(r'TestSpec\(".*?",\s*"(.*?)",\s*.*?,\s*"(.*?)",\s*"(.*?)"\)', content)

    print(f"--- RESOURCE AUDIT ---")
    
    missing_raw = []
    missing_drawable = []
    missing_animations = []

    # Check sounds from SoundQuote
    for res_name, image_name in sound_quotes:
        # resName usually doesn't have extension in code
        if not any(os.path.exists(os.path.join(res_raw_dir, f"{res_name}.{ext}")) for ext in ["mp3", "wav", "mp4"]):
            missing_raw.append(res_name)
        
        if not any(os.path.exists(os.path.join(res_drawable_dir, f"{image_name}.{ext}")) for ext in ["png", "jpg"]):
            missing_drawable.append(image_name)

    # Check from TestSpec
    for anim, image_name, res_name in test_specs:
        # Check animation
        json_path = os.path.join(assets_animations_dir, f"{anim}.json")
        png_path = os.path.join(assets_animations_dir, f"{anim}.png")
        if not (os.path.exists(json_path) and os.path.exists(png_path)):
            missing_animations.append(anim)
            
        if not any(os.path.exists(os.path.join(res_raw_dir, f"{res_name}.{ext}")) for ext in ["mp3", "wav", "mp4"]):
            missing_raw.append(res_name)
            
        if not any(os.path.exists(os.path.join(res_drawable_dir, f"{image_name}.{ext}")) for ext in ["png", "jpg"]):
            missing_drawable.append(image_name)

    # Uniqify
    missing_raw = sorted(list(set(missing_raw)))
    missing_drawable = sorted(list(set(missing_drawable)))
    missing_animations = sorted(list(set(missing_animations)))

    print(f"Missing RAW resources: {len(missing_raw)}")
    for m in missing_raw:
        print(f"  [MISSING RAW] {m}")
        
    print(f"Missing DRAWABLE resources: {len(missing_drawable)}")
    for m in missing_drawable:
        print(f"  [MISSING DRAWABLE] {m}")
        
    print(f"Missing ANIMATION assets: {len(missing_animations)}")
    for m in missing_animations:
        print(f"  [MISSING ANIM] {m}")

    print("\n--- DIRECTORY CONTENT CHECK ---")
    print(f"Total RAW files: {len(os.listdir(res_raw_dir))}")
    print(f"Total DRAWABLE files: {len(os.listdir(res_drawable_dir))}")
    
    def count_assets(path):
        count = 0
        for root, dirs, files in os.walk(path):
            count += len(files)
        return count
    
    print(f"Total ANIMATION files (recursive): {count_assets(assets_animations_dir)}")

if __name__ == "__main__":
    audit()
