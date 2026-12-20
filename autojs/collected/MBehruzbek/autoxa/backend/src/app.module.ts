import { Module } from '@nestjs/common';
import { PrismaModule } from './prisma/prisma.module';
import { GatewayModule } from './gateway/gateway.module';
import { ApiModule } from './api/api.module';

@Module({
  imports: [PrismaModule, GatewayModule, ApiModule],
  controllers: [],
  providers: [],
})
export class AppModule {}
