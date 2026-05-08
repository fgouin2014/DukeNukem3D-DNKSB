import os
import struct
import argparse
from PIL import Image

def extract_grp(grp_path, out_dir):
    print(f"Extracting GRP: {grp_path} -> {out_dir}")
    if not os.path.exists(out_dir): 
        os.makedirs(out_dir)
    
    with open(grp_path, 'rb') as f:
        header = f.read(12)
        
        # Check if it's actually a ZIP file (PKZIP signature)
        if header.startswith(b'PK\x03\x04'):
            print("Detected ZIP format (renamed to .grp)")
            import zipfile
            with zipfile.ZipFile(grp_path, 'r') as zip_ref:
                zip_ref.extractall(out_dir)
            print("  -> Extracted ZIP contents.")
            return True
            
        if header != b'KenSilverman':
            print("Invalid GRP header!")
            return False
            
        num_files = struct.unpack('<I', f.read(4))[0]
        files = []
        for _ in range(num_files):
            name = f.read(12).decode('ascii').strip('\x00')
            size = struct.unpack('<I', f.read(4))[0]
            files.append((name, size))
            
        for name, size in files:
            data = f.read(size)
            with open(os.path.join(out_dir, name), 'wb') as f_out: 
                f_out.write(data)
                
        print(f"  -> Extracted {num_files} files from GRP.")
        return True

def load_palette(pal_path):
    with open(pal_path, 'rb') as f:
        pal_data = f.read(768)
    palette = []
    for i in range(256):
        # Duke palette values are 0-63, shift to 0-255
        r = min(255, pal_data[i * 3    ] * 4)
        g = min(255, pal_data[i * 3 + 1] * 4)
        b = min(255, pal_data[i * 3 + 2] * 4)
        palette.extend([r, g, b])
    return palette

def extract_all_arts(grp_dir, out_dir):
    print(f"\nExtracting ARTs: {grp_dir} -> {out_dir}")
    if not os.path.exists(out_dir): 
        os.makedirs(out_dir)
        
    pal_path = os.path.join(grp_dir, "PALETTE.DAT")
    if not os.path.exists(pal_path):
        print("PALETTE.DAT not found in GRP, trying base DUKE3D palette...")
        pal_path = r"C:\androidProject\lastchance\CLEAN_EXTRACT\DUKE3D\GRP\PALETTE.DAT"
        if not os.path.exists(pal_path):
            print("Base PALETTE.DAT not found either!")
            return

    palette = load_palette(pal_path)
    
    art_files = sorted([f for f in os.listdir(grp_dir) if f.upper().startswith('TILES') and f.upper().endswith('.ART')])
    
    total_tiles_extracted = 0
    
    for art_file in art_files:
        art_path = os.path.join(grp_dir, art_file)
        with open(art_path, 'rb') as f:
            version = struct.unpack('<I', f.read(4))[0]
            num_tiles = struct.unpack('<I', f.read(4))[0]
            local_start = struct.unpack('<I', f.read(4))[0]
            local_end = struct.unpack('<I', f.read(4))[0]
            count = local_end - local_start + 1
            
            sizes_x = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            sizes_y = [struct.unpack('<H', f.read(2))[0] for _ in range(count)]
            
            # Skip animation data (4 bytes per tile)
            f.seek(4 * count, 1)
            
            extracted_in_file = 0
            for i in range(count):
                w, h = sizes_x[i], sizes_y[i]
                tile_idx = local_start + i
                
                if w <= 0 or h <= 0: 
                    continue
                    
                pixel_data = f.read(w * h)
                
                # Create RGBA image
                img = Image.new('RGBA', (w, h))
                pix = img.load()
                
                # Duke ART is stored column-major (x * h + y)
                for x in range(w):
                    for y in range(h):
                        idx = pixel_data[x * h + y]
                        if idx == 255:  # Transparent colour in Duke palette
                            pix[x, y] = (0, 0, 0, 0)
                        else:
                            r = palette[idx * 3]
                            g = palette[idx * 3 + 1]
                            b = palette[idx * 3 + 2]
                            pix[x, y] = (r, g, b, 255)
                            
                img.save(os.path.join(out_dir, f"tile_{tile_idx:04d}.png"))
                extracted_in_file += 1
                total_tiles_extracted += 1
                
        print(f"  -> {art_file}: Extracted {extracted_in_file} valid tiles.")
        
    print(f"\nCompleted! Total tiles extracted: {total_tiles_extracted}")

if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("--grp", required=True, help="Path to GRP file")
    parser.add_argument("--out_base", required=True, help="Output base directory")
    args = parser.parse_args()
    
    grp_out = os.path.join(args.out_base, "GRP")
    png_out = os.path.join(args.out_base, "PNG")
    
    if extract_grp(args.grp, grp_out):
        extract_all_arts(grp_out, png_out)
