import { Expose } from "class-transformer";
import { RoleRow } from "../types/role";

export class Role implements RoleRow {
	id!: number;

	@Expose()
	name!: string;

	@Expose()
	description!: string | null;

	isActive!: boolean;

	createdAt!: Date;

	updatedAt!: Date;
}
