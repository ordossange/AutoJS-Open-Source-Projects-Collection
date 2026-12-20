# Kora Platform Backend Documentation

## Overview

Kora Platform is a production-ready fintech escrow solution built with NestJS, providing secure peer-to-peer transactions in Ghana and Africa. The backend implements enterprise-grade accounting, cryptographic ledger integrity, real-time communication, and comprehensive dispute resolution.

## Technology Stack

### Core Framework
- **NestJS v11.0.1** - Node.js framework with TypeScript
- **Node.js 18+** - Runtime environment
- **TypeScript 5.7.3** - Type-safe JavaScript

### Database & ORM
- **PostgreSQL 14+** - Primary database
- **Prisma v6.19.0** - ORM with type-safe queries
- **Redis 7+** - Caching and session storage

### Security & Authentication
- **JWT** - Access and refresh tokens
- **Argon2** - Password hashing
- **HMAC** - Webhook signature verification
- **Helmet** - Security headers
- **Rate Limiting** - Throttler guard (25-200 req/min)

### Real-time Communication
- **Socket.IO v4.8.1** - WebSocket server for chat
- **AES-256-GCM** - Message encryption

### Payment Processing
- **MTN Mobile Money** - Collections and disbursements
- **Webhook Processing** - Event-driven payment updates

### Infrastructure
- **Docker & Docker Compose** - Containerization
- **Nginx** - Reverse proxy and load balancing
- **AWS** - Production deployment (RDS, ElastiCache, S3)

## Project Structure

```
apps/backend/
├── prisma/
│   ├── schema.prisma          # Database schema (1728 lines, 24 models)
│   ├── migrations/            # Database migrations
│   └── seed.ts                # Database seeding
├── src/
│   ├── accounting/            # Double-entry accounting & ledger integrity
│   ├── admin/                 # Admin operations
│   ├── auth/                  # Authentication & user management
│   ├── audit/                 # Audit logging
│   ├── chat/                  # Real-time chat system
│   ├── common/                # Shared utilities, guards, interceptors
│   ├── config/                # Environment configuration
│   ├── delivery/              # Delivery & rider management
│   ├── dispute/               # AI-powered dispute resolution
│   ├── escrow/                # Escrow operations
│   ├── fees/                  # Dynamic fee calculation
│   ├── gps-tracking/          # GPS verification
│   ├── health/                # Health checks
│   ├── monitoring/            # System monitoring
│   ├── notification/          # Notification system
│   ├── payment/               # Payment processing
│   ├── prisma/                # Database service
│   ├── qr-code/               # QR code generation
│   ├── reconciliation/        # Daily reconciliation
│   ├── report/                # Reporting system
│   ├── rider/                 # Rider management
│   ├── upload/                # File upload handling
│   ├── webhooks/              # Webhook processing
│   └── withdrawal/            # Withdrawal processing
├── test/                      # E2E and unit tests
├── scripts/                   # Utility scripts
└── Dockerfile                 # Container configuration
```

## Database Schema

### Core Models

#### User Management
```prisma
model User {
  id                  String           @id @default(uuid())
  email               String?          @unique
  phone               String           @unique
  firstName           String?
  lastName            String?
  legalName           String?
  nameVerified        Boolean          @default(false)
  password            String?
  biometricEnabled    Boolean          @default(false)
  role                UserRole         @default(BUYER)
  status              UserStatus       @default(PENDING_VERIFICATION)
  emailVerified       Boolean          @default(false)
  phoneVerified       Boolean          @default(false)
  twoFactorEnabled    Boolean          @default(false)
  kycStatus           KYCStatus        @default(NOT_STARTED)
  riskLevel           RiskLevel        @default(LOW)
  currency            String           @default("GHS")
  lastLoginAt         DateTime?
  failedLoginAttempts Int              @default(0)
  pinHash             String?
  pinSetAt            DateTime?
  failedPinAttempts   Int              @default(0)
  isOnline            Boolean          @default(false)
  lastSeen            DateTime?

  // Relations
  accounts, sessions, devices, transactions, escrows, etc.
}
```

