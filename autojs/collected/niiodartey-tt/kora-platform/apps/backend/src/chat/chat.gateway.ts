// apps/backend/src/chat/chat.gateway.ts
import {
  WebSocketGateway,
  WebSocketServer,
  SubscribeMessage,
  OnGatewayConnection,
  OnGatewayDisconnect,
  ConnectedSocket,
  MessageBody,
} from '@nestjs/websockets';
import { Server, Socket } from 'socket.io';
import { Logger, Inject, forwardRef } from '@nestjs/common';
import { JwtService } from '@nestjs/jwt';
import { ChatService } from './chat.service';
import { SendMessageDto } from './dto/send-message.dto';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import { PrismaService } from '../prisma/prisma.service';

interface AuthenticatedSocket extends Socket {
  userId?: string;
}

@WebSocketGateway({
  namespace: '/chat',
  cors: {
    origin: '*', // Configure properly in production
    credentials: true,
  },
})
export class ChatGateway implements OnGatewayConnection, OnGatewayDisconnect {
  @WebSocketServer()
  server: Server;

  private readonly logger = new Logger(ChatGateway.name);

  constructor(
    @Inject(forwardRef(() => ChatService))
    private chatService: ChatService,
    @InjectRedis() private redis: Redis,
    private prisma: PrismaService,
    private jwtService: JwtService,
  ) {}

  /**
   * Called after gateway initialization
   */
  afterInit(server: Server) {
    this.logger.log('🚀 ChatGateway initialized and ready');
  }

  /**
   * Handle client connection
   */
  async handleConnection(client: AuthenticatedSocket) {
    this.logger.log(`🔌 RAW CONNECTION ATTEMPT: ${client.id}`);
    
    try {
      // CRITICAL FIX: Verify JWT token before allowing connection
      const token = client.handshake.auth?.token;
      
      if (!token) {
        this.logger.warn(`❌ Connection rejected: No token provided (client: ${client.id})`);
        client.disconnect();
        return;
      }

      // Verify and decode JWT
      let userId: string;
      try {
        const decoded = await this.jwtService.verifyAsync(token);
        userId = decoded.sub || decoded.userId;
        
        if (!userId) {
          this.logger.warn(`❌ Connection rejected: No userId in token (client: ${client.id})`);
          client.disconnect();
          return;
        }
      } catch (error) {
        this.logger.error(`❌ Connection rejected: Invalid token (client: ${client.id})`, error.message);
        client.disconnect();
        return;
      }

      // Attach userId to socket for future use
      client.userId = userId;

      // Store user's socket ID in Redis for presence tracking
      await this.redis.setex(`socket:${userId}`, 3600, client.id);

      // Join user's personal notification room
      await client.join(`user:${userId}`);
      this.logger.log(`✅ User ${userId} joined personal notification room`);

      this.logger.log(`✅ Client connected: ${client.id} (User: ${userId})`);

      // Emit online status to user's chats
      client.emit('connected', {
        message: 'Connected to chat server',
        userId,
      });

      // Send current unread counts
      await this.sendUnreadCounts(client, userId);
    } catch (error) {
      this.logger.error('❌ Connection error:', error);
      client.disconnect();
    }
  }

  /**
   * Handle client disconnection
   */
  async handleDisconnect(client: AuthenticatedSocket) {
    if (client.userId) {
      await this.redis.del(`socket:${client.userId}`);
      this.logger.log(
        `Client disconnected: ${client.id} (User: ${client.userId})`,
      );
    }
  }

  /**
   * Join user's personal notification room
   * @event joinUserRoom
   */
  @SubscribeMessage('joinUserRoom')
  async handleJoinUserRoom(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() payload: { userId: string },
  ) {
    try {
      if (!client.userId || client.userId !== payload.userId) {
        return { error: 'Unauthorized' };
      }

      await client.join(`user:${payload.userId}`);
      
      this.logger.debug(`User ${payload.userId} joined personal notification room`);

      // Send current unread counts
      await this.sendUnreadCounts(client, payload.userId);

      return {
        success: true,
        message: 'Joined user notification room',
      };
    } catch (error) {
      this.logger.error('Error joining user room:', error);
      return { error: error.message };
    }
  }

  /**
   * Client joins a chat room
   * @event joinChat
   */
  @SubscribeMessage('joinChat')
  async handleJoinChat(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() payload: { chatId: string },
  ) {
    try {
      if (!client.userId) {
        return { error: 'Unauthorized' };
      }

      const { chatId } = payload;

      // Verify user has access to this chat
      await this.chatService.getChat(client.userId, chatId);

      // Join socket room
      await client.join(chatId);

      this.logger.debug(`User ${client.userId} joined chat ${chatId}`);

      return {
        success: true,
        chatId,
        message: 'Joined chat successfully',
      };
    } catch (error) {
      this.logger.error('Error joining chat:', error);
      return { error: error.message };
    }
  }

