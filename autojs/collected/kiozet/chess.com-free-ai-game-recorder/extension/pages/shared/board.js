/* Общая доска (ES-модуль): отрисовка позиции, подсветки, точки ходов, стрелки. Используется страницами повтора и тренировки.
 * Всё строится через DOM API и textContent — без innerHTML. */
export const GLYPH = { w: { k: '♔', q: '♕', r: '♖', b: '♗', n: '♘', p: '♙' }, b: { k: '♚', q: '♛', r: '♜', b: '♝', n: '♞', p: '♟' } };
const SVG_NS = 'http://www.w3.org/2000/svg';

function div(cls, text) {
  const d = document.createElement('div');
  if (cls) d.className = cls;
  if (text != null) d.textContent = text;
  return d;
}
function span(cls, text) {
  const s = document.createElement('span');
  s.className = cls;
  if (text != null) s.textContent = text;
  return s;
}

/** Рисует позицию в контейнере `board`.
 * o: {Chess, fen, orient: 'white'|'black', last: {from,to}|null, selected: 'e2'|null, hint: 'e2'|null, onSquare(name)}. */
export function renderBoard(board, o) {
  const g = new o.Chess(o.fen);
  const rows = g.board();
  const targets = new Map();
  if (o.selected) for (const m of g.moves({ square: o.selected, verbose: true })) targets.set(m.to, !!m.captured || m.flags.includes('e'));
  const w = o.orient !== 'black';
  board.textContent = '';
  for (let row = 0; row < 8; row++) {
    for (let col = 0; col < 8; col++) {
      const file = w ? col : 7 - col, rIdx = w ? row : 7 - row;
      const name = 'abcdefgh'[file] + (8 - rIdx);
      const cell = rows[rIdx][file];
      const cls = ['sq', (file + rIdx) % 2 === 0 ? 'l' : 'd'];
      if (o.last && (o.last.from === name || o.last.to === name)) cls.push('last');
      if (o.selected === name) cls.push('sel');
      if (o.hint === name) cls.push('hint');
      const d = div(cls.join(' '));
      d.dataset.sq = name;
      if (col === 0) d.append(span('co rank', String(8 - rIdx)));
      if (row === 7) d.append(span('co file', 'abcdefgh'[file]));
      if (cell) d.append(span('pc ' + cell.color, GLYPH[cell.color][cell.type] + (cell.type === 'p' ? '︎' : '')));
      if (targets.has(name)) d.append(span('dot' + (targets.get(name) ? ' cap' : '')));
      if (o.onSquare) d.addEventListener('click', () => o.onSquare(name));
      board.append(d);
    }
  }
}

/** Центр клетки в координатах viewBox 0..8. */
export function sqCenter(sq, orient) {
  const f = sq.charCodeAt(0) - 97, r = +sq[1] - 1;
  const w = orient !== 'black';
  return [(w ? f : 7 - f) + 0.5, (w ? 7 - r : r) + 0.5];
}

/** Стрелки [{from, to, color}] в svg (цвет — CSS-переменная --c-<color>). */
export function drawArrows(svg, list, orient) {
  svg.textContent = '';
  for (const a of list) {
    const [x1, y1] = sqCenter(a.from, orient), [x2, y2] = sqCenter(a.to, orient);
    const dx = x2 - x1, dy = y2 - y1, len = Math.hypot(dx, dy);
    const ux = dx / len, uy = dy / len, head = 0.38, hw = 0.2;
    const bx = x2 - ux * head, by = y2 - uy * head;
    const color = `var(--c-${a.color})`;
    const line = document.createElementNS(SVG_NS, 'line');
    for (const [k, v] of Object.entries({ x1: x1 + ux * 0.15, y1: y1 + uy * 0.15, x2: bx, y2: by, 'stroke-width': 0.14, 'stroke-linecap': 'round', opacity: a.opacity || 0.85 })) line.setAttribute(k, v);
    line.style.stroke = color;
    const poly = document.createElementNS(SVG_NS, 'polygon');
    poly.setAttribute('points', `${x2},${y2} ${bx - uy * hw},${by + ux * hw} ${bx + uy * hw},${by - ux * hw}`);
    poly.setAttribute('opacity', a.opacity || 0.85);
    poly.style.fill = color;
    svg.append(line, poly);
  }
}