#### Accounting System
```prisma
model Account {
  id               String        @id @default(uuid())
  code             String        @unique
  name             String
  type             AccountType   // ASSET | LIABILITY | REVENUE | EXPENSE | EQUITY
  balance          Decimal       @default(0) @db.Decimal(18, 2)
  availableBalance Decimal       @default(0) @db.Decimal(18, 2)
  heldBalance      Decimal       @default(0) @db.Decimal(18, 2)
  isFrozen         Boolean       @default(false)
  userId           String?
  escrowId         String?       @unique

  debitEntries     LedgerEntry[] @relation("DebitAccount")
  creditEntries    LedgerEntry[] @relation("CreditAccount")
}

model LedgerEntry {
  id              String      @id @default(uuid())
  transactionId   String
  accountId       String
  contraAccountId String?
  entryType       EntryType   // DEBIT | CREDIT
  amount          Decimal     @db.Decimal(18, 2)
  balanceAfter    Decimal     @db.Decimal(18, 2)
  description     String
  hash            String?
  sequence        Int         @default(0)
  signature       String?
  operator        String      @default("SYSTEM")
  timestamp       DateTime    @default(now())

  account         Account     @relation("DebitAccount", fields: [accountId], references: [id])
  contraAccount   Account?    @relation("CreditAccount", fields: [contraAccountId], references: [id])
  transaction     Transaction @relation(fields: [transactionId], references: [id], onDelete: Cascade)
}
```

#### Direct Escrow System (Not Wallet-Based)
```prisma
model Escrow {
  id               String            @id @default(uuid())
  reference        String            @unique
  buyerId          String
  sellerId         String
  riderId          String?
  amount           Decimal           @db.Decimal(18, 2)
  currency         String            @default("GHS")
  fee              Decimal           @db.Decimal(18, 2)
  status           EscrowStatus      @default(PENDING)
  itemDescription  String
  itemCategory     String?
  fundedAt         DateTime?
  shippedAt        DateTime?
  deliveredAt      DateTime?
  completedAt      DateTime?
  autoReleaseAt    DateTime?
  expiresAt        DateTime?
  shipmentDeadline DateTime?
  autoRefunded     Boolean           @default(false)

  buyer            User              @relation("BuyerEscrows", fields: [buyerId], references: [id])
  seller           User              @relation("SellerEscrows", fields: [sellerId], references: [id])
  rider            User?             @relation("EscrowRider", fields: [riderId], references: [id])
  holdAccount      Account?          // Dedicated escrow hold account
  transactions     Transaction[]     // Direct escrow transactions
  trip             Trip?
  chat             Chat?
  dispute          Dispute?
  itemVerification ItemVerification?
}
```

**Direct Escrow Model:**
- Funds go directly from buyer's payment method to dedicated escrow account
- No intermediate user wallet storage
- Enhanced security with segregated escrow accounts
- Immediate fund availability for release upon completion

#### Chat System
```prisma
model Chat {
  id            String    @id @default(cuid())
  participants  String[]
  escrowId      String?   @unique
  lastMessageAt DateTime?
  createdAt     DateTime  @default(now())
  updatedAt     DateTime  @updatedAt

  escrow        Escrow?   @relation(fields: [escrowId], references: [id])
  messages      Message[]
}

model Message {
  id        String      @id @default(cuid())
  chatId    String
  senderId  String?
  content   String
  type      MessageType // USER | SYSTEM | PAYMENT_REQUEST | ESCROW_EVENT
  metadata  Json?
  isRead    Boolean     @default(false)
  readAt    DateTime?
  createdAt DateTime    @default(now())

  chat      Chat        @relation(fields: [chatId], references: [id], onDelete: Cascade)
}
```

#### Dispute Resolution
```prisma
model AdvancedDispute {
  id                     String             @id @default(uuid())
  escrowId               String             @unique
  tier                   DisputeTier        @default(AUTO)
  status                 String             @default("PENDING")
  raisedBy               String
  respondent             String
  raisedByRole           String
  category               DisputeCategory?
  reason                 String?
  evidenceDeadline       DateTime?
  deliberationStarted    DateTime?
  deliberationEnds       DateTime?
  aiDecision             DisputeResolution?
  finalDecision          DisputeResolution?
  aiConfidence           Float?
  buyerEvidence          String[]
  sellerEvidence         String[]
  autoRaised             Boolean            @default(false)
  aiDeliberated          Boolean            @default(false)
  resolvedAt             DateTime?
  resolvedBy             String?
  disputeFee             Decimal            @default(0) @db.Decimal(18, 2)
  refundAmount           Decimal            @default(0) @db.Decimal(18, 2)

  escrow                 Escrow             @relation(fields: [escrowId], references: [id])
  evidences              DisputeEvidence[]
  learning               DisputeLearning[]
  verification           ItemVerification?
}
```

