import { roles } from "../infrastructure/persistence/drizzle/schema/role";

export type RoleRow = typeof roles.$inferSelect;
