// apps/admin-dashboard/src/services/analytics.service.ts
import { apiClient } from '@/lib/api-client';

export interface AnalyticsOverview {
  period: {
    start: string;
    end: string;
  };
  transactions: {
    total: number;
    byType: Array<{ type: string; count: number; volume: string }>;
    byStatus: Array<{ status: string; count: number }>;
    successRate: string;
    failureRate: string;
    totalVolume: string;
    totalFees: string;
  };
  escrows: {
    total: number;
    byStatus: Array<{ status: string; count: number; volume: string; fees: string }>;
    avgAmount: string;
    completionRate: string;
    fundingRate: string;
  };
  disputes: {
    total: number;
    byStatus: Array<{ status: string; count: number }>;
    resolved: number;
    resolutionRate: string;
    disputeRate: string;
    avgResolutionTime: string;
  };
  users: {
    total: number;
    active: number;
    byStatus: Array<{ status: string; count: number }>;
    byKycStatus: Array<{ status: string; count: number }>;
  };
  revenue: {
    totalFeeRevenue: string;
    escrowVolume: string;
    escrowFees: string;
    withdrawalVolume: string;
    withdrawalFees: string;
    avgTransactionValue: string;
  };
}

export interface ChartData {
  date: string;
  [key: string]: any;
}

export interface TopUser {
  userId: string;
  user: {
    firstName: string;
    lastName: string;
    email: string;
  } | null;
  totalVolume?: string;
  transactionCount: number;
}

class AnalyticsService {
  async getOverview(params?: { startDate?: string; endDate?: string }): Promise<AnalyticsOverview> {
    const response = await apiClient.get('/admin/analytics/overview', { params });
    return response.data;
  }

  async getRevenueChart(days?: number): Promise<ChartData[]> {
    const response = await apiClient.get('/admin/analytics/revenue-chart', {
      params: { days },
    });
    return response.data;
  }

  async getTransactionVolumeChart(days?: number): Promise<ChartData[]> {
    const response = await apiClient.get('/admin/analytics/transaction-volume-chart', {
      params: { days },
    });
    return response.data;
  }

  async getEscrowDistribution(): Promise<Array<{ status: string; count: number; volume: string }>> {
    const response = await apiClient.get('/admin/analytics/escrow-distribution');
    return response.data;
  }

  async getUserGrowthChart(days?: number): Promise<ChartData[]> {
    const response = await apiClient.get('/admin/analytics/user-growth-chart', {
      params: { days },
    });
    return response.data;
  }

  async getTopUsers(limit?: number, metric?: 'volume' | 'transactions'): Promise<TopUser[]> {
    const response = await apiClient.get('/admin/analytics/top-users', {
      params: { limit, metric },
    });
    return response.data;
  }

  async getPaymentMethods(): Promise<Array<{ method: string; count: number; volume: string; fees: string }>> {
    const response = await apiClient.get('/admin/analytics/payment-methods');
    return response.data;
  }

  async getDisputeResolutions(): Promise<Array<{ resolution: string; count: number }>> {
    const response = await apiClient.get('/admin/analytics/dispute-resolutions');
    return response.data;
  }

  async exportReport(params: {
    startDate?: string;
    endDate?: string;
    format: 'csv' | 'json';
  }): Promise<any> {
    const response = await apiClient.get('/admin/analytics/export', {
      params,
      responseType: params.format === 'csv' ? 'blob' : 'json',
    });

    if (params.format === 'csv') {
      // Trigger download
      const url = window.URL.createObjectURL(new Blob([response.data]));
      const link = document.createElement('a');
      link.href = url;
      link.setAttribute('download', `analytics-report-${new Date().toISOString().split('T')[0]}.csv`);
      document.body.appendChild(link);
      link.click();
      link.remove();
    }

    return response.data;
  }
}

export const analyticsService = new AnalyticsService();