// FILE: apps/admin-dashboard/src/services/audit.service.ts
import { apiClient } from '@/lib/api-client';

export interface AuditLog {
  id: string;
  userId: string | null;
  actorId: string | null;
  description: string | null;
  action: string;
  entity: string;
  entityId: string | null;
  entityType: string | null;
  reason: string | null;
  before: any;
  after: any;
  ipAddress: string | null;
  userAgent: string | null;
  timestamp: string;
  metadata: any;
  user: {
    id: string;
    firstName: string;
    lastName: string;
    email: string | null;
  } | null;
}

export interface PaginatedAuditLogs {
  data: AuditLog[];
  pagination: {
    page: number;
    pageSize: number;
    total: number;
    totalPages: number;
  };
}

export interface ActivityStats {
  totalLogs: number;
  last24HoursCount: number;
  last7DaysCount: number;
  byAction: Array<{ action: string; count: number }>;
  byEntity: Array<{ entity: string; count: number }>;
  topActiveUsers: Array<{
    userId: string;
    user: {
      firstName: string;
      lastName: string;
      email: string | null;
    } | null;
    activityCount: number;
  }>;
  adminActions: number;
}

export interface ActivityTimeline {
  hour: string;
  total: number;
  [key: string]: any;
}

export interface SuspiciousActivity {
  multipleFailedLogins: number;
  unusualIpChanges: number;
  highVolumeUsers: number;
  adminActionsOutsideHours: number;
  details: {
    failedLogins: any[];
    ipChanges: Array<{ userId: string; ipCount: number }>;
    highVolume: Array<{ userId: string; actionCount: number; hour: string }>;
  };
}

export const auditService = {
  async getAuditLogs(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    userId?: string;
    action?: string;
    entity?: string;
    startDate?: string;
    endDate?: string;
    sortBy?: string;
    sortOrder?: 'asc' | 'desc';
  }): Promise<PaginatedAuditLogs> {
    const response = await apiClient.get('/admin/audit/logs', { params });
    return response.data;
  },

  async getAuditLogDetails(logId: string): Promise<AuditLog> {
    const response = await apiClient.get(`/admin/audit/logs/${logId}`);
    return response.data;
  },

  async getActivityStats(): Promise<ActivityStats> {
    const response = await apiClient.get('/admin/audit/stats');
    return response.data;
  },

  async getActivityTimeline(hours: number = 24): Promise<ActivityTimeline[]> {
    const response = await apiClient.get('/admin/audit/timeline', {
      params: { hours },
    });
    return response.data;
  },

  async getUserActivity(userId: string, limit: number = 50): Promise<AuditLog[]> {
    const response = await apiClient.get(`/admin/audit/user/${userId}`, {
      params: { limit },
    });
    return response.data;
  },

  async getAdminActions(days: number = 7, limit: number = 100): Promise<AuditLog[]> {
    const response = await apiClient.get('/admin/audit/admin-actions', {
      params: { days, limit },
    });
    return response.data;
  },

  async getSuspiciousActivity(days: number = 7): Promise<SuspiciousActivity> {
    const response = await apiClient.get('/admin/audit/suspicious', {
      params: { days },
    });
    return response.data;
  },
};