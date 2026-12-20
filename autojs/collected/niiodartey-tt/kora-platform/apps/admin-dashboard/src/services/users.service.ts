// FILE: apps/admin-dashboard/src/services/users.service.ts
import { apiClient, ApiResponse } from '@/lib/api-client';

export interface User {
  id: string;
  firstName: string;
  lastName: string;
  email: string | null;
  phone: string;
  status: 'ACTIVE' | 'SUSPENDED' | 'BANNED';
  kycStatus: 'PENDING' | 'APPROVED' | 'REJECTED' | null;
  createdAt: string;
  lastLoginAt: string | null;
  totalEscrows: number;
  totalDisputes: number;
}

export interface UserDetails extends User {
  accounts: any[]; // PayoutAccount[] - one-to-many
  devices: any[];
  statistics: {
    totalEscrows: number;
    completedEscrows: number;
    activeEscrows: number;
    totalEscrowVolume: string;
    totalDisputes: number;
    totalTransactions: number;
  };
  recentActivity: any[];
}

export interface PaginatedUsers {
  data: User[];
  pagination: {
    page: number;
    pageSize: number;
    total: number;
    totalPages: number;
  };
}

export const usersService = {
  async getUsers(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    status?: string;
    sortBy?: string;
    sortOrder?: 'asc' | 'desc';
  }): Promise<PaginatedUsers> {
    const response = await apiClient.get('/admin/users', { params });
    return response.data;
  },

  async getUserDetails(userId: string): Promise<UserDetails> {
    const response = await apiClient.get(`/admin/users/${userId}`);
    return response.data;
  },

  async updateUserStatus(
    userId: string,
    status: string,
    reason?: string
  ): Promise<User> {
    const response = await apiClient.put(`/admin/users/${userId}/status`, {
      status,
      reason,
    });
    return response.data;
  },

  async getUserEscrows(
    userId: string,
    params?: { page?: number; pageSize?: number }
  ) {
    const response = await apiClient.get(`/admin/users/${userId}/escrows`, {
      params,
    });
    return response.data;
  },

  async getUserTransactions(
    userId: string,
    params?: { page?: number; pageSize?: number }
  ) {
    const response = await apiClient.get(`/admin/users/${userId}/transactions`, {
      params,
    });
    return response.data;
  },

  async getUserWallets(userId: string) {
    const response = await apiClient.get(`/admin/users/${userId}/wallets`);
    return response.data;
  },

  async getUserDisputes(
    userId: string,
    params?: { page?: number; pageSize?: number }
  ) {
    const response = await apiClient.get(`/admin/users/${userId}/disputes`, {
      params,
    });
    return response.data;
  },

  async getUserActivity(
    userId: string,
    params?: { page?: number; pageSize?: number }
  ) {
    const response = await apiClient.get(`/admin/users/${userId}/activity`, {
      params,
    });
    return response.data;
  },
};