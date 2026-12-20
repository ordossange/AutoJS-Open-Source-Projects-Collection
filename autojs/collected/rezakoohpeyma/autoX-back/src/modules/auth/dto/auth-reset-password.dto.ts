import { ApiProperty } from "@nestjs/swagger";
import { IsNotEmpty, IsString, MinLength } from "class-validator";

export class AuthResetPasswordDto {
	@ApiProperty({
		example: "+989123456789",
		description: "User's registered phone number",
	})
	@IsNotEmpty()
	@IsString()
	phoneNumber!: string;

	@ApiProperty({ example: "123456", description: "OTP code sent via SMS" })
	@IsNotEmpty()
	@IsString()
	otpCode!: string;

	@ApiProperty({
		example: "NewStrongPass123!",
		description: "The new password",
		minLength: 6,
	})
	@IsNotEmpty()
	@MinLength(6)
	password!: string;
}
