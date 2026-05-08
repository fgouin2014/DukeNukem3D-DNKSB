import os
import struct
import sys

# Simple GRP extractor
def extract_grp(grp_path, out_dir):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    with open(grp_path, 'rb') as f:
        header = f.read(12)
        if header[:12] != b'KenSilverman':
            print("Not a valid GRP file")
            return
        num_files = struct.unpack('<I', f.read(4))[0]
        files = []
        for _ in range(num_files):
            name = f.read(12).decode('ascii').strip('\x00')
            size = struct.unpack('<I', f.read(4))[0]
            files.append((name, size))
        
        for name, size in files:
            print(f"Extracting {name} ({size} bytes)...")
            data = f.read(size)
            with open(os.path.join(out_dir, name), 'wb') as out:
                out.write(data)

# Since I don't have a built-in ART to PNG converter for this specific isolation,
# I will use the existing extraction logic but targeted strictly to this folder.

GRP_FILE = r"C:\androidProject\lastchance\VACATION.GRP"
OUT_DIR = r"C:\androidProject\lastchance\EXTRACT_VACATION_CLEAN"

if os.path.exists(GRP_FILE):
    extract_grp(GRP_FILE, OUT_DIR)
    print("\nExtraction GRP terminée dans EXTRACT_VACATION_CLEAN.")
else:
    print(f"Erreur: {GRP_FILE} introuvable.")
