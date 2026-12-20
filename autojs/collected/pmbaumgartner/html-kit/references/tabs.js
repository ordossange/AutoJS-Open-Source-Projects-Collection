/**
 * HTML Kit reference: light-DOM tabs component.
 * Copy, adapt, or import this file when the behavior is useful.
 * It is an example implementation, not a required runtime contract.
 */

import { defineElement, dispatchCustomEvent, uniqueId, whenDocumentReady } from "./dom.js";

const TabsBaseHTMLElement = globalThis.HTMLElement || class {};

export class PhkTabs extends TabsBaseHTMLElement {
  connectedCallback() {
    if (this.dataset.kitReady === "true" || this.dataset.kitInitializing === "true") return;
    this.dataset.kitInitializing = "true";
    whenDocumentReady(this, () => {
      if (!this.initialize()) this.observeUntilReady();
    });
  }

  disconnectedCallback() {
    this.stopObserving();
    if (this.dataset.kitReady !== "true") delete this.dataset.kitInitializing;
  }

  observeUntilReady() {
    if (!this.isConnected || this.dataset.kitReady === "true" || this._kitObserver) return;
    const MutationObserverConstructor = this.ownerDocument.defaultView?.MutationObserver || globalThis.MutationObserver;
    if (!MutationObserverConstructor) {
      delete this.dataset.kitInitializing;
      return;
    }
    this._kitObserver = new MutationObserverConstructor(() => {
      if (this.initialize()) this.stopObserving();
    });
    this._kitObserver.observe(this, { childList: true, subtree: true });
  }

  stopObserving() {
    this._kitObserver?.disconnect();
    this._kitObserver = null;
  }

  initialize() {
    if (!this.isConnected) {
      delete this.dataset.kitInitializing;
      return false;
    }
    if (this.dataset.kitReady === "true") return true;

    const candidates = Array.from(this.querySelectorAll(":scope > [role='tablist'] [role='tab']"));
    const panels = new Map();
    const tabs = candidates.filter((tab, index) => {
      const panelId = tab.getAttribute("aria-controls");
      const panel = panelId ? this.ownerDocument.getElementById(panelId) : null;
      if (!panel) return false;

      tab.id ||= uniqueId(this.ownerDocument, `${this.id || "phk-tabs"}-tab`);
      panel.setAttribute("aria-labelledby", tab.id);
      panel.setAttribute("role", "tabpanel");
      panel.classList.add("kit-tab-panel");
      panels.set(tab, panel);
      return true;
    });

    if (!tabs.length) return false;

    this.dataset.kitReady = "true";
    delete this.dataset.kitInitializing;
    this.stopObserving();

    tabs.forEach((tab) => {
      tab.addEventListener("click", () => this.activate(tab, tabs, panels, true));
      tab.addEventListener("keydown", (event) => {
        const currentIndex = tabs.indexOf(tab);
        let nextIndex = currentIndex;
        if (event.key === "ArrowRight") nextIndex = (currentIndex + 1) % tabs.length;
        else if (event.key === "ArrowLeft") nextIndex = (currentIndex - 1 + tabs.length) % tabs.length;
        else if (event.key === "Home") nextIndex = 0;
        else if (event.key === "End") nextIndex = tabs.length - 1;
        else return;

        event.preventDefault();
        tabs[nextIndex].focus();
        this.activate(tabs[nextIndex], tabs, panels, false);
      });
    });

    const selected = tabs.find((tab) => tab.getAttribute("aria-selected") === "true") || tabs[0];
    this.activate(selected, tabs, panels, false);
    return true;
  }

  activate(selected, tabs, panels, focus = false) {
    tabs.forEach((tab) => {
      const active = tab === selected;
      tab.setAttribute("aria-selected", String(active));
      tab.tabIndex = active ? 0 : -1;
      const panel = panels.get(tab);
      if (panel) panel.hidden = !active;
    });

    if (focus) selected.focus();
    const detail = { tab: selected, panel: panels.get(selected) || null };
    dispatchCustomEvent(this, "kit-tab-change", detail);
  }
}

export function defineTabs({ registry = globalThis.customElements } = {}) {
  defineElement("phk-tabs", PhkTabs, registry);
}