### System Accounts
- `FLOAT_MTN` (ASSET) - MTN MoMo float balance
- `FLOAT_VODAFONE` (ASSET) - Vodafone float balance
- `FLOAT_AIRTELTIGO` (ASSET) - AirtelTigo float balance
- `BANK_CASH` (ASSET) - Bank cash reserves
- `REVENUE_ESCROW_FEES` (REVENUE) - Platform fee revenue
- `EXPENSE_GATEWAY_FEES` (EXPENSE) - Payment gateway costs
- `LIABILITY_PENDING_WITHDRAWALS` (LIABILITY) - Pending withdrawal holds

## Core Modules

### Authentication Module (`src/auth/`)

**Features:**
- JWT-based authentication with refresh tokens
- OTP verification for signup/login
- Biometric authentication support
- PIN management with rate limiting
- Device fingerprinting and session management
- Account lockout after failed attempts

**Key Services:**
- `AuthService` - Core authentication logic
- `OtpService` - SMS OTP handling via Africa's Talking/Twilio
- `PinService` - PIN operations with strength validation
- `MtnNameService` - Legal name verification via MTN API

**Endpoints:**
```
POST /auth/signup              - Register new user
POST /auth/login               - Login with phone/email
POST /auth/refresh             - Refresh access token
POST /auth/logout              - Logout and revoke tokens
POST /auth/send-signup-otp     - Send signup OTP
POST /auth/verify-signup-otp   - Verify signup OTP
POST /auth/confirm-name        - Confirm legal name
POST /auth/set-pin             - Set user PIN
POST /auth/verify-pin          - Verify PIN
POST /auth/change-pin          - Change PIN
```

### Direct Escrow Module (`src/escrow/`)

**Direct Escrow Model (Not Wallet-Based):**
- Funds flow directly from buyer's payment method to dedicated escrow account
- No user wallet storage - enhanced security and fraud prevention
- Segregated escrow accounts prevent commingling of funds
- Immediate availability for release upon successful transaction completion

**Features:**
- Complete escrow lifecycle management
- Payment request creation and acceptance
- Direct escrow funding with fee calculation
- Automatic release after delivery verification
- Refund processing for cancellations
- Timer-based auto-release (30 days)
- Integration with chat and dispute systems

**Key Services:**
- `EscrowService` - Main escrow operations
- `PaymentRequestService` - Payment request handling
- `EscrowTimerService` - Auto-release timers
- `EscrowCronService` - Scheduled escrow processing

**Endpoints:**
```
POST /escrow/payment-request    - Create payment request
POST /escrow/fund              - Fund escrow with PIN
POST /escrow/release           - Release funds to seller
POST /escrow/refund            - Refund escrow (admin)
GET  /escrow/:id               - Get escrow details
GET  /escrow                   - Get user escrows
POST /escrow/mark-shipped      - Mark as shipped
POST /escrow/mark-delivered    - Mark as delivered
POST /escrow/cancel            - Cancel escrow
```

### Chat Module (`src/chat/`)

**Features:**
- Real-time messaging via Socket.IO
- AES-256-GCM message encryption
- System messages for escrow events
- Chat room management
- Message persistence and retrieval

**WebSocket Events:**
```
joinChat     - Join chat room
leaveChat    - Leave chat room
sendMessage  - Send encrypted message
message      - Receive new message
systemMessage - Receive system notification
```

### Accounting Module (`src/accounting/`)

**Features:**
- Double-entry bookkeeping
- Immutable ledger with SHA-256 hash chains
- Balance reconciliation
- Account integrity verification
- Automated integrity checks (hourly cron)
- Ledger state anchoring

**Key Services:**
- `AccountingService` - Ledger operations
- `LedgerIntegrityService` - Integrity verification
- `AuditSignatureService` - Cryptographic signatures

**Endpoints:**
```
GET  /admin/ledger-integrity/status              - Integrity status
POST /admin/ledger-integrity/verify/account/:id  - Verify account
POST /admin/ledger-integrity/verify/all          - Full verification
POST /admin/ledger-integrity/reconcile/balances  - Reconcile balances
```

### Payment Module (`src/payment/`)

**Features:**
- MTN Mobile Money integration
- Webhook processing with HMAC verification
- Payment status tracking
- Retry logic for failed payments
- Idempotency support

**Providers:**
- `MtnProvider` - MTN MoMo collections and disbursements
- Scaffolding for Vodafone and AirtelTigo

**Endpoints:**
```
POST /payments/deposit         - Initiate deposit
GET  /payments/:id/status     - Check payment status
```

### Dispute Module (`src/dispute/`)

**Features:**
- AI-powered dispute resolution
- Multi-vector item fingerprinting (CLIP, color, edge, texture, shape)
- Category-specific matching thresholds
- 2-hour deliberation period
- Seller fraud detection
- Rider-buyer collusion detection
- Manual admin resolution

