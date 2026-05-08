import os
import re

main_activity_path = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\java\com\lastchance\dukesoundboard\MainActivity.kt"
filenames_csv = r"C:\androidProject\lastchance\extracted\assets\filenames.csv"

# Load filenames from CSV
with open(filenames_csv, "r") as f:
    orig_files = [line.strip().replace('"', '').lower() for line in f if line.strip()]

# Convert them to our expected res names (matching sync_original_assets.py logic)
expected_res_names = []
for f in orig_files:
    if not f: continue
    name_part = os.path.splitext(f)[0]
    if not name_part: continue
    if name_part[0].isdigit():
        # starts with digit -> s_lowercase
        expected_res_names.append(f"s_{name_part}")
    else:
        # named -> lowercase
        expected_res_names.append(name_part)

# Read MainActivity.kt
with open(main_activity_path, "r", encoding="utf-8") as f:
    content = f.read()

# Find SoundQuote(text, resName, ...)
res_names_in_code = re.findall(r'SoundQuote\(".*?",\s*"(.*?)",', content)

print("--- AUDIT: CODE vs ORIGINAL ASSETS ---")
missing_in_assets = []
for res_name in set(res_names_in_code):
    if res_name not in expected_res_names:
        missing_in_assets.append(res_name)

if missing_in_assets:
    print(f"The following {len(missing_in_assets)} sounds are in the code but NOT in the original assets:")
    for m in sorted(missing_in_assets):
        print(f"  - {m}")
else:
    print("All sounds in the code are present in the original assets!")
