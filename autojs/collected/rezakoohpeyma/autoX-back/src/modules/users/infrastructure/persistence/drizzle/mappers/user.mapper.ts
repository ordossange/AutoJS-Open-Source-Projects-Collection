import { DeepPartial } from "@nestjs/swagger";
import { User } from "../../../../domain/user";
import type { UserRow } from "../../../../types/user";
import { Role } from "../../../../../roles/domain/roles";

export interface RawUserEntity extends UserRow {
	userRoles?: Array<{
		role: {
			id: number;
			name: string;
			description: string | null;
			isActive: boolean;
			createdAt: Date;
			updatedAt: Date;
			rolePermissions?: Array<{
				permission: {
					action: string;
					subject: string;
				};
			}>;
		};
	}>;
}

export class UserMapper {
	static toDomain(raw: RawUserEntity): User {
		const user = new User();

		user.id = raw.id;
		user.email = raw.email ?? "";
		user.firstName = raw.firstName;
		user.phoneNumber = raw.phoneNumber;
		user.password = raw.password;
		user.lastName = raw.lastName;
		user.isActive = raw.isActive;
		user.createdAt = raw.createdAt;
		user.updatedAt = raw.updatedAt;
		user.deletedAt = raw.deletedAt;

		if (raw.userRoles?.length) {
			user.roles = raw.userRoles.map(
				(ur) =>
					({
						id: ur.role.id,
						name: ur.role.name,
						description: ur.role.description,
						isActive: ur.role.isActive,
						createdAt: ur.role.createdAt,
						updatedAt: ur.role.updatedAt,
					}) as Role,
			);

			user.permissions = raw.userRoles.flatMap(
				(ur) =>
					ur.role.rolePermissions?.map(
						(rp) => `${rp.permission.action}:${rp.permission.subject}`,
					) ?? [],
			);
		} else {
			user.roles = [];
			user.permissions = [];
		}

		return user;
	}

	static toPersistence(
		domain: Omit<UserRow, "id" | "createdAt" | "updatedAt" | "deletedAt">,
	) {
		return {
			email: domain.email,
			password: domain.password,
			firstName: domain.firstName,
			phoneNumber: domain.phoneNumber,
			lastName: domain.lastName,
			isActive: domain.isActive ?? true,
		};
	}

	static toPartialPersistence(
		domain: DeepPartial<UserRow>,
	): Partial<Omit<UserRow, "id" | "createdAt" | "updatedAt" | "deletedAt">> {
		const persistence: Partial<
			Omit<UserRow, "id" | "createdAt" | "updatedAt" | "deletedAt">
		> = {};

		if (domain.email !== undefined) persistence.email = domain.email;
		if (domain.password !== undefined) persistence.password = domain.password;
		if (domain.firstName !== undefined)
			persistence.firstName = domain.firstName;
		if (domain.phoneNumber !== undefined)
			persistence.phoneNumber = domain.phoneNumber;
		if (domain.lastName !== undefined) persistence.lastName = domain.lastName;
		if (domain.isActive !== undefined) persistence.isActive = domain.isActive;

		return persistence;
	}
}
