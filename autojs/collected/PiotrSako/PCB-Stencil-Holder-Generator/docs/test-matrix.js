// Macierz testowa trybu automatycznego.
// Użycie w konsoli przeglądarki na działającej aplikacji:
//   (await import('/docs/test-matrix.js')).run()
// Dla każdej płytki sprawdza 3 rozmiary szablonu i wypisuje dobrane wartości.
// Problem = błąd lub ostrzeżenie walidacji albo model z więcej niż jedną częścią.

import { autoParams } from '../js/auto.js';
import { initGeometry, validate, buildHolder } from '../js/geometry.js';
import { defaults } from '../js/params.js';

const BOARDS = [
  ['okrągła 20', { pcbShape: 'round', pcbD: 20 }],
  ['okrągła 25,4', { pcbShape: 'round', pcbD: 25.4 }],
  ['okrągła 32', { pcbShape: 'round', pcbD: 32 }],
  ['okrągła 45,76', { pcbShape: 'round', pcbD: 45.76 }],
  ['okrągła 60', { pcbShape: 'round', pcbD: 60 }],
  ['okrągła 100', { pcbShape: 'round', pcbD: 100 }],
  ['10×10', { pcbW: 10, pcbH: 10 }],
  ['20×20', { pcbW: 20, pcbH: 20 }],
  ['Arduino Nano', { pcbW: 43.18, pcbH: 17.78 }],
  ['Pi Pico', { pcbW: 51, pcbH: 21 }],
  ['ESP32 DevKit', { pcbW: 48.26, pcbH: 27.94 }],
  ['45,76×33,1', { pcbW: 45.76, pcbH: 33.1 }],
  ['50×50', { pcbW: 50, pcbH: 50 }],
  ['Pi Zero', { pcbW: 65, pcbH: 30 }],
  ['Arduino Uno', { pcbW: 68.58, pcbH: 53.34 }],
  ['Raspberry Pi', { pcbW: 85, pcbH: 56 }],
  ['100×100', { pcbW: 100, pcbH: 100 }],
  ['Eurocard', { pcbW: 160, pcbH: 100 }],
  ['wąska 100×15', { pcbW: 100, pcbH: 15 }],
];

const up10 = (x) => Math.ceil(x / 10) * 10;

export async function run() {
  await initGeometry();
  const rows = [];
  let problems = 0;

  for (const [name, board] of BOARDS) {
    const w = board.pcbShape === 'round' ? board.pcbD : board.pcbW;
    const h = board.pcbShape === 'round' ? board.pcbD : board.pcbH;
    const stencils = [
      [Math.ceil(w + 20), Math.ceil(h + 20)],                         // minimalny zalecany zapas
      [up10(w + 40), up10(h + 40)],                                   // typowy
      [Math.max(150, up10(w + 60)), Math.max(150, up10(h + 60))],     // duży
    ];
    for (const [sw, sh] of stencils) {
      const p = autoParams({ ...defaults(), pcbShape: 'rect', ...board, stencilW: sw, stencilH: sh });
      const { errors, warnings } = validate(p);
      const parts = errors.length ? 0 : buildHolder(p).parts;
      const issues = [...errors, ...warnings].map(([key]) => key);
      if (issues.length || parts !== 1) problems++;
      rows.push({
        płytka: name,
        szablon: `${sw}×${sh}`,
        podstawa: p.baseT,
        luz: p.clearance,
        półka: p.throughHole ? p.ledge : '–',
        palce: p.fingers ? `${p.fingerAxis} R${p.fingerR}` : '–',
        wycięcie: p.notch ? `R${p.notchR}` : '–',
        listwy: `${p.railW}/${p.railL}/${p.railH}`,
        części: parts,
        uwagi: issues.join(', '),
      });
    }
  }

  console.table(rows);
  console.log(`Problemy: ${problems}`);
  return problems;
}
