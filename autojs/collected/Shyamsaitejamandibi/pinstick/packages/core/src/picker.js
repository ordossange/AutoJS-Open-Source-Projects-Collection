const PICKER_ID = 'pinstick-picker-style';

const CSS = `
  .pinstick-hover {
    outline: 2px solid #35d0a0 !important;
    outline-offset: -2px !important;
    cursor: crosshair !important;
  }
  .pinstick-badge {
    position: fixed;
    z-index: 2147483647;
    padding: 4px 10px;
    background: #35d0a0;
    color: #06120d;
    font: 600 12px ui-monospace, Menlo, monospace;
    border-radius: 6px;
    pointer-events: none;
    box-shadow: 0 4px 14px rgba(0,0,0,.4);
  }
`;

let active = false;
let badge = null;

/**
 * Enter pick mode: hover to highlight elements, click to pin, Esc to cancel.
 * @param {(el: Element) => void} onPick
 * @param {{ selector?: string }} [options] restrict pickable elements
 */
export function startPicker(onPick, options = {}) {
  if (active) return;
  active = true;

  const style = document.createElement('style');
  style.id = PICKER_ID;
  style.textContent = CSS;
  document.documentElement.appendChild(style);

  const selector = options.selector || '*';
  let hovered = null;

  // e.target is retargeted to the shadow host for events inside shadow
  // roots — composedPath()[0] is the real element under the pointer.
  const pickTarget = (e) => {
    const t = e.composedPath?.()[0] || e.target;
    return t instanceof Element ? t.closest(selector) : null;
  };

  const over = (e) => {
    const t = pickTarget(e);
    if (t === hovered) return;
    hovered?.classList.remove('pinstick-hover');
    hovered = t && t !== document.body ? t : null;
    hovered?.classList.add('pinstick-hover');
    moveBadge(e.clientX, e.clientY);
  };

  const click = (e) => {
    const t = pickTarget(e);
    if (!t || t === document.body) return;
    e.preventDefault();
    e.stopPropagation();
    stopPicker();
    onPick(t);
  };

  const key = (e) => { if (e.key === 'Escape') stopPicker(); };

  function moveBadge(x, y) {
    if (!badge) {
      badge = document.createElement('div');
      badge.className = 'pinstick-badge';
      badge.textContent = '📌 click to pin · Esc to cancel';
      document.documentElement.appendChild(badge);
    }
    badge.style.left = `${x + 14}px`;
    badge.style.top = `${y + 14}px`;
  }

  const onScroll = () => badge?.remove();

  window.addEventListener('mouseover', over, true);
  window.addEventListener('click', click, true);
  window.addEventListener('keydown', key, true);
  window.addEventListener('scroll', onScroll, { passive: true });

  stopPicker.cleanup = () => {
    hovered?.classList.remove('pinstick-hover');
    badge?.remove();
    badge = null;
    style.remove();
    window.removeEventListener('mouseover', over, true);
    window.removeEventListener('click', click, true);
    window.removeEventListener('keydown', key, true);
    window.removeEventListener('scroll', onScroll);
  };
}

export function stopPicker() {
  if (!active) return;
  active = false;
  stopPicker.cleanup?.();
}
