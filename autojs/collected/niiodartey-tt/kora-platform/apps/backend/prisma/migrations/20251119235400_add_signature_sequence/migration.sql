-- AlterTable
ALTER TABLE "ledger_entries" ADD COLUMN     "sequence" INTEGER NOT NULL DEFAULT 0,
ADD COLUMN     "signature" TEXT;
