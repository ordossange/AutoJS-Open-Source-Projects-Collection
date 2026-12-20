import { apiClient } from './client';
import { User, PayoutAccount, PaymentProvider, ApiResponse } from '@types';

export const usersApi = {
  updateProfile: async (data: { firstName: string; lastName: string; email?: string }) => {
    const response = await apiClient.put('/user/profile', data);
    return response.data;
  },

  async updatePIN(currentPin: string, newPin: string) {
    const { data } = await apiClient.post('/auth/pin/change', {
      currentPin,
      newPin,
    });
    return data;
  },

  updateNotificationSettings: async (settings: Record<string, boolean>) => {
    const response = await apiClient.put('/user/notification-settings', settings);
    return response.data;
  },

  getDevices: async () => {
    const response = await apiClient.get('/auth/devices');
    return response.data;
  },

  removeDevice: async (deviceId: string) => {
    const response = await apiClient.delete(`/auth/devices/${deviceId}`);
    return response.data;
  },

  createSupportTicket: async (subject: string, message: string) => {
    const response = await apiClient.post('/support/ticket', { subject, message });
    return response.data;
  },

  async getPayoutAccount() {
    const { data } = await apiClient.get<ApiResponse<PayoutAccount>>('/users/payout-account');
    return data;
  },

  async setPayoutAccount(provider: PaymentProvider, phoneNumber: string) {
    const { data } = await apiClient.post<ApiResponse<PayoutAccount>>('/users/payout-account', {
      provider,
      phoneNumber,
    });
    return data;
  },

  async getTransactionLimits() {
    const { data } = await apiClient.get<ApiResponse<{
      daily: { limit: string; used: string };
      monthly: { limit: string; used: string };
    }>>('/users/limits');
    return data;
  },
};