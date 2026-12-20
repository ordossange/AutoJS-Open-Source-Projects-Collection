#!/bin/bash

# Withdrawal Architecture File Creation Script
# Run this from your project root directory

set -e

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m'

echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}Withdrawal System File Creation${NC}"
echo -e "${GREEN}========================================${NC}"
echo ""

# Detect backend directory
if [ -d "apps/backend" ]; then
  BACKEND_DIR="apps/backend"
elif [ -d "backend" ]; then
  BACKEND_DIR="backend"
else
  echo -e "${RED}Error: Backend directory not found${NC}"
  echo "Please run this script from your project root"
  exit 1
fi

echo -e "${YELLOW}Backend directory: ${BACKEND_DIR}${NC}"
echo ""

# Create directories
echo -e "${YELLOW}Creating directory structure...${NC}"
mkdir -p ${BACKEND_DIR}/src/withdrawal/dto
mkdir -p ${BACKEND_DIR}/src/withdrawal/providers
mkdir -p ${BACKEND_DIR}/src/reconciliation
mkdir -p ${BACKEND_DIR}/prisma/migrations

# Create migration file
MIGRATION_FILE="${BACKEND_DIR}/prisma/migrations/$(date +%Y%m%d%H%M%S)_create_withdrawals.sql"
echo -e "${YELLOW}Creating database migration: ${MIGRATION_FILE}${NC}"

cat > ${MIGRATION_FILE} << 'SQL'
-- Create withdrawals table
CREATE TABLE IF NOT EXISTS withdrawals (
  id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id             UUID NOT NULL REFERENCES users(id) ON DELETE RESTRICT,
  
  amount              DECIMAL(18,2) NOT NULL CHECK (amount > 0),
  currency            VARCHAR(3) NOT NULL DEFAULT 'GHS',
  fee                 DECIMAL(18,2) NOT NULL DEFAULT 0,
  
  provider            VARCHAR(50) NOT NULL,
  phone_number        VARCHAR(20) NOT NULL,
  provider_reference  VARCHAR(255) UNIQUE,
  
  status              VARCHAR(20) NOT NULL DEFAULT 'PENDING' 
                      CHECK (status IN ('PENDING', 'PROCESSING', 'COMPLETED', 'FAILED')),
  
  failure_reason      TEXT,
  attempts            INT NOT NULL DEFAULT 0,
  
  metadata            JSONB,
  
  created_at          TIMESTAMP NOT NULL DEFAULT NOW(),
  updated_at          TIMESTAMP NOT NULL DEFAULT NOW(),
  completed_at        TIMESTAMP
);

CREATE INDEX idx_withdrawals_user_status ON withdrawals(user_id, status);
CREATE INDEX idx_withdrawals_provider_ref ON withdrawals(provider_reference) WHERE provider_reference IS NOT NULL;
CREATE INDEX idx_withdrawals_status_created ON withdrawals(status, created_at DESC);
CREATE INDEX idx_withdrawals_created ON withdrawals(created_at DESC);

CREATE OR REPLACE FUNCTION update_withdrawal_timestamp()
RETURNS TRIGGER AS $$
BEGIN
  NEW.updated_at = NOW();
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_update_withdrawal_timestamp
  BEFORE UPDATE ON withdrawals
  FOR EACH ROW
  EXECUTE FUNCTION update_withdrawal_timestamp();

CREATE OR REPLACE FUNCTION prevent_completed_withdrawal_modification()
RETURNS TRIGGER AS $$
BEGIN
  IF OLD.status IN ('COMPLETED', 'FAILED') AND NEW.status != OLD.status THEN
    RAISE EXCEPTION 'Cannot modify completed or failed withdrawal';
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_prevent_withdrawal_modification
  BEFORE UPDATE ON withdrawals
  FOR EACH ROW
  EXECUTE FUNCTION prevent_completed_withdrawal_modification();

COMMENT ON TABLE withdrawals IS 'User withdrawal requests with complete audit trail';
SQL

echo -e "${GREEN}✓ Migration created${NC}"

# Create DTO files
echo -e "${YELLOW}Creating DTO files...${NC}"

cat > ${BACKEND_DIR}/src/withdrawal/dto/initiate-withdrawal.dto.ts << 'TS'
import { IsNumber, IsString, IsEnum, Min, IsOptional } from 'class-validator';
import { ApiProperty } from '@nestjs/swagger';

export class InitiateWithdrawalDto {
  @ApiProperty({ example: 100, description: 'Amount to withdraw' })
  @IsNumber()
  @Min(1)
  amount: number;

  @ApiProperty({ example: 'GHS', description: 'Currency code' })
  @IsString()
  @IsOptional()
  currency?: string = 'GHS';

