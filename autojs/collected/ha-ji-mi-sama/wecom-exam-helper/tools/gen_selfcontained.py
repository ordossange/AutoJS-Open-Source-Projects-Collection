"""把精简题库内联进脚本，生成打包用 main.js
用法: python tools/gen_selfcontained.py [main_ui.js]
注意: 源文件若以 "ui"; 开头，BANK_INLINE 必须插在 "ui"; 之后（"ui"; 必须占第 1 行）
"""
import json, os, io, sys
sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8', errors='replace')

HERE = os.path.dirname(os.path.abspath(__file__))
BASE = os.path.normpath(os.path.join(HERE, '..', 'src'))
name = sys.argv[1] if len(sys.argv) > 1 else 'main_ui.js'
SRC = os.path.join(BASE, name)
BANK = os.path.join(BASE, 'bank.json')
OUT = os.path.join(BASE, 'main_full.js')

src = open(SRC, encoding='utf-8').read()
bank = json.load(open(BANK, encoding='utf-8'))

slim = {}
for k, v in bank.items():
    slim[k] = {'a': v.get('a', ''), 'at': v.get('at', []), 'b': v.get('b', ''), 'y': v.get('y', '')}
bank_txt = json.dumps(slim, ensure_ascii=False, separators=(',', ':'))

if src.lstrip().startswith('"ui";'):
    nl = src.index('\n')
    out = src[:nl + 1] + 'var BANK_INLINE = ' + bank_txt + ';\n' + src[nl + 1:]
else:
    out = 'var BANK_INLINE = ' + bank_txt + ';\n\n' + src

open(OUT, 'w', encoding='utf-8').write(out)

print('源:', name)
print('题数:', len(slim))
print('题库: %.1f KB' % (len(bank_txt.encode('utf-8')) / 1024))
print('脚本: %.1f KB' % (os.path.getsize(OUT) / 1024))
print('首行:', out.split('\n')[0][:60])
