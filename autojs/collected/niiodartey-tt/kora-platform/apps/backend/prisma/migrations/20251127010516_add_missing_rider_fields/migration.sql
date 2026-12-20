/*
  Warnings:

  - A unique constraint covering the columns `[licensePlate]` on the table `riders` will be added. If there are existing duplicate values, this will fail.

*/
-- AlterTable
ALTER TABLE "rider_penalties" ADD COLUMN     "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
ADD COLUMN     "isActive" BOOLEAN NOT NULL DEFAULT true;

-- AlterTable
ALTER TABLE "riders" ADD COLUMN     "totalRatings" INTEGER NOT NULL DEFAULT 0,
ADD COLUMN     "vehicleMake" TEXT;

-- CreateIndex
CREATE UNIQUE INDEX "riders_licensePlate_key" ON "riders"("licensePlate");
