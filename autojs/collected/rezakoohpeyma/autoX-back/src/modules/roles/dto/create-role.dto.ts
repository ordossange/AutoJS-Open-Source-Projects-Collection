import {
	IsArray,
	IsInt,
	IsNotEmpty,
	IsOptional,
	IsString,
} from "class-validator";

export class CreateRoleDto {
	@IsString()
	@IsNotEmpty()
	name!: string;
	@IsString()
	@IsOptional()
	description?: string;

	@IsArray()
	@IsInt({ each: true })
	permissionIds!: number[];
}
