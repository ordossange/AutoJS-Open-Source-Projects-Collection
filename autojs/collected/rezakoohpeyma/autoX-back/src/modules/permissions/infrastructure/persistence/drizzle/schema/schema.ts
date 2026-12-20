import {
	pgTable,
	serial,
	varchar,
	timestamp,
	unique,
} from "drizzle-orm/pg-core";

export const permissions = pgTable(
	"permissions",
	{
		id: serial("id").primaryKey(),
		action: varchar("action", { length: 50 }).notNull(),
		subject: varchar("subject", { length: 50 }).notNull(),
		description: varchar("description", { length: 255 }),
		createdAt: timestamp("created_at").defaultNow().notNull(),
		updatedAt: timestamp("updated_at").defaultNow().notNull(),
	},
	(table) => ({
		unqActionSubject: unique("unq_action_subject").on(
			table.action,
			table.subject,
		),
	}),
);
