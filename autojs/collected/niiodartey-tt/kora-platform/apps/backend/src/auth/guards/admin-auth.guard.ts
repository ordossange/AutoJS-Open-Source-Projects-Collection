import {
  Injectable,
  CanActivate,
  ExecutionContext,
  ForbiddenException,
  Logger,
} from '@nestjs/common';
import { Reflector } from '@nestjs/core';
import { UserRole } from '@prisma/client';

/**
 * AdminAuthGuard - Protects admin-only endpoints
 * 
 * Usage:
 * @UseGuards(JwtAuthGuard, AdminAuthGuard)
 * @Controller('admin/...')
 * 
 * Checks if user has ADMIN or SUPER_ADMIN role
 */
@Injectable()
export class AdminAuthGuard implements CanActivate {
  private readonly logger = new Logger(AdminAuthGuard.name);

  constructor(private reflector: Reflector) {}

  canActivate(context: ExecutionContext): boolean {
    const request = context.switchToHttp().getRequest();
    const user = request.user;

    // Check if user is authenticated
    if (!user || !user.id) {
      this.logger.warn('Admin access denied: No user in request');
      throw new ForbiddenException('Authentication required');
    }

    // Check if user has admin role
    const isAdmin = user.role === UserRole.ADMIN || user.role === UserRole.SUPER_ADMIN;

    if (!isAdmin) {
      this.logger.warn(`Admin access denied: User ${user.id} has role ${user.role}`);
      throw new ForbiddenException('Admin access required');
    }

    // Log admin access for audit trail
    this.logger.log(
      `Admin access granted: ${user.role} ${user.id} → ${request.method} ${request.path}`,
    );

    return true;
  }
}