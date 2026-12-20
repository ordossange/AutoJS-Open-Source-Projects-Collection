# PIN Management Migration Instructions

## Overview
This migration adds PIN authentication fields to the User table, enabling secure transaction verification for escrow operations.

## Files Modified
- `src/auth/pin.service.ts` - PIN management service with Argon2 hashing
- `src/auth/auth.controller.ts` - Added 4 PIN endpoints
- `src/auth/dto/set-pin.dto.ts` - New DTO for setting PIN
- `src/auth/dto/change-pin.dto.ts` - New DTO for changing PIN
- `src/auth/dto/verify-pin.dto.ts` - New DTO for verifying PIN
- `src/escrow/escrow.service.ts` - Updated to use PinService for verification
- `prisma/schema.prisma` - Added PIN fields to User model
- `test/stress/helpers/stress-test.helper.ts` - Fixed signup response destructuring

## Database Migration Required

### Option 1: Using Prisma (Recommended)
If Prisma engines are accessible:
```bash
cd apps/backend
npx prisma migrate deploy
```

### Option 2: Manual SQL Migration
If Prisma is not available or blocked, run the SQL file directly:

```bash
# Using psql command line
psql -h localhost -U kora_user -d kora_db -f add_pin_fields.sql

# Or connect to your database and run:
cd apps/backend
cat add_pin_fields.sql | psql -h <your_host> -U <your_user> -d <your_database>
```

### Option 3: Using Docker Compose
If using the docker-compose setup:

```bash
# Start the database
docker-compose up -d postgres

# Wait for database to be ready (about 10 seconds)
sleep 10

# Run the migration
docker-compose exec postgres psql -U kora_user -d kora_db -f /path/to/add_pin_fields.sql

# Or copy the file into the container first
docker cp apps/backend/add_pin_fields.sql kora-postgres:/tmp/
docker-compose exec postgres psql -U kora_user -d kora_db -f /tmp/add_pin_fields.sql
```

### Option 4: Using pgAdmin
1. Open pgAdmin (http://localhost:5050 if using docker-compose)
2. Connect to your database
3. Open the Query Tool
4. Load and execute `apps/backend/add_pin_fields.sql`

## Verification
After running the migration, verify the columns were added:

```sql
SELECT column_name, data_type, is_nullable, column_default
FROM information_schema.columns
WHERE table_name = 'User'
AND column_name IN ('pinHash', 'pinSetAt', 'failedPinAttempts', 'pinLockedUntil')
ORDER BY ordinal_position;
```

Expected output:
```
   column_name     |     data_type      | is_nullable | column_default
-------------------+--------------------+-------------+----------------
 pinHash           | text               | YES         | NULL
 pinSetAt          | timestamp          | YES         | NULL
 failedPinAttempts | integer            | NO          | 0
 pinLockedUntil    | timestamp          | YES         | NULL
```

## PIN Management Endpoints

After migration, these endpoints will be available:

### 1. Set PIN (First Time)
```http
POST /auth/pin/set
Authorization: Bearer <access_token>
Content-Type: application/json

{
  "pin": "1234",
  "confirmPin": "1234"
}
```

### 2. Change PIN
```http
POST /auth/pin/change
Authorization: Bearer <access_token>
Content-Type: application/json

{
  "currentPin": "1234",
  "newPin": "5678",
  "confirmPin": "5678"
}
```

### 3. Verify PIN
```http
POST /auth/pin/verify
Authorization: Bearer <access_token>
Content-Type: application/json

{
  "pin": "1234"
}
```

### 4. Check PIN Status
```http
GET /auth/pin/status
Authorization: Bearer <access_token>
```

## Security Features

- **Argon2 Hashing**: PINs are hashed using Argon2id (64MB memory, 3 iterations)
- **Brute Force Protection**: 5 failed attempts locks PIN for 30 minutes
- **PIN Strength Validation**:
  - No sequential digits (1234, 2345, etc.)
  - No repeated digits (1111, 2222, etc.)
  - Blocks common PINs (0000, 1234, 4321, etc.)
- **4-6 Digit PINs**: Only numeric PINs between 4-6 digits allowed

## Running Stress Tests

After applying the migration, run the comprehensive stress test suite:

### Run All Stress Tests
```bash
npm run test:stress
```

### Run Individual Test Suites
```bash
npm run test:stress:concurrency    # Double-spend, race conditions, deadlocks
npm run test:stress:load           # High volume (100 concurrent releases, 50 riders)
npm run test:stress:payment        # Webhook replays, refund collisions
npm run test:stress:edge-cases     # Expired tokens, suspended accounts, API abuse
npm run test:stress:redis          # Cache failures, lock timeouts
```

## Test Coverage

The stress tests validate:
- ✅ Concurrency safety (double-spend prevention)
- ✅ Race conditions and deadlocks
- ✅ 100 concurrent escrow releases
- ✅ 50 riders accepting trips simultaneously
- ✅ MoMo webhook replay attacks
- ✅ Refund collision handling
- ✅ Expired tokens mid-transaction
- ✅ Suspended account handling
- ✅ API abuse prevention (rate limiting)
- ✅ Multi-device login conflicts
- ✅ Redis lock health
- ✅ Accounting equation integrity (Assets = Liabilities + Equity)
- ✅ Double-entry bookkeeping validation

## Troubleshooting

### Error: "Unknown field pinHash"
- The migration hasn't been applied yet
- Run the SQL migration using one of the options above

### Error: "id: undefined" in stress tests
- Fixed in commit 0bedb3e
- Make sure you've pulled the latest changes

### Error: "Cannot POST /auth/pin/set"
- The PIN endpoints are now implemented
- Make sure the AuthController has been updated

### Prisma Engine Download Blocked (403 Forbidden)
- Use Option 2 (Manual SQL Migration) instead
- The SQL file is self-contained and doesn't require Prisma engines

## Next Steps

1. ✅ Apply the database migration
2. ✅ Restart your NestJS application
3. ✅ Test PIN endpoints using Postman/curl
4. ✅ Run stress tests to verify system resilience
5. ✅ Review test results for any failures

## Questions or Issues?

If you encounter any problems:
1. Check the migration verification query results
2. Ensure the database is accessible
3. Verify the table name is "User" (capital U), not "users"
4. Check application logs for detailed error messages
