// FILE: apps/admin-dashboard/src/services/finance.service.ts
import { apiClient } from '@/lib/api-client';

export interface FinanceOverview {
  totalRevenue: string;
  todayRevenue: string;
  monthRevenue: string;
  revenueGrowth: string;
  escrowVolume: string;
  totalTransactions: number;
  pendingWithdrawals: string;
}

export interface RevenueChart {
  date: string;
  revenue: string;
}

export interface TransactionByType {
  type: string;
  status: string;
  count: number;
  totalAmount: string;
}

export interface TopRevenueUser {
  userId: string;
  user: {
    firstName: string;
    lastName: string;
    email: string | null;
  } | null;
  totalRevenue: string;
  transactionCount: number;
}

export interface WithdrawalStats {
  byStatus: Array<{
    status: string;
    count: number;
    totalAmount: string;
  }>;
  totalVolume: string;
  todayWithdrawals: number;
  pendingCount: number;
}

export interface EscrowStats {
  byStatus: Array<{
    status: string;
    count: number;
    totalAmount: string;
    totalFees: string;
  }>;
  totalFunded: string;
  avgEscrowAmount: string;
  completionRate: string;
}

export interface RecentTransaction {
  id: string;
  reference: string;
  type: string;
  status: string;
  amount: string;
  fee: string;
  currency: string;
  createdAt: string;
  completedAt: string | null;
  user: {
    id: string;
    firstName: string;
    lastName: string;
  } | null;
  escrow: {
    id: string;
    reference: string;
  } | null;
}

export interface PaymentMethodStat {
  method: string;
  count: number;
  totalAmount: string;
}

export const financeService = {
  async getOverview(): Promise<FinanceOverview> {
    const response = await apiClient.get('/admin/finance/overview');
    return response.data;
  },

  async getRevenueChart(days: number = 30): Promise<RevenueChart[]> {
    const response = await apiClient.get('/admin/finance/revenue-chart', {
      params: { days },
    });
    return response.data;
  },

  async getTransactionsByType(): Promise<TransactionByType[]> {
    const response = await apiClient.get('/admin/finance/transactions-by-type');
    return response.data;
  },

  async getTransactionVolume(days: number = 30): Promise<any[]> {
    const response = await apiClient.get('/admin/finance/transaction-volume', {
      params: { days },
    });
    return response.data;
  },

  async getTopRevenueUsers(limit: number = 10): Promise<TopRevenueUser[]> {
    const response = await apiClient.get('/admin/finance/top-revenue-users', {
      params: { limit },
    });
    return response.data;
  },

  async getWithdrawalStats(): Promise<WithdrawalStats> {
    const response = await apiClient.get('/admin/finance/withdrawal-stats');
    return response.data;
  },

  async getEscrowStats(): Promise<EscrowStats> {
    const response = await apiClient.get('/admin/finance/escrow-stats');
    return response.data;
  },

  async getRecentTransactions(limit: number = 50): Promise<RecentTransaction[]> {
    const response = await apiClient.get('/admin/finance/recent-transactions', {
      params: { limit },
    });
    return response.data;
  },

  async getPaymentMethodStats(): Promise<PaymentMethodStat[]> {
    const response = await apiClient.get('/admin/finance/payment-methods');
    return response.data;
  },

  async getTransactionById(transactionId: string) {
    const response = await apiClient.get(`/admin/finance/transactions/${transactionId}`);
    return response.data;
  },

  async getTransactionLedgerEntries(transactionId: string) {
    const response = await apiClient.get(`/admin/finance/transactions/${transactionId}/ledger-entries`);
    return response.data;
  },
};