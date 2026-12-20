import { Module } from "@nestjs/common";
import { DrizzleUserPersistenceModule } from "./infrastructure/persistence/drizzle/drizzle-persistence.module";
import { UsersController } from "./users.controller";
import { UsersService } from "./users.service";
import { RolesModule } from "../roles/roles.module";

@Module({
	imports: [DrizzleUserPersistenceModule, RolesModule],
	providers: [UsersService],
	controllers: [UsersController],
	exports: [UsersService],
})
export class UsersModule {}
