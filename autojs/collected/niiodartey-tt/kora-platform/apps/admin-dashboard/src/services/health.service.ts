// FILE: apps/admin-dashboard/src/services/health.service.ts
import { apiClient } from '@/lib/api-client';

export interface SystemHealth {
  status: 'healthy' | 'degraded' | 'unhealthy';
  timestamp: string;
  uptime: string;
  database: DatabaseHealth;
  redis: RedisHealth;
  errors: ErrorRates;
  transactions: TransactionMetrics;
  queues: QueueMetrics;
}

export interface DatabaseHealth {
  status: 'healthy' | 'degraded' | 'unhealthy';
  latency: string;
  activeConnections: number;
  databaseSize: string;
  slowQueries: number;
  details: {
    healthy: boolean;
    latencyMs?: number;
    error?: string;
  };
}

export interface RedisHealth {
  status: 'healthy' | 'degraded' | 'unhealthy';
  latency: string;
  connectedClients: number;
  totalConnections: number;
  usedMemory: string;
  details: {
    healthy: boolean;
    latencyMs?: number;
    error?: string;
  };
}

export interface ErrorRates {
  status: 'healthy' | 'degraded' | 'unhealthy';
  lastHourErrors: number;
  last5MinErrors: number;
  criticalErrors: number;
  errorRatePerMinute: number;
  details: {
    healthy: boolean;
  };
}

export interface TransactionMetrics {
  status: 'healthy' | 'degraded' | 'unhealthy';
  pendingCount: number;
  recentCompleted: number;
  recentFailed: number;
  successRate: string;
  avgProcessingTime: string;
  details: {
    healthy: boolean;
  };
}

export interface QueueMetrics {
  status: 'healthy' | 'degraded' | 'unhealthy';
  pendingWithdrawals: number;
  pendingDisputes: number;
  activeEscrows: number;
  details: {
    healthy: boolean;
  };
}

export interface SystemError {
  id: string;
  level: string;
  service: string;
  message: string;
  stack: string | null;
  metadata: any;
  createdAt: string;
}

export interface ErrorByService {
  service: string;
  level: string;
  count: number;
}

export interface ApiMetrics {
  requestsPerMinute: number;
  recentRequests: number;
}

export const healthService = {
  async getSystemHealth(): Promise<SystemHealth> {
    const response = await apiClient.get('/admin/health/system');
    return response.data;
  },

  async getDatabaseHealth(): Promise<DatabaseHealth> {
    const response = await apiClient.get('/admin/health/database');
    return response.data;
  },

  async getRedisHealth(): Promise<RedisHealth> {
    const response = await apiClient.get('/admin/health/redis');
    return response.data;
  },

  async getRecentErrors(limit: number = 50): Promise<SystemError[]> {
    const response = await apiClient.get('/admin/health/errors', {
      params: { limit },
    });
    return response.data;
  },

  async getErrorsByService(hours: number = 24): Promise<ErrorByService[]> {
    const response = await apiClient.get('/admin/health/errors/by-service', {
      params: { hours },
    });
    return response.data;
  },

  async getApiMetrics(): Promise<ApiMetrics> {
    const response = await apiClient.get('/admin/health/api-metrics');
    return response.data;
  },
};