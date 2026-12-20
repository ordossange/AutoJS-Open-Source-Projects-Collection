import { Injectable } from "@nestjs/common";
import { CreateRoleDto } from "../../dto/create-role.dto";
import { RoleRow } from "../../types/role";
import { RoleSortField } from "../../enums/role.enums";
import { SortOrder } from "../../../../common/enums/sort-order";
import { Role } from "../../domain/roles";

export interface RoleRepositoryFilter {
	search?: string;
	isActive?: boolean;
	createdFrom?: string;
	createdTo?: string;
	updatedFrom?: string;
	updatedTo?: string;
}

export interface RoleRepositorySort {
	field: RoleSortField;
	order: SortOrder;
}

export interface FindManyRolesCriteria {
	filterOptions?: RoleRepositoryFilter | null;
	sortOptions?: RoleRepositorySort[] | RoleRepositorySort | null;
	paginationOptions: { page: number; limit: number };
}

export interface ChangeRoleStatusPayload {
	ids: number[];
	isActive: boolean;
}
@Injectable()
export abstract class RoleRepository {
	abstract create(createRoleDto: CreateRoleDto): Promise<RoleRow>;
	abstract findManyWithPagination(
		criteria: FindManyRolesCriteria,
	): Promise<RoleRow[]>;
	abstract findById(id: number): Promise<RoleRow | null>;
	abstract update(
		id: number,
		updateRoleDto: Partial<CreateRoleDto>,
	): Promise<RoleRow | null>;
	abstract count(
		filterOptions?: RoleRepositoryFilter | null,
		isDeleted?: boolean,
	): Promise<number>;
	abstract findByIds(ids: number[]): Promise<RoleRow[]>;
	abstract findByName(name: string): Promise<RoleRow | null>;
}
