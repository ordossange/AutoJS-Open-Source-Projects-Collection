// apps/backend/src/admin/admin-escrows.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { EscrowStatus } from '@prisma/client';
import { E2EEncryptionService } from '../chat/encryption/e2e-encryption.service';

@Injectable()
export class AdminEscrowsService {
  constructor(
    private prisma: PrismaService,
    private encryption: E2EEncryptionService,
  ) {}

  async getEscrows(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    status?: EscrowStatus;
    sortBy?: string;
    sortOrder?: 'asc' | 'desc';
  }) {
    const {
      page = 1,
      pageSize = 20,
      search,
      status,
      sortBy = 'createdAt',
      sortOrder = 'desc',
    } = params;

    const skip = (page - 1) * pageSize;

    const where: any = {};

    if (search) {
      where.OR = [
        { reference: { contains: search, mode: 'insensitive' } },
        { itemDescription: { contains: search, mode: 'insensitive' } },
        { buyer: { firstName: { contains: search, mode: 'insensitive' } } },
        { seller: { firstName: { contains: search, mode: 'insensitive' } } },
      ];
    }

    if (status) {
      where.status = status;
    }

    const [escrows, total] = await Promise.all([
      this.prisma.escrow.findMany({
        where,
        skip,
        take: pageSize,
        orderBy: { [sortBy]: sortOrder },
        select: {
          id: true,
          reference: true,
          amount: true,
          currency: true,
          fee: true,
          status: true,
          itemDescription: true,
          fundedAt: true,
          completedAt: true,
          createdAt: true,
          buyer: {
            select: {
              id: true,
              firstName: true,
              lastName: true,
              phone: true,
            },
          },
          seller: {
            select: {
              id: true,
              firstName: true,
              lastName: true,
              phone: true,
            },
          },
          rider: {
            select: {
              id: true,
              firstName: true,
              lastName: true,
            },
          },
          dispute: {
            select: {
              id: true,
              status: true,
            },
          },
        },
      }),
      this.prisma.escrow.count({ where }),
    ]);

    return {
      data: escrows,
      pagination: {
        page,
        pageSize,
        total,
        totalPages: Math.ceil(total / pageSize),
      },
    };
  }

  async getEscrowDetails(escrowId: string) {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: {
        buyer: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
            email: true,
            phone: true,
            status: true,
          },
        },
        seller: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
            email: true,
            phone: true,
            status: true,
          },
        },
        rider: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
            phone: true,
          },
        },
        dispute: {
          include: {
            initiator: {
              select: {
                id: true,
                firstName: true,
                lastName: true,
              },
            },
          },
        },
        transactions: {
          orderBy: { createdAt: 'desc' },
          take: 20,
        },
        chat: {
          select: {
            id: true,
            createdAt: true,
          },
        },
        itemVerification: true,
        trip: true,
      },
    });

    if (!escrow) {
      throw new Error('Escrow not found');
    }

    // Get timeline events from audit logs
    const timeline = await this.prisma.auditLog.findMany({
      where: {
        entity: 'ESCROW',
        entityId: escrowId,
      },
      orderBy: { timestamp: 'desc' },
      take: 50,
      select: {
        id: true,
        action: true,
        timestamp: true,
        metadata: true,
        userId: true,
        user: {
          select: {
            firstName: true,
            lastName: true,
          },
        },
      },
    });

    return {
      ...escrow,
      timeline,
    };
  }

  async updateEscrowStatus(
    escrowId: string,
    status: EscrowStatus,
    reason?: string,
    adminId?: string,
  ) {
    const escrow = await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status,
        ...(status === 'COMPLETED' && { completedAt: new Date() }),
        ...(status === 'CANCELLED' && {
          cancelledAt: new Date(),
          cancellationReason: reason,
        }),
        ...(status === 'REFUNDED' && { refundedAt: new Date() }),
      },
    });

    // Create audit log
    await this.prisma.auditLog.create({
      data: {
        userId: adminId,
        action: 'UPDATE',
        entity: 'ESCROW',
        entityId: escrowId,
        entityType: 'ESCROW',
        reason,
        after: { status },
        metadata: { reason, adminAction: true },
        ipAddress: 'admin',
        userAgent: 'admin-dashboard',
      },
    });

    return escrow;
  }

  async releaseToSeller(escrowId: string, reason?: string, adminId?: string) {
    // Get escrow
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new Error('Escrow not found');
    }

    if (escrow.status !== 'FUNDED') {
      throw new Error('Escrow must be in FUNDED status to release');
    }

    // Update escrow to completed
    const updated = await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status: 'COMPLETED',
        completedAt: new Date(),
      },
    });

    // Create audit log
    await this.prisma.auditLog.create({
      data: {
        userId: adminId,
        action: 'UPDATE',
        entity: 'ESCROW',
        entityId: escrowId,
        entityType: 'ESCROW',
        reason: reason || 'Admin manual release to seller',
        metadata: { adminRelease: true },
        ipAddress: 'admin',
        userAgent: 'admin-dashboard',
      },
    });

    return updated;
  }

  async refundToBuyer(escrowId: string, reason?: string, adminId?: string) {
    // Get escrow
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new Error('Escrow not found');
    }

    if (!['FUNDED', 'PENDING'].includes(escrow.status)) {
      throw new Error('Escrow must be FUNDED or PENDING to refund');
    }

    // Update escrow to refunded
    const updated = await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status: 'REFUNDED',
        refundedAt: new Date(),
        cancellationReason: reason || 'Admin manual refund',
      },
    });

    // Create audit log
    await this.prisma.auditLog.create({
      data: {
        userId: adminId,
        action: 'UPDATE',
        entity: 'ESCROW',
        entityId: escrowId,
        entityType: 'ESCROW',
        reason: reason || 'Admin manual refund to buyer',
        metadata: { adminRefund: true },
        ipAddress: 'admin',
        userAgent: 'admin-dashboard',
      },
    });

    return updated;
  }

  async getEscrowStatistics() {
    const [total, byStatus, todayVolume, monthlyVolume] = await Promise.all([
      this.prisma.escrow.count(),
      this.prisma.escrow.groupBy({
        by: ['status'],
        _count: true,
      }),
      this.prisma.escrow.aggregate({
        where: {
          createdAt: {
            gte: new Date(new Date().setHours(0, 0, 0, 0)),
          },
        },
        _sum: { amount: true },
        _count: true,
      }),
      this.prisma.escrow.aggregate({
        where: {
          createdAt: {
            gte: new Date(
              new Date().getFullYear(),
              new Date().getMonth(),
              1,
            ),
          },
        },
        _sum: { amount: true },
        _count: true,
      }),
    ]);

    return {
      total,
      byStatus: byStatus.reduce(
        (acc, item) => {
          acc[item.status] = item._count;
          return acc;
        },
        {} as Record<string, number>,
      ),
      today: {
        count: todayVolume._count,
        volume: todayVolume._sum.amount?.toString() || '0',
      },
      thisMonth: {
        count: monthlyVolume._count,
        volume: monthlyVolume._sum.amount?.toString() || '0',
      },
    };
  }

  async getEscrowTimeline(escrowId: string) {
    const timeline = await this.prisma.auditLog.findMany({
      where: {
        entity: 'ESCROW',
        entityId: escrowId,
      },
      orderBy: { timestamp: 'desc' },
      take: 50,
      select: {
        id: true,
        action: true,
        timestamp: true,
        metadata: true,
        reason: true,
        userId: true,
        user: {
          select: {
            firstName: true,
            lastName: true,
          },
        },
      },
    });

    return timeline.map(event => ({
      id: event.id,
      action: event.action,
      timestamp: event.timestamp,
      description: event.reason || `${event.action} by ${event.user?.firstName} ${event.user?.lastName}`,
    }));
  }

  async getEscrowMessages(escrowId: string) {
    // Get the chat for this escrow
    const chat = await this.prisma.chat.findFirst({
      where: { escrowId },
    });

    if (!chat) {
      return [];
    }

    const messages = await this.prisma.message.findMany({
      where: {
        chatId: chat.id,
      },
      orderBy: { createdAt: 'asc' },
    });

    // Get unique sender IDs
    const senderIds = [...new Set(messages.map(m => m.senderId).filter(Boolean))];

    // Fetch senders
    const senders = await this.prisma.user.findMany({
      where: {
        id: { in: senderIds as string[] },
      },
      select: {
        id: true,
        firstName: true,
        lastName: true,
      },
    });

    const senderMap = new Map(senders.map(s => [s.id, s]));

    // Decrypt messages
    const decryptedMessages = await Promise.all(
      messages.map(async (message) => {
        try {
          const decryptedContent = await this.encryption.decrypt(chat.id, message.content);
          return {
            id: message.id,
            message: decryptedContent,
            sentAt: message.createdAt,
            senderId: message.senderId,
            sender: message.senderId ? senderMap.get(message.senderId) || null : null,
          };
        } catch (error) {
          console.error(`Failed to decrypt message ${message.id}:`, error);
          return {
            id: message.id,
            message: message.content,
            sentAt: message.createdAt,
            senderId: message.senderId,
            sender: message.senderId ? senderMap.get(message.senderId) || null : null,
          };
        }
      })
    );

    return decryptedMessages;
  }
}