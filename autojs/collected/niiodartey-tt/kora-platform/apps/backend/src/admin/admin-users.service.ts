// apps/backend/src/admin/admin-users.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { UserStatus } from '@prisma/client';

@Injectable()
export class AdminUsersService {
  constructor(private prisma: PrismaService) {}

  async getUsers(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    status?: UserStatus;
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
        { firstName: { contains: search, mode: 'insensitive' } },
        { lastName: { contains: search, mode: 'insensitive' } },
        { email: { contains: search, mode: 'insensitive' } },
        { phone: { contains: search } },
      ];
    }

    if (status) {
      where.status = status;
    }

    const [users, total] = await Promise.all([
      this.prisma.user.findMany({
        where,
        skip,
        take: pageSize,
        orderBy: { [sortBy]: sortOrder },
        select: {
          id: true,
          firstName: true,
          lastName: true,
          email: true,
          phone: true,
          status: true,
          kycStatus: true,
          createdAt: true,
          lastLoginAt: true,
          _count: {
            select: {
              escrowsBuyer: true,
              escrowsSeller: true,
              disputes: true,
            },
          },
        },
      }),
      this.prisma.user.count({ where }),
    ]);

    return {
      data: users.map((user) => ({
        ...user,
        totalEscrows:
          user._count.escrowsBuyer + user._count.escrowsSeller,
        totalDisputes: user._count.disputes,
      })),
      pagination: {
        page,
        pageSize,
        total,
        totalPages: Math.ceil(total / pageSize),
      },
    };
  }

  async getUserDetails(userId: string) {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: {
        id: true,
        firstName: true,
        lastName: true,
        email: true,
        phone: true,
        status: true,
        kycStatus: true,
        createdAt: true,
        lastLoginAt: true,
        accounts: true,
        devices: {
          where: { isTrusted: true },
          orderBy: { lastSeenAt: 'desc' },
          take: 10,
        },
        _count: {
          select: {
            escrowsBuyer: true,
            escrowsSeller: true,
            disputes: true,
            transactions: true,
          },
        },
      },
    });

    if (!user) {
      throw new Error('User not found');
    }

    // Get user statistics
    const [
      totalEscrowVolume,
      completedEscrows,
      activeEscrows,
      recentActivity,
    ] = await Promise.all([
      this.prisma.escrow.aggregate({
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
          status: 'COMPLETED',
        },
        _sum: { amount: true },
      }),
      this.prisma.escrow.count({
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
          status: 'COMPLETED',
        },
      }),
      this.prisma.escrow.count({
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
          status: { in: ['PENDING', 'FUNDED'] },
        },
      }),
      this.prisma.auditLog.findMany({
        where: { userId },
        take: 10,
        orderBy: { timestamp: 'desc' },
        select: {
          id: true,
          action: true,
          entity: true,
          entityId: true,
          timestamp: true,
          ipAddress: true,
        },
      }),
    ]);

    return {
      ...user,
      statistics: {
        totalEscrows:
          user._count.escrowsBuyer + user._count.escrowsSeller,
        completedEscrows,
        activeEscrows,
        totalEscrowVolume: totalEscrowVolume._sum.amount?.toString() || '0',
        totalDisputes: user._count.disputes,
        totalTransactions: user._count.transactions,
      },
      recentActivity,
    };
  }

  async updateUserStatus(userId: string, status: UserStatus, reason?: string) {
    const user = await this.prisma.user.update({
      where: { id: userId },
      data: { status },
    });

    // Create audit log
    await this.prisma.auditLog.create({
      data: {
        userId,
        action: 'UPDATE',
        entity: 'USER',
        entityId: userId,
        entityType: 'USER',
        reason,
        after: { status },
        metadata: { reason },
        ipAddress: 'admin',
        userAgent: 'admin-dashboard',
      },
    });

    return user;
  }

  async getUserEscrows(userId: string, params: { page?: number; pageSize?: number }) {
    const { page = 1, pageSize = 10 } = params;
    const skip = (page - 1) * pageSize;

    const [escrows, total] = await Promise.all([
      this.prisma.escrow.findMany({
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
        },
        skip,
        take: pageSize,
        orderBy: { createdAt: 'desc' },
        include: {
          buyer: {
            select: { id: true, firstName: true, lastName: true },
          },
          seller: {
            select: { id: true, firstName: true, lastName: true },
          },
        },
      }),
      this.prisma.escrow.count({
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
        },
      }),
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

  async getUserTransactions(userId: string, params: { page?: number; pageSize?: number }) {
    const { page = 1, pageSize = 10 } = params;
    const skip = (page - 1) * pageSize;

    const [transactions, total] = await Promise.all([
      this.prisma.transaction.findMany({
        where: { userId },
        skip,
        take: pageSize,
        orderBy: { createdAt: 'desc' },
      }),
      this.prisma.transaction.count({ where: { userId } }),
    ]);

    return {
      data: transactions,
      pagination: {
        page,
        pageSize,
        total,
        totalPages: Math.ceil(total / pageSize),
      },
    };
  }

  async getUserWallets(userId: string) {
    const accounts = await this.prisma.account.findMany({
      where: { userId, isActive: true },
      select: {
        id: true,
        code: true,
        name: true,
        currency: true,
        balance: true,
        availableBalance: true,
        type: true,
        createdAt: true,
      },
      orderBy: { createdAt: 'asc' },
    });

    return accounts;
  }

  async getUserDisputes(userId: string, params: { page?: number; pageSize?: number }) {
    const { page = 1, pageSize = 10 } = params;
    const skip = (page - 1) * pageSize;

    const [disputes, total] = await Promise.all([
      this.prisma.dispute.findMany({
        where: {
          OR: [
            { escrow: { buyerId: userId } },
            { escrow: { sellerId: userId } },
          ],
        },
        skip,
        take: pageSize,
        orderBy: { createdAt: 'desc' },
        include: {
          escrow: {
            select: {
              id: true,
              reference: true,
              amount: true,
              status: true,
              buyer: { select: { id: true, firstName: true, lastName: true } },
              seller: { select: { id: true, firstName: true, lastName: true } },
            },
          },
          initiator: {
            select: { id: true, firstName: true, lastName: true },
          },
        },
      }),
      this.prisma.dispute.count({
        where: {
          OR: [
            { escrow: { buyerId: userId } },
            { escrow: { sellerId: userId } },
          ],
        },
      }),
    ]);

    return {
      data: disputes,
      pagination: {
        page,
        pageSize,
        total,
        totalPages: Math.ceil(total / pageSize),
      },
    };
  }

  async getUserActivity(userId: string, params: { page?: number; pageSize?: number }) {
    const { page = 1, pageSize = 20 } = params;
    const skip = (page - 1) * pageSize;

    const [activities, total] = await Promise.all([
      this.prisma.auditLog.findMany({
        where: { userId },
        skip,
        take: pageSize,
        orderBy: { timestamp: 'desc' },
        select: {
          id: true,
          action: true,
          entity: true,
          entityId: true,
          timestamp: true,
          ipAddress: true,
          description: true,
        },
      }),
      this.prisma.auditLog.count({ where: { userId } }),
    ]);

    return {
      data: activities,
      pagination: {
        page,
        pageSize,
        total,
        totalPages: Math.ceil(total / pageSize),
      },
    };
  }
}