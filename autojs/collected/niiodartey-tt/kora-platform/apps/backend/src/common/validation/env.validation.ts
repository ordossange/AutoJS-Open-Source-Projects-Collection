import { plainToInstance } from 'class-transformer';
import {
  IsString,
  IsNumber,
  IsEnum,
  validateSync,
  IsOptional,
  MinLength,
  Matches,
  ValidatorConstraint,
  ValidatorConstraintInterface,
  Validate,
  ValidationArguments,
} from 'class-validator';

enum Environment {
  Development = 'development',
  Production = 'production',
  Test = 'test',
}

@ValidatorConstraint({ name: 'isHexString', async: false })
class IsHexString implements ValidatorConstraintInterface {
  validate(text: string, args: ValidationArguments) {
    const length = args.constraints[0];
    const hexRegex = new RegExp(`^[0-9a-fA-F]{${length}}$`);
    return hexRegex.test(text);
  }

  defaultMessage(args: ValidationArguments) {
    return `${args.property} must be a ${args.constraints[0]} character hex string`;
  }
}

@ValidatorConstraint({ name: 'isSecureSecret', async: false })
class IsSecureSecret implements ValidatorConstraintInterface {
  validate(text: string) {
    // FIX: Only enforce strict rules in production
    if (process.env.NODE_ENV !== 'production') {
      return text.length >= 32;
    }

    if (text.length < 32) return false;

    const hasUpper = /[A-Z]/.test(text);
    const hasLower = /[a-z]/.test(text);
    const hasNumber = /[0-9]/.test(text);
    const hasSpecial = /[^A-Za-z0-9]/.test(text);

    return hasUpper && hasLower && hasNumber && hasSpecial;
  }

  defaultMessage() {
    return 'Secret must be at least 32 characters (production: with uppercase, lowercase, numbers, and special characters)';
  }
}

class EnvironmentVariables {
  @IsEnum(Environment)
  NODE_ENV: Environment;

  @IsNumber()
  PORT: number;

  @IsString()
  @Matches(/^postgresql:\/\//, {
    message: 'DATABASE_URL must be a valid PostgreSQL connection string',
  })
  DATABASE_URL: string;

  @IsString()
  @MinLength(32)
  JWT_SECRET: string;

  @IsString()
  @MinLength(32)
  JWT_REFRESH_SECRET: string;

  @IsString()
  JWT_EXPIRES_IN: string;

  @IsString()
  JWT_REFRESH_EXPIRES_IN: string;

  @IsString()
  @MinLength(64, { message: 'ENCRYPTION_KEY must be at least 64 characters' })
  ENCRYPTION_KEY: string;

  @IsString()
  REDIS_HOST: string;

  @IsNumber()
  REDIS_PORT: number;

  @IsString()
  @IsOptional()
  REDIS_PASSWORD?: string;

  @IsString()
  AWS_REGION: string;

  @IsString()
  @IsOptional()
  AWS_ACCESS_KEY_ID?: string;

  @IsString()
  @IsOptional()
  AWS_SECRET_ACCESS_KEY?: string;

  @IsString()
  AWS_S3_BUCKET: string;

  @IsString()
  FRONTEND_URL: string;

  @IsString()
  @MinLength(32)
  WEBHOOK_SECRET: string;

  @IsString()
  @MinLength(64)
  @IsOptional()
  FINGERPRINT_SALT?: string;
}

export function validateEnvironment(config: Record<string, unknown>) {
  const validatedConfig = plainToInstance(EnvironmentVariables, config, {
    enableImplicitConversion: true,
  });

  const errors = validateSync(validatedConfig, {
    skipMissingProperties: false,
  });

  if (errors.length > 0) {
    const messages = errors
      .map((err) => {
        const constraints = Object.values(err.constraints || {});
        return `${err.property}: ${constraints.join(', ')}`;
      })
      .join('\n');

    throw new Error(`Environment validation failed:\n${messages}`);
  }

  // FIX: Only run production checks in production
  if (validatedConfig.NODE_ENV === Environment.Production) {
    if (validatedConfig.DATABASE_URL.includes('localhost')) {
      throw new Error('FATAL: Cannot use localhost database in production');
    }

    if (!validatedConfig.REDIS_PASSWORD) {
      throw new Error('FATAL: REDIS_PASSWORD is required in production');
    }

    const weakSecrets = [
      'CHANGE_THIS',
      'test',
      'dev',
      'secret',
      'password',
      'example',
    ];
    const checkSecret = (value: string, name: string) => {
      if (weakSecrets.some((weak) => value.toLowerCase().includes(weak))) {
        throw new Error(`FATAL: ${name} appears to be a weak/default secret`);
      }
    };

    checkSecret(validatedConfig.JWT_SECRET, 'JWT_SECRET');
    checkSecret(validatedConfig.JWT_REFRESH_SECRET, 'JWT_REFRESH_SECRET');
    checkSecret(validatedConfig.WEBHOOK_SECRET, 'WEBHOOK_SECRET');
  } else {
    // FIX: Warn about weak secrets in development but don't block
    console.warn(
      '⚠️  Using development environment - some security checks relaxed',
    );
  }

  return validatedConfig;
}
