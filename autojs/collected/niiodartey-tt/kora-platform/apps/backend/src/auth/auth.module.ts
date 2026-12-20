// apps/backend/src/auth/auth.module.ts
import { Module } from '@nestjs/common';
import { JwtModule } from '@nestjs/jwt';
import { ConfigModule, ConfigService } from '@nestjs/config';
import { AuthController } from './auth-new.controller';
import { AuthService } from './auth-new.service';
import { OtpService } from './otp.service';
import { MtnNameService } from './mtn-name.service';
import { PinService } from './pin.service';
import { PrismaModule } from '../prisma/prisma.module';
import { EncryptionModule } from '../common/encryption/encryption.module';
import { JwtStrategy } from './strategies/jwt.strategy';
import { DevicesController } from './devices.controller';

@Module({
  imports: [
    PrismaModule,
    EncryptionModule,
    ConfigModule,
    JwtModule.registerAsync({
      imports: [ConfigModule],
      inject: [ConfigService],
      useFactory: (config: ConfigService) => ({
        secret: config.get('JWT_SECRET'),
        signOptions: {
          expiresIn: config.get('JWT_EXPIRES_IN', '15m'),
        },
      }),
    }),
  ],
  controllers: [AuthController, DevicesController],
  providers: [
    AuthService,
    OtpService,
    MtnNameService,
    PinService,
    JwtStrategy,
  ],
  exports: [AuthService, OtpService, PinService, JwtModule], 
})
export class AuthModule {}