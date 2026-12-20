import { OmitType } from "@nestjs/swagger";
import { AuthResponseDto } from "./login-response.dto";

export class RefreshTokenResponseDto extends OmitType(AuthResponseDto, [
	"user",
] as const) {}
