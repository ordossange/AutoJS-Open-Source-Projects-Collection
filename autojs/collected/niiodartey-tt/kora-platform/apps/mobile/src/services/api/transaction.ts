import { apiClient } from './client';
import { Transaction, ApiResponse, PaginatedResponse } from '@types';

export const transactionsApi = {
  async getTransactions(params?: {
    type?: string;
    status?: string;
    limit?: number;
    page?: number;
  }) {
    const { data } = await apiClient.get<ApiResponse<PaginatedResponse<Transaction>>>(
      '/transactions',
      { params }
    );
    return data;
  },

  async getTransactionById(transactionId: string) {
    const { data } = await apiClient.get<ApiResponse<Transaction>>(`/transactions/${transactionId}`);
    return data;
  },
};
