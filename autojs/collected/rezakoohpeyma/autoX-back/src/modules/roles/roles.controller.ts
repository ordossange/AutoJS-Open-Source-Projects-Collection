import {
	Body,
	ClassSerializerInterceptor,
	Controller,
	Get,
	HttpCode,
	HttpStatus,
	Param,
	ParseIntPipe,
	Post,
	Put,
	Query,
	UseGuards,
	UseInterceptors,
} from "@nestjs/common";
import {
	ApiBearerAuth,
	ApiBadRequestResponse,
	ApiCreatedResponse,
	ApiNotFoundResponse,
	ApiOkResponse,
	ApiOperation,
	ApiParam,
	ApiTags,
} from "@nestjs/swagger";
import { NullableType } from "../../utils/types/nullable.type";
import { Role } from "./domain/roles";
import { CreateRoleDto } from "./dto/create-role.dto";
import { QueryRoleDto } from "./dto/query-role.dto";
import { RolesService } from "./roles.service";
import { PaginatedResponseDto } from "../../common/pagination/dto/paginated-response.dto";
import { RoleResponseDto } from "./dto/role-response.dto";
import { ApiPaginatedResponse } from "../../common/pagination/decorators/api-paginated-response.decorator";
import { UpdateRoleDto } from "./dto/update-role.dto";
import { JwtAuthGuard } from "../auth/guards/jwt-auth.guard";
import { PermissionsGuard } from "../../common/guards/permissions.guard";
import { RequirePermissions } from "../../common/decorators/permissions.decorator";

@ApiTags("Roles")
@ApiBearerAuth()
@Controller("roles")
@UseInterceptors(ClassSerializerInterceptor)
@UseGuards(JwtAuthGuard, PermissionsGuard)
export class RolesController {
	constructor(private readonly rolesService: RolesService) {}

	@Post()
	@HttpCode(HttpStatus.CREATED)
	@RequirePermissions({ action: "create", subject: "roles" })
	@ApiOperation({ summary: "Create a new role" })
	@ApiCreatedResponse({
		type: RoleResponseDto,
		description: "Role successfully created.",
	})
	@ApiBadRequestResponse({ description: "Bad Request. Invalid input data." })
	create(@Body() createRoleDto: CreateRoleDto): Promise<RoleResponseDto> {
		return this.rolesService.create(createRoleDto);
	}

	@Get()
	@HttpCode(HttpStatus.OK)
	@RequirePermissions({ action: "read", subject: "roles" })
	@ApiOperation({ summary: "Get paginated list of roles" })
	@ApiPaginatedResponse(RoleResponseDto)
	findAll(
		@Query() query: QueryRoleDto,
	): Promise<PaginatedResponseDto<RoleResponseDto>> {
		return this.rolesService.findManyWithPagination(query);
	}

	@Get(":id")
	@HttpCode(HttpStatus.OK)
	@RequirePermissions({ action: "read", subject: "roles" })
	@ApiOperation({ summary: "Get a specific role by ID" })
	@ApiParam({
		name: "id",
		type: "string",
		description: "The unique ID of the role",
	})
	@ApiOkResponse({
		type: RoleResponseDto,
		description: "Role found successfully.",
	})
	@ApiNotFoundResponse({ description: "Role not found." })
	findOne(
		@Param("id", ParseIntPipe) id: number,
	): Promise<NullableType<RoleResponseDto>> {
		return this.rolesService.findById(id);
	}

	@Put(":id")
	@HttpCode(HttpStatus.OK)
	@RequirePermissions({ action: "update", subject: "roles" })
	@ApiOperation({ summary: "Update a role by ID" })
	@ApiParam({
		name: "id",
		type: "string",
		description: "The unique ID of the role to update",
	})
	@ApiOkResponse({
		type: RoleResponseDto,
		description: "Role successfully updated.",
	})
	@ApiBadRequestResponse({ description: "Bad Request. Invalid input data." })
	@ApiNotFoundResponse({ description: "Role not found." })
	update(
		@Param("id", ParseIntPipe) id: number,
		@Body() updateRoleDto: UpdateRoleDto,
	): Promise<RoleResponseDto> {
		return this.rolesService.update(id, updateRoleDto);
	}
}
