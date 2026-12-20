import { Inject, Injectable, Logger } from "@nestjs/common";
import { ISeeder } from "./interfaces/seeder.interface";
import { SEEDERS_TOKEN } from "./seed.constants";

@Injectable()
export class SeedService {
	private readonly logger = new Logger(SeedService.name);

	constructor(
		@Inject(SEEDERS_TOKEN)
		private readonly seeders: ISeeder[],
	) {}

	async runAllSeeds(): Promise<void> {
		this.logger.log("🚀 Starting Database Seeding Process...");

		try {
			for (const seeder of this.seeders) {
				await seeder.run();
			}

			this.logger.log("🎉 All seeds completed successfully!");
		} catch (error) {
			this.logger.error("💥 Database seeding failed!");
			throw error;
		}
	}
}
