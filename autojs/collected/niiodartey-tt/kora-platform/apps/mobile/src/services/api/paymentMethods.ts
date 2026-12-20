import { apiClient } from './client';
import { PaymentMethod, PaymentProvider, ApiResponse } from '@types';

export const paymentMethodsApi = {
  async linkMethod(provider: PaymentProvider, phoneNumber: string) {
    const { data } = await apiClient.post<ApiResponse<{ verificationId: string }>>(
      '/payment-methods/link',
      { provider, phoneNumber }
    );
    return data;
  },

  async verifyMethod(verificationId: string) {
    const { data } = await apiClient.post<ApiResponse<PaymentMethod>>(
      `/payment-methods/verify/${verificationId}`
    );
    return data;
  },

  async getVerificationStatus(verificationId: string) {
    const { data } = await apiClient.get<ApiResponse<{ status: string; accountName?: string }>>(
      `/payment-methods/verification-status/${verificationId}`
    );
    return data;
  },

  async getMethods() {
    const { data } = await apiClient.get<ApiResponse<PaymentMethod[]>>('/payment-methods');
    return data;
  },

  async setDefault(methodId: string) {
    const { data } = await apiClient.put<ApiResponse<void>>(
      `/payment-methods/${methodId}/set-default`
    );
    return data;
  },

  async removeMethod(methodId: string) {
    const { data } = await apiClient.delete<ApiResponse<void>>(`/payment-methods/${methodId}`);
    return data;
  },
};