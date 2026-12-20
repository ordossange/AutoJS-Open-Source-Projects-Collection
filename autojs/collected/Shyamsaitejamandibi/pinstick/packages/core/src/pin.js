import { createPanel } from './panel.js';

const registry = new Map();

/**
 * Pin an element so it stays fixed on screen while the page scrolls.
 *
 * @param {Element} sourceEl element to pin
 * @param {{ title?: string, width?: number, scale?: number,
 *           maxHeight?: number, position?: {x:number,y:number} }} [options]
 * @returns {{ id: string, close: () => void, setOpacity: (v:number)=>void }}
 */
export function pin(sourceEl, options = {}) {
  if (!(sourceEl instanceof Element)) {
    throw new TypeError('pinstick.pin() expects a DOM Element');
  }
  const handle = createPanel(sourceEl, options);
  document.documentElement.appendChild(handle.host);
  registry.set(handle.id, { handle, source: sourceEl });
  return handle;
}

/** Unpin by id. */
export function unpin(id) {
  const entry = registry.get(id);
  if (!entry) return false;
  entry.handle.close();
  registry.delete(id);
  return true;
}

/** Unpin everything pinned by this library instance. */
export function unpinAll() {
  for (const [, { handle }] of registry) handle.close();
  registry.clear();
}

/** @returns {Array<{id:string, source:Element}>} active pins */
export function getPins() {
  return [...registry].map(([id, { source }]) => ({ id, source }));
}
