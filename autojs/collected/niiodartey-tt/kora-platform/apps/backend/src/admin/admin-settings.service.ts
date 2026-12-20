// apps/backend/src/admin/admin-settings.service.ts - FIXED
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';

@Injectable()
export class AdminSettingsService {
  constructor(private prisma: PrismaService) {}

  async getFeatureFlags() {
    return this.prisma.featureFlag.findMany({
      orderBy: { createdAt: 'desc' },
    });
  }

  async createFeatureFlag(data: any) {
    return this.prisma.featureFlag.create({
      data: {
        key: data.key,
        isEnabled: data.isEnabled || false,
        rolloutPercentage: data.rolloutPercentage || 0,
        userWhitelist: data.userWhitelist || [],
        description: data.description,
      },
    });
  }

  async updateFeatureFlag(id: string, data: any) {
    return this.prisma.featureFlag.update({
      where: { id },
      data: {
        isEnabled: data.isEnabled,
        rolloutPercentage: data.rolloutPercentage,
        userWhitelist: data.userWhitelist,
        description: data.description,
      },
    });
  }

  async deleteFeatureFlag(id: string) {
    return this.prisma.featureFlag.delete({
      where: { id },
    });
  }

  // ✅ FIXED: Get actual fee configuration from database
  async getFeeConfig() {
    const now = new Date();
    
    // Get active ESCROW fee configuration
    const config = await this.prisma.feeConfiguration.findFirst({
      where: {
        feeType: 'ESCROW',
        currency: 'GHS',
        isActive: true,
        effectiveFrom: { lte: now },
        OR: [
          { effectiveTo: null },
          { effectiveTo: { gte: now } }
        ],
      },
      orderBy: { effectiveFrom: 'desc' },
    });

    if (!config) {
      // Return null if no config found
      return null;
    }

    // Convert Decimal to number and percentage format
    // Database stores as decimal (0.015) -> convert to percentage (1.5)
    return {
      id: config.id,
      feeType: config.feeType,
      currency: config.currency,
      percentage: Number(config.percentage) * 100, // Convert 0.015 -> 1.5
      minAmount: Number(config.minAmount),
      maxAmount: Number(config.maxAmount),
      vatRate: Number(config.vatRate) * 100, // Convert 0.15 -> 15
      name: config.name,
      description: config.description,
      isActive: config.isActive,
      effectiveFrom: config.effectiveFrom.toISOString(),
      effectiveTo: config.effectiveTo?.toISOString() || null,
      createdAt: config.createdAt.toISOString(),
      updatedAt: config.updatedAt.toISOString(),
    };
  }

  // ✅ FIXED: Update actual fee configuration in database
  async updateFeeConfig(data: any) {
    const now = new Date();

    // Get current active configuration
    const currentConfig = await this.prisma.feeConfiguration.findFirst({
      where: {
        feeType: 'ESCROW',
        currency: 'GHS',
        isActive: true,
        effectiveFrom: { lte: now },
        OR: [
          { effectiveTo: null },
          { effectiveTo: { gte: now } }
        ],
      },
    });

    if (!currentConfig) {
      throw new Error('No active fee configuration found');
    }

    // Deactivate current configuration
    await this.prisma.feeConfiguration.update({
      where: { id: currentConfig.id },
      data: {
        isActive: false,
        effectiveTo: now,
      },
    });

    // Create new configuration version
    // Input percentages are already in percentage form (1.5%), convert to decimal (0.015)
    const newConfig = await this.prisma.feeConfiguration.create({
      data: {
        feeType: 'ESCROW',
        currency: 'GHS',
        percentage: Number(data.percentage) / 100, // Convert 1.5 -> 0.015
        minAmount: Number(data.minAmount),
        maxAmount: Number(data.maxAmount),
        vatRate: Number(data.vatRate) / 100, // Convert 15 -> 0.15
        name: data.name || currentConfig.name,
        description: data.description || currentConfig.description,
        isActive: true,
        effectiveFrom: now,
      },
    });

    // Return formatted response
    return {
      id: newConfig.id,
      feeType: newConfig.feeType,
      currency: newConfig.currency,
      percentage: Number(newConfig.percentage) * 100,
      minAmount: Number(newConfig.minAmount),
      maxAmount: Number(newConfig.maxAmount),
      vatRate: Number(newConfig.vatRate) * 100,
      name: newConfig.name,
      description: newConfig.description,
      isActive: newConfig.isActive,
      effectiveFrom: newConfig.effectiveFrom.toISOString(),
      effectiveTo: newConfig.effectiveTo?.toISOString() || null,
      createdAt: newConfig.createdAt.toISOString(),
      updatedAt: newConfig.updatedAt.toISOString(),
    };
  }

  async getNotificationTemplates() {
    return this.prisma.notificationTemplate.findMany({
      orderBy: { createdAt: 'desc' },
    });
  }

  async createNotificationTemplate(data: any) {
    return this.prisma.notificationTemplate.create({
      data: {
        code: data.code,
        channel: data.channel || 'email',
        language: data.language || 'en',
        subject: data.subject,
        body: data.body,
        isActive: data.isActive !== false,
      },
    });
  }

  async updateNotificationTemplate(id: string, data: any) {
    return this.prisma.notificationTemplate.update({
      where: { id },
      data: {
        subject: data.subject,
        body: data.body,
        isActive: data.isActive,
      },
    });
  }

  async deleteNotificationTemplate(id: string) {
    return this.prisma.notificationTemplate.delete({
      where: { id },
    });
  }
}