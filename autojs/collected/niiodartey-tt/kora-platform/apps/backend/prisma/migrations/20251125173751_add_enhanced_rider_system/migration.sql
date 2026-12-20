/*
  Warnings:

  - You are about to drop the column `tamperScore` on the `item_fingerprints` table. All the data in the column will be lost.
  - You are about to drop the `advanced_disputes` table. If the table is not empty, all the data it contains will be lost.
  - You are about to drop the `attempt_fingerprints` table. If the table is not empty, all the data it contains will be lost.
  - You are about to drop the `rider_fraud_tracking` table. If the table is not empty, all the data it contains will be lost.
  - You are about to drop the `seller_photo_forensics` table. If the table is not empty, all the data it contains will be lost.
  - You are about to drop the `verification_attempts` table. If the table is not empty, all the data it contains will be lost.
  - Added the required column `updatedAt` to the `item_fingerprints` table without a default value. This is not possible if the table is not empty.
  - Made the column `pickupLat` on table `trips` required. This step will fail if there are existing NULL values in that column.
  - Made the column `pickupLong` on table `trips` required. This step will fail if there are existing NULL values in that column.
  - Made the column `deliveryLat` on table `trips` required. This step will fail if there are existing NULL values in that column.
  - Made the column `deliveryLong` on table `trips` required. This step will fail if there are existing NULL values in that column.

*/
-- CreateEnum
CREATE TYPE "PenaltyType" AS ENUM ('WARNING', 'SUSPENSION', 'PERMANENT_BAN');

-- AlterEnum
-- This migration adds more than one value to an enum.
-- With PostgreSQL versions 11 and earlier, this is not possible
-- in a single migration. This can be worked around by creating
-- multiple migrations, each migration adding only one value to
-- the enum.


ALTER TYPE "AuditAction" ADD VALUE 'ESCROW_CREATED';
ALTER TYPE "AuditAction" ADD VALUE 'ESCROW_FUNDED';
ALTER TYPE "AuditAction" ADD VALUE 'ESCROW_RELEASED';
ALTER TYPE "AuditAction" ADD VALUE 'ESCROW_REFUNDED';
ALTER TYPE "AuditAction" ADD VALUE 'ESCROW_DISPUTED';
ALTER TYPE "AuditAction" ADD VALUE 'TRIP_CREATED';
ALTER TYPE "AuditAction" ADD VALUE 'TRIP_ACCEPTED';
ALTER TYPE "AuditAction" ADD VALUE 'TRIP_PICKED_UP';
ALTER TYPE "AuditAction" ADD VALUE 'TRIP_DELIVERED';
ALTER TYPE "AuditAction" ADD VALUE 'TRIP_COMPLETED';
ALTER TYPE "AuditAction" ADD VALUE 'TRIP_CANCELLED';
ALTER TYPE "AuditAction" ADD VALUE 'RIDER_REGISTERED';
ALTER TYPE "AuditAction" ADD VALUE 'RIDER_STATUS_CHANGED';
ALTER TYPE "AuditAction" ADD VALUE 'RIDER_SUSPENDED';
ALTER TYPE "AuditAction" ADD VALUE 'RIDER_BANNED';
ALTER TYPE "AuditAction" ADD VALUE 'DISPUTE_OPENED';
ALTER TYPE "AuditAction" ADD VALUE 'DISPUTE_RESOLVED';
ALTER TYPE "AuditAction" ADD VALUE 'VERIFICATION_STARTED';
ALTER TYPE "AuditAction" ADD VALUE 'VERIFICATION_PASSED';
ALTER TYPE "AuditAction" ADD VALUE 'VERIFICATION_FAILED';
ALTER TYPE "AuditAction" ADD VALUE 'PENALTY_ISSUED';
ALTER TYPE "AuditAction" ADD VALUE 'PENALTY_APPEALED';
ALTER TYPE "AuditAction" ADD VALUE 'SYSTEM_ACTION';

-- AlterEnum
ALTER TYPE "RiderStatus" ADD VALUE 'BANNED';

-- AlterEnum
-- This migration adds more than one value to an enum.
-- With PostgreSQL versions 11 and earlier, this is not possible
-- in a single migration. This can be worked around by creating
-- multiple migrations, each migration adding only one value to
-- the enum.


ALTER TYPE "TripStatus" ADD VALUE 'OFFERED';
ALTER TYPE "TripStatus" ADD VALUE 'ARRIVING';
ALTER TYPE "TripStatus" ADD VALUE 'VERIFIED';
ALTER TYPE "TripStatus" ADD VALUE 'COMPLETED';
ALTER TYPE "TripStatus" ADD VALUE 'FAILED';

-- DropForeignKey
ALTER TABLE "advanced_disputes" DROP CONSTRAINT "advanced_disputes_escrowId_fkey";

