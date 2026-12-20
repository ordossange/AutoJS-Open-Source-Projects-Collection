import { PrismaClient } from '@prisma/client';

const prisma = new PrismaClient();

export class EscrowFactory {
  static async create(
    buyerId: string,
    sellerId: string,
    overrides: Partial<any> = {},
  ) {
    const reference = `ESC${Date.now()}`;

    return prisma.escrow.create({
      data: {
        reference,
        buyerId,
        sellerId,
        amount: overrides.amount || 100.0,
        currency: 'GHS',
        fee: overrides.fee || 5.0,
        status: overrides.status || 'PENDING',
        itemDescription: overrides.itemDescription || 'Test Item',
        ...overrides,
      },
    });
  }

  static async createWithHoldAccount(
    buyerId: string,
    sellerId: string,
    overrides: Partial<any> = {},
  ) {
    const escrow = await this.create(buyerId, sellerId, overrides);

    await prisma.account.create({
      data: {
        code: `ESCROW_${escrow.reference}`,
        name: `Escrow Hold - ${escrow.reference}`,
        type: 'LIABILITY',
        currency: 'GHS',
        escrowId: escrow.id,
      },
    });

    return escrow;
  }
}
