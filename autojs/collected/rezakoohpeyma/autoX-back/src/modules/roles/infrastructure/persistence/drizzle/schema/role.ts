import { relations } from "drizzle-orm";
import {
	pgTable,
	serial,
	varchar,
	timestamp,
	boolean,
} from "drizzle-orm/pg-core";
import { rolePermissions } from "./role-permissions.schema";
import { userRoles } from "../../../../../users/infrastructure/persistence/drizzle/schema/user-roles.schema";

export const roles = pgTable("roles", {
	id: serial("id").primaryKey(),
	name: varchar("name", { length: 50 }).notNull().unique(),
	description: varchar("description", { length: 255 }),
	isActive: boolean("is_active").notNull().default(true),
	createdAt: timestamp("created_at", { withTimezone: true, mode: "date" })
		.defaultNow()
		.notNull(),
	updatedAt: timestamp("updated_at", { withTimezone: true, mode: "date" })
		.defaultNow()
		.notNull()
		.$onUpdate(() => new Date()),
});

export const rolesRelations = relations(roles, ({ many }) => ({
	rolePermissions: many(rolePermissions),
	userRoles: many(userRoles),
}));
