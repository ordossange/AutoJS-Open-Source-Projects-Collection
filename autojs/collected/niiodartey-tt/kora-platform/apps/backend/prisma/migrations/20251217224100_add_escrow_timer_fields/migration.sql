-- AlterTable
ALTER TABLE "escrows" ADD COLUMN     "autoRefunded" BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN     "expiresAt" TIMESTAMP(3),
ADD COLUMN     "shipmentDeadline" TIMESTAMP(3);

-- CreateIndex
CREATE INDEX "escrows_status_expiresAt_idx" ON "escrows"("status", "expiresAt");

-- CreateIndex
CREATE INDEX "escrows_status_shipmentDeadline_idx" ON "escrows"("status", "shipmentDeadline");
