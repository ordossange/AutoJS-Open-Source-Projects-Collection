export interface ResponseMeta {
	page?: number;
	limit?: number;
	totalItems?: number;
	totalPages?: number;
	hasNextPage?: boolean;
	hasPreviousPage?: boolean;
	[key: string]: unknown;
}

export interface ApiResponse<T = unknown> {
	success: boolean;
	statusCode: number;
	message: string;
	data?: T | null;
	errors?: Record<string, unknown> | string | string[] | null;
	meta?: ResponseMeta;
	timestamp: string;
	path: string;
}
