import { Inject, Injectable } from "@nestjs/common";
import {
	or,
	ilike,
	and,
	gte,
	lte,
	asc,
	desc,
	count,
	SQL,
	eq,
	inArray,
} from "drizzle-orm";
import type { DBType as Database } from "../../../../../../db";
import { DB } from "../../../../../../db/db.token";
import {
	FindManyRolesCriteria,
	RoleRepository,
	RoleRepositoryFilter,
	RoleRepositorySort,
} from "../../roles.repository";
import { CreateRoleDto } from "../../../../dto/create-role.dto";
import { RoleRow } from "../../../../types/role";
import { roles } from "../schema/role";
import { SortOrder } from "../../../../../../common/enums/sort-order";
import { UserMapper } from "../../../../../users/infrastructure/persistence/drizzle/mappers/user.mapper";
import { RoleMapper } from "../mappers/role.mapper";
import { rolePermissions } from "../schema/role-permissions.schema";
import { UpdateRoleDto } from "../../../../dto/update-role.dto";
import { type Column } from "drizzle-orm";
@Injectable()
export class DrizzleRoleRepository implements RoleRepository {
	constructor(@Inject(DB) private readonly drizzle: Database) {}

	private readonly sortColumnMap: Record<string, Column> = {};

	private buildOrderBy(
		sortOptions?: RoleRepositorySort[] | RoleRepositorySort | null,
	): SQL[] {
		if (!sortOptions) return [desc(roles.createdAt)];

		const sorts = Array.isArray(sortOptions) ? sortOptions : [sortOptions];
		if (sorts.length === 0) return [desc(roles.createdAt)];

		return sorts.map((sort) => {
			const direction = sort.order === SortOrder.ASC ? asc : desc;
			const column = this.sortColumnMap[sort.field as string];
			return column ? direction(column) : direction(roles.id);
		});
	}

	private buildWhereConditions(
		filterOptions?: RoleRepositoryFilter | null,
		isDeleted: boolean = false,
	): SQL[] {
		const conditions: SQL[] = [];

		if (!filterOptions) return conditions;

		if (filterOptions.search) {
			const searchTerm = `%${filterOptions.search}%`;
			conditions.push(
				or(
					ilike(roles.name, searchTerm),
					ilike(roles.description, searchTerm),
				)!,
			);
		}

		if (filterOptions.createdFrom) {
			conditions.push(
				gte(roles.createdAt, new Date(filterOptions.createdFrom)),
			);
		}
		if (filterOptions.createdTo) {
			conditions.push(lte(roles.createdAt, new Date(filterOptions.createdTo)));
		}

		if (filterOptions.updatedFrom) {
			conditions.push(
				gte(roles.updatedAt, new Date(filterOptions.updatedFrom)),
			);
		}
		if (filterOptions.updatedTo) {
			conditions.push(lte(roles.updatedAt, new Date(filterOptions.updatedTo)));
		}

		return conditions;
	}

	async create(createRoleDto: CreateRoleDto): Promise<RoleRow> {
		const { name, description, permissionIds } = createRoleDto;

		const [newRole] = await this.drizzle.transaction(async (tx) => {
			const [insertedRole] = await tx
				.insert(roles)
				.values({ name, description })
				.returning();

			if (permissionIds && permissionIds.length > 0) {
				const rolePermissionsData = permissionIds.map((pId) => ({
					roleId: insertedRole.id,
					permissionId: pId,
				}));

				await tx.insert(rolePermissions).values(rolePermissionsData);
			}

			return [insertedRole];
		});

		return RoleMapper.toDomain(newRole);
	}

	async findManyWithPagination(
		criteria: FindManyRolesCriteria,
	): Promise<RoleRow[]> {
		const conditions = this.buildWhereConditions(criteria.filterOptions);
		const limit = criteria.paginationOptions.limit;
		const offset = (criteria.paginationOptions.page - 1) * limit;

		const result = await this.drizzle
			.select()
			.from(roles)
			.where(and(...conditions))
			.orderBy(...this.buildOrderBy(criteria.sortOptions))
			.limit(limit)
			.offset(offset);

		return result.map((row) => RoleMapper.toDomain(row));
	}

	async findById(id: number): Promise<RoleRow | null> {
		const result = await this.drizzle.query.roles.findFirst({
			where: eq(roles.id, id),
			with: {
				rolePermissions: {
					with: {
						permission: true,
					},
				},
			},
		});

		return result ? RoleMapper.toDomain(result) : null;
	}

	async findByName(name: string): Promise<RoleRow | null> {
		const [result] = await this.drizzle
			.select()
			.from(roles)
			.where(eq(roles.name, name))
			.limit(1);

		return result ? RoleMapper.toDomain(result) : null;
	}

	async findByIds(ids: number[]): Promise<RoleRow[]> {
		if (!ids || ids.length === 0) return [];

		const result = await this.drizzle
			.select()
			.from(roles)
			.where(inArray(roles.id, ids));

		return result.map((row) => RoleMapper.toDomain(row));
	}

	async update(id: number, data: UpdateRoleDto): Promise<RoleRow> {
		return await this.drizzle.transaction(async (tx) => {
			const updatePayload: Partial<typeof roles.$inferInsert> = {};

			if (data.name !== undefined) updatePayload.name = data.name;
			if (data.description !== undefined)
				updatePayload.description = data.description;

			let updatedRole: typeof roles.$inferSelect;

			if (Object.keys(updatePayload).length > 0) {
				const [result] = await tx
					.update(roles)
					.set(updatePayload)
					.where(eq(roles.id, id))
					.returning();
				updatedRole = result;
			} else {
				const [existing] = await tx
					.select()
					.from(roles)
					.where(eq(roles.id, id))
					.limit(1);
				updatedRole = existing;
			}

			if (data.permissionIds !== undefined) {
				await tx.delete(rolePermissions).where(eq(rolePermissions.roleId, id));

				if (data.permissionIds.length > 0) {
					const newPermissions = data.permissionIds.map((pId) => ({
						roleId: id,
						permissionId: pId,
					}));
					await tx.insert(rolePermissions).values(newPermissions);
				}
			}

			return RoleMapper.toDomain(updatedRole);
		});
	}
	async count(
		filterOptions?: RoleRepositoryFilter | null,
		isDeleted: boolean = false,
	): Promise<number> {
		const conditions = this.buildWhereConditions(filterOptions, isDeleted);

		const result = await this.drizzle
			.select({ value: count() })
			.from(roles)
			.where(and(...conditions));

		return result[0]?.value ?? 0;
	}
}
