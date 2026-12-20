const { PrismaClient } = require('@prisma/client');

const prisma = new PrismaClient();

async function checkAllBalances() {
  try {
    console.log('📊 All Accounts Report\n');
    console.log('================================================================================\n');

    // Get all accounts grouped by type
    const accounts = await prisma.account.findMany({
      where: { isActive: true },
      orderBy: [
        { type: 'asc' },
        { code: 'asc' }
      ]
    });

    const grouped = accounts.reduce((acc, account) => {
      if (!acc[account.type]) acc[account.type] = [];
      acc[account.type].push(account);
      return acc;
    }, {});

    // Display accounts by type
    const types = ['ASSET', 'LIABILITY', 'EQUITY', 'REVENUE', 'EXPENSE'];

    types.forEach(type => {
      if (grouped[type] && grouped[type].length > 0) {
        console.log(`${type} ACCOUNTS:`);
        console.log('--------------------------------------------------------------------------------');

        grouped[type].forEach(account => {
          const balance = parseFloat(account.balance.toString()).toFixed(2);
          const available = parseFloat(account.availableBalance.toString()).toFixed(2);
          console.log(`     ${account.code.padEnd(30)} | ${balance.padStart(10)} GHS | Avail: ${available}`);
        });

        console.log('');
      }
    });

    console.log('================================================================================');
    console.log('Total Accounts:', accounts.length);
    console.log('');

    // Calculate accounting equation
    const sums = accounts.reduce((acc, account) => {
      const balance = parseFloat(account.balance.toString());
      acc[account.type] = (acc[account.type] || 0) + balance;
      return acc;
    }, {});

    const assets = sums['ASSET'] || 0;
    const liabilities = sums['LIABILITY'] || 0;
    const equity = sums['EQUITY'] || 0;
    const revenue = sums['REVENUE'] || 0;
    const expenses = sums['EXPENSE'] || 0;

    const leftSide = assets;
    const rightSide = liabilities + equity + revenue - expenses;
    const difference = Math.abs(leftSide - rightSide);

    console.log('ACCOUNTING EQUATION CHECK:');
    console.log(`Assets (${assets.toFixed(2)}) = Liabilities (${liabilities.toFixed(2)}) + Revenue (${revenue.toFixed(2)}) + Equity (${equity.toFixed(2)}) - Expenses (${expenses.toFixed(2)})`);

    if (difference < 0.01) {
      console.log('✅ Books Balanced!');
    } else {
      console.log(`❌ Books NOT Balanced! Difference: ${difference.toFixed(2)}`);
    }

    console.log('\n================================================================================\n');

  } catch (error) {
    console.error('❌ Error querying database:', error.message);
  } finally {
    await prisma.$disconnect();
  }
}

checkAllBalances();