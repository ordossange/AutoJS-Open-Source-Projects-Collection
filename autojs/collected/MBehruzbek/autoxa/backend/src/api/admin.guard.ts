import { CanActivate, ExecutionContext, Injectable, ForbiddenException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';

@Injectable()
export class AdminGuard implements CanActivate {
  constructor(private prisma: PrismaService) {}

  async canActivate(context: ExecutionContext): Promise<boolean> {
    const request = context.switchToHttp().getRequest();
    
    // Allow internal bot requests to bypass admin check if needed, but usually bot uses internal_api_key. 
    // Here we enforce that either user is known admin, or it's an internal key.
    const internalKey = request.headers['x-internal-api-key'];
    if (internalKey === process.env.INTERNAL_API_KEY) {
      // For internal bot logic we might pass telegramId in body/query. 
      // AdminGuard is for web routes usually. Let's allow internal.
      return true;
    }

    const user = request.user;
    if (!user || !user.id) {
      throw new ForbiddenException('User context missing');
    }

    const admin = await this.prisma.admin.findUnique({
      where: { telegramId: String(user.id) }
    });

    if (!admin) {
      throw new ForbiddenException('Only admins can access this route');
    }

    request.admin = admin;
    return true;
  }
}
