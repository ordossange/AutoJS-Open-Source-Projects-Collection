import { create } from 'zustand';
import { UIState } from '@types/store';

export const useUIStore = create<UIState>((set) => ({
  isOnline: true,
  activeModal: null,
  toastMessage: null,
  isLoading: false,

  setOnline: (status: boolean) => {
    set({ isOnline: status });
  },

  showToast: (message: string, type: 'success' | 'error' | 'info' = 'info') => {
    set({ toastMessage: `${type}:${message}` });
    // Auto-hide after 4 seconds
    setTimeout(() => {
      set({ toastMessage: null });
    }, 4000);
  },

  hideToast: () => {
    set({ toastMessage: null });
  },

  showModal: (modalId: string) => {
    set({ activeModal: modalId });
  },

  hideModal: () => {
    set({ activeModal: null });
  },
}));
