/**
 * HTML Kit reference: combined module API.
 * Copy, adapt, or import this file when the behavior is useful.
 * It is an example implementation, not a required runtime contract.
 */

import {
  activateCopy,
  copyTargetText,
  copyText,
  enhanceCopy,
  resolveCopyTarget
} from "./copy.js";
import {
  enhanceSortableTable,
  enhanceSortableTables,
  sortTable
} from "./sortable-table.js";
import {
  activateThemeToggle,
  enhanceThemeToggles,
  setTheme
} from "./theme-toggle.js";
import { PhkTabs, defineTabs } from "./tabs.js";

export {
  PhkTabs,
  activateCopy,
  activateThemeToggle,
  copyTargetText,
  copyText,
  defineTabs,
  enhanceCopy,
  enhanceSortableTable,
  enhanceSortableTables,
  enhanceThemeToggles,
  resolveCopyTarget,
  setTheme,
  sortTable
};

export function defineAll(options = {}) {
  defineTabs(options);
}

export function enhanceAll(root = globalThis.document) {
  return {
    copy: enhanceCopy(root),
    sortableTables: enhanceSortableTables(root),
    themeToggles: enhanceThemeToggles(root)
  };
}
