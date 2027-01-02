#!/usr/bin/env node
/* O contador de efeito da prévia, e a comparação com o do jogo.
 * contagem.js lista <perfil/quem.json.ref...>              quantas peças a prévia tem no ar em cada instante (quem.golpe instante peças)
 * contagem.js compara <efeitos.csv> <perfil/quem.json.ref...>   o mesmo instante no jogo: o que bate e o que não bate
 * O boneco inimigo da prévia tem 12 peças e no "/soulsend cena" ele não existe: a diferença fixa do golpe é tirada e dita.
 * O .ref sai de perfil.js. No jogo, mostrar cada golpe com "/soulsend cena <quem> <golpe>" e -Pmede=<pasta>. */
const fs = require('fs'), path = require('path');
const [, , faz, ...resto] = process.argv, csv = faz === 'compara' ? resto.shift() : null, P = {};
for (const f of resto) for (const [k, v] of Object.entries(JSON.parse(fs.readFileSync(f, 'utf8')))) P[path.basename(f).split('.')[0] + '.' + k] = v.q.slice(0, (i => i < 0 ? 1e9 : i)(v.q.findIndex(([t], i) => i && t < v.q[i - 1][0]))).map(([t, q]) => [t, q[3].length]); // depois vêm os instantes de golpe cortado
if (faz === 'lista') for (const k in P) console.log(k, P[k].map(([t, n]) => t.toFixed(2) + ':' + n).join(' '));
else {
  const J = {}; for (const l of fs.readFileSync(csv, 'utf8').split('\n')) { const a = l.split(','); if (a.length > 6) (J[a[1]] ??= []).push({ t: +a[2], n: +a[3], d: +a[4], erro: +a[6], falta: a[7] }); }
  for (const k in J) { const p = P[k], j = J[k], semDesenho = j.filter(x => x.d < x.n), erro = j.filter(x => x.erro).length; let igual = 0, vistos = 0, fixa = 0; const dif = [], C = {};
    if (p) { for (const [t, n] of p) for (const x of j) if (Math.abs(x.t - t) < .06) C[n - x.n] = (C[n - x.n] || 0) + 1; fixa = +(Object.entries(C).sort((a, b) => b[1] - a[1])[0]?.[0] ?? 0); }
    if (p) for (const [t, n] of p) { const perto = j.filter(x => Math.abs(x.t - t) < .12); if (!perto.length) continue; vistos++; if (perto.some(x => x.n + fixa === n)) igual++; else dif.push(`${t.toFixed(2)}s prévia ${n} jogo ${perto[0].n + fixa}`); }
    console.log(`${k}: ${p ? `${igual} de ${vistos} instantes com o mesmo número de peças${fixa ? ` (fora ${fixa} do boneco)` : ''}` : 'sem prévia'}; ${j.length} quadros, ${semDesenho.length} com peça que não desenhou, ${erro} com erro da placa${dif.length ? '\n   ' + dif.slice(0, 5).join('; ') : ''}${semDesenho.length ? '\n   faltou: ' + [...new Set(semDesenho.flatMap(x => x.falta.split(' | ')))].filter(Boolean).slice(0, 4).join(' | ') : ''}`); }
}
