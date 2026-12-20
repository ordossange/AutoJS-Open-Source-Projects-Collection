const SKIP_PROPS = new Set([
  'position', 'top', 'right', 'bottom', 'left', 'z-index',
  'inset', 'inset-block', 'inset-inline',
  'margin-top', 'margin-right', 'margin-bottom', 'margin-left',
  'transition', 'transition-delay', 'transition-duration',
  'transition-property', 'transition-timing-function',
  'animation', 'animation-delay', 'animation-duration',
  'animation-name', 'animation-timing-function',
]);

function shouldCopy(prop) {
  if (SKIP_PROPS.has(prop)) return false;
  // Skip vendor-prefixed noise to keep inline styles lean
  return !prop.startsWith('-webkit-') || /image|text|box|mask|font/.test(prop);
}

function resolveUrls(style) {
  const out = {};
  for (const prop of ['background-image', 'list-style-image', 'border-image-source', 'mask-image']) {
    const v = style.getPropertyValue(prop);
    if (v && v !== 'none') out[prop] = v;
  }
  return out;
}

export function snapshotStyles(el) {
  const computed = getComputedStyle(el);
  const snap = {};
  for (let i = 0; i < computed.length; i++) {
    const prop = computed[i];
    if (!shouldCopy(prop)) continue;
    const val = computed.getPropertyValue(prop);
    if (val) snap[prop] = val;
  }
  Object.assign(snap, resolveUrls(computed));
  return snap;
}

export function applySnapshot(el, snap) {
  for (const [prop, val] of Object.entries(snap)) {
    try { el.style.setProperty(prop, val); } catch { /* invalid for this element */ }
  }
}

/**
 * Deep-clone `source` with every descendant's computed styles inlined,
 * so the clone renders correctly outside the page's stylesheet cascade.
 */
export function cloneWithStyles(source) {
  const clone = source.cloneNode(true);
  applySnapshot(clone, snapshotStyles(source));

  const srcWalker = document.createTreeWalker(source, NodeFilter.SHOW_ELEMENT);
  const cloneWalker = document.createTreeWalker(clone, NodeFilter.SHOW_ELEMENT);
  let s = srcWalker.nextNode();
  let c = cloneWalker.nextNode();
  while (s && c) {
    if (s !== source) applySnapshot(c, snapshotStyles(s));
    if (s instanceof HTMLInputElement || s instanceof HTMLTextAreaElement ||
        s instanceof HTMLSelectElement) {
      if (s instanceof HTMLInputElement && (s.type === 'checkbox' || s.type === 'radio')) {
        c.checked = s.checked;
      } else {
        c.value = s.value;
      }
    }
    s = srcWalker.nextNode();
    c = cloneWalker.nextNode();
  }

  // Neutralize ids so pinned clones never collide with the live DOM
  clone.querySelectorAll('[id]').forEach((n) => n.removeAttribute('id'));
  if (clone.id) clone.removeAttribute('id');
  return clone;
}
