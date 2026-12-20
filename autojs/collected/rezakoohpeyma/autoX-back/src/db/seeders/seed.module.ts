import { Module } from "@nestjs/common";
import { ConfigModule } from "@nestjs/config";
import { DbModule } from "../db.module";
import { SeedService } from "./seed.service";
import { RolesPermissionsSeeder } from "./roles-permissions.seeder";
import { ISeeder } from "./interfaces/seeder.interface";
import { SEEDERS_TOKEN } from "./seed.constants";

@Module({
	imports: [DbModule, ConfigModule.forRoot()],
	providers: [
		SeedService,
		RolesPermissionsSeeder,

		{
			provide: SEEDERS_TOKEN,
			useFactory: (...seeders: ISeeder[]) => seeders,
			inject: [RolesPermissionsSeeder],
		},
	],
})
export class SeedModule {}
