import { Exclude, Expose } from "class-transformer";
import { UserRow } from "../types/user";
import { Role } from "../../roles/domain/roles";

export class User implements UserRow {
	id!: number;

	@Expose({ groups: ["me", "admin"] })
	email!: string;

	@Exclude()
	password!: string;

	firstName!: string;

	lastName!: string;

	@Expose({ groups: ["me", "admin"] })
	phoneNumber!: string;

	isActive!: boolean;

	createdAt!: Date;

	updatedAt!: Date;

	deletedAt!: Date | null;
	@Expose({ groups: ["me", "admin"] })
	roles?: Role[];
	@Expose()
	permissions?: string[];
}
