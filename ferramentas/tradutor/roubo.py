#!/usr/bin/env python3
"""Os kits que o Fim rouba viram sites de mentira, um por dono, pro tradutor ler como se fossem mais um personagem.
Cada um é a página aprovada do roubo (fim/s/roubo/<dono>), com os arquivos separados de novo.
uso: roubo.py <pasta com cla/s fim/s ...>   escreve em <pasta>/rcla/s, <pasta>/rvan/s..."""
import json, os, re, sys

RAIZ = sys.argv[1]
AQUI = os.path.dirname(os.path.abspath(__file__))
FIM = f'{RAIZ}/fim/s/'
KITS = {
    'cla': ('clarao', 'golpes/poeira golpes/glsl golpes/pecas poses golpes/forma golpes/z golpes/x golpes/c golpes/v golpes/b'),
    'van': ('vanguarda', 'golpes/poeira golpes/glsl golpes/pecas poses golpes/z golpes/x golpes/c luta luta_corre luta_v golpes/v luta_b poses_b golpes/b'),
    'tra': ('trapaceiro', 'golpes/glsl golpes/pecas poses golpes/z golpes/x golpes/c golpes/v golpes/b'),
    'dama': ('dama-astral', 'golpes/poeira golpes/glsl golpes/pecas golpes/vidro golpes/dama poses golpes/z golpes/x golpes/duelo golpes/x2 golpes/c golpes/c2 golpes/c3 golpes/v'),
    'mes': ('mestre-estirado', 'golpes/poeira golpes/glsl golpes/pecas golpes/corpo poses golpes/z golpes/x golpes/c golpes/v golpes/b'),
}
le = lambda f: open(f, encoding='utf8').read().replace('\r', '')


def um(s, a, b):
    if s.count(a) != 1:
        raise SystemExit(f'troca: achei {s.count(a)} de {a[:90]!r}')
    return s.replace(a, b)