  @ApiProperty({ 
    example: 'MTN_MOMO', 
    enum: ['MTN_MOMO', 'VODAFONE_CASH', 'AIRTEL_MONEY'] 
  })
  @IsEnum(['MTN_MOMO', 'VODAFONE_CASH', 'AIRTEL_MONEY'])
  provider: string;

  @ApiProperty({ example: '+233241234567', description: 'Mobile money number' })
  @IsString()
  phoneNumber: string;
}

export class WithdrawalResponseDto {
  @ApiProperty()
  id: string;

  @ApiProperty()
  status: string;

  @ApiProperty()
  amount: number;

  @ApiProperty()
  currency: string;

  @ApiProperty()
  provider: string;

  @ApiProperty()
  phoneNumber: string;

  @ApiProperty()
  providerReference?: string;

  @ApiProperty()
  createdAt: Date;

  @ApiProperty()
  message: string;
}
TS

cat > ${BACKEND_DIR}/src/withdrawal/dto/withdrawal-webhook.dto.ts << 'TS'
import { IsString, IsEnum, IsNumber, IsOptional } from 'class-validator';

export class WithdrawalWebhookDto {
  @IsString()
  referenceId: string;

  @IsEnum(['SUCCESSFUL', 'FAILED', 'PENDING'])
  status: string;

  @IsNumber()
  @IsOptional()
  amount?: number;

  @IsString()
  @IsOptional()
  currency?: string;

  @IsString()
  @IsOptional()
  financialTransactionId?: string;

  @IsString()
  @IsOptional()
  reason?: string;

  @IsString()
  event: string;
}
TS

cat > ${BACKEND_DIR}/src/withdrawal/dto/index.ts << 'TS'
export * from './initiate-withdrawal.dto';
export * from './withdrawal-webhook.dto';
TS

echo -e "${GREEN}✓ DTO files created${NC}"

# Create provider services
echo -e "${YELLOW}Creating provider services...${NC}"

cat > ${BACKEND_DIR}/src/withdrawal/providers/mtn-payout.service.ts << 'TS'
import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import axios, { AxiosInstance } from 'axios';
import { v4 as uuidv4 } from 'uuid';

interface PayoutRequest {
  amount: number;
  phoneNumber: string;
  externalId: string;
  description: string;
}

interface PayoutStatus {
  status: string;
  providerTransactionId?: string;
  reason?: string;
}

@Injectable()
export class MtnPayoutService {
  private readonly logger = new Logger(MtnPayoutService.name);
  private readonly client: AxiosInstance;
  private readonly apiUrl: string;
  private readonly subscriptionKey: string;
  private readonly apiUser: string;
  private readonly apiKey: string;

  constructor(
    private config: ConfigService,
    @InjectRedis() private redis: Redis,
  ) {
    this.apiUrl = this.config.get<string>('app.momo.mtn.apiUrl')!;
    this.subscriptionKey = this.config.get<string>('app.momo.mtn.subscriptionKey')!;
    this.apiUser = this.config.get<string>('app.momo.mtn.apiUser')!;
    this.apiKey = this.config.get<string>('app.momo.mtn.apiKey')!;

    this.client = axios.create({
      baseURL: `${this.apiUrl}/disbursement/v1_0`,
      timeout: 30000,
      headers: {
        'Ocp-Apim-Subscription-Key': this.subscriptionKey,
        'Content-Type': 'application/json',
      },
    });
  }

  async requestPayout(request: PayoutRequest): Promise<string> {
    if (!this.validatePhoneNumber(request.phoneNumber)) {
      throw new BadRequestException('Invalid MTN phone number');
    }

    const normalizedPhone = this.normalizePhoneNumber(request.phoneNumber);
    const referenceId = uuidv4();
    const accessToken = await this.getAccessToken();
    const isSandbox = this.apiUrl.includes('sandbox');
    const currency = isSandbox ? 'EUR' : 'GHS';

    try {
      await this.client.post('/transfer', {
        amount: request.amount.toString(),
        currency,
        externalId: request.externalId,
        payee: {
          partyIdType: 'MSISDN',
          partyId: normalizedPhone,
        },
        payerMessage: request.description || 'Withdrawal',
        payeeNote: `Withdrawal ${request.externalId}`,
      }, {
        headers: {
          Authorization: `Bearer ${accessToken}`,
          'X-Reference-Id': referenceId,
          'X-Target-Environment': isSandbox ? 'sandbox' : 'live',
        },
      });

      this.logger.log(`MTN payout initiated: ${referenceId}`);
      return referenceId;
    } catch (error: any) {
      this.logger.error('MTN payout failed', error.response?.data);
      throw new BadRequestException('Failed to initiate MTN payout');
    }
  }

