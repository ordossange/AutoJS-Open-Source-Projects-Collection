// apps/backend/src/user/user.controller.ts
import { Controller, Put, Body, UseGuards } from '@nestjs/common';
import { UserService } from './user.service';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';

@Controller('user')
@UseGuards(JwtAuthGuard)
export class UserController {
  constructor(private userService: UserService) {}

  @Put('profile')
  async updateProfile(
    @CurrentUser() user: { id: string },
    @Body() data: { firstName?: string; lastName?: string; email?: string },
  ) {
    return this.userService.updateProfile(user.id, data);
  }

  @Put('notification-settings')
  async updateNotificationSettings(
    @CurrentUser() user: { id: string },
    @Body() settings: Record<string, boolean>,
  ) {
    return this.userService.updateNotificationSettings(user.id, settings);
  }
}