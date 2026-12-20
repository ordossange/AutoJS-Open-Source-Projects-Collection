import "dotenv/config";
import { NestFactory } from "@nestjs/core";
import { Logger } from "@nestjs/common";
import { SeedModule } from "./seeders/seed.module";
import { SeedService } from "./seeders/seed.service";

async function bootstrap() {
	const logger = new Logger("SeedBootstrap");

	try {
		const app = await NestFactory.createApplicationContext(SeedModule);

		const seeder = app.get(SeedService);

		await seeder.runAllSeeds();

		await app.close();
		process.exit(0);
	} catch (error) {
		logger.error("Seeding process failed", error);
		process.exit(1);
	}
}

bootstrap();
