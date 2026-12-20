import {
	IsBoolean,
	IsDateString,
	IsEnum,
	IsOptional,
	IsString,
} from "class-validator";
import { PaginationDto } from "../../../common/pagination/dto/pagination-dto";
import { SortOrder } from "../../../common/enums/sort-order";
import { RoleSortField } from "../enums/role.enums";

export class QueryRoleDto extends PaginationDto {
	@IsOptional()
	@IsString()
	search?: string;

	@IsOptional()
	@IsBoolean()
	isActive?: boolean;

	@IsDateString({ strict: true })
	@IsOptional()
	createdAt?: Date;

	@IsDateString({ strict: true })
	@IsOptional()
	updatedAt?: Date;

	@IsOptional()
	@IsEnum(RoleSortField)
	sortBy?: RoleSortField;

	@IsOptional()
	@IsEnum(SortOrder)
	sortOrder?: SortOrder = SortOrder.DESC;
}