-- DropForeignKey
ALTER TABLE "attempt_fingerprints" DROP CONSTRAINT "attempt_fingerprints_attemptId_fkey";

-- DropForeignKey
ALTER TABLE "dispute_evidences" DROP CONSTRAINT "dispute_evidences_disputeId_fkey";

-- DropForeignKey
ALTER TABLE "dispute_learning" DROP CONSTRAINT "dispute_learning_disputeId_fkey";

-- DropForeignKey
ALTER TABLE "item_verifications" DROP CONSTRAINT "item_verifications_disputeId_fkey";

-- DropForeignKey
ALTER TABLE "rider_fraud_tracking" DROP CONSTRAINT "rider_fraud_tracking_itemVerificationId_fkey";

-- DropForeignKey
ALTER TABLE "seller_photo_forensics" DROP CONSTRAINT "seller_photo_forensics_itemVerificationId_fkey";

-- DropForeignKey
ALTER TABLE "trips" DROP CONSTRAINT "trips_riderId_fkey";

-- DropForeignKey
ALTER TABLE "verification_attempts" DROP CONSTRAINT "verification_attempts_verificationId_fkey";

-- DropIndex
DROP INDEX "item_fingerprints_imeiHash_idx";

-- DropIndex
DROP INDEX "item_fingerprints_serialHash_idx";

-- DropIndex
DROP INDEX "riders_sellerId_idx";

-- AlterTable
ALTER TABLE "item_fingerprints" DROP COLUMN "tamperScore",
ADD COLUMN     "agentId" TEXT,
ADD COLUMN     "disputeFee" DECIMAL(18,2) NOT NULL DEFAULT 0,
ADD COLUMN     "feePayedBy" TEXT,
ADD COLUMN     "refundAmount" DECIMAL(18,2) NOT NULL DEFAULT 0,
ADD COLUMN     "updatedAt" TIMESTAMP(3) NOT NULL;

-- AlterTable
ALTER TABLE "riders" ADD COLUMN     "acceptanceRate" DOUBLE PRECISION NOT NULL DEFAULT 1.0,
ADD COLUMN     "avgResponseTime" INTEGER,
ADD COLUMN     "backgroundCheckDate" TIMESTAMP(3),
ADD COLUMN     "backgroundCheckStatus" TEXT NOT NULL DEFAULT 'PENDING',
ADD COLUMN     "banReason" TEXT,
ADD COLUMN     "bannedAt" TIMESTAMP(3),
ADD COLUMN     "cancellationRate" DOUBLE PRECISION NOT NULL DEFAULT 0,
ADD COLUMN     "flagCount" INTEGER NOT NULL DEFAULT 0,
ADD COLUMN     "fraudScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
ADD COLUMN     "suspendedUntil" TIMESTAMP(3),
ADD COLUMN     "suspensionCount" INTEGER NOT NULL DEFAULT 0,
ADD COLUMN     "warningCount" INTEGER NOT NULL DEFAULT 0;

-- AlterTable
ALTER TABLE "trips" ADD COLUMN     "autoReleaseAt" TIMESTAMP(3),
ADD COLUMN     "autoReleased" BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN     "buyerConfirmCode" TEXT,
ADD COLUMN     "buyerConfirmedAt" TIMESTAMP(3),
ADD COLUMN     "buyerScanGPS" JSONB,
ADD COLUMN     "deliveryPhotoHash" TEXT,
ADD COLUMN     "gpsDistanceMeters" DOUBLE PRECISION,
ADD COLUMN     "pickupProofKey" TEXT,
ADD COLUMN     "riderArrivalGPS" JSONB,
ADD COLUMN     "timestampVerified" BOOLEAN NOT NULL DEFAULT false,
ALTER COLUMN "riderId" DROP NOT NULL,
ALTER COLUMN "pickupLat" SET NOT NULL,
ALTER COLUMN "pickupLong" SET NOT NULL,
ALTER COLUMN "deliveryLat" SET NOT NULL,
ALTER COLUMN "deliveryLong" SET NOT NULL;

-- DropTable
DROP TABLE "advanced_disputes";

-- DropTable
DROP TABLE "attempt_fingerprints";

-- DropTable
DROP TABLE "rider_fraud_tracking";

-- DropTable
DROP TABLE "seller_photo_forensics";

-- DropTable
DROP TABLE "verification_attempts";

