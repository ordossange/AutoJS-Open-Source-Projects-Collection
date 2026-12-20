import 'dotenv/config';
import { PrismaClient } from '@prisma/client';

const prisma = new PrismaClient();

async function testModels() {
  // Test Rider model
  const riderCount = await prisma.rider.count();
  console.log(`✓ Rider model: ${riderCount} records`);

  // Test Trip model
  const tripCount = await prisma.trip.count();
  console.log(`✓ Trip model: ${tripCount} records`);

  // Test RiderPenalty model
  const penaltyCount = await prisma.riderPenalty.count();
  console.log(`✓ RiderPenalty model: ${penaltyCount} records`);

  // Test TripEvent model
  const eventCount = await prisma.tripEvent.count();
  console.log(`✓ TripEvent model: ${eventCount} records`);

  // Test IdempotencyKey model
  const idempotencyCount = await prisma.idempotencyKey.count();
  console.log(`✓ IdempotencyKey model: ${idempotencyCount} records`);

  // Test AuditLog model
  const auditCount = await prisma.auditLog.count();
  console.log(`✓ AuditLog model: ${auditCount} records`);

  await prisma.$disconnect();
}

testModels().catch(console.error);
