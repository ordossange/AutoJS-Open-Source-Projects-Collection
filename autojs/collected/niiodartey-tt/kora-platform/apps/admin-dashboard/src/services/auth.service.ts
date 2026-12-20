// FILE: apps/admin-dashboard/src/services/auth.service.ts
import { apiClient } from '@/lib/api-client';

export interface AdminUser {
  id: string;
  email: string;
  firstName: string;
  lastName: string;
  role: 'SUPER_ADMIN' | 'ADMIN' | 'SUPPORT' | 'FINANCE';
  status: 'ACTIVE' | 'SUSPENDED';
  twoFactorEnabled: boolean;
  lastLoginAt?: string;
  createdAt: string;
}

export interface LoginResponse {
  requiresTwoFactor: boolean;
  accessToken?: string;
  refreshToken?: string;
  user?: AdminUser;
  tempToken?: string;
}

export const authService = {
  async login(email: string, password: string): Promise<LoginResponse> {
    const response = await apiClient.post<LoginResponse>(
      '/admin/auth/login',
      { email, password }
    );
    
    // ✅ FIX: Backend returns data directly, not wrapped
    const result = response.data;
    
    if (!result.requiresTwoFactor && result.accessToken) {
      localStorage.setItem('admin_access_token', result.accessToken);
      localStorage.setItem('admin_refresh_token', result.refreshToken!);
      if (result.user) {
        localStorage.setItem('admin_user', JSON.stringify(result.user));
      }
    }
    
    return result;
  },

  async verifyTwoFactor(tempToken: string, code: string): Promise<LoginResponse> {
    const response = await apiClient.post<LoginResponse>(
      '/admin/auth/verify-2fa',
      { tempToken, code }
    );
    
    // ✅ FIX: Backend returns data directly, not wrapped
    const result = response.data;
    
    if (result.accessToken) {
      localStorage.setItem('admin_access_token', result.accessToken);
      localStorage.setItem('admin_refresh_token', result.refreshToken!);
      if (result.user) {
        localStorage.setItem('admin_user', JSON.stringify(result.user));
      }
    }
    
    return result;
  },

  async logout(): Promise<void> {
    try {
      await apiClient.post('/admin/auth/logout');
    } finally {
      localStorage.removeItem('admin_access_token');
      localStorage.removeItem('admin_refresh_token');
      localStorage.removeItem('admin_user');
    }
  },

  async getCurrentUser(): Promise<AdminUser> {
    const response = await apiClient.get<AdminUser>('/admin/auth/me');
    // ✅ FIX: Backend returns user directly, not wrapped
    const user = response.data;
    localStorage.setItem('admin_user', JSON.stringify(user));
    return user;
  },

  isAuthenticated(): boolean {
    if (typeof window === 'undefined') return false;
    return !!localStorage.getItem('admin_access_token');
  },

  getStoredUser(): AdminUser | null {
    if (typeof window === 'undefined') return null;
    const userStr = localStorage.getItem('admin_user');
    return userStr ? JSON.parse(userStr) : null;
  },
};