import { Global, Module } from "@nestjs/common";
import { type DBType, db } from "./index";
@Global()
@Module({
	providers: [
		{
			provide: "DB",
			useValue: db,
		},
	],
	exports: ["DB"],
})
export class DbModule {
	db!: DBType;
}
