import { create } from 'zustand';
import { EscrowState } from '@types/store';
import { escrowApi } from '@services/api/escrow';
import { CreateEscrowDto } from '@types/dto';

export const useEscrowStore = create<EscrowState>((set, get) => ({
  escrows: [],
  summary: null,
  selectedEscrow: null,
  isLoading: false,

  fetchEscrows: async () => {
    set({ isLoading: true });
    try {
      const response = await escrowApi.getEscrows();
      if (response.success && response.data) {
        set({ escrows: response.data.items, isLoading: false });
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },

  fetchSummary: async () => {
    try {
      const response = await escrowApi.getSummary();
      if (response.success && response.data) {
        set({ summary: response.data });
      }
    } catch (error) {
      throw error;
    }
  },

  createEscrow: async (data: CreateEscrowDto) => {
    set({ isLoading: true });
    try {
      const response = await escrowApi.createEscrow(data);
      if (response.success && response.data) {
        set((state) => ({
          escrows: [response.data!, ...state.escrows],
          isLoading: false,
        }));
        return response.data;
      }
      throw new Error('Failed to create escrow');
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },

  fundEscrow: async (escrowId: string, paymentMethodId: string, pin: string) => {
    set({ isLoading: true });
    try {
      const response = await escrowApi.fundEscrowDirect(escrowId, paymentMethodId, pin);
      if (response.success) {
        // Refresh escrows after funding
        await get().fetchEscrows();
        await get().fetchSummary();
        set({ isLoading: false });
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },

  releaseEscrow: async (escrowId: string, pin: string) => {
    set({ isLoading: true });
    try {
      const response = await escrowApi.releaseEscrow(escrowId, pin);
      if (response.success) {
        // Refresh escrows after release
        await get().fetchEscrows();
        await get().fetchSummary();
        set({ isLoading: false });
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },
}));
