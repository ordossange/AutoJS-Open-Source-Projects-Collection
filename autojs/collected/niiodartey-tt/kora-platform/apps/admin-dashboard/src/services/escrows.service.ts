// FILE: apps/admin-dashboard/src/services/escrows.service.ts
import { apiClient } from '@/lib/api-client';

export interface Escrow {
  id: string;
  reference: string;
  amount: string;
  currency: string;
  fee: string;
  status: 'PENDING' | 'FUNDED' | 'SHIPPED' | 'DELIVERED' | 'COMPLETED' | 'CANCELLED' | 'REFUNDED' | 'DISPUTED';
  itemDescription: string;
  fundedAt: string | null;
  completedAt: string | null;
  createdAt: string;
  buyer: {
    id: string;
    firstName: string;
    lastName: string;
    phone: string;
  };
  seller: {
    id: string;
    firstName: string;
    lastName: string;
    phone: string;
  };
  rider: {
    id: string;
    firstName: string;
    lastName: string;
  } | null;
  dispute: {
    id: string;
    status: string;
  } | null;
}

export interface EscrowDetails extends Escrow {
  buyer: {
    id: string;
    firstName: string;
    lastName: string;
    email: string | null;
    phone: string;
    status: string;
  };
  seller: {
    id: string;
    firstName: string;
    lastName: string;
    email: string | null;
    phone: string;
    status: string;
  };
  rider: {
    id: string;
    firstName: string;
    lastName: string;
    phone: string;
  } | null;
  dispute: any;
  transactions: any[];
  chat: any;
  itemVerification: any;
  trip: any;
  timeline: any[];
}

export interface PaginatedEscrows {
  data: Escrow[];
  pagination: {
    page: number;
    pageSize: number;
    total: number;
    totalPages: number;
  };
}

export interface EscrowStatistics {
  total: number;
  byStatus: Record<string, number>;
  today: {
    count: number;
    volume: string;
  };
  thisMonth: {
    count: number;
    volume: string;
  };
}

export const escrowsService = {
  async getEscrows(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    status?: string;
    sortBy?: string;
    sortOrder?: 'asc' | 'desc';
  }): Promise<PaginatedEscrows> {
    const response = await apiClient.get('/admin/escrows', { params });
    return response.data;
  },

  async getEscrowDetails(escrowId: string): Promise<EscrowDetails> {
    const response = await apiClient.get(`/admin/escrows/${escrowId}`);
    return response.data;
  },

  async getStatistics(): Promise<EscrowStatistics> {
    const response = await apiClient.get('/admin/escrows/statistics');
    return response.data;
  },

  async updateEscrowStatus(
    escrowId: string,
    status: string,
    reason?: string
  ): Promise<Escrow> {
    const response = await apiClient.put(`/admin/escrows/${escrowId}/status`, {
      status,
      reason,
    });
    return response.data;
  },

  async releaseToSeller(escrowId: string, reason?: string): Promise<Escrow> {
    const response = await apiClient.post(`/admin/escrows/${escrowId}/release`, {
      reason,
    });
    return response.data;
  },

  async refundToBuyer(escrowId: string, reason?: string): Promise<Escrow> {
    const response = await apiClient.post(`/admin/escrows/${escrowId}/refund`, {
      reason,
    });
    return response.data;
  },

  async getEscrowTimeline(escrowId: string) {
    const response = await apiClient.get(`/admin/escrows/${escrowId}/timeline`);
    return response.data;
  },

  async getEscrowMessages(escrowId: string) {
    const response = await apiClient.get(`/admin/escrows/${escrowId}/messages`);
    return response.data;
  },
};