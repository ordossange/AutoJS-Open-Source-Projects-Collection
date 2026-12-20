// apps/mobile/src/store/chatStore.ts
import { create } from 'zustand';

interface Message {
  id: string;
  chatId: string;
  senderId: string;
  content: string;
  type: 'USER' | 'SYSTEM' | 'PAYMENT_REQUEST' | 'ESCROW_EVENT';
  createdAt: Date;
  read: boolean;
}

interface Chat {
  id: string;
  messages: Message[];
  typingUsers: Set<string>;
  lastFetch: Date | null;
}

interface ChatState {
  chats: Record<string, Chat>;

  // Actions
  addMessage: (chatId: string, message: any) => void;
  setMessages: (chatId: string, messages: Message[]) => void;
  setTyping: (chatId: string, userId: string, isTyping: boolean) => void;
  markMessagesAsRead: (chatId: string, userId: string) => void;
  getChat: (chatId: string) => Chat | undefined;
  clearChat: (chatId: string) => void;
  clearOldMessages: (chatId: string, keepLast?: number) => void;
  clearAllChats: () => void;
}

// CRITICAL: Maximum messages to keep in memory per chat
const MAX_MESSAGES_PER_CHAT = 100;

export const useChatStore = create<ChatState>((set, get) => ({
  chats: {},

  addMessage: (chatId, message) => {
    set((state) => {
      const chat = state.chats[chatId] || {
        id: chatId,
        messages: [],
        typingUsers: new Set(),
        lastFetch: null,
      };

      // Prevent duplicates
      const exists = chat.messages.some((m) => m.id === message.id || m.id === message.messageId);
      if (exists) return state;

      // Add new message
      const newMessages = [
        ...chat.messages,
        {
          id: message.id || message.messageId,
          chatId: message.chatId,
          senderId: message.senderId,
          content: message.content,
          type: message.type || 'USER',
          createdAt: new Date(message.createdAt),
          read: message.read || false,
        },
      ].sort(
        (a, b) => new Date(a.createdAt).getTime() - new Date(b.createdAt).getTime()
      );

      // CRITICAL FIX: Limit message count to prevent memory leak
      // Keep only the most recent MAX_MESSAGES_PER_CHAT messages
      const limitedMessages = newMessages.length > MAX_MESSAGES_PER_CHAT
        ? newMessages.slice(-MAX_MESSAGES_PER_CHAT)
        : newMessages;

      if (newMessages.length > MAX_MESSAGES_PER_CHAT) {
        console.log(`⚠️ Chat ${chatId} exceeded ${MAX_MESSAGES_PER_CHAT} messages - trimmed to last ${MAX_MESSAGES_PER_CHAT}`);
      }

      return {
        chats: {
          ...state.chats,
          [chatId]: {
            ...chat,
            messages: limitedMessages,
          },
        },
      };
    });
  },

  setMessages: (chatId, messages) => {
    set((state) => {
      const chat = state.chats[chatId] || {
        id: chatId,
        messages: [],
        typingUsers: new Set(),
        lastFetch: null,
      };

      // Sort messages
      const sortedMessages = messages.sort(
        (a, b) => new Date(a.createdAt).getTime() - new Date(b.createdAt).getTime()
      );

      // CRITICAL FIX: Limit message count when setting messages
      const limitedMessages = sortedMessages.length > MAX_MESSAGES_PER_CHAT
        ? sortedMessages.slice(-MAX_MESSAGES_PER_CHAT)
        : sortedMessages;

      if (sortedMessages.length > MAX_MESSAGES_PER_CHAT) {
        console.log(`⚠️ Chat ${chatId} loaded ${sortedMessages.length} messages - kept last ${MAX_MESSAGES_PER_CHAT}`);
      }

      return {
        chats: {
          ...state.chats,
          [chatId]: {
            ...chat,
            messages: limitedMessages,
            lastFetch: new Date(),
          },
        },
      };
    });
  },

  setTyping: (chatId, userId, isTyping) => {
    set((state) => {
      const chat = state.chats[chatId] || {
        id: chatId,
        messages: [],
        typingUsers: new Set(),
        lastFetch: null,
      };

      const newTypingUsers = new Set(chat.typingUsers);

      if (isTyping) {
        newTypingUsers.add(userId);
      } else {
        newTypingUsers.delete(userId);
      }

      return {
        chats: {
          ...state.chats,
          [chatId]: {
            ...chat,
            typingUsers: newTypingUsers,
          },
        },
      };
    });
  },

  markMessagesAsRead: (chatId, userId) => {
    set((state) => {
      const chat = state.chats[chatId];
      if (!chat) return state;

      return {
        chats: {
          ...state.chats,
          [chatId]: {
            ...chat,
            messages: chat.messages.map((m) =>
              m.senderId === userId ? { ...m, read: true } : m
            ),
          },
        },
      };
    });
  },

  getChat: (chatId) => {
    return get().chats[chatId];
  },

  clearChat: (chatId) => {
    set((state) => {
      const { [chatId]: removed, ...remainingChats } = state.chats;
      return { chats: remainingChats };
    });
  },

  // CRITICAL FIX: New method to manually clear old messages
  clearOldMessages: (chatId, keepLast = 50) => {
    set((state) => {
      const chat = state.chats[chatId];
      if (!chat) return state;

      const limitedMessages = chat.messages.slice(-keepLast);

      console.log(`🧹 Cleared old messages from chat ${chatId} - kept last ${keepLast} of ${chat.messages.length}`);

      return {
        chats: {
          ...state.chats,
          [chatId]: {
            ...chat,
            messages: limitedMessages,
          },
        },
      };
    });
  },

  // CRITICAL FIX: Clear all chats (useful on logout)
  clearAllChats: () => {
    set({ chats: {} });
    console.log('🧹 Cleared all chats from memory');
  },
}));