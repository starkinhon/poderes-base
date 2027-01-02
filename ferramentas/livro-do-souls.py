# As artes da aba Souls: End no Livro das Almas do Souls: o fundo da página de cada um (a cena da ult dele, em pixel art)
# e a alma que gira em volta do boneco. Uso: python3 livro-do-souls.py <pasta textures/item do Souls>
import colorsys, glob, os, sys
import numpy as np
from PIL import Image, ImageFilter

AQUI = os.path.dirname(os.path.abspath(__file__))
TELAS = os.path.join(AQUI, '../souls-end/src/main/resources/assets/soulsend/textures/telas')
SAI = os.path.join(TELAS, 'livro')
os.makedirs(SAI, exist_ok=True)
# id, cena, meio do recorte (0 a 1), matiz, cor
SEIS = [('fim', 'fim_portais', .5, 128, .62), ('clarao', 'cla_v', .52, 212, .62), ('vanguarda', 'van_v', .42, 216, .24),
        ('mestre', 'mes_v', .5, 224, .72), ('trapaceiro', 'tra_v', .5, 152, .5), ('dama', 'dama_v', .47, 204, .5)]
# 13 x 13: 1 claro, 2 escuro
SINAIS = {
    'fim': ['......1......', '.....111.....', '....1...1....', '...1.....1...', '..1...1...1..', '.1...111...1.', '11..11.11..11', '.1...111...1.', '..1...1...1..', '...1.....1...', '....1...1....', '.....111.....', '......1......'],
    'clarao': ['.......1111..', '......1111...', '.....1111....', '....1111.....', '...1111......', '..111111111..', '.111111111...', '.....1111....', '....1111.....', '....111......', '...111.......', '...11........', '...1.........'],
    'vanguarda': ['11111.1.11111', '1...1.1.1...1', '1..11.1.11..1', '1.11..1..11.1', '1.1..111..1.1', '1.1.11111.1.1', '1.1..111..1.1', '1.11..1..11.1', '.1.1..1..1.1.', '.1..1.1.1..1.', '..1..111..1..', '...1..1..1...', '....11111....'],
    'mestre': ['....11111....', '..11.....11..', '.1.........1.', '.1...111...1.', '1...1...1...1', '1..1..1..1..1', '1..1..11.1..1', '1..1....1...1', '1...1.......1', '.1...1111...1', '.1.........1.', '..11.....11..', '....11111....'],
    'trapaceiro': ['.11.......11.', '1..1.....1..1', '1...1...1...1', '1....1.1....1', '1..1..1..1..1', '1.111...111.1', '1..1.....1..1', '1...........1', '.1..1...1..1.', '.1...111...1.', '..1.......1..', '...11...11...', '.....111.....'],
    'dama': ['......1......', '......1......', '......1......', '.1....1....1.', '..1..111..1..', '...1.111.1...', '1111111111111', '...1.111.1...', '..1..111..1..', '.1....1....1.', '......1......', '......1......', '......1......']}

def fundo(cena, meio):
    a = Image.open(f'{TELAS}/ce/{cena}.png').convert('RGB')
    w = a.height * 272 / 296
    x = max(0, min(a.width - w, a.width * meio - w / 2))
    a = a.resize((136, 148), Image.LANCZOS, (x, 0, x + w, a.height)).filter(ImageFilter.UnsharpMask(1, 90, 2))
    return a.quantize(40, Image.MEDIANCUT, dither=Image.NONE).convert('RGB').resize((272, 296), Image.NEAREST)

def cristal(pasta, qual, h, s):
    # o que todas as almas têm igual é o cristal; o desenho do meio de cada uma some na mediana
    todas = []
    for f in sorted(glob.glob(pasta + '/soul_*.png')):
        a = np.asarray(Image.open(f).convert('RGBA').resize((128, 128), 0), float)
        if 'insect' in f or 'inata' in f: continue
        m = a[..., 3] > 128
        l = a[..., :3] @ [.3, .59, .11]
        v = np.sort(l[m])
        todas.append(np.where(m, np.searchsorted(v, l) / len(v), np.nan))
    forma = np.nanmedian(np.stack(todas), 0)
    cheio = np.mean([~np.isnan(t) for t in todas], 0) > .5
    sai = np.zeros((128, 128, 4), np.uint8)
    tons = [(.10, .9), (.2, .9), (.33, .85), (.48, .8), (.64, .8), (.8, .85), (.94, .9)]
    for y in range(0, 128):
        for x in range(0, 128):
            if not cheio[y, x]: continue
            q = min(6, int((0 if np.isnan(forma[y, x]) else forma[y, x]) * 7))
            lz, k = tons[q]
            r = colorsys.hls_to_rgb(((h + (3 - q) * 3) % 360) / 360, lz, min(1, s * 1.35 * k))
            sai[y, x] = [*(int(c * 255) for c in r), 255]
    im = Image.fromarray(sai)
    ys, xs = np.nonzero(cheio)
    cx, cy = int(xs.mean()), int(ys.mean())
    claro = tuple(int(c * 255) for c in colorsys.hls_to_rgb(h / 360, .95, 1)) + (255,)
    escuro = tuple(int(c * 255) for c in colorsys.hls_to_rgb(h / 360, .07, .8)) + (255,)
    z = 3
    pts = [(j, i) for i, l in enumerate(SINAIS[qual]) for j, c in enumerate(l) if c == '1']
    for cor, bordas in ((escuro, [(-2, 0), (2, 0), (0, -2), (0, 2), (-2, -2), (2, 2), (2, -2), (-2, 2)]), (claro, [(0, 0)])):
        for dx, dy in bordas:
            for j, i in pts:
                im.paste(cor, (cx + (j - 6) * z + dx - 1, cy + (i - 6) * z + dy - 1, cx + (j - 6) * z + dx + 2, cy + (i - 6) * z + dy + 2))
    im.putalpha(Image.fromarray(np.where(cheio, 255, 0).astype(np.uint8)))
    return im

for q, cena, meio, h, s in SEIS:
    fundo(cena, meio).quantize(64).save(f'{SAI}/{q}.png', optimize=True)
    cristal(sys.argv[1], q, h, s).save(f'{SAI}/alma_{q}.png', optimize=True)
