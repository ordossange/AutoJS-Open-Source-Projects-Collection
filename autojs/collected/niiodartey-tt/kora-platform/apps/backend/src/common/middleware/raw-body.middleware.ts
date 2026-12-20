// apps/backend/src/common/middleware/raw-body.middleware.ts
//
// CRITICAL: Preserve raw request body for HMAC signature verification
// Express's JSON parser modifies the body (removes whitespace, changes numbers)
// We need the EXACT original bytes to verify the signature

import { Injectable, NestMiddleware } from '@nestjs/common';
import { Request, Response, NextFunction } from 'express';
import * as bodyParser from 'body-parser';

@Injectable()
export class RawBodyMiddleware implements NestMiddleware {
  use(req: Request, res: Response, next: NextFunction) {
    // Store raw body as buffer before JSON parsing
    bodyParser.json({
      verify: (req: any, res, buf, encoding) => {
        // Attach raw body to request
        // FIX: Type assertion for encoding
        req.rawBody = buf.toString((encoding as BufferEncoding) || 'utf8');
      },
    })(req, res, next);
  }
}

// Extend Express Request type
declare global {
  namespace Express {
    interface Request {
      rawBody?: string;
    }
  }
}
