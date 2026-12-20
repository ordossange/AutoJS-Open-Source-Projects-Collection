// apps/mobile/src/services/api/dashboard.ts
import { apiClient } from './client';

export interface DashboardStats {
  totalEscrows: number;
  totalVolume: string;
  pendingFunding: number;
  pendingRelease: number;
  inDispute: number;
  fundsUnderProtection: number;
  totalSaleValue: number;
  totalPurchaseValue: number;
  completedEscrows: number;
  cancelledEscrows: number;
  disputedEscrows: number;
  goodsShippedEscrows: number;      // ✅ NEW
  goodsDeliveredEscrows: number;
  
  stats: {
    asBuyer: {
      total: number;
      active: number;
      completed: number;
      volume: string;
    };
    asSeller: {
      total: number;
      active: number;
      completed: number;
      volume: string;
    };
  };
  recentActivity: Array<{
    id: string;
    description: string;
    status: 'PENDING' | 'FUNDED' | 'COMPLETED' | 'DISPUTED' | 'CANCELLED';
    amount: string;
    createdAt: string;
  }>;
}

class DashboardApiService {
  async getDashboardStats(): Promise<DashboardStats> {
    try {
      // Ensure the backend endpoint provides all fields listed in DashboardStats
      const response = await apiClient.get('/escrow/dashboard/stats');
      return response.data;
    } catch (error: any) {
      const message = error?.message || 'Failed to fetch dashboard stats';
      throw new Error(message);
    }
  }
}

export default new DashboardApiService();