#!/usr/bin/env ts-node
// ============================================================================
// CHECK BALANCES - Verify Accounting Equation
// ============================================================================
// Validates: Assets = Liabilities + Equity
// Checks ledger integrity and balance consistency
// ============================================================================

import { PrismaClient, AccountType } from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';

const prisma = new PrismaClient();

interface AccountSummary {
  type: AccountType;
  totalBalance: Decimal;
  accountCount: number;
}

async function checkBalances() {
  console.log('════════════════════════════════════════════════════════════════');
  console.log('  ACCOUNTING EQUATION VERIFICATION');
  console.log('════════════════════════════════════════════════════════════════');
  console.log('');

  try {
    // ========================================================================
    // 1. Get all account balances grouped by type
    // ========================================================================
    const accountSummaries = await prisma.$queryRaw<AccountSummary[]>`
      SELECT 
        type as "type",
        SUM(balance) as "totalBalance",
        COUNT(*) as "accountCount"
      FROM accounts
      WHERE "isActive" = true
      GROUP BY type
      ORDER BY type
    `;

    console.log('→ Account Type Summaries:');
    console.log('');

    let assets = new Decimal(0);
    let liabilities = new Decimal(0);
    let revenue = new Decimal(0);
    let expense = new Decimal(0);

    for (const summary of accountSummaries) {
      const balance = new Decimal(summary.totalBalance.toString());
      console.log(`  ${summary.type.padEnd(12)} ${balance.toFixed(2).padStart(15)} GHS (${summary.accountCount} accounts)`);

      switch (summary.type) {
        case 'ASSET':
          assets = assets.plus(balance);
          break;
        case 'LIABILITY':
          liabilities = liabilities.plus(balance);
          break;
        case 'REVENUE':
          revenue = revenue.plus(balance);
          break;
        case 'EXPENSE':
          expense = expense.plus(balance);
          break;
      }
    }

    console.log('');
    console.log('─────────────────────────────────────────────────────────────');
    console.log('');

    // ========================================================================
    // 2. Calculate equity (Revenue - Expense)
    // ========================================================================
    const equity = revenue.minus(expense);

    console.log('→ Accounting Equation Components:');
    console.log('');
    console.log(`  Assets:         ${assets.toFixed(2).padStart(15)} GHS`);
    console.log(`  Liabilities:    ${liabilities.toFixed(2).padStart(15)} GHS`);
    console.log(`  Revenue:        ${revenue.toFixed(2).padStart(15)} GHS`);
    console.log(`  Expense:        ${expense.toFixed(2).padStart(15)} GHS`);
    console.log(`  Equity (R-E):   ${equity.toFixed(2).padStart(15)} GHS`);
    console.log('');

    // ========================================================================
    // 3. Verify accounting equation: Assets = Liabilities + Equity
    // ========================================================================
    const rightSide = liabilities.plus(equity);
    const difference = assets.minus(rightSide);
    const isBalanced = difference.abs().lessThan(0.01); // Allow 1 cent tolerance

    console.log('─────────────────────────────────────────────────────────────');
    console.log('');
    console.log('→ Accounting Equation:');
    console.log('');
    console.log(`  Left Side  (A):     ${assets.toFixed(2).padStart(15)} GHS`);
    console.log(`  Right Side (L+E):   ${rightSide.toFixed(2).padStart(15)} GHS`);
    console.log(`  Difference:         ${difference.toFixed(2).padStart(15)} GHS`);
    console.log('');

    if (isBalanced) {
      console.log('  ✓ ACCOUNTING EQUATION BALANCED');
    } else {
      console.log('  ✗ ACCOUNTING EQUATION IMBALANCED');
      console.log(`    Discrepancy: ${difference.toFixed(2)} GHS`);
    }

    console.log('');

    // ========================================================================
    // 4. Check transaction balance (debits = credits)
    // ========================================================================
    console.log('─────────────────────────────────────────────────────────────');
    console.log('');
    console.log('→ Transaction Integrity Check:');
    console.log('');

    const unbalancedTransactions = await prisma.$queryRaw<
      Array<{ id: string; reference: string; debitTotal: Decimal; creditTotal: Decimal }>
    >`
      SELECT 
        t.id,
        t.reference,
        SUM(CASE WHEN le."entryType" = 'DEBIT' THEN le.amount ELSE 0 END) as "debitTotal",
        SUM(CASE WHEN le."entryType" = 'CREDIT' THEN le.amount ELSE 0 END) as "creditTotal"
      FROM transactions t
      LEFT JOIN ledger_entries le ON le."transactionId" = t.id
      WHERE t.status = 'COMPLETED'
      GROUP BY t.id, t.reference
      HAVING ABS(
        SUM(CASE WHEN le."entryType" = 'DEBIT' THEN le.amount ELSE 0 END) -
        SUM(CASE WHEN le."entryType" = 'CREDIT' THEN le.amount ELSE 0 END)
      ) > 0.01
    `;

    if (unbalancedTransactions.length === 0) {
      console.log('  ✓ All transactions balanced (debits = credits)');
    } else {
      console.log(`  ✗ Found ${unbalancedTransactions.length} unbalanced transactions:`);
      for (const tx of unbalancedTransactions) {
        const diff = new Decimal(tx.debitTotal.toString()).minus(new Decimal(tx.creditTotal.toString()));
        console.log(`    ${tx.reference}: Difference ${diff.toFixed(2)} GHS`);
      }
    }

    console.log('');

    // ========================================================================
    // 5. Check ledger vs account balance consistency
    // ========================================================================
    console.log('─────────────────────────────────────────────────────────────');
    console.log('');
    console.log('→ Ledger Consistency Check:');
    console.log('');

    const inconsistentAccounts = await prisma.$queryRaw<
      Array<{ accountId: string; code: string; dbBalance: Decimal; ledgerBalance: Decimal }>
    >`
      SELECT 
        a.id as "accountId",
        a.code,
        a.balance as "dbBalance",
        COALESCE(
          (SELECT "balanceAfter" 
           FROM ledger_entries 
           WHERE "accountId" = a.id 
           ORDER BY "createdAt" DESC, id DESC 
           LIMIT 1),
          0
        ) as "ledgerBalance"
      FROM accounts a
      WHERE a."isActive" = true
      AND ABS(
        a.balance - COALESCE(
          (SELECT "balanceAfter" 
           FROM ledger_entries 
           WHERE "accountId" = a.id 
           ORDER BY "createdAt" DESC, id DESC 
           LIMIT 1),
          0
        )
      ) > 0.01
    `;

    if (inconsistentAccounts.length === 0) {
      console.log('  ✓ All account balances match ledger entries');
    } else {
      console.log(`  ✗ Found ${inconsistentAccounts.length} inconsistent accounts:`);
      for (const acc of inconsistentAccounts) {
        const diff = new Decimal(acc.dbBalance.toString()).minus(new Decimal(acc.ledgerBalance.toString()));
        console.log(`    ${acc.code}: DB=${acc.dbBalance.toFixed(2)}, Ledger=${acc.ledgerBalance.toFixed(2)}, Diff=${diff.toFixed(2)}`);
      }
    }

    console.log('');

    // ========================================================================
    // 6. Summary
    // ========================================================================
    console.log('════════════════════════════════════════════════════════════════');
    console.log('  INTEGRITY SUMMARY');
    console.log('════════════════════════════════════════════════════════════════');
    console.log('');

    const allChecks = [
      { name: 'Accounting Equation', passed: isBalanced },
      { name: 'Transaction Balance', passed: unbalancedTransactions.length === 0 },
      { name: 'Ledger Consistency', passed: inconsistentAccounts.length === 0 },
    ];

    for (const check of allChecks) {
      console.log(`  ${check.passed ? '✓' : '✗'} ${check.name}`);
    }

    console.log('');

    const allPassed = allChecks.every((c) => c.passed);
    if (allPassed) {
      console.log('  ✓ ALL INTEGRITY CHECKS PASSED');
    } else {
      console.log('  ✗ SOME INTEGRITY CHECKS FAILED');
      process.exit(1);
    }

    console.log('════════════════════════════════════════════════════════════════');

  } catch (error) {
    console.error('Error checking balances:', error);
    process.exit(1);
  } finally {
    await prisma.$disconnect();
  }
}

checkBalances();
