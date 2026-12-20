// apps/backend/src/chat/chat.module.ts
import { Module, forwardRef } from '@nestjs/common';
import { ChatGateway } from './chat.gateway';
import { ChatService } from './chat.service';
import { ChatController } from './chat.controller';
import { E2EEncryptionService } from './encryption/e2e-encryption.service';
import { KeyExchangeService } from './encryption/key-exchange.service';
import { PrismaModule } from '../prisma/prisma.module';
import { NotificationModule } from '../notification/notification.module';
import { AuthModule } from '../auth/auth.module'; // Import AuthModule which exports JwtModule globally

@Module({
  imports: [
    PrismaModule,
    NotificationModule,
    AuthModule, 
  ],
  controllers: [ChatController],
  providers: [
    ChatService,
    ChatGateway,
    E2EEncryptionService,
    KeyExchangeService,
  ],
  exports: [ChatService, ChatGateway, E2EEncryptionService],
})
export class ChatModule {}