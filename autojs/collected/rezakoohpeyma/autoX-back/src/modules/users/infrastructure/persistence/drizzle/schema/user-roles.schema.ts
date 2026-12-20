import { integer, pgTable, primaryKey } from "drizzle-orm/pg-core";
import { users } from "./users.schema";
import { roles } from "../../../../../roles/infrastructure/persistence/drizzle/schema/role";
import { relations } from "drizzle-orm";

export const userRoles = pgTable(
	"user_roles",
	{
		userId: integer("user_id")
			.notNull()
			.references(() => users.id, { onDelete: "cascade" }),
		roleId: integer("role_id")
			.notNull()
			.references(() => roles.id, { onDelete: "cascade" }),
	},
	(t) => ({
		pk: primaryKey({ columns: [t.userId, t.roleId] }),
	}),
);

export const userRolesRelations = relations(userRoles, ({ one }) => ({
	user: one(users, {
		fields: [userRoles.userId],
		references: [users.id],
	}),
	role: one(roles, {
		fields: [userRoles.roleId],
		references: [roles.id],
	}),
}));
