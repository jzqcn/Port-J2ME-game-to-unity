import re
import os
import sys

def convert_unicode_in_file(filepath):
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()

    def replace_unicode(match):
        hex_str = match.group(1)
        return chr(int(hex_str, 16))

    new_content = re.sub(r'\\u([0-9a-fA-F]{4})', replace_unicode, content)

    if new_content != content:
        with open(filepath, 'w', encoding='utf-8') as f:
            f.write(new_content)
        count = len(re.findall(r'\\u[0-9a-fA-F]{4}', content))
        print(f"[OK] {filepath}  ({count} 处已转换)")
    else:
        print(f"[SKIP] {filepath}  (无需转换)")

base = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'java_layer', 'src', 'games', 'yang')

files = []
for root, dirs, fnames in os.walk(base):
    for fname in fnames:
        if fname.endswith('.java'):
            files.append(os.path.join(root, fname))

for fpath in sorted(files):
    convert_unicode_in_file(fpath)