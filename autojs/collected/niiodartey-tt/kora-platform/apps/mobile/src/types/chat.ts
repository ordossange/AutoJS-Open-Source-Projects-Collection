export interface ChatMessage {
  id: string;
  conversationId: string;
  senderId: string;
  content: string;
  type: 'TEXT' | 'SYSTEM' | 'PAYMENT_REQUEST' | 'ESCROW_EVENT';
  metadata?: Record<string, any>;
  createdAt: string;
  readAt?: string;
}

export interface Conversation {
  id: string;
  escrowId: string;
  participants: string[];
  lastMessage: ChatMessage;
  unreadCount: number;
  createdAt: string;
  updatedAt: string;
}