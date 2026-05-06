import os

game_con_path = r"C:\androidProject\lastchance\grp_extracted\GAME.CON"
with open(game_con_path, "r") as f:
    lines = f.readlines()

print("Actions matching PIG:")
for i, line in enumerate(lines):
    if "action" in line.lower() and "pig" in line.lower():
        print(f"Line {i+1}: {line.strip()}")
    elif "actor" in line.lower() and "pig" in line.lower():
        print(f"Line {i+1}: {line.strip()}")
