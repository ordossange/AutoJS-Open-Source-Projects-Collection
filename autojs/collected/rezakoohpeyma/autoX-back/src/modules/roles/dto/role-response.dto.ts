import { ApiProperty } from "@nestjs/swagger";
import { Expose } from "class-transformer";

export class RoleResponseDto {
	@ApiProperty({ example: 1, description: "Unique identifier of the role" })
	id!: number;

	@ApiProperty({ example: "Admin", description: "Role's name" })
	name!: string;

	@ApiProperty({
		example: "Administrator role with full access",
		description: "Role's description",
		nullable: true,
	})
	description!: string | null;

	@ApiProperty({
		example: true,
		description: "Whether the role is active",
	})
	isActive!: boolean;

	@ApiProperty({
		example: "2024-01-01T00:00:00.000Z",
		description: "Creation date",
	})
	createdAt!: Date;

	@ApiProperty({
		example: "2024-01-02T00:00:00.000Z",
		description: "Last update date",
	})
	updatedAt!: Date;

	@Expose()
	permissions?: string[];
}
