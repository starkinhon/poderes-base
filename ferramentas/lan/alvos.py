"""Um roteiro que usa cada golpe em cinco alvos e uma tabela de quantos levaram dano.

alvos.py roteiro <saida.txt> <x do primeiro lugar> <personagem...>
alvos.py bots <saida.txt> <x do primeiro lugar>      o mesmo, mas só com o servidor: os seis ao mesmo tempo, cada um no seu canto (-Pbots=<saida>)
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
elif sys.argv[1] == 'bots':
    l, ate = ['20 gamerule doMobSpawning false', '20 gamerule sendCommandFeedback false', '20 difficulty easy', '20 time set 3000', '20 gamerule doDaylightCycle false'], 0
    for c, (q, gs) in enumerate(GOLPES.items()):
        b, x, t = q.capitalize(), int(sys.argv[3]) + c * 2500, 120 + c * 9
        l += [f'{30 + c * 4} bot entra {b} {q}', f'{70 + c} bot manda {b} poderes semrecarga true']
        for g in gs.split():
            n = int(g.lstrip('h')); x += 160; eu = f'bot manda {b} execute as @s at @s'
            l += [f'{t} kill @e[type=husk,tag={q}]', f'{t} bot vida {b} 100', f'{t} bot manda {b} spreadplayers {x} 0 0 1 false @s', f'{t + 30} {eu} run tp @s ~ ~ ~ 0 0']
            for i, (a, z) in enumerate(ALVOS):
                l.append(f'{t + 32} {eu} rotated 0 0 positioned ^{-a} ^ ^{z} positioned over motion_blocking_no_leaves run summon husk ~ ~ ~ {{Tags:["{q}","{q}{i}"],CustomName:\'"{q}{i}"\',PersistenceRequired:1b,Health:1000f,attributes:[{{id:"generic.max_health",base:1000}},{{id:"generic.movement_speed",base:0}},{{id:"generic.attack_damage",base:0}},{{id:"generic.follow_range",base:0}}]}}')
            l += [f'{t + 40} {eu} run tp @s ~ ~ ~ facing entity @e[tag={q}0,limit=1,sort=nearest] eyes', f'{t + 41} say GOLPE {q} {g}', f'{t + 43} bot usa {b} {n} {45 if g[0] == "h" else 3}']
            # o Clarão mira de novo lá de cima
            if g == '2' and q == 'clarao': l += [f'{t + k} {eu} run tp @s ~ ~ ~ facing entity @e[tag={q}0,limit=1,sort=nearest] feet' for k in (85, 95, 103, 107)]
            t += 620 if n == 3 and q == 'fim' else 320 if n == 3 else 200
        ate = max(ate, t)
    l += ['115 tick rate 60', f'{ate} stop']
    open(sys.argv[2], 'w').write('\n'.join(sorted(l, key=lambda k: int(k.split()[0]))) + '\n'); print(ate, 'ticks')
else:
    vez, g, d, ordem = {}, None, collections.defaultdict(lambda: collections.Counter()), []
    for s in open(sys.argv[2], errors='replace'):
        m = re.search(r'GOLPE (\S+ \S+)', s)
        if m: g = m[1]; ordem.append(g); vez[g.split()[0]] = g
        m = re.search(r'\[DANO\] (\S+) levou ([\d.]+)(?:E\d+)? de (\S+)', s)
        # só o que veio de um golpe; com os seis juntos, o nome do alvo diz de quem é
        if m and g and m[3] == 'player': d[vez.get(re.sub(r'\d+$', '', m[1]), g)][m[1]] += float(m[2])
    for g in ordem: print(f'{g:14}', ' '.join(f'{k}={v:.0f}' for k, v in sorted(d[g].items())) or '--')
