/*
  Warnings:

  - You are about to drop the column `verificationId` on the `rider_fraud_tracking` table. All the data in the column will be lost.
  - A unique constraint covering the columns `[itemVerificationId]` on the table `rider_fraud_tracking` will be added. If there are existing duplicate values, this will fail.
  - Added the required column `itemVerificationId` to the `rider_fraud_tracking` table without a default value. This is not possible if the table is not empty.

*/
-- DropForeignKey
ALTER TABLE "rider_fraud_tracking" DROP CONSTRAINT "rider_fraud_tracking_verificationId_fkey";

-- DropIndex
DROP INDEX "rider_fraud_tracking_verificationId_key";

-- AlterTable
ALTER TABLE "advanced_disputes" ADD COLUMN     "decidedBy" TEXT,
ADD COLUMN     "resolutionDeadline" TIMESTAMP(3);

-- AlterTable
ALTER TABLE "rider_fraud_tracking" DROP COLUMN "verificationId",
ADD COLUMN     "itemVerificationId" TEXT NOT NULL;

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "exifTampered" BOOLEAN NOT NULL DEFAULT false;

-- AlterTable
ALTER TABLE "verification_attempts" ADD COLUMN     "buyerPhotos" TEXT[];

-- CreateIndex
CREATE UNIQUE INDEX "rider_fraud_tracking_itemVerificationId_key" ON "rider_fraud_tracking"("itemVerificationId");

-- AddForeignKey
ALTER TABLE "rider_fraud_tracking" ADD CONSTRAINT "rider_fraud_tracking_itemVerificationId_fkey" FOREIGN KEY ("itemVerificationId") REFERENCES "item_verifications"("id") ON DELETE CASCADE ON UPDATE CASCADE;
