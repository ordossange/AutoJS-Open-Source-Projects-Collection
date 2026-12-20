import { ApiPropertyOptional } from "@nestjs/swagger";
import { PaginationDto } from "../../../common/pagination/dto/pagination-dto";
import { IsOptional } from "class-validator";
import { IsString } from "class-validator";

export class QueryPermissionsDto extends PaginationDto {
	@ApiPropertyOptional({
		description:
			"Search query to filter permissions by name, value, or description",
		example: "users:read",
	})
	@IsOptional()
	@IsString()
	search?: string;
}
