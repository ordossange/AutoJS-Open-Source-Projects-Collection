import { create } from 'zustand';

/**
 * UI state store for global interface status.
 *
 * @description Tracks saving indicators, last-save timestamp, and sidebar
 * collapse state. Used by the toolbar to show the "saving…" spinner and by
 * the layout to toggle the sidebar.
 */

interface UiState {
  /** Whether a save operation is currently in progress. */
  isSaving: boolean;
  /** Timestamp of the last successful save, or null if never saved. */
  lastSavedAt: Date | null;
  /** Whether the left sidebar is collapsed. */
  sidebarCollapsed: boolean;

  /** Sets the saving indicator on or off. */
  setSaving: (saving: boolean) => void;
  /** Records the timestamp of the last successful save. */
  setLastSavedAt: (date: Date) => void;
  /** Toggles the sidebar between collapsed and expanded. */
  toggleSidebar: () => void;
}

export const useUiStore = create<UiState>((set) => ({
  isSaving: false,
  lastSavedAt: null,
  sidebarCollapsed: false,

  setSaving: (saving) => set({ isSaving: saving }),
  setLastSavedAt: (date) => set({ lastSavedAt: date }),
  toggleSidebar: () => set((s) => ({ sidebarCollapsed: !s.sidebarCollapsed })),
}));
