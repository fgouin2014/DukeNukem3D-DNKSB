import os, re

defs_file = r'C:\androidProject\lastchance\defs_all_sorted.txt'
actions_file = r'C:\androidProject\lastchance\duke3d_actions_reference.md'

defs = {}
with open(defs_file, 'r', encoding='utf-8') as f:
    for line in f:
        m = re.match(r'^define\s+([A-Z0-9_]+)\s+(\d+)', line.strip(), re.IGNORECASE)
        if m:
            defs[m.group(1).upper()] = int(m.group(2))

actions = []
with open(actions_file, 'r', encoding='utf-8') as f:
    for line in f:
        if line.startswith('| `'):
            parts = [p.strip() for p in line.split('|')]
            if len(parts) >= 5:
                name = parts[1].replace('`', '')
                try:
                    offset = int(parts[2])
                    frames = parts[3].replace('**', '')
                    viewtype = parts[4]
                    actions.append({'name': name, 'offset': offset, 'frames': frames, 'viewtype': viewtype})
                except: pass

broken_names = [
    'AOCTASCRATCH', 'APIGDYING', 'APIGSHOOT', 'ATROOPRUNNING', 
    'FEMANIMATESLOW', 'PJUMPING', 'ATROOPDUCKSHOOT', 'ANEWBEASTSCRATCHING', 'APIGDIVESHOOT', 'ASHARK'
]

print("=== Base Defs ===")
keys = ['PIGCOP', 'LIZTROOP', 'OCTABRAIN', 'NEWBEAST', 'DUKE', 'SHARK']
for k in keys:
    print(f"{k}: {defs.get(k)}")

print("\n=== Broken Actions Data ===")
for a in actions:
    for b in broken_names:
        if b in a['name'].upper():
            print(f"{a['name']}: offset={a['offset']} frames={a['frames']} view={a['viewtype']}")
