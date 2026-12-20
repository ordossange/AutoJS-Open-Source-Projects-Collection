import { ApiProperty } from "@nestjs/swagger";
import {
	IsNotEmpty,
	IsPhoneNumber,
	IsString,
	MinLength,
} from "class-validator";

export class LoginDto {
	@ApiProperty({
		example: "+989123456789",
		description: "Iranian phone number format",
	})
	@IsPhoneNumber("IR")
	@IsNotEmpty()
	@IsString()
	phoneNumber!: string;

	@ApiProperty({
		example: "StrongPass123!",
		description: "User password (minimum 8 characters)",
		minLength: 8,
	})
	@IsString()
	@IsNotEmpty()
	@MinLength(8, { message: "Password must be at least 8 characters long" })
	password!: string;
}
