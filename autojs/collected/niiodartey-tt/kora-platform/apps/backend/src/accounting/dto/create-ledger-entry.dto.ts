import { EntryType } from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';

export interface CreateLedgerEntryDto {
  accountId: string;
  contraAccountId?: string;
  entryType: EntryType;
  amount: Decimal | number;
  description: string;
}
