// apps/backend/src/escrow/dto/dashboard-stats.dto.ts

export interface DashboardStatsDto {
  // High-Level Summary (Combined Roles)
  totalEscrows: number;
  totalVolume: string;
  
  // Actionable Status Counts (Combined)
  pendingFunding: number;
  pendingRelease: number;
  inDispute: number;
  
  // Metrics
  totalSaleValue: number;
  totalPurchaseValue: number;
  fundsUnderProtection: number;
  fundedEscrows: number;
  
  // ✅ NEW: Disputed funds metrics
  disputedFundsAmount: number; // Total amount in DISPUTED escrows
  
  completedEscrows: number;
  cancelledEscrows: number;
  disputedEscrows: number;
  goodsShippedEscrows: number;
  goodsDeliveredEscrows: number;

  // Role-Based Statistics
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

  // Recent Activity
  recentActivity: Array<{
    id: string;
    description: string;
    status: 'PENDING' | 'FUNDED' | 'COMPLETED' | 'DISPUTED' | 'CANCELLED';
    amount: string;
    createdAt: Date;
    buyerId?: string;
  }>;
}