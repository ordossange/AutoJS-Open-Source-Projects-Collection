import { Module } from '@nestjs/common';
import { GpsTrackingGateway } from './gps-tracking.gateway';
import { PrismaModule } from '../prisma/prisma.module';
import { JwtModule } from '@nestjs/jwt';

@Module({
  imports: [
    PrismaModule,
    JwtModule.register({
      secret: process.env.JWT_SECRET || 'change-this-secret',
      signOptions: { expiresIn: '7d' },
    }),
  ],
  providers: [GpsTrackingGateway],
  exports: [GpsTrackingGateway],
})
export class GpsTrackingModule {}