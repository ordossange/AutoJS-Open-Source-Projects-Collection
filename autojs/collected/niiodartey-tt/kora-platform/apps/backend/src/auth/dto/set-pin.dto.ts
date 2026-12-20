import { IsString, Length } from 'class-validator';
import { IsSecurePin } from '../../common/validators/is-secure-pin.validator';

export class SetPinDto {
  @IsString()
  @Length(4, 6, { message: 'PIN must be 4-6 digits' })
  @IsSecurePin()
  pin: string;

  @IsString()
  @Length(4, 6, { message: 'Confirm PIN must be 4-6 digits' })
  confirmPin: string;
}