  /**
   * Client leaves a chat room
   * @event leaveChat
   */
  @SubscribeMessage('leaveChat')
  async handleLeaveChat(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() payload: { chatId: string },
  ) {
    try {
      const { chatId } = payload;

      await client.leave(chatId);

      this.logger.debug(`User ${client.userId} left chat ${chatId}`);

      return {
        success: true,
        chatId,
        message: 'Left chat successfully',
      };
    } catch (error) {
      this.logger.error('Error leaving chat:', error);
      return { error: error.message };
    }
  }

  /**
   * Send message in real-time
   * @event sendMessage
   */
  @SubscribeMessage('sendMessage')
  async handleSendMessage(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() dto: SendMessageDto,
  ) {
    try {
      if (!client.userId) {
        return { error: 'Unauthorized' };
      }

      // Save message using chat service
      const message = await this.chatService.sendMessage(client.userId, dto);

      // Get chat to find other participants
      const chat = await this.prisma.chat.findUnique({
        where: { id: dto.chatId },
        select: { participants: true },
      });

      // Create notifications for other participants
      if (chat) {
        const otherParticipants = chat.participants.filter(
          (p) => p !== client.userId,
        );

        for (const participantId of otherParticipants) {
          try {
            const notification = await this.prisma.notification.create({
              data: {
                userId: participantId,
                type: 'PUSH',
                channel: 'MOBILE',
                title: 'New Message',
                body: dto.content.substring(0, 100),
                data: {
                  type: 'chat',
                  chatId: dto.chatId,
                  messageId: message.id,
                },
                status: 'PENDING',
              },
            });

            // Emit notification to user's personal room
            this.server.to(`user:${participantId}`).emit('notification', {
              id: notification.id,
              type: 'chat',
              title: notification.title,
              body: notification.body,
              data: notification.data,
              createdAt: notification.createdAt.toISOString(),
              read: false,
            });

            this.logger.debug(`Notification sent to user ${participantId}`);
          } catch (error) {
            this.logger.error(`Failed to create notification for ${participantId}:`, error);
          }
        }
      }

      // Emit to all clients in the chat room (including sender)
      this.server.to(dto.chatId).emit('newMessage', {
        id: message.id,
        messageId: message.id,
        chatId: dto.chatId,
        senderId: client.userId,
        content: dto.content,
        type: message.type,
        createdAt: message.createdAt,
      });

      this.logger.debug(
        `Message sent in chat ${dto.chatId} by user ${client.userId}`,
      );

      return {
        success: true,
        messageId: message.id,
      };
    } catch (error) {
      this.logger.error('Error sending message:', error);
      return { error: error.message };
    }
  }

  /**
   * Typing indicator
   * @event typing
   */
  @SubscribeMessage('typing')
  async handleTyping(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() payload: { chatId: string; isTyping: boolean },
  ) {
    try {
      if (!client.userId) {
        return { error: 'Unauthorized' };
      }

      const { chatId, isTyping } = payload;

      this.logger.debug(`⌨️ Typing event: User ${client.userId} in chat ${chatId}: ${isTyping}`);

      // Broadcast typing status to others in the chat (not to sender)
      client.to(chatId).emit('typing', {
        chatId,
        userId: client.userId,
        isTyping,
      });

      this.logger.debug(`✅ Broadcasted typing to chat ${chatId}`);

      return { success: true };
    } catch (error) {
      this.logger.error('Error handling typing:', error);
      return { error: error.message };
    }
  }

  /**
   * Mark messages as read
   * @event markAsRead
   */
  @SubscribeMessage('markAsRead')
  async handleMarkAsRead(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() payload: { chatId: string },
  ) {
    try {
      if (!client.userId) {
        return { error: 'Unauthorized' };
      }

      const { chatId } = payload;

      const result = await this.chatService.markAsRead(client.userId, chatId);

      // Mark chat notifications as read
      await this.prisma.notification.updateMany({
        where: {
          userId: client.userId,
          data: {
            path: ['chatId'],
            equals: chatId,
          },
          readAt: null,
        },
        data: {
          readAt: new Date(),
          status: 'DELIVERED',
        },
      });

      // Notify other participants that messages were read
      client.to(chatId).emit('messagesRead', {
        chatId,
        userId: client.userId,
        count: result.count,
      });

      // Send updated unread counts to user
      await this.sendUnreadCounts(client, client.userId);

      return {
        success: true,
        count: result.count,
      };
    } catch (error) {
      this.logger.error('Error marking messages as read:', error);
      return { error: error.message };
    }
  }

