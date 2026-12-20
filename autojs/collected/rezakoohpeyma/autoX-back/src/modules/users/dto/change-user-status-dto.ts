import { ApiProperty } from "@nestjs/swagger";
import { Type } from "class-transformer";
import { IsArray, IsBoolean, IsInt } from "class-validator";

export class ChangeUserStatusDto {
	@ApiProperty({
		description: "Array of user IDs to change status for",
		example: [1, 2, 3],
		type: [Number],
	})
	@IsArray()
	@Type(() => Number)
	@IsInt({ each: true })
	ids!: number[];

	@ApiProperty({
		description: "The new active status to apply to the specified users",
		example: true,
	})
	@IsBoolean()
	isActive!: boolean;
}
