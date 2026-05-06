"""
build_penthouse_assets.py
Génère les spritesheets et prépare les sons du mod Penthouse Paradise.
"""
import os, struct, shutil, wave
from PIL import Image

SRC_DIR   = r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted_sprites"
SND_DIR   = r"C:\androidProject\lastchance\Duke_Penthouse_Paradise\extracted"
SS_DIR    = r"C:\androidProject\lastchance\SPRITE_SHEETS"
ANIM_DIR  = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\assets\animations"
RAW_DIR   = r"C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\raw"
PREFIX    = "penthous"

for d in [SS_DIR, ANIM_DIR, RAW_DIR]:
    os.makedirs(d, exist_ok=True)

# ── 1. ANIMATIONS ────────────────────────────────────────────────────────────
ANIM_RANGES = [
    (3585, 3590),
    (3591, 3596),
    (3630, 3637),
    (3640, 3647),
    (3650, 3659),   # 3650-3959 corrigé → 3650-3659
    (3660, 3665),
    (3670, 3677),
]

def load_tile(tile_id):
    path = os.path.join(SRC_DIR, f"tile_{tile_id:04d}.png")
    if os.path.exists(path):
        img = Image.open(path).convert("RGBA")
        return img if img.getbbox() else None
    return None

def make_spritesheet(name, tile_ids):
    frames = []
    for tid in tile_ids:
        img = load_tile(tid)
        if img:
            frames.append(img)
        else:
            print(f"  [SKIP] tile_{tid:04d} manquante/vide")
    if not frames:
        print(f"  [ERREUR] Aucune frame pour {name}")
        return False

    # Damier de fond transparent : pas de fond, RGBA pur
    max_w = max(f.width  for f in frames)
    max_h = max(f.height for f in frames)

    sheet = Image.new("RGBA", (max_w * len(frames), max_h), (0, 0, 0, 0))
    for i, frame in enumerate(frames):
        off_x = (max_w - frame.width)  // 2
        off_y = (max_h - frame.height) // 2
        sheet.paste(frame, (i * max_w + off_x, off_y), frame)

    import json
    meta = {
        "name": name,
        "frame_count": len(frames),
        "frame_width": max_w,
        "frame_height": max_h,
        "total_width": max_w * len(frames),
        "total_height": max_h
    }
    for out_dir in [SS_DIR, ANIM_DIR]:
        sheet.save(os.path.join(out_dir, f"{name}.png"))
        with open(os.path.join(out_dir, f"{name}.json"), "w") as f:
            json.dump(meta, f, indent=4)
    print(f"  [OK] {name}  ({len(frames)} frames, {max_w}x{max_h})")
    return True

print("=== SPRITESHEETS ===")
for start, end in ANIM_RANGES:
    name = f"{PREFIX}_{start}_{end}"
    tile_ids = list(range(start, end + 1))
    make_spritesheet(name, tile_ids)

# ── 2. TILES STATIQUES ───────────────────────────────────────────────────────
STATIC_TILES = list(range(3600, 3613)) + [3693]

print("\n=== TILES STATIQUES ===")
for tid in STATIC_TILES:
    img = load_tile(tid)
    if img:
        name = f"{PREFIX}_{tid}"
        for out_dir in [SS_DIR, ANIM_DIR]:
            img.save(os.path.join(out_dir, f"{name}.png"))
            import json
            meta = {
                "name": name,
                "frame_count": 1,
                "frame_width": img.width,
                "frame_height": img.height,
                "total_width": img.width,
                "total_height": img.height
            }
            with open(os.path.join(out_dir, f"{name}.json"), "w") as f:
                json.dump(meta, f, indent=4)
        print(f"  [OK] {name}  ({img.width}x{img.height})")
    else:
        print(f"  [SKIP] tile_{tid:04d} absente")

# ── 3. SONS ──────────────────────────────────────────────────────────────────
print("\n=== SONS ===")

def voc_to_wav(voc_path, wav_path):
    """Convertisseur VOC->WAV minimal (blocs type 0x01)."""
    with open(voc_path, "rb") as f:
        header = f.read(26)
        # Magic is 20 bytes: 'Creative Voice File\x1a'
        assert header[:20] == b"Creative Voice File\x1a", "Pas un fichier VOC valide"
        data_offset = struct.unpack("<H", header[20:22])[0]
        f.seek(data_offset)
        pcm_data = bytearray()
        sample_rate = 8000
        while True:
            btype = f.read(1)
            if not btype or btype[0] == 0:
                break
            size_bytes = f.read(3)
            size = struct.unpack("<I", size_bytes + b'\x00')[0]
            if btype[0] == 1:       # Sound data block
                sr_byte = f.read(1)[0]
                _codec  = f.read(1)[0]
                sample_rate = 1000000 // (256 - sr_byte)
                pcm_data += f.read(size - 2)
            else:
                f.read(size)
    # Write WAV (8-bit unsigned PCM)
    with wave.open(wav_path, "w") as wf:
        wf.setnchannels(1)
        wf.setsampwidth(1)
        wf.setframerate(sample_rate)
        wf.writeframes(bytes(pcm_data))

SOUNDS = {
    "needle.wav"    : "pent_needle1",
    "needle2.wav"   : "pent_needle2",
    "sweet04a.voc"  : "pent_sweet04a",
    "sweet05a.voc"  : "pent_sweet05a",
    "sweet16a.voc"  : "pent_sweet16a",
    "Sbell1a.voc"   : "pent_sbell1a",
    "Vacatn01.voc"  : "pent_vacatn01",
    "Wave1a.voc"    : "pent_wave1a",
}

for src_name, dst_name in SOUNDS.items():
    src = os.path.join(SND_DIR, src_name)
    if not os.path.exists(src):
        print(f"  [SKIP] {src_name} introuvable")
        continue
    if src_name.lower().endswith(".wav"):
        dst = os.path.join(RAW_DIR, f"{dst_name}.wav")
        shutil.copy2(src, dst)
        print(f"  [OK] {src_name} -> {dst_name}.wav (copie directe)")
    else:
        dst = os.path.join(RAW_DIR, f"{dst_name}.wav")
        try:
            voc_to_wav(src, dst)
            print(f"  [OK] {src_name} -> {dst_name}.wav (VOC->WAV)")
        except Exception as e:
            print(f"  [ERR] {src_name}: {e}")

print("\nTerminé.")
