import {
  Controller,
  Post,
  Get,
  Body,
  Param,
  Query,
  UseGuards,
  HttpCode,
  HttpStatus,
  ParseIntPipe,
  DefaultValuePipe,
} from '@nestjs/common';
import { ChatService } from './chat.service';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';
import { CreateChatDto } from './dto/create-chat.dto';
import { SendMessageDto } from './dto/send-message.dto';

@Controller('chat')
@UseGuards(JwtAuthGuard)
export class ChatController {
  constructor(private chatService: ChatService) {}

  /**
   * Create new chat between buyer and seller
   * POST /chat
   */
  @Post()
  @HttpCode(HttpStatus.CREATED)
  async createChat(@Body() dto: CreateChatDto) {
    return this.chatService.createChat(dto);
  }

  /**
   * Get user's chats
   * GET /chat
   */
  @Get()
  @HttpCode(HttpStatus.OK)
  async getUserChats(@CurrentUser() user: any) {
    return this.chatService.getUserChats(user.id);
  }

  /**
   * Get specific chat by ID
   * GET /chat/:chatId
   */
  @Get(':chatId')
  @HttpCode(HttpStatus.OK)
  async getChat(@CurrentUser() user: any, @Param('chatId') chatId: string) {
    return this.chatService.getChat(user.id, chatId);
  }

  /**
   * Get chat messages with pagination
   * GET /chat/:chatId/messages?page=1&limit=50
   */
  @Get(':chatId/messages')
  @HttpCode(HttpStatus.OK)
  async getChatMessages(
    @CurrentUser() user: any,
    @Param('chatId') chatId: string,
    @Query('page', new DefaultValuePipe(1), ParseIntPipe) page: number,
    @Query('limit', new DefaultValuePipe(50), ParseIntPipe) limit: number,
  ) {
    return this.chatService.getChatMessages(user.id, chatId, page, limit);
  }

  /**
   * Send message in chat
   * POST /chat/message
   */
  @Post('message')
  @HttpCode(HttpStatus.CREATED)
  async sendMessage(@CurrentUser() user: any, @Body() dto: SendMessageDto) {
    return this.chatService.sendMessage(user.id, dto);
  }

  /**
   * Mark messages as read
   * POST /chat/:chatId/read
   */
  @Post(':chatId/read')
  @HttpCode(HttpStatus.OK)
  async markAsRead(@CurrentUser() user: any, @Param('chatId') chatId: string) {
    return this.chatService.markAsRead(user.id, chatId);
  }

  /**
   * Get unread message count
   * GET /chat/:chatId/unread
   */
  @Get(':chatId/unread')
  @HttpCode(HttpStatus.OK)
  async getUnreadCount(
    @CurrentUser() user: any,
    @Param('chatId') chatId: string,
  ) {
    return this.chatService.getUnreadCount(user.id, chatId);
  }
}
