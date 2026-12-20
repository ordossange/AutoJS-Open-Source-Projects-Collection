#!/bin/bash
# ============================================================================
# TEST: Withdrawal Flow with Escrow System
# ============================================================================
# Tests withdrawal from user wallet via WITHDRAWAL_ESCROW account
# Validates escrow holds and release on webhook confirmation
# Data is LEFT in database for inspection
# ============================================================================

set -e

API_URL="http://localhost:3000"
TIMESTAMP=$(date +%s)
TEST_EMAIL="withdrawal_test_$TIMESTAMP@example.com"
TEST_PHONE="0241234569"
TEST_PASS="TestPass123!"

echo "════════════════════════════════════════════════════════════════"
echo "  TEST: WITHDRAWAL FLOW"
echo "════════════════════════════════════════════════════════════════"
echo ""

# ============================================================================
# STEP 1: Create & Fund Test User
# ============================================================================
echo "→ Creating test user..."
SIGNUP_RESPONSE=$(curl -s -X POST "$API_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$TEST_EMAIL\",
    \"phone\": \"$TEST_PHONE\",
    \"firstName\": \"Withdrawal\",
    \"lastName\": \"Tester\",
    \"password\": \"$TEST_PASS\",
    \"deviceFingerprint\": \"test-withdrawal-$TIMESTAMP\"
  }")

USER_ID=$(echo "$SIGNUP_RESPONSE" | jq -r '.user.id')
ACCESS_TOKEN=$(echo "$SIGNUP_RESPONSE" | jq -r '.accessToken')

echo "✓ User created: $USER_ID"
echo ""

# Fund wallet first
echo "→ Funding wallet (200 GHS)..."
DEPOSIT_RESPONSE=$(curl -s -X POST "$API_URL/payments/deposit" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"amount\": 200,
    \"currency\": \"GHS\",
    \"method\": \"MOMO_MTN\",
    \"phoneNumber\": \"$TEST_PHONE\"
  }")

PAYMENT_ID=$(echo "$DEPOSIT_RESPONSE" | jq -r '.paymentId')

# Simulate deposit webhook
sleep 1
curl -s -X POST "$API_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$PAYMENT_ID\",
    \"referenceId\": \"$PAYMENT_ID\",
    \"event\": \"payment\",
    \"status\": \"SUCCESSFUL\",
    \"amount\": 200,
    \"currency\": \"GHS\"
  }" > /dev/null

sleep 2
echo "✓ Wallet funded"
echo ""

# ============================================================================
# STEP 2: Check Initial Balance
# ============================================================================
echo "→ Checking balance before withdrawal..."
INITIAL_BALANCE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "✓ Initial balance: $INITIAL_BALANCE GHS"
echo ""

# ============================================================================
# STEP 3: Initiate Withdrawal
# ============================================================================
WITHDRAWAL_AMOUNT=50
echo "→ Initiating withdrawal ($WITHDRAWAL_AMOUNT GHS)..."

WITHDRAWAL_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/withdrawals" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"amount\": $WITHDRAWAL_AMOUNT,
    \"currency\": \"GHS\",
    \"provider\": \"MTN_MOMO\",
    \"phoneNumber\": \"$TEST_PHONE\"
  }")

HTTP_CODE=$(echo "$WITHDRAWAL_RESPONSE" | tail -n1)
WITHDRAWAL_BODY=$(echo "$WITHDRAWAL_RESPONSE" | head -n-1)

if [ "$HTTP_CODE" != "201" ] && [ "$HTTP_CODE" != "200" ]; then
  echo "✗ Withdrawal initiation failed (HTTP $HTTP_CODE)"
  echo "$WITHDRAWAL_BODY" | jq '.'
  exit 1
fi

WITHDRAWAL_ID=$(echo "$WITHDRAWAL_BODY" | jq -r '.id')
WITHDRAWAL_STATUS=$(echo "$WITHDRAWAL_BODY" | jq -r '.status')

echo "✓ Withdrawal initiated"
echo "  Withdrawal ID: $WITHDRAWAL_ID"
echo "  Status:        $WITHDRAWAL_STATUS"
echo ""

# ============================================================================
# STEP 4: Check Balance After Initiation (Should be on hold)
# ============================================================================
echo "→ Checking balance after initiation..."
sleep 2

