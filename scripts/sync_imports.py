import re
import os

RENAME_MAP = {
    'a': 'GameRenderer',
    'b': 'TextTyper',
    'c': 'Projectile',
    'd': 'Collectible',
    'e': 'InputManager',
    'f': 'Particle',
    'g': 'LeafParticle',
    'h': 'SoundManager',
    'i': 'Boss',
    'j': 'LightningBolt',
    'k': 'SaveManager',
    'l': 'GameEntity',
    'm': 'Boss4Xiaosage',
    'n': 'SmsSender',
    'o': 'Boss3BeeKing',
    'p': 'Boss2DarkMage',
    'q': 'Player',
    'r': 'Boss1Frog',
    's': 'Boss0Wolf',
    't': 'SmsTask',
    'u': 'Boss7ChickenClaw',
    'v': 'Boss6DesertKing',
    'w': 'Boss5DeepSea',
    'x': 'GameCanvas',
    'y': 'GameStrings',
    'z': 'TileMap',
    'aa': 'TitleScreen',
    'ab': 'Point',
    'ac': 'GameConfig',
}

base = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'java_layer', 'src', 'games', 'yang')

files = []
for root, dirs, fnames in os.walk(base):
    for fname in fnames:
        if fname.endswith('.java'):
            files.append(os.path.join(root, fname))

total_changes = 0

for fpath in sorted(files):
    with open(fpath, 'r', encoding='utf-8') as f:
        content = f.read()

    new_content = content
    file_changes = 0

    for old_name, new_name in RENAME_MAP.items():
        pattern = r'\bcom\.xy\.' + re.escape(old_name) + r'\b'
        matches = re.findall(pattern, new_content)
        if matches:
            new_content = re.sub(pattern, 'com.xy.' + new_name, new_content)
            file_changes += len(matches)

    if new_content != content:
        with open(fpath, 'w', encoding='utf-8') as f:
            f.write(new_content)
        print(f"[OK] {os.path.relpath(fpath, base)}  ({file_changes} 处 import 已更新)")
        total_changes += file_changes
    else:
        print(f"[SKIP] {os.path.relpath(fpath, base)}")

print(f"\n完成！共更新 {total_changes} 处 import 引用。")