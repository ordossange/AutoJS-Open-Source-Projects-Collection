import {
	Body,
	ClassSerializerInterceptor,
	Controller,
	Delete,
	Get,
	HttpCode,
	HttpStatus,
	Param,
	Patch,
	Post,
	Put,
	Query,
	SerializeOptions,
	UseGuards,
	UseInterceptors,
} from "@nestjs/common";
import {
	ApiBearerAuth,
	ApiBadRequestResponse,
	ApiConflictResponse,
	ApiCreatedResponse,
	ApiNoContentResponse,
	ApiNotFoundResponse,
	ApiOkResponse,
	ApiOperation,
	ApiParam,
	ApiTags,
} from "@nestjs/swagger";
import { NullableType } from "../../utils/types/nullable.type";
import { User } from "./domain/user";
import { ChangeUserStatusDto } from "./dto/change-user-status-dto";
import { CreateUserDto } from "./dto/create-user.dto";
import { QueryUserDto } from "./dto/query-user.dto";
import { UpdateUserDto } from "./dto/update-user.dto";
import { UsersService } from "./users.service";
import { PaginatedResponseDto } from "../../common/pagination/dto/paginated-response.dto";
import { UserResponseDto } from "./dto/user-response.dto";
import { ApiPaginatedResponse } from "../../common/pagination/decorators/api-paginated-response.decorator";
import { PermissionsGuard } from "../../common/guards/permissions.guard";
import { JwtAuthGuard } from "../auth/guards/jwt-auth.guard";
import { RequirePermissions } from "../../common/decorators/permissions.decorator";

@ApiTags("Users")
@ApiBearerAuth()
@Controller("users")
@UseInterceptors(ClassSerializerInterceptor)
@UseGuards(JwtAuthGuard, PermissionsGuard)
export class UsersController {
	constructor(private readonly usersService: UsersService) {}

	@Post()
	@HttpCode(HttpStatus.CREATED)
	@RequirePermissions({ action: "create", subject: "users" })
	@ApiOperation({ summary: "Create a new user" })
	@ApiCreatedResponse({
		type: UserResponseDto,
		description: "User successfully created.",
	})
	@ApiBadRequestResponse({ description: "Bad Request. Invalid input data." })
	@ApiConflictResponse({
		description: "Conflict. User with this email/phone already exists.",
	})
	create(@Body() createUserDto: CreateUserDto): Promise<UserResponseDto> {
		return this.usersService.create(createUserDto);
	}

	@Get()
	@HttpCode(HttpStatus.OK)
	@RequirePermissions({ action: "read", subject: "users" })
	@ApiOperation({ summary: "Get paginated list of users" })
	@ApiPaginatedResponse(UserResponseDto)
	findAll(
		@Query() query: QueryUserDto,
	): Promise<PaginatedResponseDto<UserResponseDto>> {
		return this.usersService.findManyWithPagination(query);
	}

	@Get("deleted")
	@RequirePermissions({ action: "read", subject: "users" })
	@HttpCode(HttpStatus.OK)
	@ApiOperation({
		summary: "Get paginated list of deleted (soft-deleted) users",
	})
	@ApiPaginatedResponse(UserResponseDto)
	findDeletedUsers(@Query() query: QueryUserDto) {
		return this.usersService.getDeletedUsers(query);
	}

	@Patch(":id/restore")
	@RequirePermissions({ action: "restore", subject: "users" })
	@HttpCode(HttpStatus.OK)
	@ApiOperation({ summary: "Restore a soft-deleted user by ID" })
	@ApiParam({
		name: "id",
		type: "number",
		description: "The unique ID of the user to restore",
	})
	@ApiOkResponse({
		type: UserResponseDto,
		description: "User successfully restored.",
	})
	@ApiBadRequestResponse({ description: "User is not currently deleted." })
	@ApiNotFoundResponse({ description: "User not found." })
	restoreUser(@Param("id") id: User["id"]) {
		return this.usersService.restoreUser(id);
	}

	@Get(":id")
	@SerializeOptions({ groups: ["admin"] })
	@RequirePermissions({ action: "read", subject: "users" })
	@HttpCode(HttpStatus.OK)
	@ApiOperation({ summary: "Get a specific user by ID" })
	@ApiParam({
		name: "id",
		type: "number",
		description: "The unique ID of the user",
	})
	@ApiOkResponse({
		type: UserResponseDto,
		description: "User found successfully.",
	})
	@ApiNotFoundResponse({ description: "User not found." })
	findOne(@Param("id") id: User["id"]): Promise<NullableType<UserResponseDto>> {
		return this.usersService.findById(id);
	}

	@Patch("status")
	@HttpCode(HttpStatus.OK)
	@RequirePermissions({ action: "change_status", subject: "users" })
	@ApiOperation({
		summary: "Change status of multiple users (e.g., Active/Inactive)",
	})
	@ApiOkResponse({
		type: [UserResponseDto],
		description: "Users status updated successfully.",
	})
	@ApiBadRequestResponse({
		description: "Bad Request. Some user ids are invalid.",
	})
	@ApiNotFoundResponse({ description: "Users not found." })
	changeStatus(@Body() dto: ChangeUserStatusDto) {
		return this.usersService.changeStatus(dto);
	}

	@Put(":id")
	@HttpCode(HttpStatus.OK)
	@RequirePermissions({ action: "update", subject: "users" })
	@ApiOperation({ summary: "Update a user by ID" })
	@ApiParam({
		name: "id",
		type: "number",
		description: "The unique ID of the user to update",
	})
	@ApiOkResponse({
		type: UserResponseDto,
		description: "User successfully updated.",
	})
	@ApiBadRequestResponse({ description: "Bad Request. Invalid input data." })
	@ApiNotFoundResponse({ description: "User not found." })
	update(
		@Param("id") id: User["id"],
		@Body() updateUserDto: UpdateUserDto,
	): Promise<UserResponseDto> {
		return this.usersService.update(id, updateUserDto);
	}

	@Delete(":id")
	@HttpCode(HttpStatus.NO_CONTENT)
	@RequirePermissions({ action: "delete", subject: "users" })
	@ApiOperation({ summary: "Soft delete a user by ID" })
	@ApiParam({
		name: "id",
		type: "number",
		description: "The unique ID of the user to delete",
	})
	@ApiNoContentResponse({ description: "User successfully deleted." })
	@ApiNotFoundResponse({ description: "User not found." })
	remove(@Param("id") id: User["id"]): Promise<void> {
		return this.usersService.remove(id);
	}
}
