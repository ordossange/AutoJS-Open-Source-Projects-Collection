/*
  Warnings:

  - The `status` column on the `withdrawals` table would be dropped and recreated. This will lead to data loss if there is data in the column.
  - Added the required column `totalAmount` to the `withdrawals` table without a default value. This is not possible if the table is not empty.

*/
-- DropForeignKey
ALTER TABLE "withdrawals" DROP CONSTRAINT "withdrawals_userId_fkey";

-- DropIndex
DROP INDEX "withdrawals_providerReference_idx";

-- DropIndex
DROP INDEX "withdrawals_providerReference_key";

-- DropIndex
DROP INDEX "withdrawals_status_createdAt_idx";

-- DropIndex
DROP INDEX "withdrawals_userId_status_idx";

-- AlterTable
ALTER TABLE "withdrawals" ADD COLUMN     "destination" TEXT,
ADD COLUMN     "totalAmount" DECIMAL(18,2) NOT NULL,
ADD COLUMN     "transactionId" TEXT,
ALTER COLUMN "currency" DROP DEFAULT,
DROP COLUMN "status",
ADD COLUMN     "status" TEXT NOT NULL DEFAULT 'PENDING';

-- AddForeignKey
ALTER TABLE "withdrawals" ADD CONSTRAINT "withdrawals_userId_fkey" FOREIGN KEY ("userId") REFERENCES "users"("id") ON DELETE CASCADE ON UPDATE CASCADE;
