// apps/admin-dashboard/src/services/settings.service.ts
import { apiClient } from '@/lib/api-client';

export interface SystemConfig {
  id: string;
  key: string;
  value: string;
  description: string | null;
  isEncrypted: boolean;
  createdAt: string;
  updatedAt: string;
}

export interface FeatureFlag {
  id: string;
  key: string;
  isEnabled: boolean;
  rolloutPercentage: number;
  userWhitelist: string[];
  description: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface FeeConfiguration {
  id: string;
  feeType: string;
  currency: string;
  percentage: string;
  minAmount: string;
  maxAmount: string;
  vatRate: string;
  name: string | null;
  description: string | null;
  isActive: boolean;
  effectiveFrom: string;
  effectiveTo: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface NotificationTemplate {
  id: string;
  code: string;
  channel: string;
  language: string;
  subject: string | null;
  body: string;
  isActive: boolean;
  createdAt: string;
  updatedAt: string;
  name?: string; // For UI display
  event?: string; // For UI display
}

class SettingsService {
  // ==================== SYSTEM CONFIG ====================

  async getSystemConfigs(): Promise<SystemConfig[]> {
    const response = await apiClient.get('/admin/settings/system-configs');
    return response.data;
  }

  async getSystemConfigByKey(key: string): Promise<SystemConfig> {
    const response = await apiClient.get(`/admin/settings/system-configs/${key}`);
    return response.data;
  }

  async updateSystemConfig(key: string, value: string, description?: string): Promise<SystemConfig> {
    const response = await apiClient.put(`/admin/settings/system-configs/${key}`, {
      value,
      description,
    });
    return response.data;
  }

  async deleteSystemConfig(key: string): Promise<void> {
    await apiClient.delete(`/admin/settings/system-configs/${key}`);
  }

  // ==================== FEATURE FLAGS ====================

  async getFeatureFlags(): Promise<FeatureFlag[]> {
    const response = await apiClient.get('/admin/settings/feature-flags');
    return response.data;
  }

  async getFeatureFlagByKey(key: string): Promise<FeatureFlag> {
    const response = await apiClient.get(`/admin/settings/feature-flags/${key}`);
    return response.data;
  }

  async createFeatureFlag(data: {
    key: string;
    isEnabled: boolean;
    rolloutPercentage?: number;
    userWhitelist?: string[];
    description?: string;
  }): Promise<FeatureFlag> {
    const response = await apiClient.post('/admin/settings/feature-flags', data);
    return response.data;
  }

  async updateFeatureFlag(
    key: string,
    data: {
      isEnabled?: boolean;
      rolloutPercentage?: number;
      userWhitelist?: string[];
      description?: string;
    }
  ): Promise<FeatureFlag> {
    const response = await apiClient.put(`/admin/settings/feature-flags/${key}`, data);
    return response.data;
  }

  async deleteFeatureFlag(key: string): Promise<void> {
    await apiClient.delete(`/admin/settings/feature-flags/${key}`);
  }

  // ==================== FEE CONFIGURATIONS ====================

  async getFeeConfig(): Promise<any> {
    const response = await apiClient.get('/admin/settings/fee-config');
    return response.data;
  }

  async updateFeeConfig(data: any): Promise<any> {
    const response = await apiClient.put('/admin/settings/fee-config', data);
    return response.data;
  }

  async getFeeConfigurationById(id: string): Promise<FeeConfiguration> {
    const response = await apiClient.get(`/admin/settings/fee-configurations/${id}`);
    return response.data;
  }

  async createFeeConfiguration(data: {
    feeType: string;
    currency: string;
    percentage: string;
    minAmount: string;
    maxAmount: string;
    vatRate: string;
    name?: string;
    description?: string;
    effectiveFrom?: string;
  }): Promise<FeeConfiguration> {
    const response = await apiClient.post('/admin/settings/fee-configurations', data);
    return response.data;
  }

  async updateFeeConfiguration(
    id: string,
    data: {
      percentage?: string;
      minAmount?: string;
      maxAmount?: string;
      vatRate?: string;
      name?: string;
      description?: string;
    }
  ): Promise<FeeConfiguration> {
    const response = await apiClient.put(`/admin/settings/fee-configurations/${id}`, data);
    return response.data;
  }

  async deactivateFeeConfiguration(id: string): Promise<FeeConfiguration> {
    const response = await apiClient.delete(`/admin/settings/fee-configurations/${id}`);
    return response.data;
  }

  async getFeeHistory(feeType: string): Promise<FeeConfiguration[]> {
    const response = await apiClient.get(`/admin/settings/fee-configurations/history/${feeType}`);
    return response.data;
  }

  // ==================== NOTIFICATION TEMPLATES ====================

  async getNotificationTemplates(): Promise<NotificationTemplate[]> {
    const response = await apiClient.get('/admin/settings/notification-templates');
    return response.data;
  }

  async getNotificationTemplateById(id: string): Promise<NotificationTemplate> {
    const response = await apiClient.get(`/admin/settings/notification-templates/${id}`);
    return response.data;
  }

  async createNotificationTemplate(data: {
    code: string;
    channel: string;
    language: string;
    subject?: string;
    body: string;
    isActive: boolean;
  }): Promise<NotificationTemplate> {
    const response = await apiClient.post('/admin/settings/notification-templates', data);
    return response.data;
  }

  async updateNotificationTemplate(
    id: string,
    data: {
      subject?: string;
      body?: string;
      isActive?: boolean;
    }
  ): Promise<NotificationTemplate> {
    const response = await apiClient.put(`/admin/settings/notification-templates/${id}`, data);
    return response.data;
  }

  async deleteNotificationTemplate(id: string): Promise<void> {
    await apiClient.delete(`/admin/settings/notification-templates/${id}`);
  }

  // ==================== ADMIN PREFERENCES ====================

  async getAdminPreferences(): Promise<Record<string, any>> {
    const response = await apiClient.get('/admin/settings/preferences');
    return response.data;
  }

  async updateAdminPreferences(preferences: Record<string, any>): Promise<Record<string, any>> {
    const response = await apiClient.put('/admin/settings/preferences', preferences);
    return response.data;
  }

  // ==================== STATISTICS ====================

  async getSystemStatistics(): Promise<any> {
    const response = await apiClient.get('/admin/settings/statistics');
    return response.data;
  }
}

export const settingsService = new SettingsService();