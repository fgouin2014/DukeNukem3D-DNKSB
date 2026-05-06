import os
import struct
import sys
import argparse

def extract_grp(grp_path, out_dir):
    if not os.path.exists(out_dir): os.makedirs(out_dir)
    with open(grp_path, 'rb') as f:
        header = f.read(12)
        if header != b'KenSilverman': return
        num_files = struct.unpack('<I', f.read(4))[0]
        files = []
        for _ in range(num_files):
            name = f.read(12).decode('ascii').strip('\x00')
            size = struct.unpack('<I', f.read(4))[0]
            files.append((name, size))
        for name, size in files:
            data = f.read(size)
            with open(os.path.join(out_dir, name), 'wb') as f_out: f_out.write(data)
        print(f"Extracted {num_files} files to {out_dir}")

if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("--src", help="Path to GRP file")
    parser.add_argument("--out", help="Output directory")
    args = parser.parse_args()
    
    src = args.src or r"C:\androidProject\lastchance\duke3d.grp"
    out = args.out or r"C:\androidProject\lastchance\grp_extracted"
    extract_grp(src, out)
