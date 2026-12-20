// apps/mobile/src/services/socketService.ts
import io, { Socket } from 'socket.io-client';
import { useNotificationStore } from '../store/notificationStore';
import { useChatStore } from '../store/chatStore';
import * as SecureStore from 'expo-secure-store';

class SocketService {
  private socket: Socket | null = null;
  private currentUserId: string | null = null;
  private reconnectAttempts = 0;
  private maxReconnectAttempts = 5;
  private reconnectDelay = 3000;
  private escrowUpdateListeners: Array<(data: any) => void> = [];
  private isManuallyDisconnected = false; // NEW: Track manual disconnections

  async connect() {
    try {
      const accessToken = await SecureStore.getItemAsync('accessToken');
      
      if (!accessToken) {
        console.warn('No access token available for socket connection');
        return;
      }

      // Decode JWT to get userId (simple base64 decode)
      try {
        const payload = JSON.parse(
          atob(accessToken.split('.')[1])
        );
        this.currentUserId = payload.sub || payload.userId;
      } catch (error) {
        console.error('Failed to decode JWT:', error);
        return;
      }

      if (this.socket?.connected) {
        console.log('Socket already connected');
        return;
      }

      const USE_NGROK = process.env.EXPO_PUBLIC_USE_NGROK === 'true';
      const socketUrl = USE_NGROK 
        ? process.env.EXPO_PUBLIC_WS_URL_NGROK || 'http://localhost:3000'  // Keep wss:// as-is, don't replace
        : process.env.EXPO_PUBLIC_API_URL?.replace('/api', '') || 'http://localhost:3000';

      console.log('🔧 Socket URL:', socketUrl);

      this.socket = io(`${socketUrl}/chat`, {
        auth: { token: accessToken },
        transports: ['websocket', 'polling'],
        reconnection: true,
        reconnectionDelay: this.reconnectDelay,
        reconnectionAttempts: this.maxReconnectAttempts,
      });

      this.isManuallyDisconnected = false; // Reset flag on new connection
      this.setupEventListeners();
      
      console.log('🔌 Socket connecting...');
    } catch (error) {
      console.error('Socket connection error:', error);
    }
  }

  private setupEventListeners() {
    if (!this.socket) return;

    this.socket.on('connect', () => {
      console.log('✅ Socket connected:', this.socket?.id);
      this.reconnectAttempts = 0; // Reset counter on successful connection

      // Join user's personal notification room
      if (this.currentUserId) {
        this.socket?.emit('joinUserRoom', { userId: this.currentUserId }, (response: any) => {
          if (response?.success) {
            console.log(`✅ Joined user notification room: ${this.currentUserId}`);
          }
        });
      }
    });

    this.socket.on('disconnect', (reason) => {
      console.log('🔌 Socket disconnected:', reason);
      
      // CRITICAL FIX: Check reconnection attempts before reconnecting
      if (reason === 'io server disconnect') {
        if (this.reconnectAttempts < this.maxReconnectAttempts && !this.isManuallyDisconnected) {
          this.reconnectAttempts++;
          console.log(`🔄 Attempting reconnection (${this.reconnectAttempts}/${this.maxReconnectAttempts})...`);
          setTimeout(() => this.connect(), this.reconnectDelay);
        } else if (this.reconnectAttempts >= this.maxReconnectAttempts) {
          console.error('🔥 Max reconnection attempts reached - stopping reconnection');
          this.handleMaxReconnectReached();
        }
      }
    });

    this.socket.on('connect_error', (error) => {
      console.error('Socket connection error:', error.message);
      this.reconnectAttempts++;
      
      // CRITICAL FIX: Actually stop reconnection when max attempts reached
      if (this.reconnectAttempts >= this.maxReconnectAttempts) {
        console.error('🔥 Max reconnection attempts reached - closing socket');
        this.handleMaxReconnectReached();
      }
    });

    // Chat events
    this.socket.on('newMessage', (data) => {
      if (__DEV__) {
        console.log('📨 New message:', { chatId: data.chatId, senderId: data.senderId, type: data.type });
      }
      
      // Add message to chat store
      useChatStore.getState().addMessage(data.chatId, data);
      
      // Only increment unread if message is from someone else
      if (this.currentUserId && data.senderId !== this.currentUserId) {
        useNotificationStore.getState().incrementUnread('chat', data.chatId);
      }
    });

    this.socket.on('systemMessage', (data) => {
      console.log('📢 System message:', data);
      useChatStore.getState().addMessage(data.chatId, data);
    });

    this.socket.on('typing', (data) => {
      console.log('⌨️ User typing:', data);
      useChatStore.getState().setTyping(data.chatId, data.userId, data.isTyping);
    });

    this.socket.on('messagesRead', (data) => {
      console.log('✅ Messages read:', data);
      useChatStore.getState().markMessagesAsRead(data.chatId, data.userId);
    });

    // Notification events - ADD TO STORE
    this.socket.on('notification', (data) => {
      if (__DEV__) {
        console.log('🔔 Notification received:', { id: data.id, type: data.type, title: data.title });
      }
      
      // Transform backend notification to frontend format
      const notification = {
        id: data.id || String(Date.now()),
        type: data.type || 'system',
        title: data.title,
        body: data.body,
        data: data.data || {},
        createdAt: data.createdAt || new Date().toISOString(),
        read: false,
      };
      
      useNotificationStore.getState().addNotification(notification);
    });

    this.socket.on('escrowUpdate', (data) => {
      if (__DEV__) {
        console.log('🛡️ Escrow update:', { id: data.id, status: data.status });
      }
      
      // Notify all registered listeners
      this.escrowUpdateListeners.forEach(listener => {
        try {
          listener(data);
        } catch (error) {
          console.error('Error in escrow update listener:', error);
        }
      });
      
      useNotificationStore.getState().incrementUnread('escrow');
    });

    // NEW: Escrow status update event
    this.socket.on('escrowStatusUpdate', (data) => {
      if (__DEV__) {
        console.log('🔄 Escrow status update:', { id: data.id, status: data.status });
      }

      // Notify all registered listeners
      this.escrowUpdateListeners.forEach(listener => {
        try {
          listener(data);
        } catch (error) {
          console.error('Error in escrow status update listener:', error);
        }
      });
    });

    // NEW: Payment request status update event
    this.socket.on('paymentRequestStatusUpdate', (data) => {
      if (__DEV__) {
        console.log('💳 Payment request status update:', { id: data.id, status: data.status });
      }

      // Notify all registered listeners
      this.escrowUpdateListeners.forEach(listener => {
        try {
          listener(data);
        } catch (error) {
          console.error('Error in payment request status update listener:', error);
        }
      });
    });

    // Unread counts update event
    this.socket.on('unreadCountsUpdate', (data) => {
      if (__DEV__) {
        console.log('📊 Unread counts update:', { chat: data.chat, escrow: data.escrow });
      }
      useNotificationStore.getState().setUnreadCounts(data);
    });
  }

