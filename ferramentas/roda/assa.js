// assa as camadas da roda do TAB (golpes/roda.js) e os ícones dos golpes roubados nas cores do Fim
const { chromium } = require('playwright'), fs = require('fs'), path = require('path');
const S = '/tmp/fim/s/', FORA = process.argv[2], R = '/home/user/poderes-base/souls-end/src/main/resources/assets/soulsend/textures/';
(async () => {
  const b = await chromium.launch(), p = await b.newPage({ viewport: { width: 1280, height: 720 } });
  p.on('pageerror', e => console.log('ERRO', e.message));
  await p.setContent('<canvas id="runaCv"></canvas><div id="roda"></div>');
  await p.evaluate(() => { window.Fx = window.Fx || {}; });
  await p.addScriptTag({ path: '/tmp/roda/desenho.js' });
  let s = fs.readFileSync(S + 'golpes/roda.js', 'utf8').replace('return { abre(l, mira)', 'return { arte() { dp = 1; R = 240; pinta(); return arte; }, abre(l, mira)');
  await p.addScriptTag({ content: s });
  const uri = f => 'data:image/png;base64,' + fs.readFileSync(f).toString('base64');
  const fora = await p.evaluate(() => { const a = window.RunaRoda.arte(), o = {}; const g = (n, c) => o[n] = [c.toDataURL(), c.width, c.m || 0, c.l || 0]; g('aro', a.aro); g('estrela', a.estrela); g('dentro', a.dentro); a.kit.forEach((c, i) => g('kit' + i, c)); a.fumo.forEach((c, i) => g('fumo' + i, c)); return o; });
  const caras = {}; ['fim', 'clarao', 'mestre', 'vanguarda', 'dama', 'trapaceiro'].forEach(k => caras[k] = uri(R + 'entity/' + k + '.png'));
  Object.assign(fora, await p.evaluate(async C => { const o = {}; for (const k in C) { const i = new Image(); i.src = C[k]; await i.decode(); const c = document.createElement('canvas'); c.width = c.height = 156; const g = c.getContext('2d'), l = 128; g.beginPath(); g.arc(78, 78, l * .6, 0, 7); g.fillStyle = '#031006'; g.fill(); g.clip(); g.imageSmoothingEnabled = false; for (const s of [8, 40]) g.drawImage(i, s, 8, 8, 8, 78 - l * .52, 78 - l * .52, l * 1.04, l * 1.04); o['cara_' + k] = [c.toDataURL(), 156, 0, 128]; } return o; }, caras));
  for (const k in fora) { fs.writeFileSync(FORA + '/' + k + '.png', Buffer.from(fora[k][0].split(',')[1], 'base64')); console.log(k, ...fora[k].slice(1)); }
  const ic = R + 'telas/ic/';
  for (const f of fs.readdirSync(ic)) { const m = f.match(/^(cla|van|mes|tra|dama)_/); if (!m) continue;
    const d = await p.evaluate(async u => { const i = new Image(); i.src = u; await i.decode(); const c = document.createElement('canvas'); c.width = i.width; c.height = i.height; const g = c.getContext('2d'); g.drawImage(i, 0, 0); const D = g.getImageData(0, 0, c.width, c.height), a = D.data, ss = (a, b, x) => { x = Math.min(1, Math.max(0, (x - a) / (b - a))); return x * x * (3 - 2 * x); };
      for (let j = 0; j < a.length; j += 4) { const q = [a[j], a[j + 1], a[j + 2]].map(x => (x / 255) ** 2.2), M = Math.max(...q), n = Math.min(...q); if (M < 1e-5) continue; const s = (M - n) / M, k1 = ss(.03, .5, s), k2 = ss(.5, .97, s); [.80, 1.06, .64].forEach((x, i) => { x += ([.27, 1, .21][i] - x) * k1; x += ([.04, .92, .052][i] - x) * k2; a[j + i] = Math.min(255, 255 * (x * M * .92) ** (1 / 2.2)); }); }
      g.putImageData(D, 0, 0); return c.toDataURL(); }, uri(ic + f));
    fs.writeFileSync(ic + 'r' + f, Buffer.from(d.split(',')[1], 'base64')); }
  await b.close();
})();
