-- AlterEnum
ALTER TYPE "EscrowStatus" ADD VALUE 'RIDER_ASSIGNED';

-- AlterTable
ALTER TABLE "escrows" ADD COLUMN     "riderId" TEXT;

-- CreateIndex
CREATE INDEX "escrows_riderId_idx" ON "escrows"("riderId");

-- AddForeignKey
ALTER TABLE "escrows" ADD CONSTRAINT "escrows_riderId_fkey" FOREIGN KEY ("riderId") REFERENCES "users"("id") ON DELETE SET NULL ON UPDATE CASCADE;
