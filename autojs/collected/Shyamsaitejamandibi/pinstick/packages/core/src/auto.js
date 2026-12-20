import { pin } from './pin.js';
import { startPicker } from './picker.js';

/**
 * Zero-config mode for docs/sites you control:
 * any element with [data-pinstick] gets a hover "Pin" chip that pins it.
 *
 * @param {{ scale?: number, width?: number }} [options]
 */
export function auto(options = {}) {
  const CHIP = 'pinstick-auto-chip';
  const style = document.createElement('style');
  style.textContent = `
    .${CHIP} {
      position: absolute;
      z-index: 9999;
      margin: 6px 0 0 6px;
      padding: 3px 9px;
      font: 600 11px ui-monospace, Menlo, monospace;
      background: #35d0a0;
      color: #06120d;
      border: 0;
      border-radius: 999px;
      cursor: pointer;
      opacity: 0;
      transition: opacity .12s ease;
    }
    [data-pinstick]:hover > .${CHIP},
    .${CHIP}:hover { opacity: 1; }
    [data-pinstick] { position: relative; }
  `;
  document.head.appendChild(style);

  const attach = (el) => {
    if (el.querySelector(`:scope > .${CHIP}`)) return;
    const chip = document.createElement('button');
    chip.className = CHIP;
    chip.type = 'button';
    chip.textContent = '📌 Pin';
    chip.addEventListener('click', (e) => {
      e.stopPropagation();
      pin(el, {
        title: el.getAttribute('data-pinstick') || undefined,
        ...options,
      });
    });
    el.appendChild(chip);
  };

  const scan = () =>
    document.querySelectorAll('[data-pinstick]').forEach(attach);

  scan();
  new MutationObserver(scan).observe(document.body, { childList: true, subtree: true });
}

/** Convenience: open the picker and pin whatever is clicked. */
export function pickAndPin(options = {}) {
  startPicker((el) => pin(el, options), { selector: options.selector });
}
