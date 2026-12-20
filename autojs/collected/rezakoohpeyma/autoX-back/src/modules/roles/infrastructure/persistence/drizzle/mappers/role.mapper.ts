import { Role } from "../../../../domain/roles";
import { RoleRow } from "../../../../types/role";

export class RoleMapper {
	static toDomain(raw: RoleRow): Role {
		const role = new Role();
		role.id = raw.id;
		role.name = raw.name;
		role.description = raw.description;
		role.isActive = raw.isActive;
		role.createdAt = raw.createdAt;
		role.updatedAt = raw.updatedAt;

		return role;
	}

	static toPersistence(entity: Partial<RoleRow>): Partial<RoleRow> {
		const persistenceEntity: Partial<RoleRow> = {};

		if (entity.id !== undefined) {
			persistenceEntity.id = entity.id;
		}
		if (entity.name !== undefined) {
			persistenceEntity.name = entity.name;
		}
		if (entity.description !== undefined) {
			persistenceEntity.description = entity.description;
		}
		if (entity.isActive !== undefined) {
			persistenceEntity.isActive = entity.isActive;
		}
		if (entity.createdAt !== undefined) {
			persistenceEntity.createdAt = entity.createdAt;
		}
		if (entity.updatedAt !== undefined) {
			persistenceEntity.updatedAt = entity.updatedAt;
		}

		return persistenceEntity;
	}
}
