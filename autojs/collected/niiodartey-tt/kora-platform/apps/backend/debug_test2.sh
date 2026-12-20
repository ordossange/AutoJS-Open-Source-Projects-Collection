#!/bin/bash

API_URL="http://localhost:3000"
TIMESTAMP=$(date +%s)
EMAIL="debug_$TIMESTAMP@example.com"
PASS="TestPass123!"
PHONE="0241234567"

echo "=== DEBUG TEST 2 FAILURE ==="

# Setup
SIGNUP=$(curl -s -X POST "$API_URL/auth/signup" -H "Content-Type: application/json" -d "{\"email\":\"$EMAIL\",\"phone\":\"$PHONE\",\"firstName\":\"Test\",\"lastName\":\"User\",\"password\":\"$PASS\",\"deviceFingerprint\":\"test-$TIMESTAMP\"}")
USER_ID=$(echo "$SIGNUP" | jq -r '.user.id')
TOKEN=$(echo "$SIGNUP" | jq -r '.accessToken')

# Deposit
DEPOSIT=$(curl -s -X POST "$API_URL/payments/deposit" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":500,"currency":"GHS","method":"MOMO_MTN","phoneNumber":"0241234567"}')
PAYMENT_ID=$(echo "$DEPOSIT" | jq -r '.paymentId // .id')

curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$PAYMENT_ID\",\"event\":\"payment\",\"status\":\"SUCCESSFUL\",\"amount\":500}" > /dev/null
sleep 2

BAL_BEFORE=$(docker exec kora-postgres psql -U kora_user -d kora_db -t -c "SELECT \"availableBalance\" FROM accounts WHERE \"userId\"='$USER_ID' AND type='LIABILITY'" 2>/dev/null | xargs)
echo "1. Balance before: $BAL_BEFORE GHS"

# Create withdrawal
echo "2. Creating withdrawal..."
WD=$(curl -s -X POST "$API_URL/withdrawals" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":50,"provider":"MTN_MOMO","phoneNumber":"0241234567"}')
WD_ID=$(echo "$WD" | jq -r '.id')
WD_STATUS=$(echo "$WD" | jq -r '.status')
echo "   Withdrawal ID: $WD_ID"
echo "   Status: $WD_STATUS"

# Check DB state BEFORE webhook
echo "3. DB state BEFORE webhook:"
docker exec kora-postgres psql -U kora_user -d kora_db -c "SELECT id, status, amount, fee, \"totalAmount\" FROM withdrawals WHERE id='$WD_ID'" 2>/dev/null

BAL_AFTER_CREATE=$(docker exec kora-postgres psql -U kora_user -d kora_db -t -c "SELECT \"availableBalance\" FROM accounts WHERE \"userId\"='$USER_ID' AND type='LIABILITY'" 2>/dev/null | xargs)
echo "   Balance after create: $BAL_AFTER_CREATE GHS"

# Send failure webhook
echo "4. Sending failure webhook..."
WH_RESPONSE=$(curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$WD_ID\",\"event\":\"payout.failed\",\"status\":\"FAILED\"}")
echo "   Webhook response: $WH_RESPONSE"

sleep 2

# Check DB state AFTER webhook
echo "5. DB state AFTER webhook:"
docker exec kora-postgres psql -U kora_user -d kora_db -c "SELECT id, status, amount, fee, \"totalAmount\" FROM withdrawals WHERE id='$WD_ID'" 2>/dev/null

BAL_FINAL=$(docker exec kora-postgres psql -U kora_user -d kora_db -t -c "SELECT \"availableBalance\" FROM accounts WHERE \"userId\"='$USER_ID' AND type='LIABILITY'" 2>/dev/null | xargs)
echo "   Balance final: $BAL_FINAL GHS"

# Check transaction records
echo "6. Transaction records:"
docker exec kora-postgres psql -U kora_user -d kora_db -c "SELECT reference, type, status, amount, fee FROM transactions WHERE \"userId\"='$USER_ID' ORDER BY \"createdAt\" DESC LIMIT 3" 2>/dev/null

echo ""
echo "=== SUMMARY ==="
echo "Before: $BAL_BEFORE"
echo "After create: $BAL_AFTER_CREATE"  
echo "After webhook: $BAL_FINAL"
echo "Loss: $(echo "$BAL_BEFORE - $BAL_FINAL" | bc) GHS"