CORES = le(FIM + 'roubo/cores.js')
for k, (dono, lista) in KITS.items():
    O, D = f'{FIM}roubo/{dono}/', f'{RAIZ}/r{k}/s/'
    cfg = json.loads(re.search(r'window\.ROUBO=(\{.*?\})</script>', le(O + 'index.html')).group(1))
    for g in cfg.get('golpes', {}).values():
        g.pop('nota', None)
    os.makedirs(D + 'golpes', exist_ok=True)
    os.makedirs(D + 'deles', exist_ok=True)
    poe = lambda f, s: open(D + f, 'w', encoding='utf8').write(s)
    mundo, fx = le(O + 'base.js').split('\n;\n')
    # a troca de cor de roubo/cores.js entra dentro do próprio Fx: todo material e todo céu passam por ela
    cor = CORES[CORES.index('const COR = `'):CORES.index("const mat0 = ")]
    cor = re.sub(r'\$\{\(K\.ceuK \?\? 1\)\.toFixed\(2\)\}', f"{cfg.get('ceuK', 1):.2f}", cor)
    cor = um(cor, "f.includes('uCena')) return f;", "f.includes('uCena') || f.includes('vec3 gCena')) return f;")
    cor = um(cor, 'const NOSSOS = new Set([Fx.MUNDO_F, Fx.GENTE_F, Fx.MATO_F, Fx.BLOCO_F]), vezes', 'const vezes')
    cor = um(cor, 'NOSSOS.has(f)', '[MUNDO_F, GENTE_F, MATO_F, BLOCO_F].includes(f)')
    js = CORES[CORES.index('const ss = (a, b, x)'):CORES.index('})();')].replace('window.fimcor = ', 'const fimcor = ').replace('const ss = ', 'const degrau = ').replace(' ss(', ' degrau(')
    fx = um(fx, 'const mat = (o) => ', cor + js + 'const mat = (o) => ')
    fx = um(fx, '...firme(o), uniforms', '...firme({ ...o, fragmentShader: veste(o.fragmentShader) }), uniforms')
    fx = um(fx, "const ceu = (corpo, decl = '') => ", "const ceu = (corpo, decl = '') => ceuDele(corpo, decl + COR).replace('s=mix(s,f*mix(', 's=mix(s,fimceu(f)*mix(');\nconst ceuDele = (corpo, decl) => ")
    fx = um(fx, 'uRaiN: { value: 0 },', f"uRaiN: {{ value: 0 }}, uMist: {{ value: 1 }}, uRnC: {{ value: Array.from({{ length: 12 }}, () => new T.Vector4()) }}, uRnD: {{ value: Array.from({{ length: 12 }}, () => new T.Vector4()) }}, uRnN: {{ value: 0 }}, uSegunda: {{ value: {cfg.get('segunda', .5)} }},")
    fx = um(fx, 'root.Fx = { ', 'root.Fx = { FIMCOR: COR, fimcor, ')
    palco = le(O + 'palco.js')
    palco = um(palco, 'P.clarao = (c, forca, vida, tk) => { ', 'P.clarao = (c0, forca, vida, tk) => { let c = Fx.fimcor(c0); ')
    palco = um(palco, 'P.quadros = (seq, c, tk) => { ', 'P.quadros = (seq, c0, tk) => { const c = Fx.fimcor(c0); ')
    palco = um(palco, 'P.vinheta = (c, a) => pSa.uniforms.uVin.value.set(...c, a);', 'P.vinheta = (c, a) => pSa.uniforms.uVin.value.set(...Fx.fimcor(c), a);')
    # o que o palco da prévia já chamava sozinho, no jogo é o gancho que chama
    palco = palco.replace(' await Mistica.monta(P, n);', '').replace(' Mistica.quadro(t, e, P, G); Fim.luz(U);', '').replace(' Fim.todas.length = 0; G.quadro', ' G.quadro')
    partes, nomes = le(O + 'kit.js').split('\n;\n'), lista.split()
    if len(partes) != len(nomes):
        raise SystemExit(f'{k}: {len(partes)} pedaços pra {len(nomes)} nomes')
    poe('mundo.js', mundo), poe('fx.js', fx), poe('palco.js', palco)
    for n, s in zip(nomes, partes):
        if n == 'golpes/dama':
            s = um(s, 'this.m.visible = false; return;', 'this.m.visible = false; if (this.m) return;')
        poe(n + '.js', s)
    for f in 'rig comum cena clipes'.split():
        poe(f + '.js', le(f'{FIM}{f}.js'))
    for f in 'desenho glsl fim mistica pretos'.split():
        poe(f'deles/{f}.js', le(f'{FIM}golpes/{f}.js'))
    ef = le(FIM + 'roubo/efeitos.js')
    if not any(isinstance(e[1], list) for t in cfg.get('golpes', {}).values() for e in t.get('efeitos', [])):
        ef = um(ef, 'if (Array.isArray(o)) return v(...o); ', '')  # aqui todo lugar é pelo nome
    poe('deles/efeitos.js', ef)
    ordem = 'rig comum cena mundo fx palco deles/desenho deles/glsl deles/fim deles/mistica deles/pretos'.split() + nomes + ['deles/efeitos']
    poe('index.html', '\n'.join(f'<script src="{f}.js"></script>' for f in ordem))
    # roubo/tempero.js: as runas e a ferrugem do Fim em cada golpe, o escuro dele, e o corpo dele
    golpes = {g: {x: v for x, v in t.items() if x not in ('nome', 'tecla')} for g, t in cfg.get('golpes', {}).items()}
    gancho = f'''// Gerado por roubo.py: o que a página do roubo faz em volta de cada golpe de {cfg['nome']} na mão do Fim.
const {{ su }} = P, FLA = {cfg.get('fla', 0)}, DELE = {json.dumps(golpes, ensure_ascii=False)};
Ganchos.monta = g => {{ const t = DELE[g.id] || {{}}; g.skin = 'fim'; if (t.junta) g.junta = t.junta; if (t.larga != null) g.larga = t.larga; if (t.semCorpo) g.semCorpo = x => x >= t.semCorpo[0] && x < t.semCorpo[1]; if (t.acende) g.acende = t.acende;
  const q0 = g._q || g.quadro; g._q = q0; g.quadro = q0; const Te = t.efeitos ? new Tempero(P, g, t.efeitos) : null, no = t.ceu ?? .78;
  g.quadro = (tt, e, P_) => {{ const r = q0.call(g, tt, e, P_), U = P_.U, d = U.uDes.value; Fim.lugar(U); U.uDes.value = d; const am = su(tt / .7) * (1 - su((tt - g.FIM + .9) / .9)) * (e.corta ?? 1); U.uDark.value = Math.max(U.uDark.value, no * am); if (FLA && g.ceuU && g.ceuU.uFla) {{ const x = g.ceuU.uFla.value; x.x = Math.max(x.x, no * 1.15 * am); }} if (Te) Te.em(tt, e, P_); return r; }};
  Mistica.monta(P, g); }};
Ganchos.antes = () => {{ Fim.todas.length = 0; }};
const larga = (t, n) => {{ const s = THREE.par('solta', 1e9); if (s > 1e8) return; if (!n._corpo) n._corpo = n.semCorpo || (() => false); n.semCorpo = x => x >= s + .1 || n._corpo(x); }};
Ganchos.depois = (t, e, n) => {{ larga(t, n); Mistica.quadro(t, e, P, n); Fim.luz(P.U); }};
'''
    open(f'{AQUI}/ganchos/r{k}.js', 'w', encoding='utf8').write(gancho)
    print('r' + k, 'ok')
