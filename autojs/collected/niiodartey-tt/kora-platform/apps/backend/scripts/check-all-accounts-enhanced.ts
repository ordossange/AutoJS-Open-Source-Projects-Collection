#!/usr/bin/env ts-node

import { PrismaClient, AccountType } from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';

const prisma = new PrismaClient();

// Field descriptions
const FIELD_DESCRIPTIONS = {
  id: 'Unique identifier for the account',
  code: 'Human-readable account code (e.g., WALLET_USER_123, FLOAT_MTN)',
  name: 'Display name of the account',
  type: 'Accounting type (ASSET, LIABILITY, REVENUE, EXPENSE, EQUITY)',
  balance: 'Current total balance (includes pending/held amounts)',
  availableBalance: 'Balance available for immediate use (excludes holds)',
  currency: 'Currency code (default: GHS)',
  isFrozen: 'Whether account is frozen for transactions',
  frozenAt: 'When account was frozen',
  frozenReason: 'Reason for freezing account',
  dailyLimit: 'Maximum daily transaction limit',
  monthlyLimit: 'Maximum monthly transaction limit',
  userId: 'Owner user ID (null for system accounts)',
  escrowId: 'Associated escrow ID (for escrow hold accounts)',
  isActive: 'Whether account is active',
  createdAt: 'Account creation timestamp',
  updatedAt: 'Last update timestamp',
};

// Account type descriptions
const ACCOUNT_TYPE_DESCRIPTIONS: Record<AccountType, string> = {
  ASSET: 'Resources owned (cash, floats, receivables) - Debit increases',
  LIABILITY: 'Obligations owed to others (user balances, escrow holds) - Credit increases',
  REVENUE: 'Income from operations (fees, commissions) - Credit increases',
  EXPENSE: 'Costs incurred (gateway fees, overhead) - Debit increases',
  EQUITY: 'Retained earnings and capital - Credit increases',
};

interface AccountSummary {
  type: AccountType;
  count: number;
  totalBalance: number;
  totalAvailable: number;
  frozenCount: number;
  negativeCount: number;
  userAccounts: number;
  systemAccounts: number;
}

interface DetailedAccount {
  id: string;
  code: string;
  name: string;
  type: AccountType;
  balance: Decimal;
  availableBalance: Decimal;
  currency: string;
  isFrozen: boolean;
  frozenAt: Date | null;
  frozenReason: string | null;
  dailyLimit: Decimal | null;
  monthlyLimit: Decimal | null;
  userId: string | null;
  escrowId: string | null;
  isActive: boolean;
  createdAt: Date;
  updatedAt: Date;
}

function toNumber(decimal: Decimal): number {
  return parseFloat(decimal.toString());
}

