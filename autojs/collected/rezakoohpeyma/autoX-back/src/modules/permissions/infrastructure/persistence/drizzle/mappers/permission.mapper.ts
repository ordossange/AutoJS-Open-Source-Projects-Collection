import { DeepPartial } from "@nestjs/swagger";
import { PermissionRow } from "../../../../types/permission";

export class PermissionsMapper {
	static toDomain(raw: PermissionRow) {
		return {
			id: raw.id,
			action: raw.action,
			subject: raw.subject,
			description: raw.description,
			createdAt: raw.createdAt,
			updatedAt: raw.updatedAt,
		};
	}

	static toPersistence(
		domain: Omit<PermissionRow, "id" | "createdAt" | "updatedAt">,
	) {
		return {
			action: domain.action,
			subject: domain.subject,
			description: domain.description,
		};
	}
}
