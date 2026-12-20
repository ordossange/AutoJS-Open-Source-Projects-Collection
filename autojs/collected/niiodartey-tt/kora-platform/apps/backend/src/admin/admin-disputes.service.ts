// apps/backend/src/admin/admin-disputes.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { DisputeStatus } from '@prisma/client';

@Injectable()
export class AdminDisputesService {
  constructor(private prisma: PrismaService) {}

  async getDisputes(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    status?: DisputeStatus;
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
        { reason: { contains: search, mode: 'insensitive' } },
        { escrow: { reference: { contains: search, mode: 'insensitive' } } },
      ];
    }

    if (status) {
      where.status = status;
    }

    const [disputes, total] = await Promise.all([
      this.prisma.dispute.findMany({
        where,
        skip,
        take: pageSize,
        orderBy: { [sortBy]: sortOrder },
        select: {
          id: true,
          reference: true,
          reason: true,
          description: true,
          status: true,
          buyerAmount: true,
          sellerAmount: true,
          openedAt: true,
          resolvedAt: true,
          createdAt: true,
          escrow: {
            select: {
              id: true,
              reference: true,
              amount: true,
              currency: true,
              status: true,
              buyer: {
                select: {
                  id: true,
                  firstName: true,
                  lastName: true,
                },
              },
              seller: {
                select: {
                  id: true,
                  firstName: true,
                  lastName: true,
                },
              },
            },
          },
          initiator: {
            select: {
              id: true,
              firstName: true,
              lastName: true,
            },
          },
        },
      }),
      this.prisma.dispute.count({ where }),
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

  async getDisputeDetails(disputeId: string) {
    const dispute = await this.prisma.dispute.findUnique({
      where: { id: disputeId },
      include: {
        escrow: {
          include: {
            buyer: {
              select: {
                id: true,
                firstName: true,
                lastName: true,
                email: true,
                phone: true,
              },
            },
            seller: {
              select: {
                id: true,
                firstName: true,
                lastName: true,
                email: true,
                phone: true,
              },
            },
            transactions: {
              orderBy: { createdAt: 'desc' },
              take: 10,
            },
          },
        },
        initiator: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
            email: true,
            phone: true,
          },
        },
      },
    });

    if (!dispute) {
      throw new Error('Dispute not found');
    }

    // Get timeline events
    const timeline = await this.prisma.auditLog.findMany({
      where: {
        OR: [
          { entity: 'DISPUTE', entityId: disputeId },
          { entity: 'ESCROW', entityId: dispute.escrowId },
        ],
      },
      orderBy: { timestamp: 'desc' },
      take: 50,
      select: {
        id: true,
        action: true,
        entity: true,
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

    return {
      ...dispute,
      timeline,
    };
  }

  async resolveDispute(
    disputeId: string,
    resolution: {
      decision: 'BUYER' | 'SELLER' | 'SPLIT';
      buyerAmount?: string;
      sellerAmount?: string;
      notes?: string;
    },
    adminId?: string,
  ) {
    const dispute = await this.prisma.dispute.findUnique({
      where: { id: disputeId },
      include: { escrow: true },
    });

    if (!dispute) {
      throw new Error('Dispute not found');
    }

    if (dispute.status !== 'OPEN' && dispute.status !== 'UNDER_REVIEW') {
      throw new Error('Dispute is not open for resolution');
    }

    let buyerAmount = '0';
    let sellerAmount = '0';
    const escrowAmount = Number(dispute.escrow.amount);

    // Calculate amounts based on decision
    if (resolution.decision === 'BUYER') {
      buyerAmount = dispute.escrow.amount.toString();
      sellerAmount = '0';
    } else if (resolution.decision === 'SELLER') {
      buyerAmount = '0';
      sellerAmount = dispute.escrow.amount.toString();
    } else if (resolution.decision === 'SPLIT') {
      buyerAmount = resolution.buyerAmount || '0';
      sellerAmount = resolution.sellerAmount || '0';

      // Validate split adds up to escrow amount
      const total = Number(buyerAmount) + Number(sellerAmount);
      if (Math.abs(total - escrowAmount) > 0.01) {
        throw new Error(
          `Split amounts must equal escrow amount (${escrowAmount})`,
        );
      }
    }

    // Determine the correct status based on decision
    let disputeStatus: DisputeStatus;
    if (resolution.decision === 'BUYER') {
      disputeStatus = 'RESOLVED_BUYER';
    } else if (resolution.decision === 'SELLER') {
      disputeStatus = 'RESOLVED_SELLER';
    } else {
      disputeStatus = 'RESOLVED_SPLIT';
    }

    // Update dispute
    const updated = await this.prisma.dispute.update({
      where: { id: disputeId },
      data: {
        status: disputeStatus,
        resolvedBy: adminId,
        resolution: resolution.decision,
        resolutionNotes: resolution.notes,
        buyerAmount,
        sellerAmount,
        resolvedAt: new Date(),
      },
    });

    // Update escrow based on resolution
    if (resolution.decision === 'BUYER') {
      await this.prisma.escrow.update({
        where: { id: dispute.escrowId },
        data: {
          status: 'REFUNDED',
          refundedAt: new Date(),
        },
      });
    } else if (resolution.decision === 'SELLER') {
      await this.prisma.escrow.update({
        where: { id: dispute.escrowId },
        data: {
          status: 'COMPLETED',
          completedAt: new Date(),
        },
      });
    } else {
      // Split - mark as resolved but keep in dispute status
      await this.prisma.escrow.update({
        where: { id: dispute.escrowId },
        data: {
          status: 'DISPUTED',
        },
      });
    }

    // Create audit log
    await this.prisma.auditLog.create({
      data: {
        userId: adminId,
        action: 'UPDATE',
        entity: 'DISPUTE',
        entityId: disputeId,
        entityType: 'DISPUTE',
        reason: `Dispute resolved in favor of ${resolution.decision}`,
        after: { status: disputeStatus, resolution: resolution.decision },
        metadata: {
          decision: resolution.decision,
          buyerAmount,
          sellerAmount,
          notes: resolution.notes,
        },
        ipAddress: 'admin',
        userAgent: 'admin-dashboard',
      },
    });

    return updated;
  }

  async updateDisputeStatus(
    disputeId: string,
    status: DisputeStatus,
    notes?: string,
    adminId?: string,
  ) {
    const isResolved = ['RESOLVED_BUYER', 'RESOLVED_SELLER', 'RESOLVED_SPLIT'].includes(status);
    
    const updated = await this.prisma.dispute.update({
      where: { id: disputeId },
      data: {
        status,
        ...(isResolved && { resolvedAt: new Date() }),
      },
    });

    // Create audit log
    await this.prisma.auditLog.create({
      data: {
        userId: adminId,
        action: 'UPDATE',
        entity: 'DISPUTE',
        entityId: disputeId,
        entityType: 'DISPUTE',
        reason: notes,
        after: { status },
        metadata: { notes },
        ipAddress: 'admin',
        userAgent: 'admin-dashboard',
      },
    });

    return updated;
  }

  async getDisputeStatistics() {
    const [total, byStatus, recentDisputes] = await Promise.all([
      this.prisma.dispute.count(),
      this.prisma.dispute.groupBy({
        by: ['status'],
        _count: true,
      }),
      this.prisma.dispute.count({
        where: {
          createdAt: {
            gte: new Date(new Date().setDate(new Date().getDate() - 7)),
          },
        },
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
      recentDisputes,
      avgResolutionTime: 0, // TODO: Calculate from resolvedAt - createdAt
    };
  }
}