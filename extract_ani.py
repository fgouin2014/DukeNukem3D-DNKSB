import os

def extract_ani_frames(ani_path, output_dir):
    if not os.path.exists(output_dir):
        os.makedirs(output_dir)
    
    with open(ani_path, 'rb') as f:
        data = f.read()
    
    # Simple RIFF/ACON parser to find 'icon' chunks
    # This is a bit naive but often works for simple .ani files
    pos = 0
    count = 0
    while True:
        pos = data.find(b'icon', pos)
        if pos == -1:
            break
        
        # In ANI files, 'icon' is followed by the size (4 bytes) and then the icon data
        size = int.from_bytes(data[pos+4:pos+8], byteorder='little')
        icon_data = data[pos+8:pos+8+size]
        
        output_file = os.path.join(output_dir, f"frame_{count:03d}.ico")
        with open(output_file, 'wb') as f_out:
            f_out.write(icon_data)
        
        print(f"Extracted frame {count} ({size} bytes)")
        count += 1
        pos += 8 + size

ani_file = r"C:\androidProject\lastchance\Plus!\Themes\Duke3d\Spining Duke.ani"
output_folder = r"C:\androidProject\lastchance\extracted_ani"
extract_ani_frames(ani_file, output_folder)
