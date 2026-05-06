import os
import re

defs_path = r"C:\androidProject\lastchance\grp_extracted\DEFS.CON"
game_path = r"C:\androidProject\lastchance\grp_extracted\GAME.CON"

actors = {}
with open(defs_path, "r") as f:
    for line in f:
        match = re.match(r"^define\s+([A-Z0-9_]+)\s+(\d+)", line.strip())
        if match:
            name = match.group(1)
            val = int(match.group(2))
            actors[name] = val

# We want these common prefixes
prefixes = ["LIZTROOP", "OCTA", "DRONE", "COMMANDER", "RECON", "TANK", "LIZMAN", "SHARK", "NEWBEAST", "BOSS1", "BOSS2", "BOSS3", "BOSS4"]

with open(game_path, "r") as f:
    for line in f:
        match = re.match(r"^\s*action\s+([A-Z0-9_]+)\s+(-?\d+)\s+(\d+)\s+(\d+)", line.strip())
        if match:
            act_name = match.group(1)
            offset = int(match.group(2))
            frames = int(match.group(3))
            angles = int(match.group(4))
            
            for p in prefixes:
                if p in act_name:
                    base = actors.get(p, "UNKNOWN")
                    print(f"{act_name}: base={p}({base}) offset={offset} frames={frames} angles={angles}")
