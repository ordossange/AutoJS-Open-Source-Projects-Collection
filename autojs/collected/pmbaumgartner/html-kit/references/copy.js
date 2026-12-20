/**
 * HTML Kit reference: copy behavior.
 * Copy, adapt, or import this file when the behavior is useful.
 * It is an example implementation, not a required runtime contract.
 */

import { announce, dispatchCustomEvent, ownerDocument } from "./dom.js";

const resetTimers = new WeakMap();

function fallbackCopy(text, document) {
  const textarea = document.createElement("textarea");
  textarea.value = text;
  textarea.setAttribute("readonly", "");
  textarea.style.position = "fixed";
  textarea.style.inset = "-9999px auto auto -9999px";
  document.body.append(textarea);
  textarea.select();

  let copied = false;
  try {
    copied = document.execCommand("copy");
  } finally {
    textarea.remove();
  }

  if (!copied) throw new Error("The browser did not allow copying.");
}

export async function copyText(text, document = globalThis.document) {
  if (globalThis.navigator?.clipboard && globalThis.isSecureContext) {
    await globalThis.navigator.clipboard.writeText(text);
    return;
  }
  if (!document) throw new Error("A document is required for fallback copying.");
  fallbackCopy(text, document);
}

export function copyTargetText(target) {
  const document = ownerDocument(target);
  const Input = document?.defaultView?.HTMLInputElement;
  const Textarea = document?.defaultView?.HTMLTextAreaElement;

  if ((Input && target instanceof Input) || (Textarea && target instanceof Textarea)) {
    return target.value;
  }
  if (target.hasAttribute("data-kit-copy-value")) {
    return target.getAttribute("data-kit-copy-value") ?? "";
  }
  return target.textContent || "";
}

export function resolveCopyTarget(trigger) {
  const document = ownerDocument(trigger);
  const reference = (trigger.getAttribute("data-kit-copy") || "").trim();
  if (!reference || !document) return null;

  if (!reference.startsWith("#")) {
    const byId = document.getElementById(reference);
    if (byId) return byId;
  }

  try {
    const selected = document.querySelector(reference);
    if (selected) return selected;
  } catch {
    // A plain id may not also be a valid selector. Try it as an id below.
  }

  const id = reference.startsWith("#") ? reference.slice(1) : reference;
  return document.getElementById(id);
}

function visibleLabelNode(trigger) {
  const explicit = trigger.querySelector?.("[data-kit-copy-label]");
  if (explicit) return explicit;
  return trigger.childElementCount === 0 ? trigger : null;
}

function setVisibleLabel(trigger, value) {
  const node = visibleLabelNode(trigger);
  if (node) node.textContent = value;
}

function currentVisibleLabel(trigger) {
  return visibleLabelNode(trigger)?.textContent ?? trigger.getAttribute("aria-label") ?? "Copy";
}

function scheduleReset(trigger, originalLabel) {
  const active = resetTimers.get(trigger);
  if (active) globalThis.clearTimeout(active);
  const timer = globalThis.setTimeout(() => {
    setVisibleLabel(trigger, originalLabel);
    trigger.removeAttribute("data-kit-copy-state");
    resetTimers.delete(trigger);
  }, 1400);
  resetTimers.set(trigger, timer);
}

export async function activateCopy(trigger) {
  const target = resolveCopyTarget(trigger);
  const originalLabel = trigger.dataset.kitCopyOriginalLabel || currentVisibleLabel(trigger);
  const successLabel = trigger.getAttribute("data-kit-copy-success-label") || "Copied";
  const errorLabel = trigger.getAttribute("data-kit-copy-error-label") || "Copy failed";
  trigger.dataset.kitCopyOriginalLabel = originalLabel;

  if (!target) {
    trigger.dataset.kitCopyState = "error";
    setVisibleLabel(trigger, errorLabel);
    announce(trigger, "Copy target was not found.");
    scheduleReset(trigger, originalLabel);
    return false;
  }

  const canDisable = "disabled" in trigger;
  const wasDisabled = canDisable && trigger.disabled;
  if (canDisable) trigger.disabled = true;

  try {
    const text = copyTargetText(target);
    await copyText(text, ownerDocument(trigger));
    trigger.dataset.kitCopyState = "success";
    setVisibleLabel(trigger, successLabel);
    announce(trigger, successLabel);
    const detail = { trigger, target, text };
    dispatchCustomEvent(trigger, "kit-copy", detail);
    return true;
  } catch (error) {
    trigger.dataset.kitCopyState = "error";
    setVisibleLabel(trigger, errorLabel);
    announce(trigger, errorLabel);
    const detail = { trigger, target, error };
    dispatchCustomEvent(trigger, "kit-copy-error", detail);
    return false;
  } finally {
    if (canDisable) trigger.disabled = wasDisabled;
    scheduleReset(trigger, originalLabel);
  }
}

export function enhanceCopy(root = globalThis.document) {
  if (!root) return 0;
  const candidates = [];
  if (root.matches?.("[data-kit-copy]")) candidates.push(root);
  candidates.push(...root.querySelectorAll?.("[data-kit-copy]") || []);

  let enhanced = 0;
  for (const trigger of candidates) {
    if (trigger.dataset.kitCopyReady === "true") continue;
    trigger.dataset.kitCopyReady = "true";
    trigger.addEventListener("click", () => activateCopy(trigger));
    enhanced += 1;
  }
  return enhanced;
}
