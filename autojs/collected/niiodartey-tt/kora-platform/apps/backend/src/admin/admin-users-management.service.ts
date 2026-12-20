// apps/backend/src/admin/admin-users-management.service.ts
import {
    Injectable,
    BadRequestException,
    NotFoundException,
    ConflictException,
  } from '@nestjs/common';
  import { PrismaService } from '../prisma/prisma.service';
  import * as argon2 from 'argon2';
  import { UserRole, UserStatus } from '@prisma/client';
  
  @Injectable()
  export class AdminUsersManagementService {
    constructor(private prisma: PrismaService) {}
  
    /**
     * Get all admin users
     */
    async getAllAdmins() {
      const admins = await this.prisma.user.findMany({
        where: {
          role: {
            in: ['ADMIN', 'SUPER_ADMIN'],
          },
        },
        select: {
          id: true,
          email: true,
          phone: true,
          firstName: true,
          lastName: true,
          role: true,
          status: true,
          emailVerified: true,
          phoneVerified: true,
          lastLoginAt: true,
          createdAt: true,
          updatedAt: true,
        },
        orderBy: { createdAt: 'desc' },
      });
  
      // Map status to isActive for frontend compatibility
      return admins.map((admin) => ({
        ...admin,
        isActive: admin.status === 'ACTIVE',
      }));
    }
  
    /**
     * Get admin user by ID
     */
    async getAdminById(id: string) {
      const admin = await this.prisma.user.findUnique({
        where: { id },
        select: {
          id: true,
          email: true,
          phone: true,
          firstName: true,
          lastName: true,
          role: true,
          status: true,
          emailVerified: true,
          phoneVerified: true,
          lastLoginAt: true,
          createdAt: true,
          updatedAt: true,
        },
      });
  
      if (!admin) {
        throw new NotFoundException('Admin user not found');
      }
  
      if (admin.role !== 'ADMIN' && admin.role !== 'SUPER_ADMIN') {
        throw new BadRequestException('User is not an admin');
      }
  
      return {
        ...admin,
        isActive: admin.status === 'ACTIVE',
      };
    }
  
    /**
     * Create new admin user
     */
    async createAdmin(data: {
      email: string;
      phone: string;
      firstName: string;
      lastName: string;
      password: string;
      role: 'ADMIN' | 'SUPER_ADMIN';
    }) {
      // Check if email already exists
      const existingEmail = await this.prisma.user.findUnique({
        where: { email: data.email },
      });
  
      if (existingEmail) {
        throw new ConflictException('Email already registered');
      }
  
      // Check if phone already exists
      const existingPhone = await this.prisma.user.findUnique({
        where: { phone: data.phone },
      });
  
      if (existingPhone) {
        throw new ConflictException('Phone number already registered');
      }
  
      // Hash password
      const hashedPassword = await argon2.hash(data.password);
  
      // Create admin user
      const admin = await this.prisma.user.create({
        data: {
          email: data.email,
          phone: data.phone,
          firstName: data.firstName,
          lastName: data.lastName,
          password: hashedPassword,
          role: data.role,
          status: 'ACTIVE', // Set status to ACTIVE
          emailVerified: true, // Auto-verify admin emails
          phoneVerified: true, // Auto-verify admin phones
        },
        select: {
          id: true,
          email: true,
          phone: true,
          firstName: true,
          lastName: true,
          role: true,
          status: true,
          createdAt: true,
        },
      });
  
      return {
        ...admin,
        isActive: admin.status === 'ACTIVE',
      };
    }
  
    /**
     * Update admin user
     */
    async updateAdmin(
      id: string,
      data: {
        email?: string;
        phone?: string;
        firstName?: string;
        lastName?: string;
        role?: 'ADMIN' | 'SUPER_ADMIN';
        isActive?: boolean;
      },
    ) {
      // Verify admin exists
      await this.getAdminById(id);
  
      // Check email uniqueness if changing
      if (data.email) {
        const existing = await this.prisma.user.findUnique({
          where: { email: data.email },
        });
        if (existing && existing.id !== id) {
          throw new ConflictException('Email already in use');
        }
      }
  
      // Check phone uniqueness if changing
      if (data.phone) {
        const existing = await this.prisma.user.findUnique({
          where: { phone: data.phone },
        });
        if (existing && existing.id !== id) {
          throw new ConflictException('Phone number already in use');
        }
      }
  
      // Convert isActive to status
      const status = data.isActive !== undefined 
        ? (data.isActive ? 'ACTIVE' : 'SUSPENDED') as UserStatus
        : undefined;
  
      // Update admin
      const updated = await this.prisma.user.update({
        where: { id },
        data: {
          email: data.email,
          phone: data.phone,
          firstName: data.firstName,
          lastName: data.lastName,
          role: data.role,
          status: status,
        },
        select: {
          id: true,
          email: true,
          phone: true,
          firstName: true,
          lastName: true,
          role: true,
          status: true,
          updatedAt: true,
        },
      });
  
      return {
        ...updated,
        isActive: updated.status === 'ACTIVE',
      };
    }
  
    /**
     * Reset admin password
     */
    async resetAdminPassword(id: string, newPassword: string) {
      // Verify admin exists
      await this.getAdminById(id);
  
      // Hash new password
      const hashedPassword = await argon2.hash(newPassword);
  
      // Update password
      await this.prisma.user.update({
        where: { id },
        data: { password: hashedPassword },
      });
  
      return { success: true, message: 'Password reset successfully' };
    }
  
    /**
     * Suspend/unsuspend admin
     */
    async toggleAdminStatus(id: string, isActive: boolean) {
      // Verify admin exists
      await this.getAdminById(id);
  
      const status = isActive ? 'ACTIVE' : 'SUSPENDED';
  
      // Update status
      const updated = await this.prisma.user.update({
        where: { id },
        data: { status: status as UserStatus },
        select: {
          id: true,
          firstName: true,
          lastName: true,
          email: true,
          status: true,
        },
      });
  
      return {
        ...updated,
        isActive: updated.status === 'ACTIVE',
      };
    }
  
    /**
     * Delete admin (soft delete by suspending)
     */
    async deleteAdmin(id: string) {
      // Verify admin exists
      await this.getAdminById(id);
  
      // Soft delete by suspending
      await this.prisma.user.update({
        where: { id },
        data: { status: 'SUSPENDED' as UserStatus },
      });
  
      return { success: true, message: 'Admin deactivated successfully' };
    }
  
    /**
     * Get admin activity log
     */
    async getAdminActivity(adminId: string, limit: number = 50) {
      const activities = await this.prisma.auditLog.findMany({
        where: { userId: adminId },
        take: limit,
        orderBy: { timestamp: 'desc' },
        include: {
          user: {
            select: {
              firstName: true,
              lastName: true,
              email: true,
            },
          },
        },
      });
  
      return activities;
    }
  
    /**
     * Get admin statistics
     */
    async getAdminStats() {
      const [totalAdmins, activeAdmins, superAdmins, recentLogins] =
        await Promise.all([
          this.prisma.user.count({
            where: { role: { in: ['ADMIN', 'SUPER_ADMIN'] } },
          }),
          this.prisma.user.count({
            where: {
              role: { in: ['ADMIN', 'SUPER_ADMIN'] },
              status: 'ACTIVE',
            },
          }),
          this.prisma.user.count({
            where: { role: 'SUPER_ADMIN' },
          }),
          this.prisma.user.count({
            where: {
              role: { in: ['ADMIN', 'SUPER_ADMIN'] },
              lastLoginAt: {
                gte: new Date(Date.now() - 24 * 60 * 60 * 1000), // Last 24 hours
              },
            },
          }),
        ]);
  
      return {
        totalAdmins,
        activeAdmins,
        inactiveAdmins: totalAdmins - activeAdmins,
        superAdmins,
        regularAdmins: totalAdmins - superAdmins,
        recentLogins,
      };
    }
  }