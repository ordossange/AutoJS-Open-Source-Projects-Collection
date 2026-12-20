// apps/admin-dashboard/src/services/dashboard.service.ts
import { apiClient, ApiResponse } from '@/lib/api-client';

export interface DashboardMetrics {
  // User metrics
  totalUsers: number;
  totalUsersChange: number;
  activeUsersNow: number;        // Currently online (last 15min activity)
  activeUsersToday: number;      // Logged in today

  // Escrows
  activeEscrows: number;
  activeEscrowsChange: number;

  // Revenue
  totalRevenue: string;
  totalRevenueChange: string;
  monthlyGrowth: number;

  // Disputes
  pendingDisputes: number;
  pendingDisputesChange: number;
}

export interface SystemHealth {
  apiLatency: number;
  databaseConnections: number;
  redisHitRate: number;
  activeWebSockets: number;
  status: 'healthy' | 'degraded' | 'down';
  api?: boolean;  // For backward compatibility
  database?: boolean;  // For backward compatibility
  uptime?: number;  // For backward compatibility
}

export interface ActivityFeedItem {
  id: string;
  type: 'escrow_created' | 'payment_completed' | 'dispute_opened' | 'user_registered';
  title: string;
  description: string;
  timestamp: string;
}

export const dashboardService = {
  async getMetrics(): Promise<DashboardMetrics> {
    const response = await apiClient.get<ApiResponse<DashboardMetrics>>(
      '/admin/dashboard/metrics'
    );
    return response.data.data!;
  },

  async getSystemHealth(): Promise<SystemHealth> {
    const response = await apiClient.get<ApiResponse<SystemHealth>>(
      '/admin/dashboard/system-health'
    );
    return response.data.data!;
  },

  async getActivityFeed(limit: number = 10): Promise<ActivityFeedItem[]> {
    const response = await apiClient.get<ApiResponse<ActivityFeedItem[]>>(
      '/admin/dashboard/activity-feed',
      { params: { limit } }
    );
    return response.data.data!;
  },
};