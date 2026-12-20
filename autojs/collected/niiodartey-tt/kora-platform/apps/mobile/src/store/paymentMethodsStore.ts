import { create } from 'zustand';
import { PaymentMethodsState } from '@types/store';
import { paymentMethodsApi } from '@services/api/paymentMethods';
import { LinkPaymentMethodDto } from '@types/dto';

export const usePaymentMethodsStore = create<PaymentMethodsState>((set, get) => ({
  methods: [],
  defaultMethod: null,
  isLoading: false,

  fetchMethods: async () => {
    set({ isLoading: true });
    try {
      const response = await paymentMethodsApi.getMethods();
      if (response.success && response.data) {
        const defaultMethod = response.data.find((m) => m.isDefault) || null;
        set({
          methods: response.data,
          defaultMethod,
          isLoading: false,
        });
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },

  linkMethod: async (data: LinkPaymentMethodDto) => {
    set({ isLoading: true });
    try {
      const response = await paymentMethodsApi.linkMethod(data.provider, data.phoneNumber);
      if (response.success) {
        // Return verification ID for next step
        set({ isLoading: false });
        return response.data;
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },

  removeMethod: async (id: string) => {
    set({ isLoading: true });
    try {
      const response = await paymentMethodsApi.removeMethod(id);
      if (response.success) {
        set((state) => ({
          methods: state.methods.filter((m) => m.id !== id),
          defaultMethod: state.defaultMethod?.id === id ? null : state.defaultMethod,
          isLoading: false,
        }));
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },

  setDefault: async (id: string) => {
    set({ isLoading: true });
    try {
      const response = await paymentMethodsApi.setDefault(id);
      if (response.success) {
        const newDefault = get().methods.find((m) => m.id === id) || null;
        set({
          methods: get().methods.map((m) => ({
            ...m,
            isDefault: m.id === id,
          })),
          defaultMethod: newDefault,
          isLoading: false,
        });
      }
    } catch (error) {
      set({ isLoading: false });
      throw error;
    }
  },
}));
