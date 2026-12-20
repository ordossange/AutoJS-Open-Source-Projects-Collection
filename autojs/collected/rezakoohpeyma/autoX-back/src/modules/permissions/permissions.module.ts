import { Module } from "@nestjs/common";
import { PermissionsService } from "./permissions.service";
import { PermissionsController } from "./permissions.controller";
import { PermissionsRepository } from "./infrastructure/persistence/permissions.repository";
import { DrizzlePermissionsRepository } from "./infrastructure/persistence/drizzle/repositories/permissions.repository";

@Module({
	controllers: [PermissionsController],
	providers: [
		PermissionsService,
		{
			provide: PermissionsRepository,
			useClass: DrizzlePermissionsRepository,
		},
	],
	exports: [PermissionsService, PermissionsRepository],
})
export class PermissionsModule {}
