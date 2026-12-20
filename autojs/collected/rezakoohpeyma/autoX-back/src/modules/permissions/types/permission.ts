export interface PermissionRow {
	id: number;
	action: string;
	subject: string;
	description: string | null;
	createdAt: Date;
	updatedAt: Date;
}