**Key Components:**
- Item verification with 3 retry attempts
- Auto-dispute on verification failure
- Partial release for damaged items
- Feedback loop for resolution quality

**Endpoints:**
```
POST /disputes                 - Raise dispute
GET  /disputes/:id             - Get dispute details
POST /disputes/:id/evidence    - Submit evidence
POST /disputes/:id/resolve     - Admin resolve
GET  /disputes/pending         - List pending disputes
```

### Rider & Delivery Module (`src/rider/`, `src/delivery/`)

**Features:**
- Rider registration and verification
- GPS tracking and verification
- Proof of delivery (photos, signatures)
- Rider reputation system with penalties
- Delivery assignment and tracking

**Key Models:**
- `Rider` - Rider profile and status
- `Trip` - Delivery trip management
- `RiderDocument` - Verification documents
- `RiderLocationPing` - GPS tracking

### Webhook Module (`src/webhooks/`)

**Features:**
- HMAC signature verification
- Event processing and logging
- Retry logic for failed deliveries
- Idempotency handling

**Supported Providers:**
- MTN Mobile Money
- Vodafone (scaffolded)
- AirtelTigo (scaffolded)

## API Reference

### Authentication

#### POST /auth/signup
Register a new user with phone verification.

**Request:**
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

**Response:**
```json
{
  "message": "OTP sent to phone",
  "userId": "uuid"
}
```

#### POST /auth/login
Login with phone and password.

**Request:**
```json
{
  "phone": "233241234567",
  "password": "SecurePass123!",
  "deviceFingerprint": "unique-hash"
}
```

**Response:**
```json
{
  "accessToken": "jwt-token",
  "refreshToken": "refresh-jwt",
  "user": { ... },
  "expiresIn": 900
}
```

### Escrow Operations

#### POST /escrow/payment-request
Create a payment request in chat.

**Request:**
```json
{
  "chatId": "chat-uuid",
  "amount": 100.00,
  "description": "Brand new phone",
  "itemCategory": "Electronics"
}
```

**Response:**
```json
{
  "escrowId": "escrow-uuid",
  "reference": "ESC-20241218-001",
  "status": "PENDING",
  "expiresAt": "2024-12-25T00:00:00Z"
}
```

#### POST /escrow/fund
Fund escrow with PIN verification.

**Request:**
```json
{
  "escrowId": "escrow-uuid",
  "pin": "1234"
}
```

**Response:**
```json
{
  "message": "Escrow funded successfully",
  "transactionId": "txn-uuid",
  "fee": 1.50,
  "totalDebited": 101.50
}
```

### Chat System

#### WebSocket Connection
Connect to `/chat` namespace with JWT token.

**Events:**
```javascript
// Join chat
socket.emit('joinChat', { chatId: 'chat-uuid' });

// Send message
socket.emit('sendMessage', {
  chatId: 'chat-uuid',
  content: 'Hello!',
  type: 'USER'
});

// Receive messages
socket.on('message', (message) => {
  console.log(message);
});
```

## Security Features

### Authentication & Authorization
- JWT tokens with 15-minute expiration
- Refresh tokens with 7-day expiration
- Device fingerprinting for session security
- Rate limiting (25-200 requests/minute)
- Account lockout after 5 failed login attempts
- PIN verification for sensitive operations

### Data Protection
- Argon2 password hashing
- AES-256-GCM message encryption
- HMAC webhook signature verification
- Helmet security headers
- Input validation with class-validator
- SQL injection prevention via Prisma

### Ledger Integrity
- Immutable ledger entries (PostgreSQL triggers prevent updates/deletes)
- SHA-256 hash chains for tamper detection
- Cryptographic signatures on entries
- Automated integrity checks every hour
- Balance reconciliation procedures

### Payment Security
- Idempotency keys prevent duplicate transactions
- Webhook signature verification
- Payment status validation
- Timeout handling for pending payments
- Fraud detection and risk assessment

## Testing

### Test Structure
```
test/
├── e2e/
│   ├── complete-platform.e2e-spec.ts  # 54 tests - ALL features
│   ├── auth.e2e-spec.ts              # 7 tests
│   ├── ledger-integrity.e2e-spec.ts  # 23 tests
│   ├── accounting-baseline.e2e-spec.ts
│   └── current-ledger.e2e-spec.ts
├── run-complete-e2e-test.sh          # Full test runner
└── jest-e2e.json                     # E2E configuration
```

### Test Coverage
- **Complete Platform Test**: 54/54 passing (100% pass rate)
- **Ledger Integrity**: 23/23 passing
- **Authentication**: 7/7 passing
- **Overall**: 61+ tests with 100% success rate