async function main() {
  console.log('\n' + '='.repeat(100));
  console.log('📊 KORA PLATFORM - COMPREHENSIVE ACCOUNTS ANALYSIS');
  console.log('='.repeat(100));
  console.log(`Generated: ${new Date().toLocaleString()}`);
  console.log('='.repeat(100) + '\n');

  // Fetch all accounts
  const accounts = await prisma.account.findMany({
    select: {
      id: true,
      code: true,
      name: true,
      type: true,
      balance: true,
      availableBalance: true,
      currency: true,
      isFrozen: true,
      frozenAt: true,
      frozenReason: true,
      dailyLimit: true,
      monthlyLimit: true,
      userId: true,
      escrowId: true,
      isActive: true,
      createdAt: true,
      updatedAt: true,
    },
    orderBy: [{ type: 'asc' }, { code: 'asc' }],
  }) as DetailedAccount[];

  if (accounts.length === 0) {
    console.log('⚠️  No accounts found in database\n');
    return;
  }

  // Calculate summaries by type
  const summaries = new Map<AccountType, AccountSummary>();
  const accountTypes: AccountType[] = [
    'ASSET',
    'LIABILITY',
    'REVENUE',
    'EXPENSE',
    'EQUITY',
  ];

  accountTypes.forEach((type) => {
    const typeAccounts = accounts.filter((a) => a.type === type);

    summaries.set(type, {
      type,
      count: typeAccounts.length,
      totalBalance: typeAccounts.reduce(
        (sum, a) => sum + toNumber(a.balance),
        0,
      ),
      totalAvailable: typeAccounts.reduce(
        (sum, a) => sum + toNumber(a.availableBalance),
        0,
      ),
      frozenCount: typeAccounts.filter((a) => a.isFrozen).length,
      negativeCount: typeAccounts.filter((a) => toNumber(a.balance) < 0)
        .length,
      userAccounts: typeAccounts.filter((a) => a.userId !== null).length,
      systemAccounts: typeAccounts.filter((a) => a.userId === null).length,
    });
  });

  // ========== SECTION 1: EXECUTIVE SUMMARY ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 1. EXECUTIVE SUMMARY                                                            │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  console.log(`Total Accounts: ${accounts.length}`);
  console.log(
    `Active Accounts: ${accounts.filter((a) => a.isActive).length}`,
  );
  console.log(
    `Frozen Accounts: ${accounts.filter((a) => a.isFrozen).length}`,
  );
  console.log(
    `User-Owned Accounts: ${accounts.filter((a) => a.userId !== null).length}`,
  );
  console.log(
    `System Accounts: ${accounts.filter((a) => a.userId === null).length}`,
  );
  console.log(
    `Escrow Hold Accounts: ${accounts.filter((a) => a.escrowId !== null).length}\n`,
  );

  // ========== SECTION 2: ACCOUNT TYPE BREAKDOWN ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 2. ACCOUNT TYPE BREAKDOWN                                                       │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  accountTypes.forEach((type) => {
    const summary = summaries.get(type)!;

    console.log(`${type} ACCOUNTS:`);
    console.log(`  Description: ${ACCOUNT_TYPE_DESCRIPTIONS[type]}`);
    console.log(`  Count: ${summary.count}`);
    console.log(
      `  Total Balance: GH₵ ${summary.totalBalance.toFixed(2).padStart(15)}`,
    );
    console.log(
      `  Available: GH₵ ${summary.totalAvailable.toFixed(2).padStart(15)}`,
    );
    console.log(
      `  Held/Frozen: GH₵ ${(summary.totalBalance - summary.totalAvailable).toFixed(2).padStart(15)}`,
    );
    console.log(
      `  User Accounts: ${summary.userAccounts} | System Accounts: ${summary.systemAccounts}`,
    );
    if (summary.frozenCount > 0)
      console.log(`  ⚠️  Frozen Accounts: ${summary.frozenCount}`);
    if (summary.negativeCount > 0)
      console.log(`  ⚠️  Negative Balance: ${summary.negativeCount}`);
    console.log('');
  });

  // ========== SECTION 3: DETAILED ACCOUNT LISTING ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 3. DETAILED ACCOUNT LISTING                                                     │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  let currentType: AccountType | null = null;
  let typeBalanceTotal = 0;
  let typeAvailableTotal = 0;
  let typeCount = 0;

  accounts.forEach((account, index) => {
    // Print section header when type changes
    if (account.type !== currentType) {
      // Print subtotal for previous section
      if (currentType !== null && typeCount > 0) {
        console.log('  ' + '─'.repeat(96));
        console.log(
          `  SUBTOTAL (${typeCount} accounts) | Balance: GH₵ ${typeBalanceTotal.toFixed(2).padStart(15)} | Available: GH₵ ${typeAvailableTotal.toFixed(2).padStart(15)}`,
        );
        console.log('');
      }

      // Reset counters
      currentType = account.type;
      typeBalanceTotal = 0;
      typeAvailableTotal = 0;
      typeCount = 0;

      console.log(`${currentType} ACCOUNTS:`);
      console.log('─'.repeat(100));
    }

    // Account details
    const balance = toNumber(account.balance);
    const available = toNumber(account.availableBalance);
    const held = balance - available;

    // Accumulate totals
    typeBalanceTotal += balance;
    typeAvailableTotal += available;
    typeCount++;

    // Status indicators
    const frozen = account.isFrozen ? '🔒' : '  ';
    const negative = balance < 0 ? '⚠️ ' : '  ';
    const inactive = !account.isActive ? '💤' : '  ';
    const escrow = account.escrowId ? '🔐' : '  ';

    // Account line
    console.log(
      `${negative}${frozen}${inactive}${escrow} ${account.code.padEnd(30)} │ ${balance.toFixed(2).padStart(15)} GHS │ Avail: ${available.toFixed(2).padStart(12)} │ Held: ${held.toFixed(2).padStart(12)}`,
    );

    // Additional details for special accounts
    if (account.isFrozen || balance < 0 || !account.isActive) {
      if (account.isFrozen) {
        console.log(
          `     ⮡ FROZEN${account.frozenReason ? ': ' + account.frozenReason : ''} (since ${account.frozenAt?.toLocaleDateString()})`,
        );
      }
      if (balance < 0) {
        console.log(`     ⮡ NEGATIVE BALANCE - Requires investigation`);
      }
      if (!account.isActive) {
        console.log(`     ⮡ INACTIVE ACCOUNT`);
      }
    }

    // Last item in list
    if (index === accounts.length - 1) {
      console.log('  ' + '─'.repeat(96));
      console.log(
        `  SUBTOTAL (${typeCount} accounts) | Balance: GH₵ ${typeBalanceTotal.toFixed(2).padStart(15)} | Available: GH₵ ${typeAvailableTotal.toFixed(2).padStart(15)}`,
      );
    }
  });

  console.log('\n');

  // ========== SECTION 4: ACCOUNTING EQUATION CHECK ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 4. ACCOUNTING EQUATION VERIFICATION                                             │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  console.log('Accounting Equation: Assets = Liabilities + Equity + Revenue - Expenses\n');

  const assetTotal = summaries.get('ASSET')!.totalBalance;
  const liabilityTotal = summaries.get('LIABILITY')!.totalBalance;
  const revenueTotal = summaries.get('REVENUE')!.totalBalance;
  const expenseTotal = summaries.get('EXPENSE')!.totalBalance;
  const equityTotal = summaries.get('EQUITY')!.totalBalance;

  console.log(`Assets (ASSET):           GH₵ ${assetTotal.toFixed(2).padStart(15)}`);
  console.log(`Liabilities (LIABILITY):  GH₵ ${liabilityTotal.toFixed(2).padStart(15)}`);
  console.log(`Revenue (REVENUE):        GH₵ ${revenueTotal.toFixed(2).padStart(15)}`);
  console.log(`Expenses (EXPENSE):       GH₵ ${expenseTotal.toFixed(2).padStart(15)}`);
  console.log(`Equity (EQUITY):          GH₵ ${equityTotal.toFixed(2).padStart(15)}`);
  console.log('─'.repeat(50));

  const leftSide = assetTotal;
  const rightSide = liabilityTotal + equityTotal + revenueTotal - expenseTotal;
  const difference = leftSide - rightSide;
  const isBalanced = Math.abs(difference) < 0.01;

  console.log(`Left Side (Assets):       GH₵ ${leftSide.toFixed(2).padStart(15)}`);
  console.log(
    `Right Side (L+E+R-X):     GH₵ ${rightSide.toFixed(2).padStart(15)}`,
  );
  console.log(`Difference:               GH₵ ${difference.toFixed(2).padStart(15)}`);

  if (isBalanced) {
    console.log('\n✅ BOOKS ARE BALANCED');
  } else {
    console.log(`\n❌ BOOKS NOT BALANCED! Discrepancy: GH₵ ${difference.toFixed(2)}`);
  }

  console.log('\n');

  // ========== SECTION 5: KEY METRICS ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 5. KEY BUSINESS METRICS                                                         │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  const userWallets = accounts.filter(
    (a) =>
      a.type === 'LIABILITY' &&
      a.userId !== null &&
      a.code.startsWith('WALLET_USER_'),
  );
  const escrowHolds = accounts.filter((a) => a.escrowId !== null);
  const floatAccounts = accounts.filter((a) => a.code.startsWith('FLOAT_'));

  const totalUserBalances = userWallets.reduce(
    (sum, a) => sum + toNumber(a.balance),
    0,
  );
  const totalEscrowHolds = escrowHolds.reduce(
    (sum, a) => sum + toNumber(a.balance),
    0,
  );
  const totalFloats = floatAccounts.reduce(
    (sum, a) => sum + toNumber(a.balance),
    0,
  );

  console.log('User Wallets:');
  console.log(`  Count: ${userWallets.length}`);
  console.log(`  Total Balance: GH₵ ${totalUserBalances.toFixed(2).padStart(15)}`);
  console.log(
    `  Average Balance: GH₵ ${userWallets.length > 0 ? (totalUserBalances / userWallets.length).toFixed(2) : '0.00'}`,
  );
  console.log('');

  console.log('Escrow Holds:');
  console.log(`  Count: ${escrowHolds.length}`);
  console.log(`  Total Held: GH₵ ${totalEscrowHolds.toFixed(2).padStart(15)}`);
  console.log(
    `  Average Hold: GH₵ ${escrowHolds.length > 0 ? (totalEscrowHolds / escrowHolds.length).toFixed(2) : '0.00'}`,
  );
  console.log('');

  console.log('Provider Floats:');
  floatAccounts.forEach((float) => {
    console.log(
      `  ${float.code}: GH₵ ${toNumber(float.balance).toFixed(2).padStart(15)}`,
    );
  });
  console.log(`  Total Floats: GH₵ ${totalFloats.toFixed(2).padStart(15)}`);
  console.log('');

  console.log('Platform Revenue:');
  console.log(`  Total Earned: GH₵ ${revenueTotal.toFixed(2).padStart(15)}`);
  console.log(`  Total Expenses: GH₵ ${expenseTotal.toFixed(2).padStart(15)}`);
  console.log(
    `  Net Revenue: GH₵ ${(revenueTotal - expenseTotal).toFixed(2).padStart(15)}`,
  );
  console.log('');

  // ========== SECTION 6: WARNINGS & ALERTS ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 6. WARNINGS & ALERTS                                                            │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  const warnings: string[] = [];

  // Check for negative balances
  const negativeAccounts = accounts.filter((a) => toNumber(a.balance) < 0);
  if (negativeAccounts.length > 0) {
    warnings.push(
      `⚠️  ${negativeAccounts.length} account(s) with negative balance`,
    );
    negativeAccounts.forEach((a) => {
      warnings.push(
        `    • ${a.code}: GH₵ ${toNumber(a.balance).toFixed(2)} (${a.type})`,
      );
    });
  }

  // Check for frozen accounts
  const frozenAccounts = accounts.filter((a) => a.isFrozen);
  if (frozenAccounts.length > 0) {
    warnings.push(`🔒 ${frozenAccounts.length} frozen account(s)`);
    frozenAccounts.forEach((a) => {
      warnings.push(`    • ${a.code}: ${a.frozenReason || 'No reason specified'}`);
    });
  }

  // Check for inactive accounts with balance
  const inactiveWithBalance = accounts.filter(
    (a) => !a.isActive && toNumber(a.balance) !== 0,
  );
  if (inactiveWithBalance.length > 0) {
    warnings.push(
      `💤 ${inactiveWithBalance.length} inactive account(s) with non-zero balance`,
    );
    inactiveWithBalance.forEach((a) => {
      warnings.push(`    • ${a.code}: GH₵ ${toNumber(a.balance).toFixed(2)}`);
    });
  }

  // Check for large held amounts (>30% of balance)
  const largeHolds = accounts.filter((a) => {
    const balance = toNumber(a.balance);
    const available = toNumber(a.availableBalance);
    const held = balance - available;
    return balance > 0 && held / balance > 0.3;
  });
  if (largeHolds.length > 0) {
    warnings.push(
      `🔐 ${largeHolds.length} account(s) with >30% balance held`,
    );
    largeHolds.forEach((a) => {
      const balance = toNumber(a.balance);
      const available = toNumber(a.availableBalance);
      const held = balance - available;
      const percentage = ((held / balance) * 100).toFixed(1);
      warnings.push(
        `    • ${a.code}: ${percentage}% held (GH₵ ${held.toFixed(2)} of GH₵ ${balance.toFixed(2)})`,
      );
    });
  }

  // Check accounting balance
  if (!isBalanced) {
    warnings.push(
      `❌ CRITICAL: Accounting equation not balanced (difference: GH₵ ${difference.toFixed(2)})`,
    );
  }

  if (warnings.length === 0) {
    console.log('✅ No warnings or alerts\n');
  } else {
    warnings.forEach((warning) => console.log(warning));
    console.log('');
  }

  // ========== SECTION 7: FIELD REFERENCE ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 7. FIELD REFERENCE GUIDE                                                        │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  Object.entries(FIELD_DESCRIPTIONS).forEach(([field, description]) => {
    console.log(`${field.padEnd(20)}: ${description}`);
  });

  console.log('\n');

  // ========== SECTION 8: QUICK STATS ==========
  console.log('┌─────────────────────────────────────────────────────────────────────────────────┐');
  console.log('│ 8. QUICK STATISTICS                                                             │');
  console.log('└─────────────────────────────────────────────────────────────────────────────────┘\n');

  const totalBalance = accounts.reduce(
    (sum, a) => sum + toNumber(a.balance),
    0,
  );
  const totalAvailable = accounts.reduce(
    (sum, a) => sum + toNumber(a.availableBalance),
    0,
  );
  const totalHeld = totalBalance - totalAvailable;

  console.log(`Total Across All Accounts: GH₵ ${totalBalance.toFixed(2)}`);
  console.log(`Total Available:           GH₵ ${totalAvailable.toFixed(2)}`);
  console.log(`Total Held/Frozen:         GH₵ ${totalHeld.toFixed(2)}`);
  console.log(
    `Oldest Account: ${accounts.sort((a, b) => a.createdAt.getTime() - b.createdAt.getTime())[0].code} (${accounts[0].createdAt.toLocaleDateString()})`,
  );
  console.log(
    `Newest Account: ${accounts.sort((a, b) => b.createdAt.getTime() - a.createdAt.getTime())[0].code} (${accounts[0].createdAt.toLocaleDateString()})`,
  );

  console.log('\n' + '='.repeat(100));
  console.log('End of Report');
  console.log('='.repeat(100) + '\n');

  await prisma.$disconnect();
}

main().catch((error) => {
  console.error('❌ Error:', error.message);
  console.error(error.stack);
  process.exit(1);
});
