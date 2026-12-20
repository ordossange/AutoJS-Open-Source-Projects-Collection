import {
	ArgumentsHost,
	Catch,
	ExceptionFilter,
	HttpException,
	HttpStatus,
	Logger,
} from "@nestjs/common";
import { HttpAdapterHost } from "@nestjs/core";
import { extractFieldAndValue } from "../../lib/db-error-field";
import { ApiResponse } from "../interfaces/api-response.interface";

export interface PgError extends Error {
	code?: string;
	detail?: string;
	column?: string;
	cause?: PgError;
}

@Catch()
export class GlobalExceptionFilter implements ExceptionFilter {
	private readonly logger = new Logger(GlobalExceptionFilter.name);

	constructor(private readonly adapterHost: HttpAdapterHost) {}

	catch(exception: unknown, host: ArgumentsHost): void {
		if (this.isPostgresError(exception)) {
			this.handleDatabaseError(exception, host);
			return;
		}

		this.handleHttpError(exception, host);
	}

	private handleDatabaseError(exception: PgError, host: ArgumentsHost): void {
		const { httpAdapter } = this.adapterHost;
		const ctx = host.switchToHttp();
		const request = ctx.getRequest();
		const dbErrorInfo = this.mapDatabaseError(exception);

		const responseBody: ApiResponse = {
			success: false,
			statusCode: dbErrorInfo.status,
			message: dbErrorInfo.message,
			errors: { type: dbErrorInfo.errorType },
			timestamp: new Date().toISOString(),
			path: request.url,
		};

		httpAdapter.reply(ctx.getResponse(), responseBody, dbErrorInfo.status);
	}

	private handleHttpError(exception: unknown, host: ArgumentsHost): void {
		const { httpAdapter } = this.adapterHost;
		const ctx = host.switchToHttp();
		const request = ctx.getRequest();

		let status = HttpStatus.INTERNAL_SERVER_ERROR;
		let message = "An unexpected error occurred.";

		let validationErrors: Record<string, unknown> | string | string[] | null =
			null;

		if (exception instanceof HttpException) {
			status = exception.getStatus();
			const exceptionResponse = exception.getResponse();

			if (typeof exceptionResponse === "object" && exceptionResponse !== null) {
				const resObj = exceptionResponse as Record<string, unknown>;
				const resMsg = resObj.message;

				if (Array.isArray(resMsg)) {
					message =
						typeof resMsg[0] === "string" ? resMsg[0] : "Validation Error";
					validationErrors = resMsg as string[];
				} else if (resObj.errors) {
					message = typeof resMsg === "string" ? resMsg : "Validation Error";
					validationErrors = resObj.errors as Record<string, unknown>;
				} else {
					message = typeof resMsg === "string" ? resMsg : message;
				}
			} else if (typeof exceptionResponse === "string") {
				message = exceptionResponse;
			}
		} else {
			this.logger.error("Unhandled Exception:", exception);
			message = "Internal Server Error";
		}

		const responseBody: ApiResponse = {
			success: false,
			statusCode: status,
			message: message,
			errors: validationErrors,
			timestamp: new Date().toISOString(),
			path: request.url,
		};

		httpAdapter.reply(ctx.getResponse(), responseBody, status);
	}

	private isPostgresError(exception: unknown): exception is PgError {
		if (typeof exception !== "object" || exception === null) return false;

		const err = exception as PgError;
		const code = err.code || err.cause?.code;

		return typeof code === "string" && code.length === 5;
	}

	private mapDatabaseError(error: PgError): {
		status: HttpStatus;
		errorType: string;
		message: string;
	} {
		const errorCode = error.code || error.cause?.code;
		const errorDetail = error.detail || error.cause?.detail;

		switch (errorCode) {
			case "23505": {
				let msg = "Duplicate entry detected.";
				if (errorDetail) {
					const extracted = extractFieldAndValue(errorDetail);
					if (extracted) {
						msg = `The value '${extracted.value}' for field '${extracted.field}' already exists.`;
					}
				}
				return {
					status: HttpStatus.CONFLICT,
					errorType: "ConflictException",
					message: msg,
				};
			}
			case "23503":
				return {
					status: HttpStatus.BAD_REQUEST,
					errorType: "ForeignKeyViolation",
					message: "Related entity not found for this operation.",
				};
			case "23514":
				return {
					status: HttpStatus.BAD_REQUEST,
					errorType: "CheckViolation",
					message: "The provided data violates database constraints.",
				};
			case "23502":
				return {
					status: HttpStatus.BAD_REQUEST,
					errorType: "NotNullViolation",
					message: `Missing required field: '${error.column || "unknown"}'`,
				};
			case "22P02":
				return {
					status: HttpStatus.BAD_REQUEST,
					errorType: "InvalidDataFormat",
					message: "Invalid data format provided.",
				};
			default:
				this.logger.error(
					`Unhandled Postgres Error Code: ${errorCode}`,
					error.stack || "",
				);
				return {
					status: HttpStatus.INTERNAL_SERVER_ERROR,
					errorType: "InternalServerError",
					message: "A database error occurred.",
				};
		}
	}
}
