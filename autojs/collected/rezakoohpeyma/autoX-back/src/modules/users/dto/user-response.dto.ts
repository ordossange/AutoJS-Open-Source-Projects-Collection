import { ApiProperty } from "@nestjs/swagger";
import { Expose, Type } from "class-transformer";
import { RoleResponseDto } from "../../roles/dto/role-response.dto";

export class RoleNameDto {
	@ApiProperty({ example: "admin", description: "Name of the role" })
	@Expose({ groups: ["me", "admin"] })
	name!: string;
}
export class UserResponseDto {
	@ApiProperty({ example: 1, description: "Unique identifier of the user" })
	id!: number;

	@ApiProperty({
		example: "Reza",
		description: "User's first name",
		nullable: true,
	})
	firstName!: string | null;

	@ApiProperty({
		example: "Koohpeyma",
		description: "User's last name",
		nullable: true,
	})
	lastName!: string | null;

	@ApiProperty({
		example: "user@example.com",
		description: "User's email address",
		nullable: true,
	})
	@Expose({ groups: ["me", "admin"] })
	email!: string | null;

	@ApiProperty({ example: "+989123456789", description: "User's phone number" })
	@Expose({ groups: ["me", "admin"] })
	phoneNumber!: string;

	@ApiProperty({
		example: true,
		description: "Whether the user is active",
		nullable: true,
	})
	isActive!: boolean | null;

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

	@ApiProperty({
		example: null,
		description: "Deletion date (if soft deleted)",
		nullable: true,
	})
	deletedAt!: Date | null;

	@ApiProperty({
		type: () => [RoleNameDto],
		description: "List of roles assigned to the user",
		required: false,
	})
	@Expose({ groups: ["me", "admin"] })
	@Type(() => RoleNameDto)
	roles?: RoleNameDto[];

	@Expose()
	permissions?: string[];
}
