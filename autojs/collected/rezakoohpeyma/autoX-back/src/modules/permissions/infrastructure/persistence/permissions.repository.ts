import { PaginationDto } from "../../../../common/pagination/dto/pagination-dto";
import { QueryPermissionsDto } from "../../dto/query-permissions.dto";
import { PermissionRow } from "../../types/permission";

export interface PermissionsRepositoryFilter {
	search?: string;
}

export interface FindManyPermissionsCriteria {
	filterOptions?: PermissionsRepositoryFilter | null;
	paginationOptions: { page: number; limit: number };
}
export abstract class PermissionsRepository {
	abstract findAll(
		criteria: FindManyPermissionsCriteria,
	): Promise<PermissionRow[]>;

	abstract count(
		filterOptions?: PermissionsRepositoryFilter | null,
	): Promise<number>;

	abstract findByIds(ids: number[]): Promise<PermissionRow[]>;
}
