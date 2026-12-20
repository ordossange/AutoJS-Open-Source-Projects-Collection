import { cloneWithStyles } from './clone.js';

const HOST_ID = 'pinstick-host';
const CHROME_CSS = `
  :host { all: initial; }
  * { box-sizing: border-box; }
  .panel {
    position: fixed;
    z-index: 2147483646;
    background: #0d1512;
    border: 1px solid #2e4a40;
    border-radius: 10px;
    box-shadow: 0 12px 32px rgba(0,0,0,.45);
    overflow: hidden;
    font-family: ui-sans-serif, system-ui, -apple-system, sans-serif;
    color: #e8f2ee;
    min-width: 120px;
    max-width: 96vw;
    resize: both;
    display: flex;
    flex-direction: column;
    opacity: 1;
    transition: opacity .15s ease, box-shadow .15s ease;
  }
  .panel.dragging { cursor: grabbing; user-select: none; }
  .header {
    display: flex;
    align-items: center;
    gap: 8px;
    padding: 6px 8px;
    background: #12201b;
    border-bottom: 1px solid #2e4a40;
    cursor: grab;
    user-select: none;
    flex: none;
  }
  .title {
    flex: 1;
    font-size: 11px;
    letter-spacing: .04em;
    text-transform: uppercase;
    color: #7fd4b8;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    font-family: ui-monospace, SFMono-Regular, Menlo, monospace;
  }
  .btn {
    all: unset;
    cursor: pointer;
    width: 20px; height: 20px;
    display: inline-flex;
    align-items: center;
    justify-content: center;
    border-radius: 5px;
    font-size: 12px;
    line-height: 1;
    color: #9fbcb1;
  }
  .btn:hover { background: #1d332b; color: #fff; }
  .body {
    padding: 10px;
    overflow: auto;
    flex: 1;
    min-height: 0;
  }
  .body > :first-child { margin: 0 !important; }
  .ghost { opacity: .35; }
  .resize-hint {
    position: absolute; right: 3px; bottom: 3px;
    width: 12px; height: 12px;
    cursor: nwse-resize;
  }
`;

let seq = 0;

export function createPanel(sourceEl, options = {}) {
  const id = `pin-${++seq}`;
  const title = options.title || guessTitle(sourceEl);
  const scale = options.scale ?? 1;

  const host = document.createElement('div');
  host.id = `${HOST_ID}-${id}`;
  host.dataset.pinstickHost = id;
  const shadow = host.attachShadow({ mode: 'open' });
  const style = document.createElement('style');
  style.textContent = CHROME_CSS;
  shadow.appendChild(style);

  const panel = document.createElement('div');
  panel.className = 'panel';
  panel.style.width = `${options.width ?? Math.min(720, sourceEl.getBoundingClientRect().width + 20)}px`;
  panel.style.maxHeight = options.maxHeight ? `${options.maxHeight}px` : '80vh';

  const header = document.createElement('div');
  header.className = 'header';
  const titleEl = document.createElement('span');
  titleEl.className = 'title';
  titleEl.textContent = title;
  const minBtn = el('button', 'btn', '–');
  minBtn.title = 'Minimize';
  const closeBtn = el('button', 'btn', '✕');
  closeBtn.title = 'Unpin';
  header.append(titleEl, minBtn, closeBtn);

  const body = document.createElement('div');
  body.className = 'body';
  const content = cloneWithStyles(sourceEl);
  if (scale !== 1) {
    content.style.transformOrigin = 'top left';
    content.style.transform = `scale(${scale})`;
    body.style.width = `${100 / scale}%`;
  }
  body.appendChild(content);

  panel.append(header, body);
  shadow.appendChild(panel);

  place(panel, options.position);

  // --- interactions -------------------------------------------------
  makeDraggable(panel, header);
  minBtn.addEventListener('click', () => toggleMinimize(panel, body));
  closeBtn.addEventListener('click', () => host.remove());
  header.addEventListener('dblclick', () => toggleMinimize(panel, body));

  return {
    id,
    host,
    panel,
    close: () => host.remove(),
    setOpacity(v) { panel.style.opacity = String(v); },
    setTitle(t) { titleEl.textContent = t; },
  };
}

function el(tag, cls, text) {
  const n = document.createElement(tag);
  n.className = cls;
  n.textContent = text;
  return n;
}

function guessTitle(el) {
  const label = el.getAttribute('aria-label') || el.id ||
    el.querySelector('h1,h2,h3')?.textContent?.trim();
  if (label) return label.slice(0, 60);
  return `<${el.tagName.toLowerCase()}> pinned`;
}

function place(panel, pos = {}) {
  const { x = window.innerWidth - 760, y = 16 } = pos;
  panel.style.left = `${Math.max(8, Math.min(x, window.innerWidth - 140))}px`;
  panel.style.top = `${Math.max(8, Math.min(y, window.innerHeight - 60))}px`;
}

function toggleMinimize(panel, body) {
  const hidden = body.style.display === 'none';
  body.style.display = hidden ? '' : 'none';
  if (!hidden) {
    panel.dataset.prevHeight = panel.style.height || getComputedStyle(panel).height;
    panel.style.height = 'auto';
  } else if (panel.dataset.prevHeight) {
    panel.style.height = panel.dataset.prevHeight;
  }
}

function makeDraggable(panel, handle) {
  let startX, startY, originX, originY;
  const onMove = (e) => {
    panel.style.left = `${originX + e.clientX - startX}px`;
    panel.style.top = `${Math.max(0, originY + e.clientY - startY)}px`;
  };
  const onUp = () => {
    panel.classList.remove('dragging');
    window.removeEventListener('pointermove', onMove);
    window.removeEventListener('pointerup', onUp);
  };
  handle.addEventListener('pointerdown', (e) => {
    if (e.target.closest('.btn')) return;
    e.preventDefault();
    startX = e.clientX; startY = e.clientY;
    originX = panel.offsetLeft; originY = panel.offsetTop;
    panel.classList.add('dragging');
    window.addEventListener('pointermove', onMove);
    window.addEventListener('pointerup', onUp);
  });
}
