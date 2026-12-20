import {
  IsString,
  IsOptional,
  IsBoolean,
  MaxLength,
  Matches,
} from 'class-validator';

export class CreateEscrowDto {
  @IsString()
  @Matches(/^\+233[2-5][0-9]{8}$/, {
    message: 'Invalid Ghana phone number format. Expected +233XXXXXXXXX',
  })
  sellerPhone: string;

  @IsString()
  @Matches(/^\d+(\.\d{1,2})?$/, {
    message: 'Amount must be a valid number with up to 2 decimal places',
  })
  amount: string;

  @IsString()
  @MaxLength(500)
  itemDescription: string;

  @IsBoolean()
  requireDelivery: boolean;

  @IsString()
  @IsOptional()
  itemCategory?: string;

  @IsString()
  @IsOptional()
  deliveryMethod?: string;

  @IsOptional()
  @IsBoolean()
  skipChatCreation?: boolean;
}