### Running Tests
```bash
# Full platform test
npm run test:e2e -- complete-platform.e2e-spec.ts

# Individual suites
npm run test:e2e -- auth.e2e-spec.ts
npm run test:e2e -- ledger-integrity.e2e-spec.ts

# With Docker
./test/run-complete-e2e-test.sh
```

## Deployment

### Docker Setup
```yaml
# docker-compose.yml
version: '3.8'
services:
  postgres:
    image: postgres:14
    environment:
      POSTGRES_DB: kora_db
      POSTGRES_USER: kora_user
      POSTGRES_PASSWORD: kora_dev_password

  redis:
    image: redis:7-alpine

  backend:
    build: ./apps/backend
    ports:
      - "3000:3000"
    depends_on:
      - postgres
      - redis
```

### Environment Variables
```bash
# Database
DATABASE_URL="postgresql://kora_user:kora_dev_password@localhost:5432/kora_db?schema=public"

# JWT
JWT_SECRET="64-char-random-string"
JWT_REFRESH_SECRET="another-64-char-string"

# Redis
REDIS_HOST="localhost"
REDIS_PORT=6379

# MTN MoMo
MOMO_MTN_COLLECTION_PRIMARY_KEY="your-key"
MOMO_MTN_DISBURSEMENT_PRIMARY_KEY="your-key"

# Webhooks
WEBHOOK_SECRET="64-char-random-string"
```

### Production Checklist
- [ ] Environment variables configured
- [ ] SSL certificates installed
- [ ] Database migrations run
- [ ] Redis configured
- [ ] MTN MoMo credentials set
- [ ] Webhook URLs configured
- [ ] Health checks passing
- [ ] Load balancer configured
- [ ] Monitoring tools set up

## Monitoring & Maintenance

### Health Checks
```bash
# Full health check
GET /health

# Liveness probe
GET /health/liveness

# Readiness probe
GET /health/readiness
```

### Cron Jobs
- **Ledger Integrity Check**: Every hour
- **Escrow Auto-Release**: Daily at midnight
- **Reconciliation**: Daily at 2 AM
- **Failed Payment Retry**: Every 15 minutes

### Logging
- Structured logging with Winston
- Error tracking with Sentry
- Performance monitoring with DataDog
- Audit logs for all sensitive operations

### Backup Strategy
- Daily database backups
- Ledger integrity snapshots
- Encrypted offsite storage
- 30-day retention policy

## API Versioning & Evolution

### Versioning Strategy
- URI versioning: `/v1/auth/login`
- Backward compatibility maintained
- Deprecation warnings in headers
- Migration guides provided

### Breaking Changes
- Major version bumps for breaking changes
- Advance notice (3 months) for deprecations
- Migration assistance provided

## Troubleshooting

### Common Issues

#### Database Connection Failed
```bash
# Check PostgreSQL status
sudo systemctl status postgresql

# Test connection
psql -h localhost -U kora_user -d kora_db

# Reset database
npx prisma migrate reset
```

#### Redis Connection Error
```bash
# Check Redis status
redis-cli ping

# Restart Redis
sudo systemctl restart redis
```

#### MTN MoMo Authentication Failed
- Verify API keys are correct
- Check separate keys for Collections vs Disbursements
- Ensure sandbox vs production URLs
- Check API user creation in MTN dashboard

#### Webhook Signatures Invalid
- Verify `WEBHOOK_SECRET` matches provider
- Check raw body preservation in middleware
- Validate HMAC calculation

#### Ledger Balance Mismatch
```sql
-- Check double-entry balance (should be 0)
SELECT SUM(CASE WHEN "entryType" = 'DEBIT' THEN amount ELSE -amount END)
FROM ledger_entries;
```

### Performance Optimization
- Database query optimization with indexes
- Redis caching for frequently accessed data
- Rate limiting to prevent abuse
- Connection pooling for database
- Background job processing with BullMQ

## Future Enhancements

### Planned Features
- Vodafone Cash integration
- AirtelTigo Money integration
- Card payments (Paystack/Flutterwave)
- React Native mobile app completion
- KYC provider integration (Smile Identity)
- Email/SMS notification system
- Advanced analytics dashboard
- Multi-currency support
- API rate limiting per user
- Advanced fraud detection
- Regulatory compliance reporting

### Scalability Improvements
- Read replicas for database
- Sharding strategy for ledger
- CDN for static assets
- Microservices architecture consideration
- Event-driven architecture expansion

---

**Last Updated:** December 18, 2025
**Version:** 1.5.0
**Status:** Production Ready