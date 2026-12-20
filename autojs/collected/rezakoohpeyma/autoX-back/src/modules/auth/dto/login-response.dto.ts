import { ApiProperty } from "@nestjs/swagger";
import { UserResponseDto } from "../../users/dto/user-response.dto";

export class AuthResponseDto {
	@ApiProperty({
		example: "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
		description: "JWT Access Token for authenticating requests",
	})
	token!: string;

	@ApiProperty({
		example: "dGhpcy1pcy1hLXJlZnJlc2gtdG9rZW4tc2FtcGxl...",
		description: "JWT Refresh Token to get a new access token",
	})
	refreshToken!: string;

	@ApiProperty({
		example: 1735689600,
		description: "Timestamp indicating when the access token expires",
	})
	tokenExpires!: number;

	@ApiProperty({
		type: () => UserResponseDto,
		description: "User profile details",
	})
	user!: UserResponseDto;
}
