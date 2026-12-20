import { Module } from "@nestjs/common";
import { RolesController } from "./roles.controller";
import { RolesService } from "./roles.service";
import { RoleRepository } from "./infrastructure/persistence/roles.repository";
import { DrizzleRoleRepository } from "./infrastructure/persistence/drizzle/repositories/roles.repository";
import { PermissionsModule } from "../permissions/permissions.module";

@Module({
	imports: [PermissionsModule],
	controllers: [RolesController],
	providers: [
		RolesService,
		{
			provide: RoleRepository,
			useClass: DrizzleRoleRepository,
		},
	],
	exports: [RoleRepository],
})
export class RolesModule {}
