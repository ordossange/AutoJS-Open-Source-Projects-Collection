const { PrismaClient } = require('@prisma/client');
const prisma = new PrismaClient();

async function main() {
  console.log('\n=== FEE CONFIGURATIONS ===');
  const fees = await prisma.feeConfiguration.findMany();
  fees.forEach(f => console.log({
    feeType: f.feeType,
    percentage: Number(f.percentage) * 100 + '%',
    min: Number(f.minAmount),
    max: Number(f.maxAmount),
    vat: Number(f.vatRate) * 100 + '%',
    active: f.isActive
  }));
  
  console.log('\n=== RECENT ESCROWS (with fee breakdown) ===');
  const escrows = await prisma.escrow.findMany({ take: 5, orderBy: { createdAt: 'desc' } });
  escrows.forEach(e => console.log({
    amount: Number(e.amount),
    baseFee: Number(e.baseFee),
    vat: Number(e.vat),
    totalFee: Number(e.fee),
    feePercent: e.feePercentage ? Number(e.feePercentage)*100+'%' : 'n/a',
    status: e.status
  }));

  console.log('\n=== SYSTEM ACCOUNTS ===');
  const accounts = await prisma.account.findMany({
    where: { code: { in: ['PLATFORM_FEES', 'VAT_PAYABLE'] } }
  });
  accounts.forEach(a => console.log({
    code: a.code,
    balance: Number(a.balance),
    type: a.type
  }));
}

main().finally(() => prisma.$disconnect());
