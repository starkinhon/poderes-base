"""Um roteiro que usa cada golpe em cinco alvos e uma tabela de quantos levaram dano.

alvos.py roteiro <saida.txt> <x do primeiro lugar> <personagem...>
alvos.py tabela <log do servidor>
"""
import collections, re, sys
GOLPES = {'fim': '0 h0 8 1 2 10 3', 'clarao': '0 1 2 7 3', 'vanguarda': '0 1 2 7 3', 'mestre': '0 8 1 2 7 3', 'dama': '0 1 2 h2 10 3', 'trapaceiro': '0 1 2 7 9 3'}
TECLA = {0: 'ability_1', 1: 'ability_2', 2: 'ability_3', 3: 'ultimate', 7: 'ability_4'}
ALVOS = [(0, 4), (-2, 6), (2, 6), (0, 8), (0, 11)]
if sys.argv[1] == 'roteiro':
    t, x, l = 40, int(sys.argv[3]), ['5 time set 3000', '6 gamerule doDaylightCycle false', '7 gamerule doMobSpawning false', '8 gamerule sendCommandFeedback false', '9 difficulty easy', '10 poderes semrecarga true', '11 gamemode survival', '12 camera THIRD_PERSON_BACK']
    for q in sys.argv[4:]:
        l.append(f'{t} poderes escolher {q}'); t += 5
        for g in GOLPES[q].split():
            n = int(g.lstrip('h')); x += 160; baixo = n >= 8 and n < 12; k = 'key.poderes.' + TECLA[n - 8 if baixo else n]; segura = 45 if g[0] == 'h' else 3
            l += [f'{t} kill @e[type=husk]', f'{t} effect give @s instant_health 1 9', f'{t} spreadplayers {x} 0 0 1 false @s']; t += 30
            l += [f'{t} execute as @s at @s run tp @s ~ ~ ~ 0 0']; t += 2
            for i, (a, b) in enumerate(ALVOS):
                l.append(f'{t} execute at @s rotated 0 0 positioned ^{-a} ^ ^{b} positioned over motion_blocking_no_leaves run summon husk ~ ~ ~ {{Tags:["a{i}"],CustomName:\'"alvo{i}"\',PersistenceRequired:1b,Health:1000f,attributes:[{{id:"generic.max_health",base:1000}},{{id:"generic.movement_speed",base:0}},{{id:"generic.attack_damage",base:0}},{{id:"generic.follow_range",base:0}}]}}')
            t += 8
            l += [f'{t} execute at @s run tp @s ~ ~ ~ facing entity @e[tag=a0,limit=1,sort=nearest] eyes', f'{t} say GOLPE {q} {g}']; t += 3
            if baixo: l.append(f'{t - 1} tecla key.sneak')
            l += [f'{t} tecla {k}', f'{t + segura} solta {k}']
            if baixo: l.append(f'{t + segura + 1} solta key.sneak')
            l.append(f'{t + 26} foto {q}_{g}')
            t += 190 if n == 3 else 110
    l.append(f'{t} fim')
    open(sys.argv[2], 'w').write('\n'.join(l) + '\n'); print(t / 20, 's')
else:
    g, d, ordem = None, collections.defaultdict(lambda: collections.Counter()), []
    for s in open(sys.argv[2], errors='replace'):
        m = re.search(r'GOLPE (\S+ \S+)', s)
        if m: g = m[1]; ordem.append(g)
        m = re.search(r'\[DANO\] (\S+) levou ([\d.]+)(?:E\d+)? de (\S+)', s)
        if m and g: d[g][m[1]] += float(m[2])
    for g in ordem: print(f'{g:14}', ' '.join(f'{k}={v:.0f}' for k, v in sorted(d[g].items())) or '--')