  async checkPayoutStatus(providerReference: string): Promise<PayoutStatus> {
    const accessToken = await this.getAccessToken();

    try {
      const response = await this.client.get(`/transfer/${providerReference}`, {
        headers: {
          Authorization: `Bearer ${accessToken}`,
          'X-Target-Environment': this.apiUrl.includes('sandbox') ? 'sandbox' : 'live',
        },
      });

      return {
        status: this.mapStatus(response.data.status),
        providerTransactionId: response.data.financialTransactionId,
        reason: response.data.reason,
      };
    } catch (error) {
      this.logger.error('MTN status check failed', error);
      throw new BadRequestException('Failed to check MTN payout status');
    }
  }

  async getAccountBalance(): Promise<number> {
    const accessToken = await this.getAccessToken();

    try {
      const response = await this.client.get('/account/balance', {
        headers: {
          Authorization: `Bearer ${accessToken}`,
          'X-Target-Environment': this.apiUrl.includes('sandbox') ? 'sandbox' : 'live',
        },
      });

      return parseFloat(response.data.availableBalance);
    } catch (error) {
      this.logger.error('MTN balance check failed', error);
      throw error;
    }
  }

  private validatePhoneNumber(phone: string): boolean {
    const cleaned = phone.replace(/[\s-]/g, '');
    const mtnPrefixes = ['024', '054', '055', '059'];

    if (/^0\d{9}$/.test(cleaned)) {
      return mtnPrefixes.includes(cleaned.substring(0, 3));
    }
    if (/^233\d{9}$/.test(cleaned)) {
      return mtnPrefixes.includes('0' + cleaned.substring(3, 5));
    }
    return false;
  }

  private normalizePhoneNumber(phone: string): string {
    const cleaned = phone.replace(/[\s-]/g, '');
    if (cleaned.startsWith('0')) return '233' + cleaned.substring(1);
    if (cleaned.startsWith('+233')) return cleaned.substring(1);
    if (cleaned.startsWith('233')) return cleaned;
    throw new BadRequestException('Invalid phone number format');
  }

  private async getAccessToken(): Promise<string> {
    const cacheKey = 'mtn:disbursement:access_token';
    const cached = await this.redis.get(cacheKey);
    if (cached) return cached;

    try {
      const credentials = Buffer.from(`${this.apiUser}:${this.apiKey}`).toString('base64');
      const response = await axios.post(`${this.apiUrl}/disbursement/token/`, {}, {
        headers: {
          Authorization: `Basic ${credentials}`,
          'Ocp-Apim-Subscription-Key': this.subscriptionKey,
        },
      });

      const { access_token, expires_in } = response.data;
      const ttl = Math.max(expires_in - 300, 60);
      await this.redis.setex(cacheKey, ttl, access_token);

      return access_token;
    } catch (error) {
      this.logger.error('Failed to get MTN token', error);
      throw new BadRequestException('Failed to authenticate with MTN');
    }
  }

  private mapStatus(mtnStatus: string): string {
    switch (mtnStatus) {
      case 'SUCCESSFUL': return 'COMPLETED';
      case 'FAILED': return 'FAILED';
      case 'PENDING':
      default: return 'PROCESSING';
    }
  }
}
TS

cat > ${BACKEND_DIR}/src/withdrawal/providers/vodafone-payout.service.ts << 'TS'
import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';

@Injectable()
export class VodafonePayoutService {
  private readonly logger = new Logger(VodafonePayoutService.name);

  constructor(private config: ConfigService) {}

  async requestPayout(request: any): Promise<string> {
    this.logger.warn('Vodafone payout not implemented - returning mock reference');
    return 'VODAFONE-' + Date.now();
  }

  async checkPayoutStatus(ref: string): Promise<any> {
    return { status: 'PROCESSING' };
  }

  async getAccountBalance(): Promise<number> {
    return 0;
  }
}
TS

cat > ${BACKEND_DIR}/src/withdrawal/providers/airtel-payout.service.ts << 'TS'
import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';

@Injectable()
export class AirtelPayoutService {
  private readonly logger = new Logger(AirtelPayoutService.name);

  constructor(private config: ConfigService) {}

  async requestPayout(request: any): Promise<string> {
    this.logger.warn('Airtel payout not implemented - returning mock reference');
    return 'AIRTEL-' + Date.now();
  }

  async checkPayoutStatus(ref: string): Promise<any> {
    return { status: 'PROCESSING' };
  }

  async getAccountBalance(): Promise<number> {
    return 0;
  }
}
TS

