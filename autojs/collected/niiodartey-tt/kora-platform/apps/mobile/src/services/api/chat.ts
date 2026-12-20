// /apps/mobile/src/services/api/chat.ts
import { apiClient } from './client';

export interface ChatMessage {
  id: string;
  chatId: string;
  senderId: string;
  content: string;
  type: 'USER' | 'SYSTEM' | 'PAYMENT_REQUEST' | 'ESCROW_EVENT';
  metadata?: Record<string, any>;
  createdAt: string;
  readAt?: string;
}

export interface Chat {
  id: string;
  escrowId: string;
  participants: string[];
  lastMessage?: ChatMessage;
  unreadCount: number;
  createdAt: string;
  updatedAt: string;
  
  escrow: {
    id: string;
    reference: string;
    itemDescription: string;
    status: string;
    amount: number; 
  };
  buyer?: {
    id: string;
    firstName: string;
    lastName: string;
  };
  seller?: {
    id: string;
    firstName: string;
    lastName: string;
  };

  counterparty: {
    id: string;
    firstName: string;
    lastName: string;
  };
}

export interface MessagesResponse {
  data: ChatMessage[];
  meta: {
    total: number;
    lastPage: number;
    currentPage: number;
    perPage: number;
  };
}

export interface SendMessageDto {
    chatId: string;
    content: string;
}

export interface CreateChatDto {
    escrowId: string;
}

