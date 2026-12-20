import { Injectable } from "@nestjs/common";
import {
	FindManyPermissionsCriteria,
	PermissionsRepository,
} from "./infrastructure/persistence/permissions.repository";
import { QueryPermissionsDto } from "./dto/query-permissions.dto";
import { paginateResponse } from "../../utils/paginate.util";

@Injectable()
export class PermissionsService {
	constructor(private readonly permissionsRepository: PermissionsRepository) {}

	private extractCriteria(
		query: QueryPermissionsDto,
	): Omit<FindManyPermissionsCriteria, "paginationOptions"> {
		const filterOptions = {
			search: query.search,
		};
		return { filterOptions };
	}

	async findAll(query: QueryPermissionsDto) {
		const { page = 1, limit = 10 } = query;
		const { filterOptions } = this.extractCriteria(query);

		const data = await this.permissionsRepository.findAll({
			filterOptions,
			paginationOptions: { page, limit },
		});

		const total = await this.permissionsRepository.count(filterOptions);

		return paginateResponse(data, total, { page, limit });
	}
}
