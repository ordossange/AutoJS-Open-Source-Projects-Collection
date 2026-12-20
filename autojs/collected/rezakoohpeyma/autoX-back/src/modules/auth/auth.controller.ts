import {
	Body,
	Controller,
	Get,
	HttpCode,
	HttpStatus,
	Post,
	Req,
	SerializeOptions,
	UseGuards,
} from "@nestjs/common";
import { AuthGuard } from "@nestjs/passport";
import { Throttle } from "@nestjs/throttler";
import {
	ApiBearerAuth,
	ApiCreatedResponse,
	ApiNoContentResponse,
	ApiOkResponse,
	ApiOperation,
	ApiTags,
} from "@nestjs/swagger";
import { AuthService } from "./auth.service";
import { AuthResetPasswordDto } from "./dto/auth-reset-password.dto";
import { LoginDto } from "./dto/login.dto";
import { AuthResponseDto } from "./dto/login-response.dto";
import { RegisterDto } from "./dto/register.dto";
import { User } from "../users/domain/user";
import { RefreshTokenResponseDto } from "./dto/refresh-response.dto";
import { UserResponseDto } from "../users/dto/user-response.dto";
import { UsersService } from "../users/users.service";
import { plainToInstance } from "class-transformer";

@ApiTags("Auth")
@Controller("auth")
@Throttle({ default: { limit: 20, ttl: 60000 } })
export class AuthController {
	constructor(
		private readonly authService: AuthService,
		private readonly usersService: UsersService,
	) {}

	@Post("login")
	@HttpCode(HttpStatus.OK)
	@ApiOperation({ summary: "Login" })
	@ApiOkResponse({
		type: AuthResponseDto,
		description: "User successfully logged in",
	})
	async login(@Body() loginDto: LoginDto): Promise<AuthResponseDto> {
		return this.authService.validateLogin(loginDto);
	}

	@Post("register")
	@HttpCode(HttpStatus.CREATED)
	@ApiOperation({ summary: "Register a new user" })
	@ApiCreatedResponse({
		type: AuthResponseDto,
		description: "User successfully registered",
	})
	async register(@Body() registerDto: RegisterDto): Promise<AuthResponseDto> {
		return this.authService.register(registerDto);
	}

	@ApiBearerAuth()
	@UseGuards(AuthGuard("jwt-refresh"))
	@Post("refresh")
	@HttpCode(HttpStatus.OK)
	@ApiOperation({ summary: "Refresh access token" })
	@ApiOkResponse({
		type: RefreshTokenResponseDto,
		description: "Tokens successfully refreshed",
	})
	async refresh(@Req() request): Promise<RefreshTokenResponseDto> {
		return this.authService.refreshToken(
			request.user.sub,
			request.user.sessionId,
			request.user.refreshToken,
		);
	}

	@ApiBearerAuth()
	@UseGuards(AuthGuard("jwt"))
	@Post("logout")
	@HttpCode(HttpStatus.OK)
	@ApiOperation({ summary: "Logout user" })
	@ApiOkResponse({ description: "Successfully logged out" })
	async logout(@Req() request): Promise<void> {
		await this.authService.logout(request.user.sessionId);
	}

	@Post("reset-password")
	@HttpCode(HttpStatus.NO_CONTENT)
	@ApiOperation({ summary: "Reset password via OTP" })
	@ApiNoContentResponse({
		description: "Password successfully reset",
	})
	async resetPassword(
		@Body() resetPasswordDto: AuthResetPasswordDto,
	): Promise<void> {
		return this.authService.resetPassword(resetPasswordDto);
	}

	@ApiBearerAuth()
	@UseGuards(AuthGuard("jwt"))
	@Get("me")
	@HttpCode(HttpStatus.OK)
	@ApiOperation({ summary: "Get current user profile" })
	@ApiOkResponse({ type: UserResponseDto })
	@SerializeOptions({ groups: ["me"] })
	async me(@Req() request): Promise<UserResponseDto> {
		return plainToInstance(UserResponseDto, request.user, {
			excludeExtraneousValues: true,
			groups: ["me"],
		});
	}
}
