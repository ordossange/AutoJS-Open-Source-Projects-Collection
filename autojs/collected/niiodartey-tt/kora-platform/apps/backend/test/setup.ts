import { PrismaClient } from '@prisma/client';
import { execSync } from 'child_process';
import { join } from 'path';
import crypto from 'crypto';

// Make crypto available globally for NestJS scheduler
// The scheduler module uses crypto.randomUUID() but doesn't import it
global.crypto = crypto as any;

const prisma = new PrismaClient();

beforeAll(async () => {
  // FIX: Triple-check we're not in production
  const testDbUrl = process.env.DATABASE_URL_TEST || process.env.DATABASE_URL;

  if (!testDbUrl) {
    throw new Error('FATAL: DATABASE_URL_TEST or DATABASE_URL must be set');
  }

  // FIX: NUCLEAR OPTION - Prevent ANY test from touching production
  const productionKeywords = [
    'production',
    'prod',
    'rds.amazonaws.com',
    'azure',
    'gcp',
    'cloud.google',
    'live',
    'real',
  ];

  const containsProductionKeyword = productionKeywords.some((keyword) =>
    testDbUrl.toLowerCase().includes(keyword),
  );

  // Allow localhost and Docker postgres service for local development
  const isLocalDevelopment =
    testDbUrl.includes('localhost') ||
    testDbUrl.includes('127.0.0.1') ||
    testDbUrl.includes('@postgres:'); // Docker service name
  const isTestMode = process.env.NODE_ENV === 'test';

  if (containsProductionKeyword && !isLocalDevelopment) {
    console.error('🔥 FATAL ERROR 🔥');
    console.error('Attempted to run tests against PRODUCTION database');
    console.error('Database URL:', testDbUrl.replace(/:[^:@]+@/, ':***@')); // Hide password
    console.error('NODE_ENV:', process.env.NODE_ENV);
    console.error('');
    console.error('Tests ABORTED to prevent data destruction.');
    console.error('');
    process.exit(1);
  }

  if (process.env.NODE_ENV === 'production') {
    console.error('🔥 FATAL ERROR 🔥');
    console.error('Cannot run tests in production mode');
    console.error('');
    process.exit(1);
  }

  // FIX: Warn if database URL doesn't explicitly say "test"
  if (!testDbUrl.includes('test') && !testDbUrl.includes('_test')) {
    console.warn('⚠️  WARNING: Database URL does not contain "test"');
    console.warn('URL:', testDbUrl.replace(/:[^:@]+@/, ':***@'));
    console.warn('Proceeding anyway (assuming local development)...');
  }

  process.env.DATABASE_URL = testDbUrl;

  try {
    await prisma.$connect();
    console.log('✓ Test database connected');

    // Clean database in correct order to avoid OID conflicts
    console.log('Cleaning database...');

    // 1. Drop old functions FIRST (before schema drop)
    try {
      await prisma.$executeRawUnsafe(
        `DROP FUNCTION IF EXISTS calculate_ledger_entry_hash CASCADE`,
      );
      await prisma.$executeRawUnsafe(
        `DROP FUNCTION IF EXISTS set_ledger_entry_hash CASCADE`,
      );
      await prisma.$executeRawUnsafe(
        `DROP FUNCTION IF EXISTS prevent_ledger_tampering CASCADE`,
      );
      await prisma.$executeRawUnsafe(
        `DROP FUNCTION IF EXISTS generate_ledger_hash CASCADE`,
      );
      await prisma.$executeRawUnsafe(
        `DROP FUNCTION IF EXISTS prevent_ledger_update CASCADE`,
      );
      await prisma.$executeRawUnsafe(
        `DROP FUNCTION IF EXISTS prevent_ledger_delete CASCADE`,
      );
    } catch (e) {
      // Ignore errors if functions don't exist
    }

    // 2. Drop triggers (should already be gone with CASCADE, but be explicit)
    try {
      await prisma.$executeRawUnsafe(
        `DROP TRIGGER IF EXISTS ledger_hash_trigger ON ledger_entries`,
      );
      await prisma.$executeRawUnsafe(
        `DROP TRIGGER IF EXISTS prevent_ledger_entry_update ON ledger_entries`,
      );
      await prisma.$executeRawUnsafe(
        `DROP TRIGGER IF EXISTS prevent_ledger_entry_delete ON ledger_entries`,
      );
    } catch (e) {
      // Ignore errors if triggers don't exist
    }

    // 3. Drop schema
    await prisma.$executeRawUnsafe('DROP SCHEMA public CASCADE');

    // 4. Recreate schema
    await prisma.$executeRawUnsafe('CREATE SCHEMA public');
    console.log('✓ Database schema reset');

    // 5. Run migrations
    execSync('npx prisma migrate deploy', {
      stdio: 'inherit',
      env: { ...process.env, DATABASE_URL: testDbUrl },
    });

    console.log('✓ Test migrations applied');

    // Reconnect Prisma to see the new schema
    await prisma.$disconnect();
    await prisma.$connect();

    // 6. Drop triggers created by migrations (before recreating with deterministic ordering)
    console.log('Dropping migration triggers...');
    try {
      await prisma.$executeRawUnsafe(
        `DROP TRIGGER IF EXISTS ledger_hash_trigger ON ledger_entries`,
      );
      await prisma.$executeRawUnsafe(
        `DROP TRIGGER IF EXISTS prevent_ledger_entry_update ON ledger_entries`,
      );
      await prisma.$executeRawUnsafe(
        `DROP TRIGGER IF EXISTS prevent_ledger_entry_delete ON ledger_entries`,
      );
    } catch (e) {
      // Ignore errors if triggers don't exist
    }

    // 7. Recreate functions and triggers with deterministic ordering
    console.log('Applying hash chain triggers...');

    try {
      await prisma.$executeRawUnsafe(`
        -- Create hash calculation function
        CREATE OR REPLACE FUNCTION calculate_ledger_entry_hash(
          p_transaction_id text,
          p_account_id text,
          p_entry_type text,
          p_amount numeric,
          p_balance_after numeric,
          p_previous_hash text
        )
        RETURNS text AS $$
        DECLARE
          v_data text;
        BEGIN
          v_data := p_transaction_id || '|' ||
                    p_account_id || '|' ||
                    p_entry_type || '|' ||
                    p_amount::text || '|' ||
                    p_balance_after::text || '|' ||
                    COALESCE(p_previous_hash, 'genesis');
          RETURN encode(digest(v_data, 'sha256'), 'hex');
        END;
        $$ LANGUAGE plpgsql IMMUTABLE;
      `);

      await prisma.$executeRawUnsafe(`
        -- Create trigger function with DETERMINISTIC ORDERING
        CREATE OR REPLACE FUNCTION set_ledger_entry_hash()
        RETURNS TRIGGER AS $$
        DECLARE
          v_previous_hash text;
        BEGIN
          SELECT hash INTO v_previous_hash
          FROM ledger_entries
          WHERE "accountId" = NEW."accountId"
          ORDER BY "createdAt" DESC, id DESC
          LIMIT 1;

          NEW.hash := calculate_ledger_entry_hash(
            NEW."transactionId",
            NEW."accountId",
            NEW."entryType"::text,
            NEW.amount,
            NEW."balanceAfter",
            v_previous_hash
          );

          RETURN NEW;
        END;
        $$ LANGUAGE plpgsql;
      `);

      await prisma.$executeRawUnsafe(`
        -- Create hash chain trigger
        CREATE TRIGGER ledger_hash_trigger
          BEFORE INSERT ON ledger_entries
          FOR EACH ROW
          EXECUTE FUNCTION set_ledger_entry_hash();
      `);

      await prisma.$executeRawUnsafe(`
        -- Create immutability protection function
        CREATE OR REPLACE FUNCTION prevent_ledger_tampering()
        RETURNS TRIGGER AS $$
        BEGIN
          RAISE EXCEPTION 'Ledger entries are immutable and cannot be % ', TG_OP;
        END;
        $$ LANGUAGE plpgsql;
      `);

      await prisma.$executeRawUnsafe(`
        -- Create immutability triggers
        CREATE TRIGGER prevent_ledger_entry_update
          BEFORE UPDATE ON ledger_entries
          FOR EACH ROW
          EXECUTE FUNCTION prevent_ledger_tampering();
      `);

      await prisma.$executeRawUnsafe(`
        CREATE TRIGGER prevent_ledger_entry_delete
          BEFORE DELETE ON ledger_entries
          FOR EACH ROW
          EXECUTE FUNCTION prevent_ledger_tampering();
      `);

      console.log('✓ Hash chain triggers applied');

      // Verify triggers were created
      const triggers = await prisma.$queryRaw`
        SELECT tgname
        FROM pg_trigger t
        JOIN pg_class c ON t.tgrelid = c.oid
        WHERE c.relname = 'ledger_entries' AND NOT tgisinternal
        ORDER BY tgname
      `;
      console.log(
        `Verified: ${(triggers as any[]).length} triggers on ledger_entries table`,
      );
    } catch (error) {
      console.error('Failed to apply hash chain triggers:', error.message);
      throw error;
    }
  } catch (error) {
    console.error('Failed to setup test database:', error);
    throw error;
  }
}, 120000); // 2 minutes timeout for slow database setup

afterAll(async () => {
  try {
    await prisma.$disconnect();
    console.log('✓ Test database disconnected');
  } catch (error) {
    console.error('Failed to disconnect test database:', error);
  }
}, 30000); // 30 seconds timeout for cleanup
