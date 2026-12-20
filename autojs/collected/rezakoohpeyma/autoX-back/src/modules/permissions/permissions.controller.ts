import { Controller, Get, Query, UseGuards } from "@nestjs/common";
import { ApiTags, ApiOperation, ApiBearerAuth } from "@nestjs/swagger";
import { PermissionsService } from "./permissions.service";
import { QueryPermissionsDto } from "./dto/query-permissions.dto";
import { JwtAuthGuard } from "../auth/guards/jwt-auth.guard";
import { PermissionsGuard } from "../../common/guards/permissions.guard";
import { RequirePermissions } from "../../common/decorators/permissions.decorator";

@ApiTags("Permissions")
@Controller("permissions")
@ApiBearerAuth()
@UseGuards(JwtAuthGuard, PermissionsGuard)
export class PermissionsController {
	constructor(private readonly permissionsService: PermissionsService) {}

	@Get()
	@RequirePermissions({ action: "read", subject: "permissions" })
	@ApiOperation({ summary: "Get all permissions with pagination" })
	findAll(@Query() queryPermissionsDto: QueryPermissionsDto) {
		return this.permissionsService.findAll(queryPermissionsDto);
	}
}
