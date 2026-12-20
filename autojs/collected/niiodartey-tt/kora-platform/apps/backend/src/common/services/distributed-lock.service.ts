import { Injectable, Logger } from '@nestjs/common';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import * as crypto from 'crypto';

const LUA_SAFE_DELETE = `
  if redis.call("get", KEYS[1]) == ARGV[1] then 
    return redis.call("del", KEYS[1]) 
  else 
    return 0 
  end
`;

@Injectable()
export class DistributedLockService {
  private readonly logger = new Logger(DistributedLockService.name);

  constructor(@InjectRedis() private readonly redis: Redis) {}

  async acquireLock(key: string, ttlSeconds: number): Promise<string | null> {
    const lockToken = crypto.randomUUID();
    const lockAcquired = await this.redis.set(key, lockToken, 'EX', ttlSeconds, 'NX');
    
    if (lockAcquired === 'OK') {
      this.logger.debug(`Lock acquired: ${key}`);
      return lockToken;
    }
    
    this.logger.debug(`Lock acquisition failed: ${key}`);
    return null;
  }

  async releaseLock(key: string, token: string): Promise<boolean> {
    const result = await this.redis.eval(LUA_SAFE_DELETE, 1, key, token);
    const released = result === 1;
    
    if (released) {
      this.logger.debug(`Lock released: ${key}`);
    } else {
      this.logger.debug(`Lock release failed (token mismatch or expired): ${key}`);
    }
    
    return released;
  }
}