  // CRITICAL FIX: Handle max reconnection attempts
  private handleMaxReconnectReached() {
    console.error('🚫 Socket reconnection stopped - max attempts reached');
    
    // Force close the socket to stop Socket.IO's built-in reconnection
    if (this.socket) {
      this.socket.close();
      this.socket = null;
    }
    
    // Reset counter for future manual reconnection attempts
    this.reconnectAttempts = 0;
    
    // TODO: Optionally notify user via UI that connection failed
    // You could emit an event or update a global state here
  }

  // NEW: Manual reconnection method (for user-triggered retry)
  async reconnect() {
    console.log('🔄 Manual reconnection initiated...');
    this.reconnectAttempts = 0; // Reset counter for manual retry
    this.isManuallyDisconnected = false;
    await this.connect();
  }

  joinChat(chatId: string) {
    if (!this.socket?.connected) {
      console.warn('Socket not connected - cannot join chat');
      return;
    }

    this.socket.emit('joinChat', { chatId }, (response: any) => {
      // FIX: Handle cases where response might be undefined
      if (response && response.success) {
        console.log(`✅ Joined chat: ${chatId}`);
      } else if (response) {
        console.error('Failed to join chat:', response.error);
      } else {
        console.log(`✅ Joined chat: ${chatId} (no response from server)`);
      }
    });
  }

  leaveChat(chatId: string) {
    if (!this.socket?.connected) return;

    this.socket.emit('leaveChat', { chatId }, (response: any) => {
      // FIX: Handle cases where response might be undefined
      if (response && response.success) {
        console.log(`👋 Left chat: ${chatId}`);
      } else if (!response) {
        // Backend didn't send a response, but that's okay
        console.log(`👋 Left chat: ${chatId} (no response from server)`);
      }
    });
  }

  sendMessage(chatId: string, content: string, callback?: (response: any) => void) {
    if (!this.socket?.connected) {
      console.warn('Socket not connected - cannot send message');
      callback?.({ error: 'Socket not connected' });
      return;
    }

    this.socket.emit('sendMessage', { chatId, content }, (response: any) => {
      // FIX: Handle cases where response might be undefined
      if (response && response.success) {
        if (__DEV__) {
          console.log('✅ Message sent:', response.messageId);
        }
      } else if (response) {
        console.error('Failed to send message:', response.error);
      }
      callback?.(response);
    });
  }

  sendTyping(chatId: string, isTyping: boolean) {
    if (!this.socket?.connected) return;
    this.socket.emit('typing', { chatId, isTyping });
  }

  markAsRead(chatId: string) {
    if (!this.socket?.connected) return;

    this.socket.emit('markAsRead', { chatId }, (response: any) => {
      // FIX: Handle cases where response might be undefined
      if (response && response.success) {
        console.log(`✅ Marked ${response.count} messages as read`);
        useNotificationStore.getState().clearUnread('chat', chatId);
      } else if (!response) {
        // Backend didn't send a response, but still clear unread locally
        console.log(`✅ Marked messages as read (no response from server)`);
        useNotificationStore.getState().clearUnread('chat', chatId);
      }
    });
  }

  disconnect() {
    if (this.socket) {
      this.isManuallyDisconnected = true; // Mark as manual disconnect
      this.socket.disconnect();
      this.socket = null;
      this.currentUserId = null;
      console.log('🔌 Socket disconnected manually');
    }
  }

  isConnected(): boolean {
    return this.socket?.connected || false;
  }

  getSocketId(): string | undefined {
    return this.socket?.id;
  }

  // NEW: Get reconnection status
  getReconnectionStatus() {
    return {
      attempts: this.reconnectAttempts,
      maxAttempts: this.maxReconnectAttempts,
      isConnected: this.isConnected(),
      canRetry: this.reconnectAttempts < this.maxReconnectAttempts,
    };
  }

  // Escrow update listener management
  onEscrowUpdate(callback: (data: any) => void) {
    this.escrowUpdateListeners.push(callback);
  }

  offEscrowUpdate(callback: (data: any) => void) {
    this.escrowUpdateListeners = this.escrowUpdateListeners.filter(
      listener => listener !== callback
    );
  }
}

export default new SocketService();