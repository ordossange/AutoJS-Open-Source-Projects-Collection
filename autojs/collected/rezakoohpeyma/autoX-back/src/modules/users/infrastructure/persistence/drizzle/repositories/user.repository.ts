import { Inject, Injectable } from "@nestjs/common";
import {
	and,
	asc,
	count,
	desc,
	eq,
	gte,
	ilike,
	inArray,
	isNotNull,
	isNull,
	lte,
	or,
	SQL,
} from "drizzle-orm";
import type { DBType as Database } from "../../../../../../db";
import { DB } from "../../../../../../db/db.token";
import type { DeepPartial } from "../../../../../../utils/types/deep-partial.type";
import type { NullableType } from "../../../../../../utils/types/nullable.type";
import type { User } from "../../../../domain/user";
import type { ChangeUserStatusDto } from "../../../../dto/change-user-status-dto";
import { CreateUserDto } from "../../../../dto/create-user.dto";
import type { UserRow } from "../../../../types/user";
import { UserMapper } from "../mappers/user.mapper";
import { users } from "../schema/users.schema";
import { UserSortField } from "../../../../enums/user.enums";
import { SortOrder } from "../../../../../../common/enums/sort-order";

import {
	UserRepository,
	UserRepositorySort,
	UserRepositoryFilter,
	FindManyUsersCriteria,
	ChangeUserStatusPayload,
} from "../../user.repository";
import { userRoles } from "../schema/user-roles.schema";
import { UpdateUserDto } from "../../../../dto/update-user.dto";

type TransactionContext = Parameters<Parameters<Database["transaction"]>[0]>[0];
@Injectable()
export class DrizzleUserRepository implements UserRepository {
	constructor(@Inject(DB) private readonly drizzle: Database) {}
	private readonly sortColumnMap = {
		[UserSortField.EMAIL]: users.email,
		[UserSortField.FIRST_NAME]: users.firstName,
		[UserSortField.LAST_NAME]: users.lastName,
		[UserSortField.CREATED_AT]: users.createdAt,
	};

	private buildOrderBy(
		sortOptions?: UserRepositorySort[] | UserRepositorySort | null,
	): SQL[] {
		if (!sortOptions) return [desc(users.createdAt)];

		const sorts = Array.isArray(sortOptions) ? sortOptions : [sortOptions];
		if (sorts.length === 0) return [desc(users.createdAt)];

		return sorts.map((sort) => {
			const direction = sort.order === SortOrder.ASC ? asc : desc;
			const column = this.sortColumnMap[sort.field];
			return column ? direction(column) : direction(users.id);
		});
	}

	private buildWhereConditions(
		filterOptions?: UserRepositoryFilter | null,
		isDeleted: boolean = false,
	): SQL[] {
		const conditions: SQL[] = [];

		conditions.push(
			isDeleted ? isNotNull(users.deletedAt) : isNull(users.deletedAt),
		);

		if (!filterOptions) return conditions;

		if (filterOptions.isActive !== undefined) {
			conditions.push(eq(users.isActive, filterOptions.isActive));
		}

		if (filterOptions.search) {
			const searchTerm = `%${filterOptions.search}%`;
			conditions.push(
				or(
					ilike(users.email, searchTerm),
					ilike(users.firstName, searchTerm),
					ilike(users.lastName, searchTerm),
				)!,
			);
		}

		if (filterOptions.createdFrom) {
			conditions.push(
				gte(users.createdAt, new Date(filterOptions.createdFrom)),
			);
		}
		if (filterOptions.createdTo) {
			conditions.push(lte(users.createdAt, new Date(filterOptions.createdTo)));
		}

		if (filterOptions.updatedFrom) {
			conditions.push(
				gte(users.updatedAt, new Date(filterOptions.updatedFrom)),
			);
		}
		if (filterOptions.updatedTo) {
			conditions.push(lte(users.updatedAt, new Date(filterOptions.updatedTo)));
		}

		return conditions;
	}

	async create(data: CreateUserDto): Promise<User> {
		const { roleIds, ...userData } = data;
		const persistenceModel = UserMapper.toPersistence(userData);

		const newUser = await this.drizzle.transaction(async (tx) => {
			const [insertedUser] = await tx
				.insert(users)
				.values(persistenceModel)
				.returning();

			await this.assignRoles(tx, insertedUser.id, roleIds);

			return insertedUser;
		});

		return UserMapper.toDomain(newUser);
	}