  /**
   * Send unread counts to user
   */
  private async sendUnreadCounts(client: AuthenticatedSocket, userId: string) {
    try {
      // Get total unread notifications
      const totalUnread = await this.prisma.notification.count({
        where: {
          userId,
          readAt: null,
        },
      });

      // Get unread escrow notifications
      const allUnreadNotifications = await this.prisma.notification.findMany({
        where: {
          userId,
          readAt: null,
        },
        select: {
          id: true,
          data: true,
        },
      });

      const escrowUnread = allUnreadNotifications.filter((n) => {
        const data = n.data as any;
        return data?.escrowId || data?.type?.includes('ESCROW') || data?.type === 'escrow';
      }).length;

      // Get unread chat messages per chat
      const chats = await this.prisma.chat.findMany({
        where: {
          participants: {
            has: userId,
          },
        },
        select: {
          id: true,
          _count: {
            select: {
              messages: {
                where: {
                  senderId: { not: userId },
                  readAt: null,
                },
              },
            },
          },
        },
      });

      const chatUnread: Record<string, number> = {};
      chats.forEach((chat) => {
        if (chat._count.messages > 0) {
          chatUnread[chat.id] = chat._count.messages;
        }
      });

      const unreadCounts = {
        chat: chatUnread,
        escrow: escrowUnread,
        total: totalUnread,
      };

      client.emit('unreadCountsUpdate', unreadCounts);
      this.logger.debug(`Sent unread counts to user ${userId}`, unreadCounts);
    } catch (error) {
      this.logger.error('Error sending unread counts:', error);
    }
  }

  /**
   * Emit system message to chat
   * Called by other services (escrow, delivery, etc.)
   */
  async emitSystemMessage(
    chatId: string,
    content: string,
    type: string,
    metadata?: any,
  ) {
    this.server.to(chatId).emit('systemMessage', {
      chatId,
      content,
      type,
      metadata,
      createdAt: new Date(),
    });

    this.logger.debug(`System message emitted to chat ${chatId}: ${type}`);
  }

  /**
   * Emit payment request status update to chat
   * Called by payment request service
   */
  async emitPaymentRequestStatusUpdate(
    chatId: string,
    escrowId: string,
    status: string,
    metadata?: any,
  ) {
    this.server.to(chatId).emit('paymentRequestStatusUpdate', {
      escrowId,
      status,
      updatedAt: new Date().toISOString(),
      ...metadata,
    });

    this.logger.debug(`Payment request status update emitted to chat ${chatId}: ${escrowId} -> ${status}`);
  }

  /**
   * Emit notification to user
   * Called by escrow/payment/other services
   */
  async emitNotificationToUser(
    userId: string,
    notification: {
      id: string;
      type: string;
      title: string;
      body: string;
      data: any;
    },
  ) {
    try {
      // Get user's socket ID from Redis to check if online
      const socketId = await this.redis.get(`socket:${userId}`);
      
      if (!socketId) {
        this.logger.debug(`User ${userId} not connected, notification will be in DB only`);
        return;
      }

      // Emit to user's personal notification room
      this.server.to(`user:${userId}`).emit('notification', {
        ...notification,
        createdAt: new Date().toISOString(),
        read: false,
      });

      this.logger.debug(`Notification emitted to user ${userId}: ${notification.title}`);
    } catch (error) {
      this.logger.error(`Failed to emit notification to user ${userId}:`, error);
    }
  }

  /**
   * Check if user is online
   */
  async isUserOnline(userId: string): Promise<boolean> {
    const socketId = await this.redis.get(`socket:${userId}`);
    return !!socketId;
  }

  /**
   * Emit escrow status update to buyer and seller
   * Called by escrow service when status changes
   */
  async emitEscrowStatusUpdate(
    escrowId: string,
    buyerId: string,
    sellerId: string | null,
    status: string,
    escrowData: any,
  ) {
    try {
      const payload = {
        escrowId,
        status,
        amount: escrowData.amount,
        reference: escrowData.reference,
        updatedAt: new Date().toISOString(),
        ...escrowData,
      };

      // Emit to buyer
      this.server.to(`user:${buyerId}`).emit('escrowStatusUpdate', payload);
      this.logger.debug(`Escrow status update emitted to buyer ${buyerId}`, { escrowId, status });

      // Emit to seller if exists
      if (sellerId) {
        this.server.to(`user:${sellerId}`).emit('escrowStatusUpdate', payload);
        this.logger.debug(`Escrow status update emitted to seller ${sellerId}`, { escrowId, status });
      }
    } catch (error) {
      this.logger.error(`Failed to emit escrow status update for ${escrowId}:`, error);
    }
  }

  /**
   * Handle payment request status updates
   * @event paymentRequestStatusUpdate
   */
  @SubscribeMessage('paymentRequestStatusUpdate')
  async handlePaymentRequestStatusUpdate(
    @ConnectedSocket() client: AuthenticatedSocket,
    @MessageBody() payload: { escrowId: string; status: string; chatId: string },
  ) {
    try {
      if (!client.userId) {
        return { error: 'Unauthorized' };
      }

      const { escrowId, status, chatId } = payload;

      // Verify user has access to this chat
      await this.chatService.getChat(client.userId, chatId);

      // Emit to chat room
      this.server.to(chatId).emit('paymentRequestStatusUpdate', {
        escrowId,
        status,
        updatedAt: new Date().toISOString(),
      });

      this.logger.debug(`Payment request status update emitted to chat ${chatId}: ${escrowId} -> ${status}`);

      return {
        success: true,
        message: 'Payment request status update emitted',
      };
    } catch (error) {
      this.logger.error('Error handling payment request status update:', error);
      return { error: error.message };
    }
  }
}