# KORA ESCROW PLATFORM

> Production-ready fintech escrow solution for Ghana and Africa with enterprise-grade accounting, MTN Mobile Money integration, and cryptographic ledger integrity.

**Current Status:** ✅ 100% E2E Test Pass Rate (61+ tests) | 🚀 Escrow, Chat & Dispute LIVE | 📱 Beta Launch Ready

---

## TABLE OF CONTENTS

1. [Project Overview](#1-project-overview)
2. [Technology Stack](#2-technology-stack)
3. [Project Structure](#3-project-structure)
4. [Database Schema](#4-database-schema)
5. [Environment Setup](#5-environment-setup)
6. [Running the Platform](#6-running-the-platform)
7. [API Endpoints](#7-api-endpoints-current)
8. [Available Scripts](#8-available-scripts)
9. [Development Workflow](#9-development-workflow)
10. [What's Built vs What's Next](#10-whats-built-vs-whats-next)
11. [Troubleshooting](#11-troubleshooting)

---

## 1. PROJECT OVERVIEW

### What is Kora Platform?

Secure peer-to-peer escrow platform enabling safe transactions between buyers and sellers in Ghana through mobile money integration.

### Key Features

**✅ Fully Implemented:**
- User authentication (JWT with refresh tokens)
- MTN Mobile Money (deposits + withdrawals)
- Double-entry accounting with cryptographic integrity
- Hash chain verification (SHA-256)
- Device fingerprinting & session management
- Webhook processing with HMAC verification
- Risk-based rate limiting (25-200 req/min)
- Comprehensive audit logging
- 100% E2E test coverage
- **✅ NEW:** Complete escrow system (fund, release, refund)
- **✅ NEW:** Real-time chat with AES-256-GCM encryption
- **✅ NEW:** Dynamic fee pricing (1.5% + VAT, configurable min/max)
- **✅ NEW:** Automated escrow flow testing
- **✅ NEW:** Bank-grade dispute system with AI resolution
- **✅ NEW:** Multi-vector item fingerprinting & verification
- **✅ NEW:** Seller fraud detection (photo forensics)
- **✅ NEW:** Rider-buyer collusion detection
- **✅ NEW:** Adaptive AI thresholds (self-learning from outcomes)
- **✅ NEW:** User feedback loop for dispute satisfaction
- **✅ NEW:** Rider GPS verification (pickup/delivery photos)
- **✅ NEW:** Partial release for damaged items
- **✅ NEW:** Daily/weekly dispute reporting & alerts

**🚧 Partially Implemented:**
- Delivery & rider system (schema ready, APIs pending)
- KYC verification (schema ready, provider pending)
- Notifications (schema ready, services pending)

**📋 Planned:**
- Vodafone Cash & AirtelTigo integration
- Card payments (Paystack/Flutterwave)
- React Native mobile app
- Bill payments & savings

---

## 2. TECHNOLOGY STACK

### Backend
- **Framework:** NestJS v11.0.1 (TypeScript v5.7.3, Node.js 18+)
- **Database:** PostgreSQL 14+ with Prisma ORM v6.19.0
- **Cache/Queue:** Redis 7+ (ioredis v5.8.2)
- **Auth:** JWT (passport-jwt), Argon2 password hashing
- **Security:** Helmet, Throttler, HMAC signatures
- **Scheduling:** @nestjs/schedule (cron jobs)
- **WebSocket:** Socket.IO v4.8.1
- **Validation:** class-validator, class-transformer
- **Testing:** Jest v30.0.0, Supertest v7.0.0
- **API Docs:** Swagger (@nestjs/swagger v11.2.2)

### Mobile (React Native)
- **Framework:** React Native 0.81.5, Expo ~54.0.23, React 19.1.0
- **State:** Zustand v5.0.8, TanStack Query v5.90.9
- **Navigation:** React Navigation v7.1.20
- **Network:** Axios v1.13.2, Socket.IO Client v4.8.1
- **Security:** expo-secure-store, expo-crypto
- **Styling:** NativeWind v2.0.11 (Tailwind CSS)

### Infrastructure
- **Containers:** Docker, Docker Compose
- **Reverse Proxy:** Nginx (rate limiting, SSL)
- **Cloud:** AWS (RDS, ElastiCache, S3, Secrets Manager)
- **Monitoring:** Sentry, DataDog/New Relic (planned)

---

## 3. PROJECT STRUCTURE

```
kora-platform/
├── apps/
│   ├── backend/                   # NestJS API Backend
│   │   ├── prisma/
│   │   │   ├── schema.prisma      # 979-line schema, 24 models
│   │   │   ├── migrations/        # Database migrations
│   │   │   └── seed.ts            # Seeding script
│   │   ├── src/
│   │   │   ├── accounting/        # Ledger integrity + double-entry
│   │   │   ├── admin/             # Admin operations
│   │   │   ├── auth/              # Authentication (JWT, sessions)
│   │   │   ├── chat/              # ✅ Real-time chat (Socket.IO + AES-256-GCM)
│   │   │   ├── common/            # Shared utilities, decorators
│   │   │   ├── config/            # Environment config
│   │   │   ├── escrow/            # ✅ Escrow logic (fund/release/refund)
│   │   │   ├── health/            # Health checks
│   │   │   ├── payment/           # Payment processing
│   │   │   │   └── providers/
│   │   │   │       ├── mtn/       # ✅ MTN MoMo (complete)
│   │   │   │       ├── vodafone/  # 🚧 Vodafone Cash (scaffolded)
│   │   │   │       └── airteltigo/# 🚧 AirtelTigo (scaffolded)
│   │   │   ├── prisma/            # Database service
│   │   │   ├── reconciliation/    # Daily reconciliation
│   │   │   ├── webhooks/          # Webhook handlers
│   │   │   ├── withdrawal/        # Withdrawal processing
│   │   │   ├── app.module.ts      # Root module (14 imports)
│   │   │   └── main.ts            # Entry point
│   │   ├── test/
│   │   │   ├── e2e/               # 5 E2E suites (100% pass rate)
│   │   │   │   ├── complete-platform.e2e-spec.ts  # ✅ 54 tests - ALL features
│   │   │   │   ├── auth.e2e-spec.ts          # 7 tests
│   │   │   │   ├── ledger-integrity.e2e-spec.ts # 23 tests
│   │   │   │   ├── accounting-baseline.e2e-spec.ts
│   │   │   │   └── current-ledger.e2e-spec.ts
│   │   │   ├── run-complete-e2e-test.sh  # ✅ Full test runner with Docker
│   │   │   ├── test-escrow-flow-auto.js  # Automated escrow test
│   │   │   ├── check-balances.js          # Balance verification utility
│   │   │   ├── check-users.js             # User listing utility
│   │   │   ├── jest-e2e.json      # E2E config
│   │   │   └── setup.ts           # Global setup
│   │   ├── scripts/               # 13+ utility scripts
│   │   ├── .env.example           # 201 lines
│   │   ├── Dockerfile.dev
│   │   ├── Dockerfile.prod
│   │   └── package.json           # 52 dependencies
│   └── mobile/                    # React Native App
│       ├── src/
│       │   ├── config/            # Environment config
│       │   ├── services/          # API, socket, storage
│       │   └── store/             # State management
│       ├── .env.example
│       └── package.json           # 29 dependencies
├── docs/                          # 27 documentation files (~250KB)
│   ├── PROJECT_STATUS.md          # Current status (1107 lines)
│   ├── COMPREHENSIVE_DOCUMENTATION.md  # 1996 lines
│   ├── LEDGER_INTEGRITY_FIXES.md
│   └── mtn-momo-setup.md
├── nginx/
│   └── nginx.conf                 # 158 lines
├── scripts/                       # Root scripts
├── docker-compose.yml             # Dev (118 lines)
├── docker-compose.prod.yml        # Prod (142 lines)
└── RUN_ALL_TESTS.sh
```

**Module Count:** 14 NestJS modules (added Chat + Escrow)
**Test Suites:** 5 E2E suites (54+ tests, 100% pass rate)
**Database Models:** 24 with 80+ indexes
**Documentation Files:** 27 totaling ~250KB

---

## 4. DATABASE SCHEMA

**File:** `apps/backend/prisma/schema.prisma` (979 lines)
**Models:** 24 | **Enums:** 17 | **Indexes:** 80+

### Core Models

```prisma
// User Management (12 relations)
User {
  role: BUYER | SELLER | ADMIN | SUPER_ADMIN
  status: ACTIVE | SUSPENDED | BANNED | PENDING_VERIFICATION
  kycStatus: NOT_STARTED | PENDING | APPROVED | REJECTED
  riskLevel: LOW | MEDIUM | HIGH | CRITICAL

  → accounts, sessions, devices, transactions, escrows, etc.
}

// Double-Entry Accounting
Account {
  type: ASSET | LIABILITY | REVENUE | EXPENSE | EQUITY
  balance: Decimal(18,2)
  availableBalance: Decimal(18,2)
  isFrozen: Boolean

  → debitEntries[], creditEntries[]
}

// Immutable Ledger (PostgreSQL trigger prevents UPDATE/DELETE)
LedgerEntry {
  entryType: DEBIT | CREDIT
  amount: Decimal(18,2)
  balanceAfter: Decimal(18,2)  // Snapshot after entry
  hash: String                 // SHA-256 hash
  sequence: Int

  → transaction, account, contraAccount
}

// Transactions
Transaction {
  type: DEPOSIT | ESCROW_FUND | ESCROW_RELEASE | WITHDRAWAL | etc.
  status: PENDING | PROCESSING | COMPLETED | FAILED | etc.
  amount, fee, totalAmount: Decimal(18,2)
  idempotencyKey: String @unique

  → user, escrow, payment, entries[]
}

// Payments (Multi-Provider)
Payment {
  method: MOMO_MTN | MOMO_VODAFONE | BANK_TRANSFER | CARD
  status: PENDING | PROCESSING | COMPLETED | FAILED | etc.
  provider, providerReference, phoneNumber

  → transaction (one-to-one)
}

// Withdrawals
Withdrawal {
  status: PENDING | PROCESSING | FAILED | COMPLETED
  provider, phoneNumber, providerReference
  amount, fee: Decimal(18,2)

  → user
}

// Escrow System
Escrow {
  status: PENDING | FUNDED | GOODS_SHIPPED | GOODS_DELIVERED |
          DISPUTED | COMPLETED | CANCELLED | REFUNDED
  amount, fee: Decimal(18,2)
  autoReleaseAt: DateTime

  → buyer, seller, holdAccount, dispute, transactions[]
}
```

**Additional Models:** Session, RefreshToken, Device, KYCDocument, SanctionCheck, RiskAssessment, Dispute, WebhookLog, AuditLog, SystemLog, Notification, NotificationTemplate, SystemConfig, FeatureFlag, DailyReconciliation, WithdrawalReconciliation

**System Accounts:**
- `FLOAT_MTN`, `FLOAT_VODAFONE`, `FLOAT_AIRTELTIGO` (ASSET)
- `BANK_CASH` (ASSET)
- `REVENUE_ESCROW_FEES` (REVENUE)
- `EXPENSE_GATEWAY_FEES` (EXPENSE)
- `LIABILITY_PENDING_WITHDRAWALS` (LIABILITY)

**Database Triggers:**
```sql
-- Prevents UPDATE/DELETE on ledger_entries (immutability)
CREATE TRIGGER ledger_entry_immutability
BEFORE UPDATE OR DELETE ON ledger_entries
FOR EACH ROW EXECUTE FUNCTION prevent_ledger_modification();
```

---

## 5. ENVIRONMENT SETUP

### Prerequisites

```bash
# Install Node.js 18+
node --version  # v18.x or higher

# Install PostgreSQL 14+
psql --version  # 14.x or higher

# Install Redis 7+
redis-cli --version  # 7.x or higher

# Install Docker (optional, recommended)
docker --version
docker-compose --version
```

### Clone & Install

```bash
git clone <repository-url>
cd kora-platform
npm run setup  # Installs all dependencies (backend + mobile)
```

### Environment Variables

```bash
# Backend
cd apps/backend
cp .env.example .env
```

**Critical Variables (REQUIRED):**

```bash
# Database
DATABASE_URL="postgresql://kora_user:kora_dev_password@localhost:5432/kora_db?schema=public"

# JWT Secrets (64+ characters)
JWT_SECRET="CHANGE_THIS_TO_64_CHAR_RANDOM_STRING"
JWT_REFRESH_SECRET="CHANGE_THIS_TO_ANOTHER_64_CHAR_RANDOM_STRING"
JWT_EXPIRES_IN="15m"
JWT_REFRESH_EXPIRES_IN="7d"

# Encryption (64 hex characters)
ENCRYPTION_KEY="0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"
FINGERPRINT_SALT="0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"

# Redis
REDIS_HOST="localhost"
REDIS_PORT=6379
REDIS_PASSWORD="kora_redis_password"

# MTN Mobile Money (required for payments)
MOMO_MTN_API_URL="https://sandbox.momodeveloper.mtn.com"
MOMO_MTN_COLLECTION_PRIMARY_KEY="your_key"
MOMO_MTN_COLLECTION_SECONDARY_KEY="your_key"
MOMO_MTN_COLLECTION_API_USER="uuid"
MOMO_MTN_COLLECTION_API_KEY="key"
MOMO_MTN_DISBURSEMENT_PRIMARY_KEY="your_key"
MOMO_MTN_DISBURSEMENT_SECONDARY_KEY="your_key"
MOMO_MTN_DISBURSEMENT_API_USER="uuid"
MOMO_MTN_DISBURSEMENT_API_KEY="key"

# Webhook
WEBHOOK_SECRET="CHANGE_THIS_TO_RANDOM_64_CHAR_STRING"
```

**Generate Secrets:**

```bash
# JWT secrets (base64)
node -e "console.log(require('crypto').randomBytes(32).toString('base64'))"

# Encryption keys (hex)
node -e "console.log(require('crypto').randomBytes(32).toString('hex'))"

# Or use provided script
./scripts/generate-secrets.sh
```

**MTN MoMo Setup:**

1. Visit https://momodeveloper.mtn.com
2. Subscribe to **Collections** (deposits) and **Disbursements** (withdrawals)
3. Generate API User and API Key for each product
4. Run setup script: `./scripts/setup_mtn_credentials.sh`
5. See `docs/mtn-momo-setup.md` for detailed guide

### Database Setup

```bash
cd apps/backend

# Run migrations
npx prisma migrate dev

# Generate Prisma client
npx prisma generate

# Seed database (creates system accounts)
npx prisma db seed

# Open Prisma Studio (database GUI)
npx prisma studio
```

---

## 6. RUNNING THE PLATFORM

### Option 1: Docker (Recommended)

```bash
# Start all services (PostgreSQL + Redis + Backend)
sudo docker-compose up -d

# Check status
sudo docker-compose ps

# View logs
sudo docker-compose logs -f backend

# Stop all services
sudo docker-compose down
```

**Service URLs:**
- Backend API: http://localhost:3000
- PostgreSQL: localhost:5432
- Redis: localhost:6379
- pgAdmin: http://localhost:5050 (admin@kora.local / admin)
- Redis Commander: http://localhost:8081

### Option 2: Local Development

```bash
# Terminal 1: Start PostgreSQL
brew services start postgresql@14  # macOS
sudo systemctl start postgresql     # Linux

# Terminal 2: Start Redis
brew services start redis           # macOS
sudo systemctl start redis          # Linux

# Terminal 3: Start Backend
cd apps/backend
npm run start:dev

# Terminal 4: Start Mobile App
cd apps/mobile
npm start
```

**Expected Output:**

```
🚀 Kora Backend running on port 3000
📝 Environment: development
🗄️  Database: Connected (PostgreSQL)
💾 Cache: Connected (Redis)
🔒 Security: Enabled (Helmet, Throttler)
📊 Health: http://localhost:3000/health
📚 API Docs: http://localhost:3000/api
```

### Health Checks

```bash
# Comprehensive health (DB, Redis, memory, disk)
curl http://localhost:3000/health

# Liveness probe
curl http://localhost:3000/health/liveness

# Readiness probe
curl http://localhost:3000/health/readiness
```

### Running Tests

```bash
# Comprehensive E2E test (ALL features - RECOMMENDED)
cd apps/backend/test
./run-complete-e2e-test.sh
# Or run directly:
npm run test:e2e -- complete-platform.e2e-spec.ts  # 54 tests

# All E2E tests
./RUN_ALL_TESTS.sh

# Individual test suites
cd apps/backend
npm run test:e2e -- ledger-integrity.e2e-spec.ts  # 23 tests
npm run test:e2e -- auth.e2e-spec.ts              # 7 tests
npm run test:e2e -- accounting-baseline.e2e-spec.ts
npm run test:e2e -- current-ledger.e2e-spec.ts

# Legacy automated escrow flow test
node apps/backend/test/test-escrow-flow-auto.js
# Tests complete flow:
# - User creation (buyer & seller)
# - Authentication
# - Wallet funding
# - WebSocket connection
# - Chat creation
# - Payment request
# - Escrow funding
# - Escrow release
# - Balance verification

# Unit tests
npm test
npm run test:watch
npm run test:cov
```

---

## 7. API ENDPOINTS (CURRENT)

### Authentication

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/auth/signup` | Register new user | No |
| POST | `/auth/login` | Login with email/phone | No |
| POST | `/auth/refresh` | Refresh access token | No |
| POST | `/auth/logout` | Logout and revoke tokens | Yes |

**POST /auth/signup**
```json
{
  "email": "john@example.com",
  "phone": "233241234567",
  "firstName": "John",
  "lastName": "Doe",
  "password": "SecurePass123!",
  "role": "BUYER",
  "deviceFingerprint": "unique-hash"
}
```

### Payments

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/payments/deposit` | Initiate MTN MoMo deposit | Yes |
| GET | `/payments/:id/status` | Check payment status | Yes |

**POST /payments/deposit**
```json
{
  "amount": 100.00,
  "currency": "GHS",
  "method": "MOMO_MTN",
  "phoneNumber": "0241234567"
}
```

### Withdrawals

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/withdrawals` | Withdraw to MTN MoMo | Yes |
| GET | `/withdrawals` | Get withdrawal history | Yes |
| GET | `/withdrawals/:id` | Get withdrawal details | Yes |

**POST /withdrawals**
```json
{
  "amount": 50.00,
  "currency": "GHS",
  "provider": "MTN_MOMO",
  "phoneNumber": "0241234567"
}
```

### Escrow (NEWLY ADDED)

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/escrow/payment-request` | Create escrow payment request | Yes |
| POST | `/escrow/fund` | Fund escrow with PIN | Yes |
| POST | `/escrow/release` | Release escrow to seller | Yes |
| POST | `/escrow/refund` | Refund escrow to buyer | Admin |
| GET | `/escrow/:id` | Get escrow details | Yes |

**POST /escrow/payment-request**
```json
{
  "chatId": "chat_uuid",
  "amount": 100.00,
  "description": "Brand new phone",
  "itemCategory": "Electronics"
}
```

**POST /escrow/fund**
```json
{
  "escrowId": "escrow_uuid",
  "pin": "1234"
}
```

**POST /escrow/release**
```json
{
  "escrowId": "escrow_uuid",
  "pin": "1234"
}
```

### Dispute System (NEWLY ADDED)

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/disputes` | Raise manual dispute | Yes |
| GET | `/disputes/:id` | Get dispute details | Yes |
| POST | `/disputes/:id/evidence` | Submit evidence | Yes |
| POST | `/disputes/:id/resolve` | Admin resolve dispute | Admin |
| GET | `/disputes/pending` | List pending disputes | Admin |

**POST /disputes**
```json
{
  "escrowId": "escrow_uuid",
  "category": "ITEM_NOT_AS_DESCRIBED",
  "reason": "Item received does not match photos"
}
```

**Dispute Categories:** `ITEM_NOT_AS_DESCRIBED`, `ITEM_NOT_RECEIVED`, `ITEM_DAMAGED`, `WRONG_ITEM`, `COUNTERFEIT`, `PARTIAL_DELIVERY`, `SELLER_FRAUD`, `BUYER_FRAUD`, `RIDER_COLLUSION`

**Resolution Types:** `BUYER_FULL_REFUND`, `SELLER_KEEPS_FUNDS`, `SPLIT_FUNDS`, `ESCALATED_TO_AGENT`, `INSPECTION_REQUIRED`

**AI Resolution Features:**
- 2-hour deliberation period before auto-resolution
- Category-specific match thresholds (Electronics: 90%, Fashion: 80%)
- Serial/IMEI verification for electronics
- Seller fraud detection (stock photos, EXIF tampering)
- Rider-buyer collusion detection (GPS, timing, pairing patterns)

### Chat (NEWLY ADDED)

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/chat` | Create new chat | Yes |
| GET | `/chat/:id` | Get chat details | Yes |
| GET | `/chat/:id/messages` | Get chat messages | Yes |

**WebSocket Events (Socket.IO on `/chat` namespace):**
- `joinChat` - Join a chat room
- `leaveChat` - Leave a chat room
- `sendMessage` - Send encrypted message
- `message` - Receive new message
- `systemMessage` - Receive system notification

### Webhooks (Internal)

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/webhooks/momo/mtn` | MTN MoMo callback | HMAC signature |
| POST | `/webhooks/momo/vodafone` | Vodafone callback | HMAC signature |

### Health Checks

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/health` | Full health check | No |
| GET | `/health/liveness` | Liveness probe | No |
| GET | `/health/readiness` | Readiness probe | No |

### Admin (Ledger Integrity)

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/admin/ledger-integrity/status` | Integrity status | Admin |
| POST | `/admin/ledger-integrity/verify/account/:id` | Verify account | Admin |
| POST | `/admin/ledger-integrity/verify/all` | Full check | Admin |
| POST | `/admin/ledger-integrity/reconcile/balances` | Reconcile | Admin |
| GET | `/admin/ledger-integrity/alerts` | Get alerts | Admin |

**Request Headers:**
```
Authorization: Bearer <access-token>
Content-Type: application/json
Idempotency-Key: <uuid>  # Optional
```

**Error Format:**
```json
{
  "statusCode": 400,
  "message": "Invalid phone number",
  "error": "Bad Request",
  "timestamp": "2024-11-18T12:00:00.000Z",
  "path": "/payments/deposit"
}
```

---

## 8. AVAILABLE SCRIPTS

### Root (Monorepo)

```bash
npm run backend          # Start backend (dev mode)
npm run mobile           # Start mobile app
npm run setup            # Install all dependencies
npm run clean            # Remove node_modules
npm run clean:install    # Clean + install
```

### Backend (apps/backend)

```bash
# Development
npm run start:dev        # Watch mode
npm run start:debug      # Debug mode
npm run build            # Production build
npm run start:prod       # Production mode

# Testing
npm test                 # Unit tests
npm run test:watch       # Watch mode
npm run test:cov         # Coverage report
npm run test:e2e         # E2E tests

# Code Quality
npm run format           # Prettier format
npm run lint             # ESLint check

# Database
npx prisma migrate dev   # Run migrations
npx prisma generate      # Generate client
npx prisma db seed       # Seed database
npx prisma studio        # Database GUI
```

### Mobile (apps/mobile)

```bash
npm start                # Start Expo
npm run android          # Android emulator
npm run ios              # iOS simulator
npm run web              # Web browser
```

### Utility Scripts

```bash
# Testing
./RUN_ALL_TESTS.sh                      # All E2E tests

# Setup
./scripts/dev-setup.sh                  # Dev environment
./scripts/setup_mtn_credentials.sh      # MTN MoMo setup
./scripts/generate-secrets.sh           # Generate secrets

# Diagnostics
./scripts/full-webhook-flow-test.sh     # Test webhook flow
./scripts/verify-orphaned-payments.sh   # Check orphans
```

---

## 9. DEVELOPMENT WORKFLOW

### Git Workflow

**Branches:**
- `main/master` - Production-ready
- `develop` - Integration branch
- `feature/*` - Feature development
- `fix/*` - Bug fixes

**Commit Format:**
```
type(scope): subject

Examples:
feat(auth): add device fingerprinting
fix(payment): resolve MTN signature validation
refactor(accounting): optimize ledger queries
docs(readme): update setup instructions
test(ledger): add hash chain tests
```

### Code Standards

**TypeScript:**
- Target: ES2023
- Strict mode enabled
- Experimental decorators enabled

**Testing:**
- E2E tests for critical flows
- Unit tests for business logic
- 100% pass rate required before merge

**Current Test Status:**
- ✅ Complete Platform: 54/54 passing (ALL features)
- ✅ Ledger Integrity: 23/23 passing
- ✅ Accounting Baseline: All passing
- ✅ Current Ledger: All passing
- ✅ Auth Tests: 7/7 passing
- **Overall: 100% E2E Pass Rate**

### Pull Request Process

1. Create feature branch from `develop`
2. Write tests for new functionality
3. Ensure all tests pass (`./RUN_ALL_TESTS.sh`)
4. Update documentation if needed
5. Submit PR to `develop`
6. Code review required
7. Merge after approval

---

## 10. WHAT'S BUILT VS WHAT'S NEXT

### ✅ Fully Implemented (Production-Ready)

**Infrastructure:**
- NestJS backend with TypeScript
- PostgreSQL + Prisma ORM (979-line schema, 24 models)
- Redis caching/sessions
- Docker setup (dev + prod)
- Nginx reverse proxy
- 80+ database indexes

**Authentication & Security:**
- User signup/login
- JWT tokens (15min access, 7d refresh) with rotation
- Argon2 password hashing
- Device fingerprinting
- Session management (max 5/user)
- Rate limiting (25-200 req/min)
- HMAC webhook signatures
- Helmet security headers

**Double-Entry Accounting:**
- Full chart of accounts
- Immutable ledger (PostgreSQL trigger)
- Balance tracking (balance + availableBalance)
- Hash chain verification (SHA-256)
- Balance reconciliation
- Automated integrity checks (hourly cron)
- Ledger state anchoring
- System accounts (FLOAT, REVENUE, EXPENSE, LIABILITY)
- **✅ CRITICAL FIX:** Corrected reversed debit/credit entries in escrow transactions

**Escrow System (NEWLY COMPLETED):**
- ✅ Complete payment request creation
- ✅ Escrow funding with fee calculation (2% platform fee)
- ✅ Escrow release to seller
- ✅ Escrow refund to buyer (fee non-refundable)
- ✅ Proper accounting entries (DR/CR) for all escrow operations
- ✅ Escrow hold accounts (LIABILITY type)
- ✅ Platform fee splitting (100 to seller, 2 to platform)
- ✅ Auto-release timer (30 days)
- ✅ Chat integration for escrow events
- ✅ Full end-to-end test automation

**Real-Time Chat System (NEWLY COMPLETED):**
- ✅ WebSocket server (Socket.IO on `/chat` namespace)
- ✅ AES-256-GCM message encryption
- ✅ Real-time messaging between buyer and seller
- ✅ System messages for escrow events
- ✅ Chat room management (join/leave)
- ✅ Message type differentiation (USER, SYSTEM, PAYMENT_REQUEST, ESCROW_EVENT)
- ✅ Integration with escrow flow
- ✅ Connection management and error handling

**Payment Processing (MTN MoMo):**
- Collections API (deposits)
- Disbursements API (withdrawals)
- Webhook callbacks
- Status tracking
- Idempotency support
- Retry logic
- OAuth token caching

**Withdrawal System:**
- Balance validation
- Pending holds (LIABILITY account)
- Provider integration (MTN)
- Fee calculation
- Reversal on failure

**Testing:**
- 5 E2E test suites
- 54+ tests (100% pass rate)
- Jest configuration
- Test factories
- Proper cleanup hooks
- ✅ **NEW:** Comprehensive platform test (`complete-platform.e2e-spec.ts`)
  - Tests ALL platform features from scratch
  - Authentication & User Management (signup, login, token refresh)
  - Wallet Funding & Double-Entry Accounting
  - Real-Time Chat (WebSocket + AES-256 encryption)
  - Complete Escrow Flow (fund, release, fees)
  - Withdrawal System
  - Accounting Integrity & Ledger Verification
  - Admin Operations & Security Controls
- ✅ Full test runner script (`run-complete-e2e-test.sh`)
  - Manages Docker lifecycle (stop, clean, start)
  - Database reset and migrations
  - Seed data creation
  - Automated test execution

**Bank-Grade Dispute System (NEWLY COMPLETED):**
- ✅ Multi-vector item fingerprinting (CLIP, color, edge, texture, shape)
- ✅ Category-specific thresholds (Electronics: 90%, Fashion: 80%, Food: 70%)
- ✅ Serial/IMEI verification priority for electronics (40% weight)
- ✅ 2-hour AI deliberation period before auto-resolution
- ✅ Seller fraud detection (photo forensics, EXIF analysis, reverse image)
- ✅ Rider-buyer collusion detection (GPS, timing, pairing patterns)
- ✅ Environmental threshold adjustments (phone model, lighting, location)
- ✅ Dispute rate tracking for serial disputers
- ✅ Manual admin resolution with fund movement
- ✅ Comprehensive test coverage (4 unit test suites + E2E)

### 🚧 Partially Implemented

**Delivery & Rider System:**
- ✅ Database schema complete (Rider, Trip models)
- ❌ Rider registration and verification pending
- ❌ GPS tracking integration pending
- ❌ Proof of delivery pending
- ❌ Real-time location updates pending

**KYC Verification:**
- ✅ Database schema complete
- ✅ Models (KYCDocument, SanctionCheck)
- ❌ Document upload (S3) pending
- ❌ Provider integration (Smile Identity) pending
- ❌ Admin approval workflow pending

**Notifications:**
- ✅ Database schema complete
- ❌ Email service (SendGrid/SES) pending
- ❌ SMS service (Africa's Talking) pending
- ❌ Push notifications (FCM) pending

**Payment Providers:**
- ✅ MTN MoMo (fully implemented)
- 🚧 Vodafone Cash (scaffolded)
- 🚧 AirtelTigo Money (scaffolded)

### 📋 Not Started (Planned)

- Card payments (Paystack/Flutterwave)
- React Native mobile app UI
- 2FA/biometric auth
- Bill payments
- Savings accounts
- Public API ecosystem
- CI/CD pipeline
- APM/monitoring integration
- Admin dashboard for dispute management
- Analytics and reporting dashboard

**Timeline to Public Launch:** 3-4 weeks (updated from 4-6 weeks)

**Immediate Priorities:**
1. ✅ ~~Build escrow API endpoints~~ **COMPLETED**
2. ✅ ~~Integrate chat system~~ **COMPLETED**
3. Implement dispute resolution workflow
4. Complete Vodafone/AirtelTigo integrations
5. Implement KYC provider (Smile Identity)
6. Set up notification system (Email/SMS/Push)
7. Build delivery & rider management system
8. React Native mobile app UI development

---

## 11. TROUBLESHOOTING

### Database Connection Error

```bash
# Error: Can't reach database server
# Solution:
brew services start postgresql@14  # macOS
sudo systemctl start postgresql     # Linux

# Verify connection
psql -h localhost -U kora_user -d kora_db
```

### Redis Connection Error

```bash
# Error: connect ECONNREFUSED 127.0.0.1:6379
# Solution:
brew services start redis           # macOS
sudo systemctl start redis          # Linux

# Test connection
redis-cli ping  # Should respond: PONG
```

### MTN Authentication Failure

```bash
# Error: 401 Unauthorized
# Debug:
cd apps/backend
npm run script:debug-mtn

# Common issues:
# - Using Collection keys for Disbursement (or vice versa)
# - API User not created in MTN sandbox
# - Verify separate credentials in .env:
cat .env | grep MOMO_MTN
# Should see both COLLECTION_* and DISBURSEMENT_*
```

### Webhook Signature Fails

```bash
# Error: 403 Forbidden
# Solutions:
# 1. Check WEBHOOK_SECRET matches provider
echo $WEBHOOK_SECRET

# 2. For local testing:
# - Use ngrok: ngrok http 3000
# - MTN sandbox rejects localhost callbacks
# - Update callback URL in MTN dashboard (must be HTTPS)
```

### Balance Mismatch

```bash
# Error: Account balance doesn't match ledger
# Debug:
curl -X POST http://localhost:3000/admin/ledger-integrity/reconcile/balances

# Check double-entry balance (should be 0):
psql $DATABASE_URL
SELECT SUM(CASE WHEN "entryType" = 'DEBIT' THEN amount ELSE -amount END)
FROM ledger_entries;
```

### Tests Hanging

```bash
# Error: Tests hang indefinitely
# Solutions:
# 1. Check Redis is running
redis-cli ping

# 2. Verify test timeout in jest-e2e.json:
cat test/jest-e2e.json  # Should have "testTimeout": 60000

# 3. Run individual suites to isolate:
npm run test:e2e -- auth.e2e-spec.ts

# 4. Check Docker services:
sudo docker-compose ps
```

### Phone Number Validation

```
✅ Valid MTN numbers:
   0241234567, 0541234567, 0551234567, 0591234567
   233241234567 (international)

❌ Invalid:
   0201234567 (Vodafone prefix)
   241234567 (missing leading 0)
   +233241234567 (has plus sign)
```

### Environment Variables Not Loading

```bash
# Error: JWT_SECRET is weak or missing
# Solutions:
# 1. Check .env exists in correct location
ls -la apps/backend/.env

# 2. Verify .env syntax (no spaces/quotes)
# Correct:   JWT_SECRET=abc123
# Incorrect: JWT_SECRET = "abc123"

# 3. Restart server after .env changes
npm run start:dev

# 4. Generate strong secrets
node -e "console.log(require('crypto').randomBytes(32).toString('base64'))"
```

### Getting Help

**Check Logs:**
```bash
# Backend (verbose)
npm run start:dev

# Docker
sudo docker-compose logs -f backend

# Increase verbosity in .env
LOG_LEVEL="debug"
```

**Database GUI:**
```bash
npx prisma studio
```

**Diagnostics:**
```bash
npm run script:debug-mtn          # MTN config
npm run script:check-accounts     # Account balances
./scripts/verify-orphaned-payments.sh
```

---

## QUICK START

```bash
# 1. Clone & Install
git clone <repository-url>
cd kora-platform
npm run setup

# 2. Setup Environment
cd apps/backend
cp .env.example .env
# Edit .env with your credentials

# 3. Generate Secrets
./scripts/generate-secrets.sh

# 4. Setup Database
npx prisma migrate dev
npx prisma db seed

# 5. Start Services (Docker)
sudo docker-compose up -d

# 6. Verify
curl http://localhost:3000/health

# 7. Run Tests
./RUN_ALL_TESTS.sh
```

---

## PROJECT STATUS

**Current State:** ✅ Escrow & Chat System Live - Production-Ready
**Test Coverage:** 100% E2E Pass Rate (54+ tests across 5 test suites)
**Documentation:** 27 files (~250KB)
**Database:** 26 models, 1200+ lines, 80+ indexes
**Modules:** 15 NestJS modules (added Chat, Escrow, Fees)
**Dependencies:** 52 backend, 29 mobile

**Ready For:**
- ✅ Beta launch with complete escrow flow
- ✅ Peer-to-peer transactions with chat
- ✅ Security audits
- ✅ Load testing
- ✅ Real-time WebSocket communication

**Newly Completed (v1.4.0):**
- ✅ **Bank-Grade Dispute System:**
  - Multi-vector item fingerprinting (CLIP, color, edge, texture, shape)
  - Category-specific thresholds (Electronics: 90%, Fashion: 80%, Food: 70%)
  - 2-hour AI deliberation period
  - Seller fraud detection (photo forensics)
  - Rider-buyer collusion detection
  - Serial/IMEI verification for electronics
- ✅ Item verification with 3 retry attempts
- ✅ Auto-dispute on verification failure
- ✅ Admin manual resolution with fund movement
- ✅ 4 new unit test suites + E2E coverage (61+ tests)

**Needs:**
- 🚧 Delivery & rider management
- 🚧 Vodafone/AirtelTigo integration
- 🚧 KYC provider integration
- 🚧 Notification system
- 🚧 Mobile app UI

---

## LINKS

- **Documentation:** `docs/PROJECT_STATUS.md` (comprehensive status)
- **API Docs:** http://localhost:3000/api (Swagger)
- **Health Check:** http://localhost:3000/health
- **Database GUI:** `npx prisma studio`
- **MTN Setup Guide:** `docs/mtn-momo-setup.md`

---

## LICENSE

[Add your license here]

---

**Last Updated:** 2025-11-21
**Version:** 1.5.0 (Enhanced Dispute System with Adaptive AI)
**Status:** Beta Launch Ready - Full Test Coverage (75+ tests)

---

## FLOW DIAGRAMS

### Escrow Transaction Flow (with Fees & Notifications)

```
TIME ESTIMATES (typical):
├─ Funding: 30-60s (MoMo USSD prompt)
├─ Photo upload: 1-2 min
├─ Pickup verification: 2-5 min
├─ Delivery + scan: 5-15 min
└─ Total happy path: 10-25 min

┌─────────┐     ┌─────────┐     ┌─────────┐     ┌─────────┐
│  BUYER  │     │ SELLER  │     │  RIDER  │     │ PLATFORM│
└────┬────┘     └────┬────┘     └────┬────┘     └────┬────┘
     │               │               │               │
     │ 1. Create Escrow (100 GHS item)              │
     │──────────────────────────────────────────────>│
     │               │               │               │
     │ 2. Fund Escrow via MoMo       │  [~30-60s]   │
     │──────────────────────────────────────────────>│
     │               │               │      ┌────────┴──────────────┐
     │               │               │      │ FEE CALCULATION       │
     │               │               │      │ Item:       100.00    │
     │               │               │      │ Fee 1.5%:     1.50    │
     │               │               │      │ VAT 15%:      0.23    │
     │               │               │      │ ────────────────────  │
     │               │               │      │ DEBITED:    101.73    │
     │               │               │      │                       │
     │               │               │      │ FEE CAPS APPLIED:     │
     │               │               │      │ • Min fee: 5 GHS      │
     │               │               │      │ • Max fee: 25 GHS     │
     │               │               │      │ (100 GHS = 1.50, OK)  │
     │               │               │      └────────┬──────────────┘
     │               │               │               │
     │               │               │      ┌────────┴────────┐
     │               │               │      │ MoMo Request    │
     │               │               │      │ [RETRY x3 on    │
     │               │               │      │  network fail   │
     │               │               │      │  2s→4s→8s]      │
     │               │               │      └────────┬────────┘
     │               │               │               │
     │◄──────────── WS: ESCROW_FUNDED ──────────────│
     │               │◄──── WS: NEW_ORDER ──────────│
     │               │               │               │
     ├───────────────┴───────────────┴───────────────┤
     │         ON MOMO FAILURE:                      │
     │         ┌─────────────────────────────────┐   │
     │         │ • Insufficient funds → FAILED   │   │
     │         │ • Timeout → RETRY (x3)          │   │
     │         │ • User cancel → CANCELLED       │   │
     │         │ • Network error → RETRY (x3)    │   │
     │         └─────────────────────────────────┘   │
     │◄──────────── WS: FUNDING_FAILED ─────────────│
     ├───────────────┬───────────────┬───────────────┤
     │               │               │               │
     │               │ 3. Seller uploads [~1-2m]    │
     │               │─────────────────────────────>│
     │               │               │      ┌────────┴────────┐
     │               │               │      │ Fraud Check     │
     │               │               │      │ Score > 0.7?    │
     │               │               │      │ YES → BLOCK     │
     │               │               │      └────────┬────────┘
     │               │               │               │
     │               │ 4. Rider pickup [~2-5m]      │
     │               │◄──────────────│               │
     │               │               │──────────────>│
     │               │               │      ┌────────┴────────────────┐
     │               │               │      │ GPS VERIFICATION       │
     │               │               │      │ • Distance < 100m?     │
     │               │               │      │ • Photo timestamp OK?  │
     │               │               │      │                        │
     │               │               │      │ FAIL → Retry (x2) or   │
     │               │               │      │        flag +0.3       │
     │               │               │      │                        │
     │               │               │      │ RIDER PENALTY TRACK:   │
     │               │               │      │ • 3+ flags → WARNING   │
     │               │               │      │ • 5+ flags → SUSPEND   │
     │               │               │      │ • 10+ flags → BAN      │
     │               │               │      └────────┬───────────────┘
     │◄────────── WS: ITEM_PICKED_UP ───────────────│
     │               │               │               │
     │ 5. Delivery & buyer scan [~5-15m]           │
     │◄──────────────────────────────│               │
     │──────────────────────────────────────────────>│
     │               │               │               │
     ├───────────────┴───────────────┴───────────────┤
     │                    OUTCOMES                   │
     ├───────────────┬───────────────────────────────┤
     │               │                               │
     ▼               ▼                               │
┌──────────────┐  ┌──────────────┐                  │
│ 6a. MATCH ✓  │  │ 6b. MISMATCH │                  │
│              │  │              │                  │
│ Seller gets: │  │ → DISPUTE    │                  │
│ 100.00       │  │   (below)    │                  │
│ - 1.50 fee   │  │              │                  │
│ - 0.23 VAT   │  │              │                  │
│ ───────────  │  │              │                  │
│ = 98.27 GHS  │  │              │                  │
└──────┬───────┘  └──────────────┘                  │
       │                                            │
       ▼                                            │
WS: FUNDS_RELEASED (both parties)                   │
WS: BALANCE_UPDATED                                 │
```

### Edge Cases: Lost Item & No-Scan Scenarios

```
┌──────────────────────────────────────────────────────────────┐
│                    EDGE CASE FLOWS                            │
└──────────────────────────────────────────────────────────────┘

LOST ITEM (rider reports)              BUYER REFUSES TO SCAN
─────────────────────────              ─────────────────────
Rider: "Item lost/stolen"              Delivered but no scan
       │                                      │
       ▼                                      ▼
┌─────────────────┐                   ┌─────────────────┐
│ Freeze escrow   │                   │ 24-HOUR TIMER   │
│ Notify all      │                   │ starts          │
└────────┬────────┘                   └────────┬────────┘
         │                                     │
         ▼                                     ▼
┌─────────────────┐                   ┌─────────────────┐
│ Required:       │                   │ Reminders sent: │
│ • Police report │                   │ • 6h: WS notify │
│ • Rider GPS log │                   │ • 12h: SMS      │
│ • Last photo    │                   │ • 20h: Call     │
└────────┬────────┘                   └────────┬────────┘
         │                                     │
         ▼                                     │ No response
┌─────────────────┐                            ▼
│ AGENT REVIEW    │                   ┌─────────────────┐
│ (mandatory)     │                   │ AUTO-RELEASE    │
└────────┬────────┘                   │ to seller after │
         │                            │ 24h (item deemed│
    ┌────┴────┐                       │ accepted)       │
    ▼         ▼                       └────────┬────────┘
┌───────┐ ┌───────┐                            │
│Rider  │ │Seller │                            ▼
│liable │ │liable │                   WS: AUTO_RELEASE
│       │ │       │                   "Buyer accepted by
│Buyer  │ │Buyer  │                    inaction"
│refund │ │refund │
└───────┘ └───────┘

ITEM DAMAGED IN TRANSIT                SELLER NO-SHOW
───────────────────────                ──────────────
Buyer: "Item arrived damaged"          Rider waits, seller absent
       │                                      │
       ▼                                      ▼
┌─────────────────┐                   ┌─────────────────┐
│ Upload damage   │                   │ 30-MIN TIMER    │
│ photos          │                   │ at pickup point │
└────────┬────────┘                   └────────┬────────┘
         │                                     │
         ▼                                     ▼
┌─────────────────┐                   ┌─────────────────┐
│ AI damage       │                   │ Rider uploads   │
│ assessment      │                   │ GPS proof of    │
│ (% calculation) │                   │ waiting         │
└────────┬────────┘                   └────────┬────────┘
         │                                     │
         ▼                                     ▼
  PARTIAL RELEASE                     ┌─────────────────┐
  (see dispute flow)                  │ CANCEL + REFUND │
                                      │ Buyer: 100%     │
                                      │ Seller: warning │
                                      └─────────────────┘
```

### Dispute Resolution Flow (with Partial Release & Escalation)

```
TIME ESTIMATES:
├─ Evidence collection: Instant (automated)
├─ Deliberation: 2 hours (fixed, psychological trust)
├─ AI decision: < 5 seconds
├─ Agent review (if escalated): 2-24 hours
└─ Total: 2h (auto) to 26h (escalated)

┌──────────────────────────────────────────────────────────────┐
│                    DISPUTE INITIATED                          │
│  WS Events: DISPUTE_CREATED → Buyer, Seller, Admin           │
└──────────────────────────────┬───────────────────────────────┘
                               │
                               ▼
┌──────────────────────────────────────────────────────────────┐
│              EVIDENCE COLLECTION (Automatic) [instant]        │
│  • Item fingerprints (seller vs buyer photos)                │
│  • GPS verification data + rider tracking                    │
│  • Chat history & transaction timeline                       │
└──────────────────────────────┬───────────────────────────────┘
                               │
                               ▼
┌──────────────────────────────────────────────────────────────┐
│              2-HOUR DELIBERATION PERIOD [fixed]               │
│  WS: DISPUTE_PROCESSING → "AI is reviewing your case"        │
└──────────────────────────────┬───────────────────────────────┘
                               │
                               ▼
┌──────────────────────────────────────────────────────────────┐
│  ⚠️  HIGH-VALUE ESCALATION CHECK (PRIORITY)                   │
├──────────────────────────────────────────────────────────────┤
│  IF item > 500 GHS AND confidence < 0.7 → ESCALATE           │
│  IF item > 1000 GHS → ALWAYS ESCALATE (senior ops alert)     │
│  IF contradictory evidence → ESCALATE                        │
│  IF repeat offender → ESCALATE + FLAG USER                   │
│                                                               │
│  WS: ESCALATED_TO_AGENT → All parties                        │
└──────────────────────────────┬───────────────────────────────┘
                               │
          ┌────────────────────┴────────────────────┐
          │ (if escalated)                          │ (if not)
          ▼                                         ▼
┌──────────────────────────────────┐    ┌──────────────────────┐
│     AGENT MANUAL OVERRIDE        │    │   AI DECISION TREE   │
├──────────────────────────────────┤    ├──────────────────────┤
│                                  │    │ 1. Seller Fraud >0.7 │
│  AGENT DASHBOARD:                │    │    → BUYER REFUND    │
│  ┌────────────────────────────┐  │    │                      │
│  │ Dispute #12345             │  │    │ 2. Collusion >0.8    │
│  │ Value: 1,200 GHS           │  │    │    → SELLER KEEPS    │
│  │ AI Confidence: 0.45        │  │    │                      │
│  │ ─────────────────────────  │  │    │ 3. Serial mismatch   │
│  │ Evidence:                  │  │    │    → SELLER KEEPS    │
│  │ • Seller photos (3)    [↗] │  │    │                      │
│  │ • Buyer photos (2)     [↗] │  │    │ 4. Fingerprint:      │
│  │ • Chat log            [↗]  │  │    │    • Good → SELLER   │
│  │ • GPS trail           [↗]  │  │    │    • Bad → BUYER     │
│  │ • Fingerprint report  [↗]  │  │    │    • Mid → PARTIAL   │
│  │ ─────────────────────────  │  │    └──────────┬───────────┘
│  │ AI Recommendation:         │  │               │
│  │ "Partial 60/40 buyer"      │  │               │
│  │ ─────────────────────────  │  │               │
│  │ [ACCEPT AI] [OVERRIDE]     │  │               │
│  │                            │  │               │
│  │ Manual Decision:           │  │               │
│  │ ○ Full refund to buyer     │  │               │
│  │ ○ Full release to seller   │  │               │
│  │ ● Partial: [__60__]% buyer │  │               │
│  │                            │  │               │
│  │ Reason (required):         │  │               │
│  │ [_____________________]    │  │               │
│  │                            │  │               │
│  │ [SUBMIT DECISION]          │  │               │
│  └────────────────────────────┘  │               │
│                                  │               │
│  SLA: 24h response required      │               │
│  Escalate to senior if > 12h     │               │
└──────────────────┬───────────────┘               │
                   │                               │
                   └───────────────┬───────────────┘
                                   │
       ┌───────────────────────────┼───────────────────────┐
       ▼                           ▼                       ▼
┌─────────────┐        ┌───────────────────────┐    ┌─────────────┐
│BUYER REFUND │        │   PARTIAL RELEASE     │    │SELLER KEEPS │
│             │        │                       │    │             │
│100 GHS back │        │ MINOR (< 20% damage): │    │Seller gets: │
│(fees return)│        │ Buyer: 10-20 GHS      │    │98.27 GHS    │
│             │        │ Seller: 78-88 GHS     │    │(net of fees)│
│             │        │                       │    │             │
│             │        │ MODERATE (20-50%):    │    │             │
│             │        │ Buyer: 30-50 GHS      │    │             │
│             │        │ Seller: 49-69 GHS     │    │             │
│             │        │                       │    │             │
│             │        │ SEVERE (> 50%):       │    │             │
│             │        │ Buyer: 70-100 GHS     │    │             │
│             │        │ Seller: 0-29 GHS      │    │             │
└──────┬──────┘        └───────────┬───────────┘    └──────┬──────┘
       │                           │                       │
       └───────────────────────────┼───────────────────────┘
                                   ▼
┌──────────────────────────────────────────────────────────────┐
│                   RESOLUTION NOTIFICATIONS                    │
│  WS: DISPUTE_RESOLVED → Both parties (with amounts)          │
│  WS: BALANCE_UPDATED → Affected wallets                      │
│  WS: CHAT_MESSAGE → System notification in escrow chat       │
│  WS: FEEDBACK_REQUEST → Post-resolution survey               │
└──────────────────────────────────────────────────────────────┘
```

### Rider Incentives & Penalty System

```
┌──────────────────────────────────────────────────────────────┐
│                 RIDER REPUTATION SYSTEM                       │
└──────────────────────────────────────────────────────────────┘

FLAG ACCUMULATION                    PENALTY TIERS
─────────────────                    ─────────────
Each violation adds
to rider's score:                    FLAGS   STATUS        ACTION
                                     ─────   ──────        ──────
┌─────────────────┐                  0-2     GOOD          Full access
│ GPS mismatch    │ +0.3             3-4     WARNING       WS: RIDER_WARNING
│ Photo timestamp │ +0.3                                   "Improve accuracy"
│ Buyer complaint │ +0.2             5-7     PROBATION     Reduced assignments
│ Delivery delay  │ +0.1                                   Manual review queue
│ No-show pickup  │ +0.4             8-9     SUSPENDED     7-day suspension
│ Evidence tamper │ +0.5                                   Retraining required
└─────────────────┘                  10+     BANNED        Permanent removal
                                                           Account flagged
SCORE DECAY:
• -0.1 per successful delivery       INCENTIVES (positive flags):
• -0.2 per month clean record        • 50+ clean deliveries → PRIORITY rider
• Reset to 0 after 6mo clean         • 100+ → Higher payout tier
                                     • 500+ → "Trusted" badge (skip some checks)

REAL-TIME TRACKING:
┌────────────────────────────────────────────────────────────┐
│  Rider: John A.          ID: RDR-4521                      │
│  ──────────────────────────────────────────────────────── │
│  Current Score: 2.1 / 10.0                    [WARNING]   │
│  Status: ACTIVE                                            │
│  ──────────────────────────────────────────────────────── │
│  Recent Flags:                                             │
│  • 2024-01-15: GPS mismatch at delivery (+0.3)            │
│  • 2024-01-10: Photo timestamp >5min (+0.3)               │
│  ──────────────────────────────────────────────────────── │
│  Clean Deliveries: 47                                      │
│  Next tier: 3 more clean for score decay                  │
└────────────────────────────────────────────────────────────┘
```

### Error States & Retry Logic

```
┌──────────────────────────────────────────────────────────────┐
│                    ERROR HANDLING FLOWS                       │
└──────────────────────────────────────────────────────────────┘

MOMO FUNDING FAILURE                    GPS SCAN FAILURE
────────────────────                    ────────────────
User initiates pay                      Rider/Buyer scan
       │                                       │
       ▼                                       ▼
┌─────────────┐                         ┌─────────────┐
│ MoMo API    │                         │ GPS Check   │
└──────┬──────┘                         └──────┬──────┘
       │                                       │
       ▼                                       ▼
  ┌─────────┐                            Distance > 100m?
  │ Failed? │                                  │
  └────┬────┘                           YES    │    NO
       │ YES                             │     │     │
       ▼                                 ▼     │     ▼
┌─────────────────┐              ┌─────────────┐    ✓ OK
│ ERROR TYPE:     │              │ Retry (x2)  │
├─────────────────┤              │ "Move closer│
│• INSUFFICIENT   │              │  & rescan"  │
│  → WS: FAILED   │              └──────┬──────┘
│  "Low balance"  │                     │
│                 │              Still fails?
│• TIMEOUT        │                     │ YES
│  → Retry x3     │                     ▼
│  (2s, 4s, 8s)   │              ┌─────────────┐
│                 │              │ FLAG USER   │
│• USER_CANCEL    │              │ Collusion   │
│  → WS: CANCEL   │              │ score +0.3  │
│                 │              └──────┬──────┘
│• NETWORK_ERROR  │                     │
│  → Retry x3     │                     ▼
└────────┬────────┘              WS: VERIFICATION_FLAGGED
         │
    All retries fail?
         │ YES
         ▼
WS: FUNDING_FAILED
"Please try again later"


PHOTO TIMESTAMP FAILURE
───────────────────────
Photo uploaded
       │
       ▼
┌─────────────┐
│ EXIF Check  │
│ Within 5min?│
└──────┬──────┘
       │ NO
       ▼
┌─────────────────┐
│ Device time OK? │
└────────┬────────┘
    │         │
  Sync      Tamper
  issue    suspected
    │         │
    ▼         ▼
WS: WARN   WS: UPLOAD_REJECTED
(allow)    Fraud score +0.3
```

### Item Verification Flow

```
SELLER UPLOAD                      BUYER SCAN
     │                                  │
     ▼                                  ▼
┌─────────────┐                  ┌─────────────┐
│ Photo(s)    │                  │ Photo(s)    │
└──────┬──────┘                  └──────┬──────┘
       │                                │
       ▼                                ▼
┌─────────────────────────────────────────────────┐
│            FINGERPRINT GENERATION               │
├─────────────────────────────────────────────────┤
│  • CLIP Embedding (512-dim AI vector)          │
│  • Color Signature (64-bin histogram)          │
│  • Edge Map (Canny detection)                  │
│  • Texture Signature (Gabor filters)           │
│  • Shape Map (Contour analysis)                │
│  • Serial/IMEI Hash (if electronics)           │
└─────────────────────────────────────────────────┘
       │                                │
       ▼                                ▼
┌─────────────┐                  ┌─────────────┐
│ BASELINE    │◄────COMPARE─────►│ ATTEMPT     │
│ FINGERPRINT │                  │ FINGERPRINT │
└─────────────┘                  └─────────────┘
                    │
                    ▼
┌─────────────────────────────────────────────────┐
│          WEIGHTED SIMILARITY SCORE              │
│                                                 │
│  Electronics: Serial(40%) + CLIP(20%) + ...    │
│  Fashion: Texture(25%) + CLIP(25%) + ...       │
│                                                 │
│  Adjustments applied:                          │
│  • Budget phone camera: -5%                    │
│  • Night photos: -5%                           │
│  • Market location: -3%                        │
└──────────────────────┬──────────────────────────┘
                       │
         ┌─────────────┼─────────────┐
         ▼             ▼             ▼
    ┌─────────┐   ┌─────────┐   ┌─────────┐
    │  MATCH  │   │ WARNING │   │  FAIL   │
    │  > 85%  │   │ 60-85%  │   │  < 60%  │
    └─────────┘   └─────────┘   └─────────┘
```