echo -e "${GREEN}✓ Provider services created${NC}"

# Create withdrawal service stub
echo -e "${YELLOW}Creating withdrawal service stub...${NC}"

cat > ${BACKEND_DIR}/src/withdrawal/withdrawal.service.ts << 'TS'
import { Injectable, Logger, BadRequestException, NotFoundException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';

@Injectable()
export class WithdrawalService {
  private readonly logger = new Logger(WithdrawalService.name);

  constructor(
    private prisma: PrismaService,
    @InjectRedis() private redis: Redis,
  ) {}

  // TODO: Implement full withdrawal logic from WITHDRAWAL_ARCHITECTURE.md
  // See Part 1 for complete implementation details
  async initiateWithdrawal(userId: string, dto: any) {
    this.logger.warn('Withdrawal service needs full implementation - see WITHDRAWAL_ARCHITECTURE.md');
    throw new BadRequestException('Withdrawal service under construction');
  }

  async completeWithdrawal(providerReference: string) {
    this.logger.warn('Complete withdrawal needs implementation');
  }

  async failWithdrawal(ref: string, reason: string) {
    this.logger.warn('Fail withdrawal needs implementation');
  }

  async getUserWithdrawals(userId: string, page: number, limit: number) {
    return { data: [], pagination: { page, limit, total: 0, pages: 0 } };
  }

  async getWithdrawalById(id: string, userId: string) {
    throw new NotFoundException('Not implemented');
  }
}
TS

# Create withdrawal controller
cat > ${BACKEND_DIR}/src/withdrawal/withdrawal.controller.ts << 'TS'
import { Controller, Post, Get, Body, Param, Query, UseGuards, Request } from '@nestjs/common';
import { ApiTags, ApiBearerAuth } from '@nestjs/swagger';
import { WithdrawalService } from './withdrawal.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';

@ApiTags('withdrawals')
@Controller('withdrawals')
export class WithdrawalController {
  constructor(private readonly withdrawalService: WithdrawalService) {}

  @Post()
  @UseGuards(JwtAuthGuard)
  @ApiBearerAuth()
  async initiateWithdrawal(@Request() req, @Body() dto: any) {
    return this.withdrawalService.initiateWithdrawal(req.user.id, dto);
  }

  @Get()
  @UseGuards(JwtAuthGuard)
  @ApiBearerAuth()
  async getUserWithdrawals(@Request() req, @Query('page') page = 1, @Query('limit') limit = 20) {
    return this.withdrawalService.getUserWithdrawals(req.user.id, page, limit);
  }

  @Get(':id')
  @UseGuards(JwtAuthGuard)
  @ApiBearerAuth()
  async getWithdrawalById(@Request() req, @Param('id') id: string) {
    return this.withdrawalService.getWithdrawalById(id, req.user.id);
  }
}
TS

# Create withdrawal module
cat > ${BACKEND_DIR}/src/withdrawal/withdrawal.module.ts << 'TS'
import { Module } from '@nestjs/common';
import { WithdrawalController } from './withdrawal.controller';
import { WithdrawalService } from './withdrawal.service';
import { MtnPayoutService } from './providers/mtn-payout.service';
import { VodafonePayoutService } from './providers/vodafone-payout.service';
import { AirtelPayoutService } from './providers/airtel-payout.service';
import { PrismaModule } from '../prisma/prisma.module';

@Module({
  imports: [PrismaModule],
  controllers: [WithdrawalController],
  providers: [
    WithdrawalService,
    MtnPayoutService,
    VodafonePayoutService,
    AirtelPayoutService,
  ],
  exports: [WithdrawalService],
})
export class WithdrawalModule {}
TS

echo -e "${GREEN}✓ Withdrawal module created${NC}"

# Create reconciliation service
cat > ${BACKEND_DIR}/src/reconciliation/reconciliation.service.ts << 'TS'
import { Injectable, Logger } from '@nestjs/common';
import { Cron } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';

@Injectable()
export class ReconciliationService {
  private readonly logger = new Logger(ReconciliationService.name);

  constructor(private prisma: PrismaService) {}

  @Cron('0 2 * * *')
  async runDailyReconciliation() {
    this.logger.log('Running daily reconciliation...');
    // TODO: Implement reconciliation logic from WITHDRAWAL_ARCHITECTURE_PART2.md
  }

  @Cron('*/5 * * * *')
  async monitorFloatBalances() {
    this.logger.log('Monitoring float balances...');
    // TODO: Implement float monitoring
  }
}
TS

cat > ${BACKEND_DIR}/src/reconciliation/reconciliation.module.ts << 'TS'
import { Module } from '@nestjs/common';
import { ReconciliationService } from './reconciliation.service';
import { PrismaModule } from '../prisma/prisma.module';

@Module({
  imports: [PrismaModule],
  providers: [ReconciliationService],
  exports: [ReconciliationService],
})
export class ReconciliationModule {}
TS

echo -e "${GREEN}✓ Reconciliation module created${NC}"

# Create README for implementation
cat > ${BACKEND_DIR}/src/withdrawal/README.md << 'MD'
# Withdrawal System Implementation

This is the stub/scaffold for the withdrawal system. 

## CRITICAL: Complete Implementation Required

The files created here are **stubs only**. You MUST implement the full logic from:

- **WITHDRAWAL_ARCHITECTURE.md** - Core withdrawal flow (Part 1)
- **WITHDRAWAL_ARCHITECTURE_PART2.md** - Provider services, webhooks, tests (Part 2)

## Implementation Checklist

### 1. Database Setup
- [ ] Apply migration: `psql $DATABASE_URL < prisma/migrations/TIMESTAMP_create_withdrawals.sql`
- [ ] Update Prisma schema with Withdrawal model
- [ ] Run `npx prisma generate`
- [ ] Create provider float accounts (MTN, Vodafone, Airtel)
- [ ] Create BANK_CASH account

### 2. Service Implementation
- [ ] Copy full `initiateWithdrawal()` from WITHDRAWAL_ARCHITECTURE.md
- [ ] Copy full `completeWithdrawal()` from WITHDRAWAL_ARCHITECTURE.md
- [ ] Copy full `failWithdrawal()` from WITHDRAWAL_ARCHITECTURE.md
- [ ] Implement all helper methods

### 3. AccountingService Updates
- [ ] Add `createWithdrawalHold()` method
- [ ] Add `releaseWithdrawalHold()` method
- [ ] Add `reverseWithdrawalHold()` method
- [ ] Add `WITHDRAWAL` transaction types to enum

### 4. Webhook Security
- [ ] Verify WebhookVerificationMiddleware is working
- [ ] Test HMAC signature verification
- [ ] Test replay attack prevention
- [ ] Add webhook routes to controller

### 5. Testing
- [ ] Write unit tests
- [ ] Write integration tests
- [ ] Run concurrency tests
- [ ] Test with MTN sandbox

### 6. Production Deployment
- [ ] Configure production provider credentials
- [ ] Set up webhook URLs
- [ ] Enable reconciliation cron
- [ ] Monitor first transactions

## Safety Requirements (DO NOT SKIP)

Every requirement from the architecture MUST be implemented:

1. ✅ Ledger-first withdrawal
2. ✅ Idempotency guaranteed
3. ✅ Webhook-driven completion
4. ✅ Provider webhook security
5. ✅ Parallel withdrawal protection
6. ✅ Withdrawal table complete
7. ✅ Ledger always balances
8. ✅ Failed withdrawals auto-revert
9. ✅ Reconciliation logic

**NO SHORTCUTS. USER MONEY IS AT STAKE.**
MD

echo -e "${GREEN}✓ README created${NC}"

echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}File Creation Complete!${NC}"
echo -e "${GREEN}========================================${NC}"
echo ""
echo -e "${YELLOW}Files created in ${BACKEND_DIR}:${NC}"
echo "  • Database migration: prisma/migrations/TIMESTAMP_create_withdrawals.sql"
echo "  • DTOs: src/withdrawal/dto/"
echo "  • Provider services: src/withdrawal/providers/"
echo "  • Withdrawal service: src/withdrawal/withdrawal.service.ts (STUB)"
echo "  • Withdrawal controller: src/withdrawal/withdrawal.controller.ts"
echo "  • Withdrawal module: src/withdrawal/withdrawal.module.ts"
echo "  • Reconciliation service: src/reconciliation/"
echo "  • README: src/withdrawal/README.md"
echo ""
echo -e "${RED}⚠️  CRITICAL: These are STUBS ONLY${NC}"
echo -e "${RED}You MUST implement the full logic from:${NC}"
echo -e "${RED}  • WITHDRAWAL_ARCHITECTURE.md (Part 1)${NC}"
echo -e "${RED}  • WITHDRAWAL_ARCHITECTURE_PART2.md (Part 2)${NC}"
echo ""
echo -e "${YELLOW}Next steps:${NC}"
echo "  1. Copy full withdrawal.service.ts implementation from architecture docs"
echo "  2. Update AccountingService with withdrawal methods"
echo "  3. Apply database migration"
echo "  4. Update app.module.ts to import WithdrawalModule"
echo "  5. Run tests"
echo ""
