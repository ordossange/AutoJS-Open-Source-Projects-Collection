import { Inject, Injectable, Logger } from "@nestjs/common";
import { ConfigService } from "@nestjs/config";
import { ISeeder } from "./interfaces/seeder.interface";
import { DB } from "../db.token";
import { permissions } from "../../modules/permissions/infrastructure/persistence/drizzle/schema/schema";
import { roles } from "../../modules/roles/infrastructure/persistence/drizzle/schema/role";
import { rolePermissions } from "../../modules/roles/infrastructure/persistence/drizzle/schema/role-permissions.schema";
import { users } from "../../modules/users/infrastructure/persistence/drizzle/schema/users.schema";
import { userRoles } from "../../modules/users/infrastructure/persistence/drizzle/schema/user-roles.schema";
import { hashValue } from "../../utils/hash.util";
import { type DBType } from "..";

@Injectable()
export class RolesPermissionsSeeder implements ISeeder {
	private readonly logger = new Logger(RolesPermissionsSeeder.name);

	private readonly systemPermissions = [
		{ action: "create", subject: "users", description: "Create new users" },
		{ action: "read", subject: "users", description: "View users" },
		{ action: "update", subject: "users", description: "Update user details" },
		{ action: "delete", subject: "users", description: "Delete users" },
		{
			action: "restore",
			subject: "users",
			description: "Restore deleted users",
		},
		{
			action: "change_status",
			subject: "users",
			description: "Change user active status",
		},
		{ action: "create", subject: "roles", description: "Create new roles" },
		{ action: "read", subject: "roles", description: "View roles" },
		{ action: "update", subject: "roles", description: "Update role details" },
		{ action: "delete", subject: "roles", description: "Delete roles" },
		{ action: "read", subject: "permissions", description: "View permissions" },
	];

	private readonly defaultRoles = [
		{
			name: "super-admin",
			description: "Super Administrator with unrestricted access",
		},
		{ name: "admin", description: "Administrator with elevated access" },
		{ name: "user", description: "Regular user with basic access" },
	];

	constructor(
		@Inject(DB) private readonly db: DBType,
		@Inject(ConfigService) private readonly configService: ConfigService,
	) {}

	async run(): Promise<void> {
		this.logger.log("Starting Roles & Permissions seed...");

		const adminPassword =
			this.configService.getOrThrow<string>("PASSWORD_ADMIN");
		const adminEmail = this.configService.getOrThrow<string>("ADMIN_EMAIL");
		const adminPhone = this.configService.getOrThrow<string>("ADMIN_PHONE");

		try {
			await this.db.transaction(async (tx) => {
				await tx
					.insert(permissions)
					.values(this.systemPermissions)
					.onConflictDoNothing({
						target: [permissions.action, permissions.subject],
					});

				await tx
					.insert(roles)
					.values(this.defaultRoles)
					.onConflictDoNothing({ target: [roles.name] });

				const allPermissions = await tx.select().from(permissions);
				const allRoles = await tx.select().from(roles);

				const getRoleId = (name: string) =>
					allRoles.find((r) => r.name === name)?.id;
				const getPermId = (act: string, sub: string) =>
					allPermissions.find((p) => p.action === act && p.subject === sub)?.id;

				const relations: { roleId: number; permissionId: number }[] = [];

				const superAdminId = getRoleId("super-admin");
				if (superAdminId) {
					allPermissions.forEach((perm) => {
						relations.push({ roleId: superAdminId, permissionId: perm.id });
					});
				}

				const adminId = getRoleId("admin");
				if (adminId) {
					const adminPerms = [
						getPermId("read", "users"),
						getPermId("create", "users"),
						getPermId("update", "users"),
						getPermId("change_status", "users"),
						getPermId("read", "roles"),
					].filter((id): id is number => id !== undefined);

					adminPerms.forEach((pid) =>
						relations.push({ roleId: adminId, permissionId: pid }),
					);
				}

				if (relations.length > 0) {
					await tx
						.insert(rolePermissions)
						.values(relations)
						.onConflictDoNothing();
				}

				if (superAdminId) {
					const hashedPassword = await hashValue(adminPassword);

					const [adminUser] = await tx
						.insert(users)
						.values({
							firstName: "System",
							lastName: "Admin",
							email: adminEmail,
							phoneNumber: adminPhone,
							password: hashedPassword,
							isActive: true,
						})
						.onConflictDoNothing({ target: [users.phoneNumber] })
						.returning();

					if (adminUser) {
						await tx
							.insert(userRoles)
							.values({
								userId: adminUser.id,
								roleId: superAdminId,
							})
							.onConflictDoNothing();

						this.logger.log("Default Super Admin seeded successfully.");
					}
				}
			});

			this.logger.log("Roles and Permissions seeded successfully.");
		} catch (error) {
			this.logger.error("Failed to seed roles and permissions", error);
			throw error;
		}
	}
}
