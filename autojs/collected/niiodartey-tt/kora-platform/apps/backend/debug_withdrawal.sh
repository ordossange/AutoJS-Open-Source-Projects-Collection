#!/bin/bash

API_URL="http://localhost:3000"
TIMESTAMP=$(date +%s)
EMAIL="test_$TIMESTAMP@example.com"
PASS="TestPass123!"
PHONE="0241234567"

echo "=== DEBUGGING WITHDRAWAL CREATION ==="

# 1. Signup
echo "1. Creating user..."
SIGNUP=$(curl -s -X POST "$API_URL/auth/signup" -H "Content-Type: application/json" -d "{\"email\":\"$EMAIL\",\"phone\":\"$PHONE\",\"firstName\":\"Test\",\"lastName\":\"User\",\"password\":\"$PASS\",\"deviceFingerprint\":\"test-$TIMESTAMP\"}")
USER_ID=$(echo "$SIGNUP" | jq -r '.user.id')
TOKEN=$(echo "$SIGNUP" | jq -r '.accessToken')
echo "User: $USER_ID"
echo "Token: ${TOKEN:0:20}..."

# 2. Deposit
echo -e "\n2. Depositing 500 GHS..."
DEPOSIT=$(curl -s -X POST "$API_URL/payments/deposit" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"amount":500,"currency":"GHS","method":"MOMO_MTN","phoneNumber":"0241234567"}')
PAYMENT_ID=$(echo "$DEPOSIT" | jq -r '.paymentId // .id')
echo "Payment ID: $PAYMENT_ID"

# 3. Complete deposit
echo -e "\n3. Completing deposit..."
curl -s -X POST "$API_URL/webhooks/momo/mtn" -H "Content-Type: application/json" -d "{\"externalId\":\"$PAYMENT_ID\",\"event\":\"payment\",\"status\":\"SUCCESSFUL\",\"amount\":500}" > /dev/null
sleep 2

# 4. Check balance
echo -e "\n4. Checking balance..."
BALANCE=$(curl -s -X GET "$API_URL/accounts/balance" -H "Authorization: Bearer $TOKEN")
echo "Balance response: $BALANCE"

# 5. Try withdrawal with FULL response
echo -e "\n5. Creating withdrawal (FULL RESPONSE)..."
WD_RESPONSE=$(curl -v -X POST "$API_URL/withdrawals" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"amount":10,"provider":"MTN_MOMO","phoneNumber":"0241234567"}' 2>&1)

echo "=== FULL WITHDRAWAL RESPONSE ==="
echo "$WD_RESPONSE"
echo "=== END RESPONSE ==="

# Extract just the JSON
WD_JSON=$(echo "$WD_RESPONSE" | grep -o '{.*}' | tail -1)
echo -e "\nParsed JSON: $WD_JSON"
WD_ID=$(echo "$WD_JSON" | jq -r '.id // "null"')
echo "Withdrawal ID: $WD_ID"
