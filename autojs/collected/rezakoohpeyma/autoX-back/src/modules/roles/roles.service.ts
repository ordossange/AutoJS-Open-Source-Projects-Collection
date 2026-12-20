import {
	BadRequestException,
	Injectable,
	NotFoundException,
} from "@nestjs/common";
import type { PaginatedResponseDto } from "../../common/pagination/dto/paginated-response.dto";
import { paginateResponse } from "../../utils/paginate.util";
import type { NullableType } from "../../utils/types/nullable.type";
import type { Role } from "./domain/roles";
import type { CreateRoleDto } from "./dto/create-role.dto";
import { QueryRoleDto } from "./dto/query-role.dto";
import {
	FindManyRolesCriteria,
	RoleRepository,
} from "./infrastructure/persistence/roles.repository";
import { RoleRow } from "./types/role";
import { SortOrder } from "../../common/enums/sort-order";
import { UpdateRoleDto } from "./dto/update-role.dto";
import { PermissionsRepository } from "../permissions/infrastructure/persistence/permissions.repository";

@Injectable()
export class RolesService {
	constructor(
		private readonly roleRepository: RoleRepository,
		private readonly permissionsRepository: PermissionsRepository,
	) {}

	private extractCriteria(
		query: QueryRoleDto,
	): Omit<FindManyRolesCriteria, "paginationOptions"> {
		const filterOptions = {
			search: query.search,
			isActive: query.isActive,
		};
		const sortOptions = query.sortBy
			? { field: query.sortBy, order: query.sortOrder ?? SortOrder.DESC }
			: null;
		return { filterOptions, sortOptions };
	}

	async create(createRoleDto: CreateRoleDto): Promise<RoleRow> {
		const uniquePermissionIds = createRoleDto.permissionIds
			? [...new Set(createRoleDto.permissionIds)]
			: [];

		if (uniquePermissionIds.length > 0) {
			const validPermissions =
				await this.permissionsRepository.findByIds(uniquePermissionIds);
			if (validPermissions.length !== uniquePermissionIds.length) {
				throw new BadRequestException("Invalid permissions provided");
			}
		}

		return this.roleRepository.create({
			...createRoleDto,
			permissionIds: uniquePermissionIds,
		});
	}

	async findManyWithPagination(
		query: QueryRoleDto,
	): Promise<PaginatedResponseDto<RoleRow>> {
		const { page = 1, limit = 10 } = query;
		const safeLimit = Math.min(limit, 50);
		const { filterOptions, sortOptions } = this.extractCriteria(query);

		const roles = await this.roleRepository.findManyWithPagination({
			filterOptions,
			sortOptions,
			paginationOptions: { page, limit: safeLimit },
		});

		const total = await this.roleRepository.count(filterOptions, false);
		return paginateResponse(roles, total, { page, limit: safeLimit });
	}

	async findById(id: Role["id"]): Promise<NullableType<RoleRow>> {
		const role = await this.roleRepository.findById(id);
		if (!role) {
			throw new NotFoundException("Role not found");
		}
		return role;
	}

	async update(id: number, updateRoleDto: UpdateRoleDto): Promise<RoleRow> {
		const role = await this.roleRepository.findById(id);
		if (!role) throw new NotFoundException("Role not found");

		const uniquePermissionIds = updateRoleDto.permissionIds
			? [...new Set(updateRoleDto.permissionIds)]
			: undefined;

		if (uniquePermissionIds && uniquePermissionIds.length > 0) {
			const validPermissions =
				await this.permissionsRepository.findByIds(uniquePermissionIds);
			if (validPermissions.length !== uniquePermissionIds.length) {
				throw new BadRequestException("Invalid permissions provided");
			}
		}

		const updatedRole = await this.roleRepository.update(id, {
			...updateRoleDto,
			permissionIds: uniquePermissionIds,
		});
		if (!updatedRole) {
			throw new NotFoundException("Role not found");
		}
		return updatedRole;
	}
}
