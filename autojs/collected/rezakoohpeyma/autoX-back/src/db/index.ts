import { drizzle } from "drizzle-orm/node-postgres";
import { Pool } from "pg";

import * as usersSchema from "../modules/users/infrastructure/persistence/drizzle/schema/users.schema";
import * as userRolesSchema from "../modules/users/infrastructure/persistence/drizzle/schema/user-roles.schema";
import * as rolesSchema from "../modules/roles/infrastructure/persistence/drizzle/schema/role";
import * as rolePermissionsSchema from "../modules/roles/infrastructure/persistence/drizzle/schema/role-permissions.schema";
import * as permissionsSchema from "../modules/permissions/infrastructure/persistence/drizzle/schema/schema";
import * as sessionsSchema from "../modules/auth/infrastructure/persistence/drizzle/schema/sessions.schema";

const connectionString = process.env.DATABASE_URL;

if (!connectionString) {
	throw new Error("DATABASE_URL is not defined in environment variables");
}

const pool = new Pool({
	connectionString,
	max: 10,
	idleTimeoutMillis: 30000,
});

const schema = {
	...usersSchema,
	...userRolesSchema,
	...rolesSchema,
	...rolePermissionsSchema,
	...permissionsSchema,
	...sessionsSchema,
} as const;

export const db = drizzle(pool, { schema });

export type DBType = typeof db;
export type Schema = typeof schema;
