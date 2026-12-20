-- CreateEnum
CREATE TYPE "FeeType" AS ENUM ('ESCROW', 'DELIVERY', 'WITHDRAWAL', 'DEPOSIT');

-- AlterTable
ALTER TABLE "escrows" ADD COLUMN     "baseFee" DECIMAL(18,2) NOT NULL DEFAULT 0,
ADD COLUMN     "feePercentage" DECIMAL(5,4),
ADD COLUMN     "vat" DECIMAL(18,2) NOT NULL DEFAULT 0,
ALTER COLUMN "fee" SET DEFAULT 0;

-- CreateTable
CREATE TABLE "fee_configurations" (
    "id" TEXT NOT NULL,
    "feeType" "FeeType" NOT NULL,
    "currency" TEXT NOT NULL DEFAULT 'GHS',
    "percentage" DECIMAL(5,4) NOT NULL,
    "minAmount" DECIMAL(18,2) NOT NULL,
    "maxAmount" DECIMAL(18,2) NOT NULL,
    "vatRate" DECIMAL(5,4) NOT NULL,
    "isActive" BOOLEAN NOT NULL DEFAULT true,
    "effectiveFrom" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "effectiveTo" TIMESTAMP(3),
    "name" TEXT,
    "description" TEXT,
    "createdBy" TEXT,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "updatedAt" TIMESTAMP(3) NOT NULL,

    CONSTRAINT "fee_configurations_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "fee_history" (
    "id" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "transactionAmount" DECIMAL(18,2) NOT NULL,
    "currency" TEXT NOT NULL DEFAULT 'GHS',
    "baseFee" DECIMAL(18,2) NOT NULL,
    "vat" DECIMAL(18,2) NOT NULL,
    "totalFee" DECIMAL(18,2) NOT NULL,
    "feePercentage" DECIMAL(5,4) NOT NULL,
    "minFee" DECIMAL(18,2) NOT NULL,
    "maxFee" DECIMAL(18,2) NOT NULL,
    "vatRate" DECIMAL(5,4) NOT NULL,
    "transactionReference" TEXT,
    "calculatedAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "fee_history_pkey" PRIMARY KEY ("id")
);

-- CreateIndex
CREATE INDEX "fee_configurations_feeType_currency_isActive_idx" ON "fee_configurations"("feeType", "currency", "isActive");

-- CreateIndex
CREATE INDEX "fee_configurations_effectiveFrom_effectiveTo_idx" ON "fee_configurations"("effectiveFrom", "effectiveTo");

-- CreateIndex
CREATE UNIQUE INDEX "fee_configurations_feeType_currency_isActive_key" ON "fee_configurations"("feeType", "currency", "isActive");

-- CreateIndex
CREATE INDEX "fee_history_escrowId_idx" ON "fee_history"("escrowId");

-- CreateIndex
CREATE INDEX "fee_history_calculatedAt_idx" ON "fee_history"("calculatedAt");

-- AddForeignKey
ALTER TABLE "fee_history" ADD CONSTRAINT "fee_history_escrowId_fkey" FOREIGN KEY ("escrowId") REFERENCES "escrows"("id") ON DELETE RESTRICT ON UPDATE CASCADE;
