/**
 * HTML Kit reference: theme toggle behavior.
 * Copy, adapt, or import this file when the behavior is useful.
 * It is an example implementation, not a required runtime contract.
 */

import { dispatchCustomEvent, ownerDocument } from "./dom.js";

function availableStorage() {
  try {
    return globalThis.localStorage || null;
  } catch {
    return null;
  }
}

function themeTarget(trigger) {
  const document = ownerDocument(trigger);
  const selector = trigger.getAttribute("data-kit-theme-target");
  if (!selector) return document?.documentElement || null;
  try {
    return document?.querySelector(selector) || null;
  } catch {
    return null;
  }
}

function updateThemeToggle(trigger, theme) {
  const dark = theme === "dark";
  trigger.setAttribute("aria-pressed", String(dark));
  const label = dark
    ? trigger.getAttribute("data-kit-theme-label-light") || "Use light theme"
    : trigger.getAttribute("data-kit-theme-label-dark") || "Use dark theme";
  const labelNode = trigger.querySelector?.("[data-kit-theme-label]")
    || (trigger.childElementCount === 0 ? trigger : null);
  if (labelNode) {
    labelNode.textContent = label;
    if (trigger.hasAttribute("aria-label")) trigger.setAttribute("aria-label", label);
    return;
  }
  trigger.setAttribute("aria-label", label);
}

function updateThemeToggles(document, target, theme) {
  for (const candidate of document?.querySelectorAll?.("[data-kit-theme-toggle]") || []) {
    if (themeTarget(candidate) === target) updateThemeToggle(candidate, theme);
  }
}

export function setTheme(target, theme, { storageKey } = {}) {
  if (!target) return;
  target.setAttribute("data-kit-theme", theme);
  const storage = storageKey ? availableStorage() : null;
  if (storage) {
    try {
      storage.setItem(storageKey, theme);
    } catch {
      // Storage can be unavailable in private or sandboxed contexts.
    }
  }
}

export function activateThemeToggle(trigger) {
  const target = themeTarget(trigger);
  if (!target) return null;
  const next = target.getAttribute("data-kit-theme") === "dark" ? "light" : "dark";
  const storageKey = trigger.getAttribute("data-kit-theme-storage") || undefined;
  setTheme(target, next, { storageKey });
  updateThemeToggles(ownerDocument(trigger), target, next);
  dispatchCustomEvent(trigger, "kit-theme-change", { trigger, target, theme: next });
  return next;
}

export function enhanceThemeToggles(root = globalThis.document) {
  if (!root) return 0;
  const candidates = [];
  if (root.matches?.("[data-kit-theme-toggle]")) candidates.push(root);
  candidates.push(...root.querySelectorAll?.("[data-kit-theme-toggle]") || []);

  let enhanced = 0;
  for (const trigger of candidates) {
    if (trigger.dataset.kitThemeReady === "true") continue;
    trigger.dataset.kitThemeReady = "true";
    const target = themeTarget(trigger);
    const storageKey = trigger.getAttribute("data-kit-theme-storage");
    const storage = storageKey ? availableStorage() : null;
    if (storage && target) {
      try {
        const stored = storage.getItem(storageKey);
        if (stored === "light" || stored === "dark") {
          setTheme(target, stored);
          updateThemeToggles(ownerDocument(trigger), target, stored);
        }
      } catch {
        // Ignore unavailable storage.
      }
    }
    updateThemeToggle(trigger, target?.getAttribute("data-kit-theme") || "light");
    trigger.addEventListener("click", () => activateThemeToggle(trigger));
    enhanced += 1;
  }
  return enhanced;
}
