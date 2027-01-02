"""Traz das prévias aprovadas o que não é código: sons (mp3 pra ogg mono, que é o que o Minecraft põe no lugar certo), peles e runas.
uso: python3 traz.py <pasta com cla/s van/s mes/s tra/s dama/s fim/s> <pasta das runas .bin>"""
import base64, glob, json, os, subprocess, sys, tempfile
from concurrent.futures import ThreadPoolExecutor
de, runas = sys.argv[1], sys.argv[2]
aqui = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'src', 'main', 'resources', 'assets', 'soulsend')
PELE = {'cla': 'clarao', 'van': 'vanguarda', 'mes': 'mestre', 'tra': 'trapaceiro', 'dama': 'dama', 'fim': 'fim'}
indice, tarefas, tmp = {}, [], tempfile.mkdtemp()
for c, pele in PELE.items():
    som = os.path.join(de, c, 's', 'som')
    os.makedirs(os.path.join(aqui, 'sounds', c), exist_ok=True)
    todos = {}
    for f in glob.glob(som + '/*.mp3'): todos[os.path.basename(f)[:-4]] = f
    for f in glob.glob(som + '/*.json'):
        for n, b in json.load(open(f)).items():
            p = os.path.join(tmp, f'{c}_{n}.mp3'); open(p, 'wb').write(base64.b64decode(b)); todos[n] = p
    for n, f in sorted(todos.items()):
        # 80 blocos: dá pra ouvir a luta de longe, e some antes do outro lado do mapa
        indice[f'{c}.{n}'] = {'sounds': [{'name': f'soulsend:{c}/{n}', 'attenuation_distance': 80}]}
        tarefas.append((f, os.path.join(aqui, 'sounds', c, n + '.ogg')))
    os.makedirs(os.path.join(aqui, 'textures', 'entity'), exist_ok=True)
    open(os.path.join(aqui, 'textures', 'entity', pele + '.png'), 'wb').write(open(os.path.join(de, c, 's', pele + '.png'), 'rb').read())
def faz(t): subprocess.run(['ffmpeg', '-v', 'error', '-y', '-i', t[0], '-ac', '1', '-ar', '44100', '-c:a', 'libvorbis', '-q:a', '3', '-map_metadata', '-1', t[1]], check=True)
with ThreadPoolExecutor(4) as p: list(p.map(faz, tarefas))
json.dump(indice, open(os.path.join(aqui, 'sounds.json'), 'w'), indent=1, sort_keys=True)
os.makedirs(os.path.join(aqui, 'arte'), exist_ok=True)
for f in glob.glob(runas + '/*.bin'):
    n = os.path.basename(f)
    if n[0] in 'arl' and n[1:2] in '.0123456789': open(os.path.join(aqui, 'arte', n), 'wb').write(open(f, 'rb').read())
print(len(tarefas), 'sons')
