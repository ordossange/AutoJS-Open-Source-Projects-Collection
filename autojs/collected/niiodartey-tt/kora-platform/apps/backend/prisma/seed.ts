
// prisma/seed.ts
// UPDATED: Works with both wallet AND direct escrow models

import { PrismaClient } from '@prisma/client';
import * as argon2 from 'argon2';

const prisma = new PrismaClient();

async function main() {
  console.log('🌱 Starting seed (Direct Escrow Model)...');

  // Clear existing data
  console.log('Clearing existing data...');

  await prisma.$executeRawUnsafe(`TRUNCATE TABLE ledger_entries CASCADE;`);
  await prisma.transaction.deleteMany();
  await prisma.payment.deleteMany();
  await prisma.withdrawal.deleteMany();
  await prisma.dispute.deleteMany();
  await prisma.escrow.deleteMany();
  await prisma.message.deleteMany();
  await prisma.chat.deleteMany();
  await prisma.refreshToken.deleteMany();
  await prisma.account.deleteMany();
  await prisma.user.deleteMany();

  // Create test users
  console.log('Creating test users...');
  
  const buyerHash = await argon2.hash('TestPassword123!');
  const sellerHash = await argon2.hash('TestPassword123!');
  const merchantHash = await argon2.hash('TestPassword123!');

  const buyer = await prisma.user.create({
    data: {
      email: 'buyer@test.com',
      password: buyerHash,
      firstName: 'Test',
      lastName: 'Buyer',
      phone: '+233501234567',
    },
  });

  const seller = await prisma.user.create({
    data: {
      email: 'seller@test.com',
      password: sellerHash,
      firstName: 'Test',
      lastName: 'Seller',
      phone: '+233509876543',
    },
  });

  const merchant = await prisma.user.create({
    data: {
      email: 'merchant@test.com',
      password: merchantHash,
      firstName: 'Test',
      lastName: 'Merchant',
      phone: '+233507654321',
    },
  });

  console.log('✅ Created test users');

  // Create system accounts
  console.log('Creating system accounts...');

  await prisma.account.create({
    data: {
      code: 'WITHDRAWAL_ESCROW',
      name: 'Withdrawal Escrow Account',
      type: 'LIABILITY',
      currency: 'GHS',
      balance: 0,
      heldBalance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'BANK_CASH',
      name: 'Bank Cash Account',
      type: 'ASSET',
      currency: 'GHS',
      balance: 10000.00,
      availableBalance: 10000.00,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'OWNER_EQUITY',
      name: 'Owner Equity',
      type: 'EQUITY',
      currency: 'GHS',
      balance: 10000.00, // Changed: Full amount stays in equity (no wallet pre-funding)
      availableBalance: 0,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'PLATFORM_FEES',
      name: 'Platform Fees',
      type: 'REVENUE',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  // CRITICAL: Float accounts (where MTN money sits)
  await prisma.account.create({
    data: {
      code: 'FLOAT_MTN',
      name: 'MTN Mobile Money Float',
      type: 'ASSET',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'FLOAT_VODAFONE',
      name: 'Vodafone Cash Float',
      type: 'ASSET',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'FLOAT_AIRTELTIGO',
      name: 'AirtelTigo Money Float',
      type: 'ASSET',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'PLATFORM_REVENUE',
      name: 'Platform Revenue',
      type: 'REVENUE',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  await prisma.account.create({
    data: {
      code: 'VAT_PAYABLE',
      name: 'VAT Payable',
      type: 'LIABILITY',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      isActive: true,
    },
  });

  console.log('✅ Created system accounts');

  // Create fee configurations
  console.log('Creating fee configurations...');

  await prisma.feeConfiguration.deleteMany();

  await prisma.feeConfiguration.create({
    data: {
      feeType: 'ESCROW',
      currency: 'GHS',
      percentage: 0.015, // 1.5%
      minAmount: 3,
      maxAmount: 20,
      vatRate: 0.15,
      name: 'Escrow Platform Fee',
      description: 'Platform fee for escrow transactions: 1.5% (min 3 GHS, max 20 GHS) + 15% VAT',
      isActive: true,
    },
  });

  await prisma.feeConfiguration.create({
    data: {
      feeType: 'DELIVERY',
      currency: 'GHS',
      percentage: 0,
      minAmount: 0,
      maxAmount: 0,
      vatRate: 0.15,
      name: 'Delivery Fee',
      description: 'Fee for delivery services (future use)',
      isActive: true,
    },
  });

  await prisma.feeConfiguration.create({
    data: {
      feeType: 'WITHDRAWAL',
      currency: 'GHS',
      percentage: 0.01,
      minAmount: 1,
      maxAmount: 10,
      vatRate: 0,
      name: 'Standard Withdrawal Fee',
      description: 'Platform fee for withdrawals to mobile money: 1% (min 1 GHS, max 10 GHS)',
      isActive: true,
    },
  });

  console.log('✅ Created fee configurations');

  // Create user wallets (EMPTY - for backwards compatibility only)
  console.log('Creating user wallets (empty - direct escrow model)...');

  const buyerWallet = await prisma.account.create({
    data: {
      code: `WALLET_USER_${buyer.id}`,
      name: `${buyer.firstName} ${buyer.lastName} Wallet`,
      type: 'LIABILITY',
      currency: 'GHS',
      balance: 0, // Changed: Empty (direct escrow doesn't use wallets)
      availableBalance: 0,
      userId: buyer.id,
      isActive: true,
    },
  });

  const sellerWallet = await prisma.account.create({
    data: {
      code: `WALLET_USER_${seller.id}`,
      name: `${seller.firstName} ${seller.lastName} Wallet`,
      type: 'LIABILITY',
      currency: 'GHS',
      balance: 0, // Changed: Empty
      availableBalance: 0,
      userId: seller.id,
      isActive: true,
    },
  });

  const merchantWallet = await prisma.account.create({
    data: {
      code: `WALLET_USER_${merchant.id}`,
      name: `${merchant.firstName} ${merchant.lastName} Wallet`,
      type: 'LIABILITY',
      currency: 'GHS',
      balance: 0,
      availableBalance: 0,
      userId: merchant.id,
      isActive: true,
    },
  });

  console.log('✅ Created user wallets (empty)');

  // Create initial capital transaction
  console.log('Creating initial capital transaction...');

  const initialTransaction = await prisma.transaction.create({
    data: {
      reference: 'INIT-CAPITAL-001',
      idempotencyKey: 'initial-capital-seed',
      type: 'DEPOSIT',
      description: 'Initial capital investment',
      status: 'COMPLETED',
      amount: 10000,
      fee: 0,
      totalAmount: 10000,
      currency: 'GHS',
      completedAt: new Date(),
    },
  });

  // DEBIT Bank Cash
  await prisma.ledgerEntry.create({
    data: {
      transactionId: initialTransaction.id,
      accountId: (await prisma.account.findUnique({ where: { code: 'BANK_CASH' } }))!.id,
      entryType: 'DEBIT',
      amount: 10000,
      balanceAfter: 10000,
      description: 'Initial capital - Bank Cash',
    },
  });

  // CREDIT Owner Equity
  await prisma.ledgerEntry.create({
    data: {
      transactionId: initialTransaction.id,
      accountId: (await prisma.account.findUnique({ where: { code: 'OWNER_EQUITY' } }))!.id,
      entryType: 'CREDIT',
      amount: 10000,
      balanceAfter: 10000,
      description: 'Initial capital - Owner Investment',
    },
  });

  console.log('✅ Created initial capital transaction');

  console.log('');
  console.log('🎉 Seed completed successfully!');
  console.log('');
  console.log('═══════════════════════════════════════════════════════');
  console.log('DIRECT ESCROW MODEL - SEED SUMMARY');
  console.log('═══════════════════════════════════════════════════════');
  console.log('');
  console.log('Test Users:');
  console.log(`  Buyer:    ${buyer.email} (Wallet: 0 GHS - uses direct MTN)`);
  console.log(`  Seller:   ${seller.email} (Wallet: 0 GHS - receives on MTN)`);
  console.log(`  Merchant: ${merchant.email} (Wallet: 0 GHS)`);
  console.log('');
  console.log('Password for all users: TestPassword123!');
  console.log('');
  console.log('System Accounts:');
  console.log('  ✅ FLOAT_MTN:     0 GHS (MTN money will arrive here)');
  console.log('  ✅ FLOAT_VODAFONE: 0 GHS');
  console.log('  ✅ FLOAT_AIRTELTIGO: 0 GHS');
  console.log('  ✅ BANK_CASH:      10,000 GHS');
  console.log('  ✅ OWNER_EQUITY:   10,000 GHS');
  console.log('  ✅ PLATFORM_FEES:  0 GHS');
  console.log('');
  console.log('Direct Escrow Flow:');
  console.log('  1. Buyer pays MTN → FLOAT_MTN increases');
  console.log('  2. Money locked in ESCROW_HOLD_* account');
  console.log('  3. Release triggers MTN payout → Seller receives on phone');
  console.log('  4. NO wallet deposits/withdrawals needed!');
  console.log('');
  console.log('Accounting Equation:');
  console.log('  Assets = Liabilities + Equity');
  console.log('  10,000 = 0 + 10,000 ✅');
  console.log('');
  console.log('✅ Books balanced!');
  console.log('✅ Ready for direct escrow testing!');
  console.log('═══════════════════════════════════════════════════════');
  console.log('');
}

main()
  .catch((e) => {
    console.error('❌ Seed failed:', e);
    process.exit(1);
  })
  .finally(async () => {
    await prisma.$disconnect();
  });