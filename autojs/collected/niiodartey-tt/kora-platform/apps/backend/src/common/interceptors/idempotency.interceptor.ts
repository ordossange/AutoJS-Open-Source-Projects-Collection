import {
  Injectable,
  NestInterceptor,
  ExecutionContext,
  CallHandler,
  ConflictException,
} from '@nestjs/common';
import { Reflector } from '@nestjs/core';
import { Observable, of } from 'rxjs';
import { tap } from 'rxjs/operators';
import { IDEMPOTENT_KEY } from '../decorators/idempotent.decorator';
import { IdempotencyService } from '../idempotency/idempotency.service';

@Injectable()
export class IdempotencyInterceptor implements NestInterceptor {
  constructor(
    private reflector: Reflector,
    private idempotency: IdempotencyService,
  ) {}

  async intercept(
    context: ExecutionContext,
    next: CallHandler,
  ): Promise<Observable<any>> {
    const isIdempotent = this.reflector.get<boolean>(
      IDEMPOTENT_KEY,
      context.getHandler(),
    );

    if (!isIdempotent) {
      return next.handle();
    }

    const request = context.switchToHttp().getRequest();
    const idempotencyKey = request.headers['idempotency-key'];

    if (!idempotencyKey) {
      return next.handle();
    }

    const userId = request.user?.id;
    const endpoint = request.route.path;

    if (!userId) {
      throw new ConflictException('User not authenticated');
    }

    // Check for duplicate request
    const check = await this.idempotency.checkDuplicate(
      idempotencyKey,
      userId,
      endpoint,
    );

    if (check.isDuplicate) {
      // Return cached response
      return of(check.response.body);
    }

    return next.handle().pipe(
      tap(async (response) => {
        // Store response for future duplicate requests
        await this.idempotency.store(
          idempotencyKey,
          userId,
          endpoint,
          request.method,
          request.body,
          200,
          response,
        );
      }),
    );
  }
}
