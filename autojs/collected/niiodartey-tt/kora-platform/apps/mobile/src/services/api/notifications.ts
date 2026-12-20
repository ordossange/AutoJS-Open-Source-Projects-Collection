// apps/mobile/src/services/api/notification.ts
import { apiClient } from './client';

export interface NotificationResponse {
  id: string;
  type: 'PUSH' | 'EMAIL' | 'SMS';
  channel: 'MOBILE' | 'WEB';
  title: string;
  body: string;
  data: {
    type?: 'escrow' | 'chat' | 'system';
    escrowId?: string;
    chatId?: string;
    status?: string;
  };
  read: boolean;
  createdAt: string;
}

export interface NotificationListResponse {
  data: NotificationResponse[];
  total: number;
  unread: number;
}

export interface UnreadCountsResponse {
  chat: Record<string, number>;
  escrow: number;
  total: number;
}

class NotificationApiService {
  /**
   * Fetch user notifications
   */
  async getNotifications(params?: {
    limit?: number;
    page?: number;
    unreadOnly?: boolean;
  }): Promise<NotificationListResponse> {
    try {
      const response = await apiClient.get('/notifications', params);
      return response.data;
    } catch (error: any) {
      const message = error?.message || 'Failed to fetch notifications';
      throw new Error(message);
    }
  }

  /**
   * Get unread counts
   */
  async getUnreadCounts(): Promise<UnreadCountsResponse> {
    try {
      const response = await apiClient.get('/notifications/unread-counts');
      return response.data;
    } catch (error: any) {
      const message = error?.message || 'Failed to fetch unread counts';
      throw new Error(message);
    }
  }

  /**
   * Mark single notification as read
   */
  async markAsRead(notificationId: string): Promise<void> {
    try {
      await apiClient.post(`/notifications/${notificationId}/read`);
    } catch (error: any) {
      const message = error?.message || 'Failed to mark notification as read';
      throw new Error(message);
    }
  }

  /**
   * Mark all notifications as read
   */
  async markAllAsRead(): Promise<void> {
    try {
      await apiClient.post('/notifications/mark-all-read');
    } catch (error: any) {
      const message = error?.message || 'Failed to mark all as read';
      throw new Error(message);
    }
  }

  /**
   * Delete notification
   */
  async deleteNotification(notificationId: string): Promise<void> {
    try {
      await apiClient.delete(`/notifications/${notificationId}`);
    } catch (error: any) {
      const message = error?.message || 'Failed to delete notification';
      throw new Error(message);
    }
  }
}

export default new NotificationApiService();