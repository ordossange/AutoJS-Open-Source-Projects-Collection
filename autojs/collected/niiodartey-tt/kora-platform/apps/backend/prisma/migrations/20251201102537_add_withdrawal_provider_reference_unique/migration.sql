/*
  Warnings:

  - A unique constraint covering the columns `[providerReference]` on the table `withdrawals` will be added. If there are existing duplicate values, this will fail.

*/
-- CreateIndex
CREATE UNIQUE INDEX "withdrawal_provider_reference_unique" ON "withdrawals"("providerReference");
