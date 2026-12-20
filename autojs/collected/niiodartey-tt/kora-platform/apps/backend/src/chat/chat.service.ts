import {
  Injectable,
  Logger,
  NotFoundException,
  BadRequestException,
  ForbiddenException,
  Inject,
  forwardRef,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { E2EEncryptionService } from './encryption/e2e-encryption.service';
import { FcmService } from '../notification/fcm.service';
import { ChatGateway } from './chat.gateway';
import { MessageType } from '@prisma/client';
import { CreateChatDto } from './dto/create-chat.dto';
import { SendMessageDto } from './dto/send-message.dto';
import { InjectSystemMessageDto } from './dto/inject-system-message.dto';

@Injectable()
export class ChatService {
  private readonly logger = new Logger(ChatService.name);

  constructor(
    private prisma: PrismaService,
    private encryption: E2EEncryptionService,
    private fcmService: FcmService,
    @Inject(forwardRef(() => ChatGateway))
    private chatGateway: ChatGateway,
  ) {}

  /**
   * Create 1-on-1 chat between buyer and seller
   */
  async createChat(dto: CreateChatDto) {
    // Check if chat already exists between these users
    const existing = await this.prisma.chat.findFirst({
      where: {
        participants: {
          hasEvery: [dto.buyerId, dto.sellerId],
        },
        escrowId: dto.escrowId || null,
      },
    });

    if (existing) {
      this.logger.debug(`Chat already exists: ${existing.id}`);
      return existing;
    }

    // Verify users exist
    const [buyer, seller] = await Promise.all([
      this.prisma.user.findUnique({ where: { id: dto.buyerId } }),
      this.prisma.user.findUnique({ where: { id: dto.sellerId } }),
    ]);

    if (!buyer) {
      throw new NotFoundException(`Buyer not found: ${dto.buyerId}`);
    }

    if (!seller) {
      throw new NotFoundException(`Seller not found: ${dto.sellerId}`);
    }

    // Create chat
    const chat = await this.prisma.chat.create({
      data: {
        participants: [dto.buyerId, dto.sellerId],
        escrowId: dto.escrowId,
      },
      include: {
        escrow: true,
      },
    });

    this.logger.log(
      `Created chat ${chat.id} between ${dto.buyerId} and ${dto.sellerId}`,
    );

    return chat;
  }

  /**
   * Send user message (with E2E encryption)
   * CRITICAL: Now broadcasts via WebSocket after saving to DB
   */
  async sendMessage(userId: string, dto: SendMessageDto) {
    // Verify chat exists
    const chat = await this.prisma.chat.findUnique({
      where: { id: dto.chatId },
      include: {
        // Include participant details for notification
        escrow: {
          select: {
            buyer: { select: { id: true, firstName: true, lastName: true } },
            seller: { select: { id: true, firstName: true, lastName: true } },
          },
        },
      },
    });

    if (!chat) {
      throw new NotFoundException(`Chat not found: ${dto.chatId}`);
    }

    // Verify user is participant
    if (!chat.participants.includes(userId)) {
      throw new ForbiddenException('You are not a participant in this chat');
    }

    // Encrypt message content
    const encryptedContent = await this.encryption.encrypt(
      dto.chatId,
      dto.content,
    );

    // Create message (saves encrypted content to DB)
    const message = await this.prisma.message.create({
      data: {
        chatId: dto.chatId,
        senderId: userId,
        content: encryptedContent, // This is the encrypted content
        type: MessageType.USER,
      },
    });

    // Update chat's last message timestamp
    await this.prisma.chat.update({
      where: { id: dto.chatId },
      data: { lastMessageAt: new Date() },
    });

    this.logger.debug(
      `User ${userId} sent message in chat ${dto.chatId}: ${message.id}`,
    );

    // --- DECRYPT MESSAGE CONTENT FOR WEBSOCKET BROADCAST ---
    let decryptedContent = dto.content; 
    try {
      decryptedContent = await this.encryption.decrypt(
        dto.chatId,
        message.content, 
      );
    } catch (error) {
      this.logger.error(
        `Failed to decrypt newly sent message ${message.id} for broadcast:`,
        error,
      );
      decryptedContent = '[Decryption Failed]'; 
    }

    // --- CRITICAL: BROADCAST MESSAGE VIA WEBSOCKET ---
    try {
      this.chatGateway.server.to(dto.chatId).emit('newMessage', {
        id: message.id,
        messageId: message.id,
        chatId: dto.chatId,
        senderId: userId,
        content: decryptedContent, // Send decrypted content via WebSocket
        type: message.type,
        createdAt: message.createdAt,
        read: false,
      });

      this.logger.debug(`✅ Broadcasted newMessage to chat room: ${dto.chatId}`);
    } catch (error) {
      this.logger.error(`Failed to broadcast message via WebSocket:`, error);
    }
    // -----------------------------------------------

    // --- SEND PUSH NOTIFICATION TO RECIPIENT ---
    try {
      const recipientId = chat.participants.find(id => id !== userId);
      if (recipientId) {
        // Check if recipient is online via WebSocket
        const isOnline = await this.chatGateway.isUserOnline(recipientId);

        if (!isOnline) {
          // Get sender name from escrow data
          let senderName = 'User';
          if (chat.escrow) {
            if (chat.escrow.buyer?.id === userId) {
              senderName = `${chat.escrow.buyer.firstName} ${chat.escrow.buyer.lastName}`.trim();
            } else if (chat.escrow.seller?.id === userId) {
              senderName = `${chat.escrow.seller.firstName} ${chat.escrow.seller.lastName}`.trim();
            }
          }

          await this.fcmService.sendToUser(recipientId, {
            title: senderName,
            body: dto.content.substring(0, 100), // Preview (first 100 chars)
            data: {
              type: 'NEW_MESSAGE',
              chatId: dto.chatId,
              messageId: message.id,
            },
          });

          this.logger.debug(`Sent push notification to offline user ${recipientId}`);
        } else {
          this.logger.debug(`User ${recipientId} is online, skipping push notification`);
        }
      }
    } catch (error) {
      // Don't fail message send if notification fails
      this.logger.error(`Failed to send push notification: ${error.message}`);
    }
    // ----------------------------------------------------------------

    // Return the message object with the decrypted content
    return {
      ...message,
      content: decryptedContent,
    };
  }

  /**
   * CRITICAL: Inject system message (called by escrow/delivery services)
   * System messages are NOT encrypted (visible audit trail)
   * Now broadcasts via WebSocket
   */
  async injectSystemMessage(dto: InjectSystemMessageDto) {
    // Verify chat exists
    const chat = await this.prisma.chat.findUnique({
      where: { id: dto.chatId },
    });

    if (!chat) {
      throw new NotFoundException(`Chat not found: ${dto.chatId}`);
    }

    // Create system message (NOT encrypted)
    const message = await this.prisma.message.create({
      data: {
        chatId: dto.chatId,
        senderId: null, // System message
        content: dto.content, // Plain text (not encrypted)
        type: dto.type || MessageType.SYSTEM,
        metadata: dto.metadata,
      },
    });

    // Update chat's last message timestamp
    await this.prisma.chat.update({
      where: { id: dto.chatId },
      data: { lastMessageAt: new Date() },
    });

    this.logger.log(
      `Injected system message in chat ${dto.chatId}: ${dto.type || 'SYSTEM'}`,
    );

    // --- CRITICAL: BROADCAST SYSTEM MESSAGE VIA WEBSOCKET ---
    try {
      this.chatGateway.emitSystemMessage(
        dto.chatId,
        dto.content,
        dto.type || 'SYSTEM',
        dto.metadata,
      );

      this.logger.debug(`✅ Broadcasted system message to chat room: ${dto.chatId}`);
    } catch (error) {
      this.logger.error(`Failed to broadcast system message via WebSocket:`, error);
    }
    // -------------------------------------------------------

    return message;
  }

  /**
   * Get chat messages with pagination
   * Automatically decrypts user messages
   */
  async getChatMessages(
    userId: string,
    chatId: string,
    page: number = 1,
    limit: number = 50,
  ) {
    // Verify chat exists and user is participant
    const chat = await this.prisma.chat.findUnique({
      where: { id: chatId },
    });

    if (!chat) {
      throw new NotFoundException(`Chat not found: ${chatId}`);
    }

    if (!chat.participants.includes(userId)) {
      throw new ForbiddenException('You are not a participant in this chat');
    }

    // Get messages
    const messages = await this.prisma.message.findMany({
      where: { chatId },
      orderBy: { createdAt: 'desc' },
      skip: (page - 1) * limit,
      take: limit,
    });

    // Decrypt user messages
    const decryptedMessages = await Promise.all(
      messages.map(async (msg) => {
        if (msg.type === MessageType.USER && msg.content) {
          try {
            const decryptedContent = await this.encryption.decrypt(
              chatId,
              msg.content,
            );
            return { ...msg, content: decryptedContent };
          } catch (error) {
            this.logger.error(`Failed to decrypt message ${msg.id}:`, error);
            return { ...msg, content: '[Encrypted]' };
          }
        }
        return msg; // System messages are not encrypted
      }),
    );

    // Get total count
    const total = await this.prisma.message.count({
      where: { chatId },
    });

    return {
      messages: decryptedMessages.reverse(), // Return in chronological order
      pagination: {
        page,
        limit,
        total,
        totalPages: Math.ceil(total / limit),
      },
    };
  }

  /**
   * Mark messages as read
   */
  async markAsRead(userId: string, chatId: string) {
    // Verify chat exists and user is participant
    const chat = await this.prisma.chat.findUnique({
      where: { id: chatId },
    });

    if (!chat) {
      throw new NotFoundException(`Chat not found: ${chatId}`);
    }

    if (!chat.participants.includes(userId)) {
      throw new ForbiddenException('You are not a participant in this chat');
    }

    // Mark all unread messages as read (except own messages)
    const result = await this.prisma.message.updateMany({
      where: {
        chatId,
        isRead: false,
        senderId: { not: userId },
      },
      data: {
        isRead: true,
        readAt: new Date(),
      },
    });

    this.logger.debug(
      `Marked ${result.count} messages as read in chat ${chatId} for user ${userId}`,
    );

    return { count: result.count };
  }

  /**
   * Get user's chats
   */
  async getUserChats(userId: string) {
    const chats = await this.prisma.chat.findMany({
      where: {
        participants: {
          has: userId,
        },
      },
      include: {
        escrow: {
          select: {
            id: true,
            reference: true,
            status: true,
            amount: true,
            itemDescription: true,
          },
        },
        messages: {
          orderBy: { createdAt: 'desc' },
          take: 1,
          select: {
            id: true,
            content: true,
            type: true,
            createdAt: true,
            senderId: true,
          },
        },
      },
      orderBy: { lastMessageAt: 'desc' },
    });

    // --- FIX: FETCH AND ATTACH PARTICIPANT DETAILS ---

    // 1. Collect all unique participant IDs across all chats
    const participantIds = Array.from(
      new Set(chats.flatMap((chat) => chat.participants)),
    );

    // 2. Fetch the user details for all participants in one query
    const participants = await this.prisma.user.findMany({
      where: {
        id: { in: participantIds },
      },
      select: {
        id: true,
        firstName: true,
        lastName: true,
        isOnline: true,
        lastSeen: true,
        // Include any other necessary fields
      },
    });

    const participantMap = new Map(participants.map(p => [p.id, p]));

    // 3. Map participants onto the chat objects
    const chatsWithParticipants = chats.map(chat => {
      // Find the ID of the other person (the counterparty)
      const counterpartyId = chat.participants.find(id => id !== userId);
      const counterparty = participantMap.get(counterpartyId);

      // Map all participants for the chat list (optional, but robust)
      const allParticipants = chat.participants.map(id => participantMap.get(id)).filter(p => p);

      return {
        ...chat,
        counterparty: counterparty, // This is the main person to display
        participantsDetails: allParticipants,
      };
    });

    // --- END FIX ---

    // Decrypt last message if it's a user message (use the new array: chatsWithParticipants)
    const chatsWithDecryptedLastMessage = await Promise.all(
      chatsWithParticipants.map(async (chat) => {
        if (
          chat.messages[0]?.type === MessageType.USER &&
          chat.messages[0]?.content
        ) {
          try {
            const decryptedContent = await this.encryption.decrypt(
              chat.id,
              chat.messages[0].content,
            );
            return {
              ...chat,
              messages: [
                {
                  ...chat.messages[0],
                  content: decryptedContent,
                },
              ],
            };
          } catch (error) {
            this.logger.error(
              `Failed to decrypt last message in chat ${chat.id}:`,
              error,
            );
            return {
              ...chat,
              messages: [
                {
                  ...chat.messages[0],
                  content: '[Encrypted]',
                },
              ],
            };
          }
        }
        return chat;
      }),
    );

    return chatsWithDecryptedLastMessage;
  }

  /**
   * Get chat by ID (with access control)
   */
  async getChat(userId: string, chatId: string) {
    const chat = await this.prisma.chat.findUnique({
      where: { id: chatId },
      include: {
        escrow: true,
      },
    });

    if (!chat) {
      throw new NotFoundException(`Chat not found: ${chatId}`);
    }

    if (!chat.participants.includes(userId)) {
      throw new ForbiddenException('You are not a participant in this chat');
    }

    // --- FIX: FETCH PARTICIPANT DETAILS ---
    const participantIds = chat.participants;

    const participants = await this.prisma.user.findMany({
      where: {
        id: { in: participantIds },
      },
      select: {
        id: true,
        firstName: true,
        lastName: true,
        email: true,
      },
    });

    const participantMap = new Map(participants.map(p => [p.id, p]));

    // Find the counterparty (the user who is not the current userId)
    const counterparty = participantMap.get(
      participantIds.find(id => id !== userId),
    );

    // Map all participants
    const participant1 = participantMap.get(participantIds[0]);
    const participant2 = participantMap.get(participantIds[1]);

    // Return the chat object augmented with user details
    return {
      ...chat,
      participantsDetails: {
        participant1: participant1,
        participant2: participant2,
        counterparty: counterparty, // This is the object the frontend needs
      },
    };
    // ----------------------------------------
  }

  /**
   * Get unread message count for a chat
   */
  async getUnreadCount(userId: string, chatId: string) {
    const chat = await this.prisma.chat.findUnique({
      where: { id: chatId },
    });

    if (!chat) {
      throw new NotFoundException(`Chat not found: ${chatId}`);
    }

    if (!chat.participants.includes(userId)) {
      throw new ForbiddenException('You are not a participant in this chat');
    }

    const count = await this.prisma.message.count({
      where: {
        chatId,
        isRead: false,
        senderId: { not: userId },
      },
    });

    return { count };
  }

  /**
   * Delete chat (admin only - also deletes encryption key)
   */
  async deleteChat(chatId: string) {
    // Delete encryption key first
    await this.encryption.deleteKey(chatId);

    // Delete chat (cascade deletes messages)
    await this.prisma.chat.delete({
      where: { id: chatId },
    });

    this.logger.warn(`Deleted chat ${chatId}`);
  }
}