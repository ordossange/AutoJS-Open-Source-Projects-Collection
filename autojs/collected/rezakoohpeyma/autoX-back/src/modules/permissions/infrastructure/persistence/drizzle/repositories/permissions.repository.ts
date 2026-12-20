import { Inject, Injectable } from "@nestjs/common";
import type { DBType as Database } from "../../../../../../db";
import { and, count, ilike, inArray, or, SQL } from "drizzle-orm";
import { DB } from "../../../../../../db/db.token";
import { permissions } from "../schema/schema";
import {
	FindManyPermissionsCriteria,
	PermissionsRepository,
	PermissionsRepositoryFilter,
} from "../../permissions.repository";
import { PaginationDto } from "../../../../../../common/pagination/dto/pagination-dto";
import { PermissionRow } from "../../../../types/permission";
import { PermissionsMapper } from "../mappers/permission.mapper";

@Injectable()
export class DrizzlePermissionsRepository implements PermissionsRepository {
	constructor(@Inject(DB) private readonly drizzle: Database) {}

	private buildWhereConditions(
		filterOptions?: PermissionsRepositoryFilter | null,
	): SQL[] {
		const conditions: SQL[] = [];

		if (filterOptions?.search) {
			const searchTerm = `%${filterOptions.search}%`;
			conditions.push(
				or(
					ilike(permissions.action, searchTerm),
					ilike(permissions.description, searchTerm),
					ilike(permissions.subject, searchTerm),
				)!,
			);
		}

		return conditions;
	}

	async findAll(
		criteria: FindManyPermissionsCriteria,
	): Promise<PermissionRow[]> {
		const { page, limit } = criteria.paginationOptions;
		const offset = (page - 1) * limit;
		const conditions = this.buildWhereConditions(criteria.filterOptions);

		const rawResult = await this.drizzle
			.select()
			.from(permissions)
			.where(and(...conditions))
			.limit(limit)
			.offset(offset);

		return rawResult.map((row) => PermissionsMapper.toDomain(row));
	}

	async count(
		filterOptions?: PermissionsRepositoryFilter | null,
	): Promise<number> {
		const conditions = this.buildWhereConditions(filterOptions);

		const result = await this.drizzle
			.select({ value: count() })
			.from(permissions)
			.where(and(...conditions));

		return result[0]?.value ?? 0;
	}

	async findByIds(ids: number[]): Promise<PermissionRow[]> {
		if (!ids || ids.length === 0) return [];

		const result = await this.drizzle
			.select()
			.from(permissions)
			.where(inArray(permissions.id, ids));

		return result;
	}
}
