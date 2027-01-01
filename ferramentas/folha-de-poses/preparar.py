# Prepara a pasta de um golpe novo, com o exemplo pra editar:
#   python3 ferramentas/folha-de-poses/preparar.py <pasta> [skin.png 64x64, braço fino]
# Sem skin, o boneco sai cinza. A espada é uma lâmina lisa; outra arma: trocar lam.json (x y z u v nx ny nz por vértice).
import base64, json, os, shutil, struct, sys, zlib

AQUI = os.path.dirname(os.path.abspath(__file__))
if len(sys.argv) < 2:
    sys.exit('uso: preparar.py <pasta> [skin.png]')
pasta, skin = sys.argv[1], sys.argv[2] if len(sys.argv) > 2 else None
site = os.path.join(pasta, 'site')
if os.path.exists(os.path.join(site, 'combo.js')):
    sys.exit('ja existe um golpe em ' + site)
os.makedirs(site, exist_ok=True)
for f in ('index.html', 'rig.js', 'cena.js', 'pagina.js'):
    shutil.copy(os.path.join(AQUI, f), site)
for f in ('rig.js', 'conferir.js', 'exporta.js', 'folha_blender.py', 'monta.py'):
    shutil.copy(os.path.join(AQUI, f), pasta)
shutil.copy(os.path.join(AQUI, 'exemplo.js'), os.path.join(site, 'combo.js'))
with open(os.path.join(pasta, 'combo.js'), 'w') as f:
    f.write("module.exports = require('./site/combo.js');\n")


def png(arquivo, largura, altura, cor):
    linhas = b''.join(b'\0' + b''.join(bytes(cor(x, y)) for x in range(largura)) for y in range(altura))
    parte = lambda tipo, d: struct.pack('>I', len(d)) + tipo + d + struct.pack('>I', zlib.crc32(tipo + d))
    with open(arquivo, 'wb') as f:
        f.write(b'\x89PNG\r\n\x1a\n' + parte(b'IHDR', struct.pack('>IIBBBBB', largura, altura, 8, 6, 0, 0, 0))
                + parte(b'IDAT', zlib.compress(linhas)) + parte(b'IEND', b''))


def boneco(x, y):
    if y >= 32 and x < 48 and not (y >= 48 and 16 <= x):  # segunda camada vazia
        return 0, 0, 0, 0
    if y < 16:
        return (0, 0, 0, 0) if x >= 32 else (40, 46, 54, 255) if y == 12 and x in (10, 13) else (196, 202, 208, 255)
    return (92, 104, 118, 255) if (x + y) % 2 else (96, 108, 122, 255)


tex, lam_tex = os.path.join(pasta, 'skin.png'), os.path.join(pasta, 'lamTex.png')
if skin:
    shutil.copy(skin, tex)
else:
    png(tex, 64, 64, boneco)
png(lam_tex, 16, 16, lambda x, y: (206, 214, 222, 255))
# uma caixa fina no tamanho de uma espada
A, B = [-0.359, -0.15, -0.014], [0.624, 0.048, 0.014]
lam = []
for eixo in range(3):
    u, v = (eixo + 1) % 3, (eixo + 2) % 3
    for lado in (0, 1):
        for a, b in ((0, 0), (1, 0), (1, 1), (0, 0), (1, 1), (0, 1)):
            p, n = [0, 0, 0], [0, 0, 0]
            p[eixo], p[u], p[v], n[eixo] = (A, B)[lado][eixo], (A, B)[a][u], (A, B)[b][v], lado * 2 - 1
            lam += [*p, a, b, *n]
with open(os.path.join(pasta, 'lam.json'), 'w') as f:
    json.dump(lam, f)
url = lambda p: 'data:image/png;base64,' + base64.b64encode(open(p, 'rb').read()).decode()
with open(os.path.join(site, 'dados.js'), 'w') as f:
    f.write('const DADOS=' + json.dumps({'skin': url(tex), 'lamTex': url(lam_tex), 'lam': lam}, separators=(',', ':')) + ';\n')
print('pronto:', pasta)
