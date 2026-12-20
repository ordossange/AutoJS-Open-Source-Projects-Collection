import {
	Injectable,
	NestInterceptor,
	ExecutionContext,
	CallHandler,
} from "@nestjs/common";
import { Observable } from "rxjs";
import { map } from "rxjs/operators";
import { ApiResponse } from "../interfaces/api-response.interface";

@Injectable()
export class ResponseInterceptor<T>
	implements NestInterceptor<T, ApiResponse<T>>
{
	intercept(
		context: ExecutionContext,
		next: CallHandler,
	): Observable<ApiResponse<T>> {
		const ctx = context.switchToHttp();
		const response = ctx.getResponse();
		const request = ctx.getRequest();

		return next.handle().pipe(
			map((res) => {
				const result = res === undefined ? null : res;

				const hasCustomStructure =
					typeof result === "object" &&
					result !== null &&
					("data" in result || "meta" in result);

				return {
					success: true,
					statusCode: response.statusCode,
					message:
						hasCustomStructure && result.message
							? result.message
							: "Operation successful",
					data: hasCustomStructure && "data" in result ? result.data : result,
					meta: hasCustomStructure && result.meta ? result.meta : undefined,
					timestamp: new Date().toISOString(),
					path: request.url,
				};
			}),
		);
	}
}
