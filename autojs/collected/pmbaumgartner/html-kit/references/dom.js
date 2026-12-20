/**
 * HTML Kit reference: shared DOM helpers.
 * Copy, adapt, or import this file when the behavior is useful.
 * It is an example implementation, not a required runtime contract.
 */

let idSequence = 0;
const statusRegions = new WeakMap();

export function ownerDocument(node) {
  return node?.ownerDocument || globalThis.document;
}

export function createCustomEvent(owner, type, detail) {
  const document = ownerDocument(owner);
  const CustomEventConstructor = document?.defaultView?.CustomEvent || globalThis.CustomEvent;
  if (!CustomEventConstructor) return null;
  return new CustomEventConstructor(type, { bubbles: true, detail });
}

export function dispatchCustomEvent(owner, type, detail) {
  const event = createCustomEvent(owner, type, detail);
  if (!event || !owner?.dispatchEvent) return false;
  return owner.dispatchEvent(event);
}

export function uniqueId(document, prefix = "phk") {
  let candidate;
  do {
    idSequence += 1;
    candidate = `${prefix}-${idSequence}`;
  } while (document?.getElementById?.(candidate));
  return candidate;
}

export function whenDocumentReady(owner, callback) {
  const document = ownerDocument(owner);
  if (document?.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", callback, { once: true });
    return;
  }

  const schedule = globalThis.queueMicrotask || ((task) => Promise.resolve().then(task));
  schedule(callback);
}

export function announce(owner, message) {
  const document = ownerDocument(owner);
  if (!document || !owner) return;

  let status = statusRegions.get(owner);
  if (!status?.isConnected) {
    if (!owner.parentNode || typeof owner.after !== "function") return;
    status = document.createElement("span");
    status.className = "kit-sr-only";
    status.dataset.kitStatus = "";
    status.setAttribute("role", "status");
    status.setAttribute("aria-live", "polite");
    owner.after(status);
    statusRegions.set(owner, status);
  }

  status.textContent = "";
  const schedule = globalThis.requestAnimationFrame || ((callback) => setTimeout(callback, 0));
  schedule(() => {
    status.textContent = message;
  });
}

export function defineElement(name, constructor, registry = globalThis.customElements) {
  if (!registry || registry.get(name)) return false;
  registry.define(name, constructor);
  return true;
}
