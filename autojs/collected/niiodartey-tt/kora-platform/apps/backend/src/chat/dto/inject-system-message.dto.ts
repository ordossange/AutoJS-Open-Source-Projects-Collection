import {
  IsString,
  IsNotEmpty,
  IsOptional,
  IsEnum,
  IsObject,
} from 'class-validator';
import { MessageType } from '@prisma/client';

export class InjectSystemMessageDto {
  @IsString()
  @IsNotEmpty()
  chatId: string;

  @IsString()
  @IsNotEmpty()
  content: string;

  @IsEnum(MessageType, {
    message:
      'Type must be SYSTEM, PAYMENT_REQUEST, ESCROW_EVENT, or DELIVERY_UPDATE',
  })
  @IsOptional()
  type?: MessageType = MessageType.SYSTEM;

  @IsObject()
  @IsOptional()
  metadata?: any;
}