export const chatApi = {
    /**
     * Fetches all chats for the authenticated user.
     */
    async getChats(): Promise<{ data: Chat[] }> {
        try {
            const response = await apiClient.get('/chat');
            
            // Handle both response formats:
            // 1. Backend returns array directly: [chat1, chat2, ...]
            // 2. Backend returns wrapped object: { data: [chat1, chat2, ...] }
            
            let chatsArray: Chat[] = [];
            
            if (Array.isArray(response.data)) {
                // Format 1: Direct array
                console.log('✅ API returned chats as direct array:', response.data.length, 'chats');
                chatsArray = response.data;
            } else if (response.data && Array.isArray(response.data.data)) {
                // Format 2: Wrapped in data property
                console.log('✅ API returned chats wrapped in data property:', response.data.data.length, 'chats');
                chatsArray = response.data.data;
            } else {
                console.warn('⚠️ API /chat returned unexpected format:', response.data);
                chatsArray = [];
            }
            
            return { data: chatsArray };
        } catch (error: any) {
            const message = error?.message || 'Failed to fetch chats';
            throw new Error(message);
        }
    },

    /**
     * Fetches a single chat by ID.
     */
    async getChat(chatId: string): Promise<Chat> {
        try {
            const response = await apiClient.get<Chat>(`/chat/${chatId}`);
            return response.data;
        } catch (error: any) {
            const message = error?.message || 'Failed to fetch chat';
            throw new Error(message);
        }
    },

    /**
     * Fetches messages for a specific chat, with pagination.
     */
    async getChatMessages(
        chatId: string,
        page: number = 1,
        limit: number = 50
    ): Promise<MessagesResponse> {
        try {
            const response = await apiClient.get<MessagesResponse>(`/chat/${chatId}/messages`, {
                params: { page, limit },
            });
            return response.data;
        } catch (error: any) {
            const message = error?.message || 'Failed to fetch messages';
            throw new Error(message);
        }
    },
    
    /**
     * Creates a new chat for a newly created escrow transaction.
     * This ensures both buyer and seller can communicate about the transaction.
     * Tries multiple possible endpoints to maximize compatibility.
     * 
     * @param escrowId - The ID of the escrow transaction
     * @returns The created Chat object
     * @throws Error if chat creation fails on all attempts
     */
    async createChatForEscrow(escrowId: string): Promise<Chat> {
        console.log(`📱 Attempting to create chat for escrow: ${escrowId}`);
        
        // Try multiple possible endpoints
        const endpoints = [
            { method: 'post' as const, url: '/chat/escrow', body: { escrowId } },
            { method: 'post' as const, url: '/chat', body: { escrowId } },
            { method: 'post' as const, url: `/escrow/${escrowId}/chat`, body: {} },
        ];
        
        let lastError: any = null;
        
        for (const endpoint of endpoints) {
            try {
                console.log(`🔗 Trying: ${endpoint.method.toUpperCase()} ${endpoint.url}`);
                
                const response = await apiClient.post<Chat>(
                    endpoint.url,
                    endpoint.body
                );
                
                console.log(`✅ Chat created successfully via ${endpoint.url}:`, {
                    chatId: response.data.id,
                    escrowId: response.data.escrowId,
                });
                
                return response.data;
                
            } catch (error: any) {
                console.warn(`⚠️ Failed with ${endpoint.url}:`, error.response?.status);
                lastError = error;
                
                // If it's 409 (conflict), chat already exists - try to fetch it
                if (error.response?.status === 409) {
                    console.log('ℹ️ Chat already exists, fetching existing chat');
                    try {
                        const chats = await this.getChats();
                        const existingChat = chats.data.find(chat => chat.escrowId === escrowId);
                        if (existingChat) {
                            console.log('✅ Found existing chat:', existingChat.id);
                            return existingChat;
                        }
                    } catch (fetchError) {
                        console.error('❌ Failed to fetch existing chat:', fetchError);
                    }
                }
                
                // Continue to next endpoint
                continue;
            }
        }
        
        // All endpoints failed
        console.error('❌ All chat creation endpoints failed');
        console.error('Last error:', {
            status: lastError?.response?.status,
            data: lastError?.response?.data,
            message: lastError?.message
        });
        
        throw new Error(
            lastError?.response?.data?.message || 
            lastError?.message || 
            'Failed to create chat - all endpoints failed'
        );
    },

    /**
     * Gets or creates a chat for an escrow transaction.
     * This is a safer method that won't fail if the chat already exists.
     * 
     * IMPORTANT: Based on API logs, the backend appears to auto-create chats
     * when escrows are created, so this method primarily fetches existing chats.
     * 
     * @param escrowId - The ID of the escrow transaction
     * @returns The Chat object (existing or newly created)
     */
    async getOrCreateChatForEscrow(escrowId: string): Promise<Chat | null> {
        try {
            // First, try to find an existing chat (backend likely auto-creates)
            console.log(`🔍 Looking for existing chat for escrow: ${escrowId}`);
            const chats = await this.getChats();
            const existingChat = chats.data.find(chat => chat.escrowId === escrowId);
            
            if (existingChat) {
                console.log(`✅ Found existing chat: ${existingChat.id}`);
                return existingChat;
            }
            
            console.log(`📱 No existing chat found, attempting to create for escrow: ${escrowId}`);
            
            // Try to create a new chat (though backend might auto-create)
            try {
                return await this.createChatForEscrow(escrowId);
            } catch (createError: any) {
                console.warn('⚠️ Chat creation failed, backend may auto-create chats');
                console.warn('💡 Waiting 2 seconds and checking again...');
                
                // Wait and check again - backend might be creating it asynchronously
                await new Promise(resolve => setTimeout(resolve, 2000));
                
                const chatsAfterDelay = await this.getChats();
                const delayedChat = chatsAfterDelay.data.find(chat => chat.escrowId === escrowId);
                
                if (delayedChat) {
                    console.log(`✅ Found auto-created chat after delay: ${delayedChat.id}`);
                    return delayedChat;
                }
                
                console.error('❌ Chat not found even after delay');
                return null;
            }
            
        } catch (error: any) {
            console.error('❌ Failed to get or create chat:', error);
            return null;
        }
    },

    /**
     * Sends a new message in a chat.
     */
    async sendMessage(dto: SendMessageDto): Promise<ChatMessage> {
        try {
            const response = await apiClient.post<ChatMessage>('/chat/message', dto);
            return response.data;
        } catch (error: any) {
            const message = error?.message || 'Failed to send message';
            throw new Error(message);
        }
    },

    /**
     * Marks a chat as read.
     * NOTE: This endpoint has known backend issues with "ERR_HTTP_HEADERS_SENT"
     * We handle it gracefully and rely on socket-based read marking as primary method.
     */
    async markAsRead(chatId: string): Promise<void> {
        try {
            await apiClient.post(`/chat/${chatId}/read`, null, {
                // Add timeout to prevent hanging
                timeout: 5000,
            });
            console.log('✅ Chat marked as read via API');
        } catch (error: any) {
            // Log but don't throw - this is non-critical as socket handles it
            const status = error?.response?.status;
            const message = error?.message || 'Unknown error';
            
            if (status === 500 || message.includes('ERR_HTTP_HEADERS_SENT')) {
                console.warn('⚠️ Backend has known issue with /chat/read endpoint, relying on socket');
            } else {
                console.warn('⚠️ Failed to mark chat as read via API:', message);
            }
            
            // Don't throw - let the socket method handle read marking
        }
    },
};