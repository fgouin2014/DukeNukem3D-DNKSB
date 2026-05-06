import os
import re

def get_final_catalog():
    # Known bases from Duke 3D architecture
    bases = {
        "PIGCOP": 2000,
        "LIZTROOP": 1680,
        "LIZMAN": 1820,
        "OCTABRAIN": 1900,
        "COMMANDO": 1945,
        "DUKE": 1405,
        "STRIPPER": 1264,
        "BABECNTR": 1311,
        "RECOGNIZER": 1970
    }
    
    # Vacation Specifics
    vaca_bases = {
        "BEACHBABE": 1505,
        "PIGBEACH": 2245,
        "DUKEVACA": 1381
    }

    catalog = [
        {"name": "STRIPPER_DANCE", "range": "1264 - 1271", "frames": 8, "desc": "Danseuse classique"},
        {"name": "PIGCOP_WALK", "range": "2000 - 2004", "frames": 4, "desc": "Marche Cochon"},
        {"name": "PIGCOP_SHOOT", "range": "2030 - 2031", "frames": 2, "desc": "Tir Cochon"},
        {"name": "OCTABRAIN_FLY", "range": "1900 - 1904", "frames": 4, "desc": "Vol Octabrain"},
        {"name": "DUKE_WALK", "range": "1405 - 1408", "frames": 4, "desc": "Marche Duke"},
        {"name": "DUKE_VACA_WALK", "range": "1381 - 1384", "frames": 4, "desc": "Duke Caribbean Marche"},
        {"name": "BEACH_BABE_WALK", "range": "1505 - 1507", "frames": 3, "desc": "Marche Babe Caribbean"},
        {"name": "SWAN_BOAT", "range": "3587 - 3591", "frames": 5, "desc": "Pédalo Cygne"},
        {"name": "INNER_TUBE_BLUE", "range": "3596 - 3600", "frames": 5, "desc": "Bouée Bleue"},
        {"name": "INNER_TUBE_YELLOW", "range": "3601 - 3605", "frames": 5, "desc": "Bouée Jaune"},
    ]
    
    output = "# 📋 Guide de Référence des Animations\n\n"
    output += "Utilisez ces numéros pour vos sélections dans `ALL_SPRITES_COLLECTION`.\n\n"
    output += "| Nom de l'Animation | Plage d'Images (Tiles) | Nb Frames | Description |\n"
    output += "|---|---|---|---|\n"
    for c in catalog:
        output += f"| {c['name']} | **{c['range']}** | {c['frames']} | {c['desc']} |\n"
        
    with open(r"C:\androidProject\lastchance\guide_animations.md", 'w', encoding='utf-8') as f:
        f.write(output)
    print("Guide generated!")

get_final_catalog()
