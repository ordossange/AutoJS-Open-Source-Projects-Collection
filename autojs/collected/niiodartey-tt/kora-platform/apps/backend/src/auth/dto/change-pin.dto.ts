import { IsString, Matches, Length } from 'class-validator';

export class ChangePinDto {
  @IsString()
  @Length(4, 6, { message: 'Current PIN must be 4-6 digits' })
  @Matches(/^\d+$/, { message: 'Current PIN must contain only digits' })
  currentPin: string;

  @IsString()
  @Length(4, 6, { message: 'New PIN must be 4-6 digits' })
  @Matches(/^\d+$/, { message: 'New PIN must contain only digits' })
  newPin: string;

  @IsString()
  @Length(4, 6, { message: 'Confirm PIN must be 4-6 digits' })
  @Matches(/^\d+$/, { message: 'Confirm PIN must contain only digits' })
  confirmPin: string;
}
