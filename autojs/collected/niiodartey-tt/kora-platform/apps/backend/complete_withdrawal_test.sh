#!/bin/bash

# Simple withdrawal test - no set -e, shows all errors
API_URL="http://localhost:3000"
TIMESTAMP=$(date +%s)
EMAIL="test_$TIMESTAMP@example.com"
PASS="TestPass123!"
PHONE="0241234567"

echo "=== WITHDRAWAL SYSTEM TESTS ==="
echo ""

# 1. Signup
echo "1. Creating user..."
SIGNUP=$(curl -s -X POST "$API_URL/auth/signup" -H "Content-Type: application/json" -d "{\"email\":\"$EMAIL\",\"phone\":\"$PHONE\",\"firstName\":\"Test\",\"lastName\":\"User\",\"password\":\"$PASS\",\"deviceFingerprint\":\"test-$TIMESTAMP\"}")
USER_ID=$(echo "$SIGNUP" | jq -r '.user.id')
TOKEN=$(echo "$SIGNUP" | jq -r '.accessToken')
echo "✅ User: $USER_ID"

# 2. Deposit
echo "2. Depositing 500 GHS..."
DEPOSIT=$(curl -s -X POST "$API_URL/payments/deposit" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":500,"currency":"GHS","method":"MOMO_MTN","phoneNumber":"0241234567"}')
PAYMENT_ID=$(echo "$DEPOSIT" | jq -r '.paymentId // .id')
echo "Payment: $PAYMENT_ID"

# 3. Complete deposit via webhook
echo "3. Completing deposit..."
curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$PAYMENT_ID\",\"event\":\"payment\",\"status\":\"SUCCESSFUL\",\"amount\":500}" > /dev/null
sleep 2

# Check balance
BALANCE=$(docker exec kora-postgres psql -U kora_user -d kora_db -t -c "SELECT \"availableBalance\" FROM accounts WHERE \"userId\"='$USER_ID' AND type='LIABILITY'" 2>/dev/null | xargs)
echo "✅ Balance: $BALANCE GHS"
echo ""

# TEST 1: Duplicate Webhook
echo "=== TEST 1: Duplicate Webhook ==="
echo "Creating withdrawal..."
WD1=$(curl -s -X POST "$API_URL/withdrawals" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":10,"provider":"MTN_MOMO","phoneNumber":"0241234567"}')
WD1_ID=$(echo "$WD1" | jq -r '.id')
echo "Withdrawal: $WD1_ID"

echo "Sending first webhook..."
WH1=$(curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$WD1_ID\",\"event\":\"withdrawal.success\",\"status\":\"SUCCESSFUL\"}")
echo "Response 1: $WH1"

sleep 1

echo "Sending duplicate webhook..."
WH2=$(curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$WD1_ID\",\"event\":\"withdrawal.success\",\"status\":\"SUCCESSFUL\"}")
echo "Response 2: $WH2"

if echo "$WH2" | grep -q "Already processed\|already"; then
  echo "✅ PASS: Duplicate blocked"
else
  echo "❌ FAIL: Duplicate NOT blocked"
fi
echo ""

# TEST 2: Provider Failure
echo "=== TEST 2: Provider Failure ==="
BAL_BEFORE=$(docker exec kora-postgres psql -U kora_user -d kora_db -t -c "SELECT \"availableBalance\" FROM accounts WHERE \"userId\"='$USER_ID' AND type='LIABILITY'" 2>/dev/null | xargs)
echo "Balance before: $BAL_BEFORE"

echo "Creating withdrawal..."
WD2=$(curl -s -X POST "$API_URL/withdrawals" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":50,"provider":"MTN_MOMO","phoneNumber":"0241234567"}')
WD2_ID=$(echo "$WD2" | jq -r '.id')
echo "Withdrawal: $WD2_ID"

echo "Sending failure webhook..."
curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$WD2_ID\",\"event\":\"payout.failed\",\"status\":\"FAILED\"}" > /dev/null
sleep 2

BAL_AFTER=$(docker exec kora-postgres psql -U kora_user -d kora_db -t -c "SELECT \"availableBalance\" FROM accounts WHERE \"userId\"='$USER_ID' AND type='LIABILITY'" 2>/dev/null | xargs)
echo "Balance after: $BAL_AFTER"

if [ "$BAL_BEFORE" = "$BAL_AFTER" ]; then
  echo "✅ PASS: Balance restored"
else
  echo "❌ FAIL: Balance changed ($BAL_BEFORE -> $BAL_AFTER)"
fi
echo ""

# TEST 3: Double Click
echo "=== TEST 3: Double Click ==="
echo "Sending 2 simultaneous withdrawals..."
curl -s -X POST "$API_URL/withdrawals" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":20,"provider":"MTN_MOMO","phoneNumber":"0241234567"}' > /tmp/wd1.json &
curl -s -X POST "$API_URL/withdrawals" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":20,"provider":"MTN_MOMO","phoneNumber":"0241234567"}' > /tmp/wd2.json &
wait

R1=$(cat /tmp/wd1.json)
R2=$(cat /tmp/wd2.json)

ID1=$(echo "$R1" | jq -r '.id // "null"')
ID2=$(echo "$R2" | jq -r '.id // "null"')
MSG1=$(echo "$R1" | jq -r '.message // "none"')
MSG2=$(echo "$R2" | jq -r '.message // "none"')

echo "Request 1: ID=$ID1"
echo "Request 2: ID=$ID2"

if [ "$ID1" != "null" ] && [ "$ID2" = "null" ]; then
  echo "✅ PASS: Second request blocked"
elif [ "$ID2" != "null" ] && [ "$ID1" = "null" ]; then
  echo "✅ PASS: Second request blocked"
elif echo "$MSG1$MSG2" | grep -q "progress\|conflict"; then
  echo "✅ PASS: Concurrent access blocked"
else
  echo "❌ FAIL: Both requests succeeded"
fi

echo ""
echo "=== TESTS COMPLETE ==="