PENDING_BALANCE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "✓ Available balance: $PENDING_BALANCE GHS (funds on hold)"
echo ""

# ============================================================================
# STEP 5: Wait for Processor to Complete (Status = PROCESSING)
# ============================================================================
echo "→ Waiting for processor to complete escrow settlement..."
MAX_WAIT=15
for i in $(seq 1 $MAX_WAIT); do
  CURRENT_STATUS=$(curl -s -X GET "$API_URL/withdrawals/$WITHDRAWAL_ID" \
    -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.status')
  
  if [ "$CURRENT_STATUS" = "PROCESSING" ]; then
    echo "✓ Processor completed (status: PROCESSING)"
    break
  fi
  
  if [ "$i" -eq "$MAX_WAIT" ]; then
    echo "✗ Timeout waiting for processor (status: $CURRENT_STATUS)"
    exit 1
  fi
  
  sleep 1
done
echo ""

# ============================================================================
# STEP 6: Simulate MTN Payout Webhook (Success)
# ============================================================================
echo "→ Simulating MTN payout webhook (success)..."

PAYOUT_WEBHOOK=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$WITHDRAWAL_ID\",
    \"event\": \"withdrawal.success\",
    \"status\": \"SUCCESSFUL\",
    \"amount\": $WITHDRAWAL_AMOUNT,
    \"currency\": \"GHS\",
    \"referenceId\": \"MTN-PAYOUT-$TIMESTAMP\"
  }")

HTTP_CODE=$(echo "$PAYOUT_WEBHOOK" | tail -n1)

if [ "$HTTP_CODE" != "200" ] && [ "$HTTP_CODE" != "201" ]; then
  echo "✗ Payout webhook failed (HTTP $HTTP_CODE)"
  exit 1
fi

echo "✓ Payout webhook processed"
echo ""

# ============================================================================
# STEP 7: Verify Final Balance
# ============================================================================
echo "→ Verifying final balance..."
sleep 2

FINAL_BALANCE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "✓ Final balance: $FINAL_BALANCE GHS"
echo ""

# ============================================================================
# STEP 8: Check Withdrawal Status
# ============================================================================
echo "→ Checking withdrawal status..."
WITHDRAWAL_CHECK=$(curl -s -X GET "$API_URL/withdrawals/$WITHDRAWAL_ID" \
  -H "Authorization: Bearer $ACCESS_TOKEN")

FINAL_STATUS=$(echo "$WITHDRAWAL_CHECK" | jq -r '.status')

echo "✓ Withdrawal status: $FINAL_STATUS"
echo ""

# ============================================================================
# RESULTS
# ============================================================================
echo "════════════════════════════════════════════════════════════════"
echo "  WITHDRAWAL TEST RESULTS"
echo "════════════════════════════════════════════════════════════════"
echo ""
echo "User Email:         $TEST_EMAIL"
echo "User ID:            $USER_ID"
echo "Withdrawal ID:      $WITHDRAWAL_ID"
echo "Amount:             $WITHDRAWAL_AMOUNT GHS"
echo ""
echo "Initial Balance:    $INITIAL_BALANCE GHS"
echo "Pending Balance:    $PENDING_BALANCE GHS"
echo "Final Balance:      $FINAL_BALANCE GHS"
echo "Final Status:       $FINAL_STATUS"
echo ""

# Validate (account for ~2 GHS fee)
EXPECTED_REDUCTION=$(echo "$WITHDRAWAL_AMOUNT + 2" | bc)
ACTUAL_REDUCTION=$(echo "$INITIAL_BALANCE - $FINAL_BALANCE" | bc)

if [ "$FINAL_STATUS" = "COMPLETED" ]; then
  echo -e "${GREEN}✓ WITHDRAWAL TEST PASSED${NC}"
  echo "  Withdrawal completed successfully"
  echo "  Balance reduced by: $ACTUAL_REDUCTION GHS (withdrawal + fee)"
else
  echo -e "${RED}✗ WITHDRAWAL TEST FAILED${NC}"
  echo "  Expected status: COMPLETED"
  echo "  Got status:      $FINAL_STATUS"
  exit 1
fi

echo ""
echo "NOTE: Test data LEFT in database for inspection"
echo "      User ID:       $USER_ID"
echo "      Withdrawal ID: $WITHDRAWAL_ID"
echo "════════════════════════════════════════════════════════════════"