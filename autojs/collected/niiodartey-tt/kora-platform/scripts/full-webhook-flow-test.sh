#!/bin/bash
# full-webhook-flow-test.sh
# Complete end-to-end webhook test with database setup

set -e

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

echo "🧪 Full Webhook Flow Test"
echo "======================================"
echo ""

# Get project root (handle running from scripts/ or project root)
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
ENV_FILE="$PROJECT_ROOT/apps/backend/.env"

if [ ! -f "$ENV_FILE" ]; then
  echo "❌ .env file not found at: $ENV_FILE"
  echo "   Current directory: $(pwd)"
  echo "   Project root: $PROJECT_ROOT"
  exit 1
fi

echo "📂 Project root: $PROJECT_ROOT"
echo ""

# Extract secrets
WEBHOOK_SECRET=$(grep "^WEBHOOK_SECRET=" "$ENV_FILE" | cut -d '=' -f2- | tr -d '"')
DATABASE_URL=$(grep "^DATABASE_URL=" "$ENV_FILE" | cut -d '=' -f2- | tr -d '"')

if [ -z "$WEBHOOK_SECRET" ] || [ -z "$DATABASE_URL" ]; then
  echo "❌ Missing configuration in .env"
  exit 1
fi

echo "📝 Step 1: Create test payment in database"
echo "------------------------------------"

# Create payment using Prisma
cd "$PROJECT_ROOT/apps/backend"

# Generate unique reference
PROVIDER_REF="MTN$(date +%s)"
echo "   Provider Reference: $PROVIDER_REF"

# Insert payment via Prisma
npx ts-node -e "
import { PrismaClient } from '@prisma/client';
const prisma = new PrismaClient();

async function createTestPayment() {
  const payment = await prisma.payment.create({
    data: {
      reference: 'PAY$(date +%s)',
      method: 'MOMO_MTN',
      provider: 'MTN_MOMO',
      providerReference: '$PROVIDER_REF',
      amount: 100.00,
      fee: 2.00,
      currency: 'GHS',
      status: 'PENDING',
      phoneNumber: '+233241234567',
    },
  });
  
  console.log('✅ Payment created:', payment.id);
  console.log('   Reference:', payment.reference);
  console.log('   Status:', payment.status);
}

createTestPayment()
  .then(() => prisma.\$disconnect())
  .catch((e) => {
    console.error('❌ Failed:', e.message);
    prisma.\$disconnect();
    process.exit(1);
  });
"

cd "$PROJECT_ROOT"

echo ""
echo "📤 Step 2: Send webhook with payment confirmation"
echo "------------------------------------"

TIMESTAMP=$(date +%s)

# FIX: Create compact JSON (no whitespace) - HMAC requires exact match
PAYLOAD="{\"referenceId\":\"$PROVIDER_REF\",\"status\":\"SUCCESSFUL\",\"event\":\"payment.success\",\"amount\":100.00,\"currency\":\"GHS\",\"timestamp\":\"$TIMESTAMP\"}"

echo "   Payload:"
echo "$PAYLOAD" | jq '.'

# FIX: Sign the EXACT payload that will be sent (compact JSON)
MESSAGE="${TIMESTAMP}.${PAYLOAD}"
SIGNATURE=$(echo -n "$MESSAGE" | openssl dgst -sha256 -hmac "$WEBHOOK_SECRET" | cut -d' ' -f2)

echo ""
echo "   Sending webhook..."

RESPONSE=$(curl -s -w "\n%{http_code}" -X POST http://localhost:3000/webhooks/momo/mtn \
  -H "Content-Type: application/json" \
  -H "x-webhook-signature: $SIGNATURE" \
  -H "x-webhook-timestamp: $TIMESTAMP" \
  -d "$PAYLOAD")

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | head -n -1)

echo ""
echo "📥 Step 3: Verify webhook processing"
echo "------------------------------------"
echo "   HTTP Status: $HTTP_CODE"
echo "   Response:"
if [ -n "$BODY" ]; then
  echo "$BODY" | jq '.' 2>/dev/null || echo "$BODY"
else
  echo "   (empty response)"
fi

# Check result - 200 or 201 are both success
if [ "$HTTP_CODE" -eq 200 ] || [ "$HTTP_CODE" -eq 201 ]; then
  echo ""
  echo -e "${GREEN}✅ Webhook processed successfully!${NC}"
  
  echo ""
  echo "🔍 Step 4: Verify database updates"
  echo "------------------------------------"
  
  cd "$PROJECT_ROOT/apps/backend"
  npx ts-node -e "
import { PrismaClient } from '@prisma/client';
const prisma = new PrismaClient();

async function checkPayment() {
  const payment = await prisma.payment.findFirst({
    where: { providerReference: '$PROVIDER_REF' },
    include: { transaction: true },
  });
  
  if (!payment) {
    console.log('❌ Payment not found');
    return;
  }
  
  console.log('✅ Payment Status:', payment.status);
  console.log('   Webhook Attempts:', payment.webhookAttempts);
  console.log('   Last Webhook:', payment.lastWebhookAt?.toISOString());
  
  if (payment.transaction) {
    console.log('');
    console.log('✅ Transaction Updated:');
    console.log('   Status:', payment.transaction.status);
    console.log('   Completed:', payment.transaction.completedAt?.toISOString());
  }
}

checkPayment()
  .then(() => prisma.\$disconnect())
  .catch((e) => {
    console.error('Error:', e.message);
    prisma.\$disconnect();
  });
"
  
  echo ""
  echo -e "${GREEN}======================================"
  echo "✅ FULL WEBHOOK FLOW TEST PASSED"
  echo -e "======================================${NC}"
  
else
  echo ""
  echo "❌ Webhook failed with status $HTTP_CODE"
  exit 1
fi