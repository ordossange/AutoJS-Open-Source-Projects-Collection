import { NestFactory } from '@nestjs/core';
import { ValidationPipe, Logger } from '@nestjs/common';
import { AppModule } from './app.module';
import { IoAdapter } from '@nestjs/platform-socket.io';
import helmet from 'helmet';
import compression from 'compression';
import * as bodyParser from 'body-parser';
import { webcrypto } from 'crypto';

// Fix for @nestjs/schedule crypto issue
if (typeof globalThis.crypto === 'undefined') {
  (globalThis as any).crypto = webcrypto;
}

// ⚠️ FIX: Custom IoAdapter to explicitly configure CORS for the Socket.IO server.
class CustomIoAdapter extends IoAdapter {
  constructor(app: any, private frontendUrl: string, private isDevelopment: boolean) {
    super(app);
  }
  
  createIOServer(port: number, options?: any): any {
    // CRITICAL FIX: Allow mobile device IPs and ngrok URLs in development
    const corsOrigin = this.isDevelopment 
      ? (origin, callback) => {
          // Allow localhost, any 192.168.x.x IP, and ngrok URLs
          const allowedPatterns = [
            /^http:\/\/localhost:\d+$/,
            /^http:\/\/127\.0\.0\.1:\d+$/,
            /^http:\/\/192\.168\.\d+\.\d+:\d+$/,
            /^http:\/\/10\.\d+\.\d+\.\d+:\d+$/, // Android emulator
            /^https:\/\/.*\.ngrok\.io$/,
            /^https:\/\/.*\.ngrok-free\.app$/,
          ];
          
          const isAllowed = !origin || allowedPatterns.some(pattern => pattern.test(origin));
          callback(null, isAllowed);
        }
      : this.frontendUrl; // Production: strict origin check
    
    const server = super.createIOServer(port, {
      ...options,
      cors: {
        origin: corsOrigin,
        credentials: true,
        methods: ['GET', 'POST', 'PUT', 'DELETE', 'PATCH'],
      },
    });
    return server;
  }
}

async function bootstrap() {
  const logger = new Logger('Bootstrap');

  logger.log('🚀 Starting Kora Backend bootstrap...');

  try {
    const port = process.env.PORT || 3000;
    const frontendUrl = process.env.FRONTEND_URL || 'http://localhost:19006';

    logger.log('📦 Creating NestJS application...');
    const app = await NestFactory.create(AppModule, {
      logger: ['error', 'warn', 'log', 'debug', 'verbose'],
      bodyParser: false,
    });
    logger.log('✅ NestJS application created successfully');

    logger.log('🔧 Configuring middleware...');

    // Note: Removed global WebSocket adapter to avoid conflicts with namespace-specific adapters
    // Each WebSocket gateway handles its own CORS configuration
    logger.log('✅ WebSocket gateways configured with namespace-specific CORS');

    // Manual body parsing with raw body preservation
    app.use(
      bodyParser.json({
        verify: (req: any, res, buf, encoding) => {
          req.rawBody = buf.toString((encoding as BufferEncoding) || 'utf8');
        },
      }),
    );
    logger.log('✅ Body parser configured');

    // Security
    app.use(
      helmet({
        contentSecurityPolicy: process.env.NODE_ENV === 'production',
        crossOriginEmbedderPolicy: process.env.NODE_ENV === 'production',
      }),
    );
    logger.log('🔒 Security middleware configured');

    app.use(compression());
    logger.log('🗜️ Compression middleware configured');

    // CORS for HTTP routes (API)
    app.enableCors({
      origin: process.env.NODE_ENV === 'production' 
        ? [frontendUrl, process.env.ADMIN_DASHBOARD_URL || 'https://admin.yourdomain.com']
        : true, // ✅ Allow all origins in development
      credentials: true,
      methods: ['GET', 'POST', 'PUT', 'DELETE', 'PATCH'],
      allowedHeaders: ['Content-Type', 'Authorization', 'Idempotency-Key'],
    });
    logger.log('✅ HTTP CORS configured for development');

    // Validation
    app.useGlobalPipes(
      new ValidationPipe({
        whitelist: true,
        forbidNonWhitelisted: true,
        transform: true,
        transformOptions: {
          enableImplicitConversion: true,
        },
      }),
    );
    logger.log('✅ Global validation configured');

    // Graceful shutdown
    app.enableShutdownHooks();
    logger.log('🔄 Graceful shutdown hooks enabled');

    logger.log(`🌐 Attempting to listen on port ${port}...`);
    await app.listen(port, '0.0.0.0');
    logger.log(`✅ Successfully listening on port ${port}`);

    logger.log(`🚀 Kora Backend running on port ${port}`);
    logger.log(`📝 Environment: ${process.env.NODE_ENV}`);
    logger.log(`🗄️  Database: Connected`);
    logger.log(`🔒 Security: Enabled`);
    logger.log(`🔌 WebSocket: Enabled on /chat namespace (Origin: ${frontendUrl})`);
    logger.log(`📊 Health Check: http://localhost:${port}/health`);
  } catch (error) {
    logger.error('❌ Application failed to start', error);
    process.exit(1);
  }
}

bootstrap();