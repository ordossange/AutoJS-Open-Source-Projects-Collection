import { IsString, IsOptional } from 'class-validator';

export class CreateChatDto {
  @IsString()
  buyerId: string;

  @IsString()
  sellerId: string;

  @IsString()
  @IsOptional()
  escrowId?: string;
}
