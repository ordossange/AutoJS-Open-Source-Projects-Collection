// FILE: apps/admin-dashboard/src/services/disputes.service.ts
import { apiClient } from '@/lib/api-client';

export interface Dispute {
  id: string;
  reference: string;
  reason: string;
  description: string;
  status: 'OPEN' | 'UNDER_REVIEW' | 'RESOLVED_BUYER' | 'RESOLVED_SELLER' | 'RESOLVED_SPLIT' | 'ESCALATED' | 'CLOSED';
  buyerAmount: string | null;
  sellerAmount: string | null;
  openedAt: string;
  resolvedAt: string | null;
  createdAt: string;
  escrow: {
    id: string;
    reference: string;
    amount: string;
    currency: string;
    status: string;
    buyer: {
      id: string;
      firstName: string;
      lastName: string;
    };
    seller: {
      id: string;
      firstName: string;
      lastName: string;
    };
  };
  initiator: {
    id: string;
    firstName: string;
    lastName: string;
  };
}

export interface DisputeDetails extends Dispute {
  escrow: {
    id: string;
    reference: string;
    amount: string;
    currency: string;
    status: string;
    buyer: {
      id: string;
      firstName: string;
      lastName: string;
      email: string | null;
      phone: string;
    };
    seller: {
      id: string;
      firstName: string;
      lastName: string;
      email: string | null;
      phone: string;
    };
    transactions: any[];
  };
  initiator: {
    id: string;
    firstName: string;
    lastName: string;
    email: string | null;
    phone: string;
  };
  timeline: any[];
}

export interface PaginatedDisputes {
  data: Dispute[];
  pagination: {
    page: number;
    pageSize: number;
    total: number;
    totalPages: number;
  };
}

export interface DisputeStatistics {
  total: number;
  byStatus: Record<string, number>;
  recentDisputes: number;
  avgResolutionTime: number;
}

export const disputesService = {
  async getDisputes(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    status?: string;
    sortBy?: string;
    sortOrder?: 'asc' | 'desc';
  }): Promise<PaginatedDisputes> {
    const response = await apiClient.get('/admin/disputes', { params });
    return response.data;
  },

  async getDisputeDetails(disputeId: string): Promise<DisputeDetails> {
    const response = await apiClient.get(`/admin/disputes/${disputeId}`);
    return response.data;
  },

  async getStatistics(): Promise<DisputeStatistics> {
    const response = await apiClient.get('/admin/disputes/statistics');
    return response.data;
  },

  async resolveDispute(
    disputeId: string,
    resolution: {
      decision: 'BUYER' | 'SELLER' | 'SPLIT';
      buyerAmount?: string;
      sellerAmount?: string;
      notes?: string;
    }
  ): Promise<Dispute> {
    const response = await apiClient.post(
      `/admin/disputes/${disputeId}/resolve`,
      resolution
    );
    return response.data;
  },

  async updateDisputeStatus(
    disputeId: string,
    status: string,
    notes?: string
  ): Promise<Dispute> {
    const response = await apiClient.put(
      `/admin/disputes/${disputeId}/status`,
      { status, notes }
    );
    return response.data;
  },
};