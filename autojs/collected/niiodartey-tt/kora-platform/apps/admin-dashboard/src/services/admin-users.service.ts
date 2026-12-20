// apps/admin-dashboard/src/services/admin-users.service.ts
import { apiClient } from '@/lib/api-client';

export interface AdminUser {
  id: string;
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  role: 'ADMIN' | 'SUPER_ADMIN';
  isActive: boolean;
  emailVerified: boolean;
  phoneVerified: boolean;
  lastLoginAt: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface AdminActivity {
  id: string;
  userId: string;
  action: string;
  entity: string;
  entityId: string | null;
  description: string | null;
  ipAddress: string | null;
  userAgent: string | null;
  timestamp: string;
  user: {
    firstName: string;
    lastName: string;
    email: string;
  };
}

export interface AdminStats {
  totalAdmins: number;
  activeAdmins: number;
  inactiveAdmins: number;
  superAdmins: number;
  regularAdmins: number;
  recentLogins: number;
}

class AdminUsersService {
  async getAllAdmins(): Promise<AdminUser[]> {
    const response = await apiClient.get('/admin/admin-users');
    return response.data.data;
  }

  async getAdminById(id: string): Promise<AdminUser> {
    const response = await apiClient.get(`/admin/admin-users/${id}`);
    return response.data.data;
  }

  async getAdminStats(): Promise<AdminStats> {
    const response = await apiClient.get('/admin/admin-users/stats');
    return response.data.data;
  }

  async getAdminActivity(id: string, limit?: number): Promise<AdminActivity[]> {
    const response = await apiClient.get(`/admin/admin-users/${id}/activity`, {
      params: { limit },
    });
    return response.data.data;
  }

  async createAdmin(data: {
    email: string;
    phone: string;
    firstName: string;
    lastName: string;
    password: string;
    role: 'ADMIN' | 'SUPER_ADMIN';
  }): Promise<AdminUser> {
    const response = await apiClient.post('/admin/admin-users', data);
    return response.data.data;
  }

  async updateAdmin(
    id: string,
    data: {
      email?: string;
      phone?: string;
      firstName?: string;
      lastName?: string;
      role?: 'ADMIN' | 'SUPER_ADMIN';
      isActive?: boolean;
    }
  ): Promise<AdminUser> {
    const response = await apiClient.put(`/admin/admin-users/${id}`, data);
    return response.data.data;
  }

  async resetAdminPassword(
    id: string,
    newPassword: string
  ): Promise<{ success: boolean; message: string }> {
    const response = await apiClient.patch(
      `/admin/admin-users/${id}/reset-password`,
      { newPassword }
    );
    return response.data;
  }

  async toggleAdminStatus(
    id: string,
    isActive: boolean
  ): Promise<AdminUser> {
    const response = await apiClient.patch(
      `/admin/admin-users/${id}/toggle-status`,
      { isActive }
    );
    return response.data.data;
  }

  async deleteAdmin(id: string): Promise<void> {
    await apiClient.delete(`/admin/admin-users/${id}`);
  }
}

export const adminUsersService = new AdminUsersService();