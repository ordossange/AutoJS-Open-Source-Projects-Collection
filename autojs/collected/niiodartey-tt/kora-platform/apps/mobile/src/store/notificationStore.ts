// apps/mobile/src/store/notificationStore.ts
import { create } from 'zustand';
import { apiClient } from '../services/api/client';

interface Notification {
  id: string;
  type: string;
  title: string;
  body: string;
  data: Record<string, any>;
  createdAt: string;
  read: boolean;
}

interface UnreadCounts {
  chat: Record<string, number>; // chatId -> count
  escrow: number;
  total: number;
}

interface NotificationState {
  notifications: Notification[];
  unreadCounts: UnreadCounts;

  // Actions
  setNotifications: (notifications: Notification[]) => void;
  addNotification: (notification: Notification) => void;
  markAsRead: (notificationId: string) => void;
  markAllAsRead: () => void;
  incrementUnread: (type: 'chat' | 'escrow', chatId?: string) => void;
  clearUnread: (type: 'chat' | 'escrow', chatId?: string) => void;
  getTotalUnread: () => number;
  getChatUnread: (chatId: string) => number;
  loadUnreadCounts: () => Promise<void>;
  setUnreadCounts: (counts: UnreadCounts) => void;
}

export const useNotificationStore = create<NotificationState>((set, get) => ({
  notifications: [],
  unreadCounts: {
    chat: {},
    escrow: 0,
    total: 0,
  },

  setNotifications: (notifications) => {
    set({ notifications });
  },

  addNotification: (notification) => {
    set((state) => ({
      notifications: [notification, ...state.notifications],
    }));

    // Auto-increment unread
    if (!notification.read) {
      if (notification.type === 'chat' && notification.data?.chatId) {
        get().incrementUnread('chat', notification.data.chatId);
      } else if (notification.type === 'escrow') {
        get().incrementUnread('escrow');
      }
    }
  },

  markAsRead: (notificationId) => {
    set((state) => ({
      notifications: state.notifications.map((n) =>
        n.id === notificationId ? { ...n, read: true } : n
      ),
    }));

    // Decrement total unread count
    set((state) => ({
      unreadCounts: {
        ...state.unreadCounts,
        total: Math.max(0, state.unreadCounts.total - 1),
      },
    }));
  },

  markAllAsRead: () => {
    set((state) => ({
      notifications: state.notifications.map((n) => ({ ...n, read: true })),
      unreadCounts: {
        chat: {},
        escrow: 0,
        total: 0,
      },
    }));
  },

  incrementUnread: (type, chatId) => {
    set((state) => {
      const newCounts = { ...state.unreadCounts };

      if (type === 'chat' && chatId) {
        newCounts.chat[chatId] = (newCounts.chat[chatId] || 0) + 1;
      } else if (type === 'escrow') {
        newCounts.escrow += 1;
      }

      // Recalculate total
      newCounts.total =
        Object.values(newCounts.chat).reduce((sum, count) => sum + count, 0) +
        newCounts.escrow;

      return { unreadCounts: newCounts };
    });
  },

  clearUnread: (type, chatId) => {
    set((state) => {
      const newCounts = { ...state.unreadCounts };

      if (type === 'chat' && chatId) {
        delete newCounts.chat[chatId];
      } else if (type === 'escrow') {
        newCounts.escrow = 0;
      }

      // Recalculate total
      newCounts.total =
        Object.values(newCounts.chat).reduce((sum, count) => sum + count, 0) +
        newCounts.escrow;

      return { unreadCounts: newCounts };
    });
  },

  getTotalUnread: () => {
    return get().unreadCounts.total;
  },

  getChatUnread: (chatId) => {
    return get().unreadCounts.chat[chatId] || 0;
  },

  setUnreadCounts: (counts) => {
    set({ unreadCounts: counts });
  },

  loadUnreadCounts: async () => {
    try {
      const response = await apiClient.get('/notifications/unread-counts');
      const counts = response.data;
      
      set({ 
        unreadCounts: {
          chat: counts.chat || {},
          escrow: counts.escrow || 0,
          total: counts.total || 0,
        }
      });
      
      console.log('✅ Loaded unread counts:', counts);
    } catch (error) {
      console.error('Failed to load unread counts:', error);
    }
  },
}));