import { Module } from '@nestjs/common';
import { DistributedLockService } from './services/distributed-lock.service';
import { RedisModule } from '@nestjs-modules/ioredis'; 

@Module({
  imports: [RedisModule], 
  
  providers: [DistributedLockService],
  
  exports: [DistributedLockService], 
})
export class CommonModule {}