-- CreateTable
CREATE TABLE "rider_location_pings" (
    "id" TEXT NOT NULL,
    "riderId" TEXT NOT NULL,
    "latitude" DECIMAL(10,8) NOT NULL,
    "longitude" DECIMAL(11,8) NOT NULL,
    "accuracy" DOUBLE PRECISION,
    "heading" DOUBLE PRECISION,
    "speed" DOUBLE PRECISION,
    "battery" INTEGER,
    "networkType" TEXT,
    "timestamp" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "rider_location_pings_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "trip_offers" (
    "id" TEXT NOT NULL,
    "tripId" TEXT NOT NULL,
    "riderId" TEXT NOT NULL,
    "offeredAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "expiresAt" TIMESTAMP(3) NOT NULL,
    "responded" BOOLEAN NOT NULL DEFAULT false,
    "accepted" BOOLEAN,
    "respondedAt" TIMESTAMP(3),
    "distance" DOUBLE PRECISION NOT NULL,
    "estimatedTime" INTEGER NOT NULL,
    "offeredFee" DECIMAL(10,2) NOT NULL,

    CONSTRAINT "trip_offers_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "rider_penalties" (
    "id" TEXT NOT NULL,
    "riderId" TEXT NOT NULL,
    "type" "PenaltyType" NOT NULL,
    "reason" TEXT NOT NULL,
    "description" TEXT,
    "tripId" TEXT,
    "escrowId" TEXT,
    "strikeCount" INTEGER NOT NULL DEFAULT 1,
    "suspensionDays" INTEGER,
    "suspensionUntil" TIMESTAMP(3),
    "appealable" BOOLEAN NOT NULL DEFAULT true,
    "appealed" BOOLEAN NOT NULL DEFAULT false,
    "appealDate" TIMESTAMP(3),
    "appealOutcome" TEXT,
    "appealedBy" TEXT,
    "appealNotes" TEXT,
    "issuedBy" TEXT NOT NULL,
    "issuedAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "resolvedAt" TIMESTAMP(3),

    CONSTRAINT "rider_penalties_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "trip_events" (
    "id" TEXT NOT NULL,
    "tripId" TEXT NOT NULL,
    "event" TEXT NOT NULL,
    "timestamp" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "metadata" JSONB,
    "triggeredBy" TEXT,

    CONSTRAINT "trip_events_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "idempotency_keys" (
    "id" TEXT NOT NULL,
    "key" TEXT NOT NULL,
    "userId" TEXT NOT NULL,
    "endpoint" TEXT NOT NULL,
    "method" TEXT NOT NULL,
    "payload" JSONB,
    "status" INTEGER NOT NULL,
    "responseBody" JSONB,
    "expiresAt" TIMESTAMP(3) NOT NULL,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "idempotency_keys_pkey" PRIMARY KEY ("id")
);

-- CreateIndex
CREATE INDEX "rider_location_pings_riderId_timestamp_idx" ON "rider_location_pings"("riderId", "timestamp");

-- CreateIndex
CREATE INDEX "trip_offers_tripId_responded_idx" ON "trip_offers"("tripId", "responded");

-- CreateIndex
CREATE INDEX "trip_offers_riderId_responded_idx" ON "trip_offers"("riderId", "responded");

-- CreateIndex
CREATE INDEX "rider_penalties_riderId_type_idx" ON "rider_penalties"("riderId", "type");

-- CreateIndex
CREATE INDEX "rider_penalties_issuedAt_idx" ON "rider_penalties"("issuedAt");

-- CreateIndex
CREATE INDEX "trip_events_tripId_timestamp_idx" ON "trip_events"("tripId", "timestamp");

-- CreateIndex
CREATE UNIQUE INDEX "idempotency_keys_key_key" ON "idempotency_keys"("key");

-- CreateIndex
CREATE INDEX "idempotency_keys_key_idx" ON "idempotency_keys"("key");

-- CreateIndex
CREATE INDEX "idempotency_keys_userId_endpoint_idx" ON "idempotency_keys"("userId", "endpoint");

-- CreateIndex
CREATE INDEX "idempotency_keys_expiresAt_idx" ON "idempotency_keys"("expiresAt");

-- CreateIndex
CREATE INDEX "riders_fraudScore_idx" ON "riders"("fraudScore");

-- CreateIndex
CREATE INDEX "trips_autoReleaseAt_idx" ON "trips"("autoReleaseAt");

-- AddForeignKey
ALTER TABLE "rider_location_pings" ADD CONSTRAINT "rider_location_pings_riderId_fkey" FOREIGN KEY ("riderId") REFERENCES "riders"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "trip_offers" ADD CONSTRAINT "trip_offers_tripId_fkey" FOREIGN KEY ("tripId") REFERENCES "trips"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "trip_offers" ADD CONSTRAINT "trip_offers_riderId_fkey" FOREIGN KEY ("riderId") REFERENCES "riders"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "rider_penalties" ADD CONSTRAINT "rider_penalties_riderId_fkey" FOREIGN KEY ("riderId") REFERENCES "riders"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "trips" ADD CONSTRAINT "trips_riderId_fkey" FOREIGN KEY ("riderId") REFERENCES "riders"("id") ON DELETE SET NULL ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "trip_events" ADD CONSTRAINT "trip_events_tripId_fkey" FOREIGN KEY ("tripId") REFERENCES "trips"("id") ON DELETE CASCADE ON UPDATE CASCADE;