	private async assignRoles(
		tx: TransactionContext,
		userId: number,
		roleIds?: number[],
	): Promise<void> {
		if (!roleIds?.length) {
			return;
		}

		const userRolesData = roleIds.map((roleId) => ({
			userId,
			roleId,
		}));

		await tx.insert(userRoles).values(userRolesData);
	}

	async findManyWithPagination(
		criteria: FindManyUsersCriteria,
	): Promise<User[]> {
		const conditions = this.buildWhereConditions(criteria.filterOptions);
		const limit = criteria.paginationOptions.limit;
		const offset = (criteria.paginationOptions.page - 1) * limit;

		const result = await this.drizzle
			.select()
			.from(users)
			.where(and(...conditions))
			.orderBy(...this.buildOrderBy(criteria.sortOptions))
			.limit(limit)
			.offset(offset);

		return result.map(UserMapper.toDomain);
	}

	async getDeletedUsers(criteria: FindManyUsersCriteria): Promise<User[]> {
		const conditions = this.buildWhereConditions(criteria.filterOptions, true);
		const limit = criteria.paginationOptions.limit;
		const offset = (criteria.paginationOptions.page - 1) * limit;

		const result = await this.drizzle
			.select()
			.from(users)
			.where(and(...conditions))
			.orderBy(...this.buildOrderBy(criteria.sortOptions))
			.limit(limit)
			.offset(offset);

		return result.map(UserMapper.toDomain);
	}

	async restore(id: User["id"]): Promise<User> {
		const [user] = await this.drizzle
			.update(users)
			.set({
				deletedAt: null,
				updatedAt: new Date(),
			})
			.where(eq(users.id, id))
			.returning();

		return UserMapper.toDomain(user);
	}

	async findById(id: UserRow["id"]): Promise<NullableType<User>> {
		const user = await this.drizzle.query.users.findFirst({
			where: eq(users.id, id),
			with: {
				userRoles: {
					with: {
						role: {
							with: {
								rolePermissions: {
									with: {
										permission: true,
									},
								},
							},
						},
					},
				},
			},
		});

		if (!user) return null;

		return UserMapper.toDomain(user);
	}

	async findByPhoneNumber(phoneNumber: string): Promise<NullableType<User>> {
		const [userEntity] = await this.drizzle
			.select()
			.from(users)
			.where(eq(users.phoneNumber, phoneNumber))
			.limit(1);

		if (!userEntity) {
			return null;
		}

		return UserMapper.toDomain(userEntity);
	}

	async findByIds(ids: UserRow["id"][]): Promise<UserRow[]> {
		const result = await this.drizzle
			.select()
			.from(users)
			.where(inArray(users.id, ids));
		return result.map(UserMapper.toDomain);
	}

	async changeStatus(dto: ChangeUserStatusDto): Promise<User[]> {
		const updatedUsers = await this.drizzle
			.update(users)
			.set({
				isActive: dto.isActive,
				updatedAt: new Date(),
			})
			.where(inArray(users.id, dto.ids))
			.returning();

		return updatedUsers.map(UserMapper.toDomain);
	}

	async update(
		id: UserRow["id"],
		payload: DeepPartial<UserRow>,
		roleIds?: number[],
	): Promise<UserRow | null> {
		return await this.drizzle.transaction(async (tx) => {
			const persistencePayload =
				Object.keys(payload).length > 0
					? UserMapper.toPartialPersistence(payload)
					: {};

			const [updatedUser] = await tx
				.update(users)
				.set({ ...persistencePayload, updatedAt: new Date() })
				.where(and(eq(users.id, id), isNull(users.deletedAt)))
				.returning();

			if (!updatedUser) return null;

			if (roleIds !== undefined) {
				await tx.delete(userRoles).where(eq(userRoles.userId, id));

				if (roleIds.length > 0) {
					const userRolesData = roleIds.map((rId) => ({
						userId: id,
						roleId: rId,
					}));
					await tx.insert(userRoles).values(userRolesData);
				}
			}

			return UserMapper.toDomain(updatedUser);
		});
	}

	async remove(id: UserRow["id"]): Promise<void> {
		await this.drizzle
			.update(users)
			.set({ deletedAt: new Date() })
			.where(eq(users.id, id));
	}

	async count(
		filterOptions?: UserRepositoryFilter | null,
		isDeleted: boolean = false,
	): Promise<number> {
		const conditions = this.buildWhereConditions(filterOptions, isDeleted);

		const result = await this.drizzle
			.select({ value: count() })
			.from(users)
			.where(and(...conditions));

		return result[0]?.value ?? 0;
	}
}
