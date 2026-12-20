#!/bin/bash
# ============================================================================
# TEST: MTN Deposit Flow
# ============================================================================
# Tests complete deposit flow from initiation to webhook confirmation
# Data is LEFT in database for inspection
# ============================================================================

set -e

API_URL="http://localhost:3000"
TIMESTAMP=$(date +%s)
TEST_EMAIL="deposit_test_$TIMESTAMP@example.com"
TEST_PHONE="0244368121"
TEST_PASS="TestPass123!"

echo "════════════════════════════════════════════════════════════════"
echo "  TEST: MTN DEPOSIT FLOW"
echo "════════════════════════════════════════════════════════════════"
echo ""

# ============================================================================
# STEP 1: Create Test User
# ============================================================================
echo "→ Creating test user..."
SIGNUP_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$TEST_EMAIL\",
    \"phone\": \"$TEST_PHONE\",
    \"firstName\": \"Deposit\",
    \"lastName\": \"Tester\",
    \"password\": \"$TEST_PASS\",
    \"deviceFingerprint\": \"test-deposit-$TIMESTAMP\"
  }")

HTTP_CODE=$(echo "$SIGNUP_RESPONSE" | tail -n1)
SIGNUP_BODY=$(echo "$SIGNUP_RESPONSE" | head -n-1)

if [ "$HTTP_CODE" != "201" ]; then
  echo "✗ Signup failed (HTTP $HTTP_CODE)"
  echo "$SIGNUP_BODY" | jq '.'
  exit 1
fi

USER_ID=$(echo "$SIGNUP_BODY" | jq -r '.user.id')
ACCESS_TOKEN=$(echo "$SIGNUP_BODY" | jq -r '.accessToken')
WALLET_ID=$(echo "$SIGNUP_BODY" | jq -r '.user.accounts[0].id // empty')

echo "✓ User created"
echo "  User ID:   $USER_ID"
echo "  Wallet ID: $WALLET_ID"
echo ""

# ============================================================================
# STEP 2: Check Initial Balance
# ============================================================================
echo "→ Checking initial balance..."
INITIAL_BALANCE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.accounts[0].availableBalance // "0"')

echo "✓ Initial balance: $INITIAL_BALANCE GHS"
echo ""

# ============================================================================
# STEP 3: Initiate Deposit
# ============================================================================
DEPOSIT_AMOUNT=100
echo "→ Initiating deposit ($DEPOSIT_AMOUNT GHS)..."
DEPOSIT_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/payments/deposit" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"amount\": $DEPOSIT_AMOUNT,
    \"currency\": \"GHS\",
    \"method\": \"MOMO_MTN\",
    \"phoneNumber\": \"$TEST_PHONE\"
  }")

HTTP_CODE=$(echo "$DEPOSIT_RESPONSE" | tail -n1)
DEPOSIT_BODY=$(echo "$DEPOSIT_RESPONSE" | head -n-1)

if [ "$HTTP_CODE" != "201" ]; then
  echo "✗ Deposit initiation failed (HTTP $HTTP_CODE)"
  echo "$DEPOSIT_BODY" | jq '.'
  exit 1
fi

PAYMENT_ID=$(echo "$DEPOSIT_BODY" | jq -r '.paymentId')
PAYMENT_REF=$(echo "$DEPOSIT_BODY" | jq -r '.reference')
PROVIDER_REF=$(echo "$DEPOSIT_BODY" | jq -r '.providerReference')

echo "✓ Deposit initiated"
echo "  Payment ID:     $PAYMENT_ID"
echo "  Reference:      $PAYMENT_REF"
echo "  Provider Ref:   $PROVIDER_REF"
echo "  Status:         PROCESSING"
echo ""

# ============================================================================
# STEP 4: Simulate MTN Webhook (Success)
# ============================================================================
echo "→ Simulating MTN webhook (success)..."
sleep 1

WEBHOOK_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$PAYMENT_ID\",
    \"referenceId\": \"$PROVIDER_REF\",
    \"event\": \"payment\",
    \"status\": \"SUCCESSFUL\",
    \"amount\": $DEPOSIT_AMOUNT,
    \"currency\": \"GHS\"
  }")

HTTP_CODE=$(echo "$WEBHOOK_RESPONSE" | tail -n1)
WEBHOOK_BODY=$(echo "$WEBHOOK_RESPONSE" | head -n-1)

if [ "$HTTP_CODE" != "200" ] && [ "$HTTP_CODE" != "201" ]; then
  echo "✗ Webhook failed (HTTP $HTTP_CODE)"
  echo "$WEBHOOK_BODY" | jq '.'
  exit 1
fi

echo "✓ Webhook processed"
echo ""

# ============================================================================
# STEP 5: Verify Final Balance
# ============================================================================
echo "→ Verifying final balance..."
sleep 2

FINAL_BALANCE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.accounts[0].availableBalance // "0"')

echo "✓ Final balance: $FINAL_BALANCE GHS"
echo ""

# ============================================================================
# STEP 6: Check Payment Status
# ============================================================================
echo "→ Checking payment status..."
STATUS_RESPONSE=$(curl -s -X GET "$API_URL/payments/$PAYMENT_ID/status" \
  -H "Authorization: Bearer $ACCESS_TOKEN")

PAYMENT_STATUS=$(echo "$STATUS_RESPONSE" | jq -r '.status')

echo "✓ Payment status: $PAYMENT_STATUS"
echo ""

# ============================================================================
# RESULTS
# ============================================================================
echo "════════════════════════════════════════════════════════════════"
echo "  DEPOSIT TEST RESULTS"
echo "════════════════════════════════════════════════════════════════"
echo ""
echo "User Email:        $TEST_EMAIL"
echo "User ID:           $USER_ID"
echo "Payment ID:        $PAYMENT_ID"
echo "Amount:            $DEPOSIT_AMOUNT GHS"
echo ""
echo "Initial Balance:   $INITIAL_BALANCE GHS"
echo "Final Balance:     $FINAL_BALANCE GHS"
echo "Expected Increase: $DEPOSIT_AMOUNT GHS"
echo ""

# Validate
EXPECTED_BALANCE=$(echo "$INITIAL_BALANCE + $DEPOSIT_AMOUNT" | bc)
if [ "$(echo "$FINAL_BALANCE == $EXPECTED_BALANCE" | bc)" -eq 1 ]; then
  echo -e "${GREEN}✓ DEPOSIT TEST PASSED${NC}"
  echo "  Balance increased correctly"
else
  echo -e "${RED}✗ DEPOSIT TEST FAILED${NC}"
  echo "  Expected: $EXPECTED_BALANCE GHS"
  echo "  Got:      $FINAL_BALANCE GHS"
  exit 1
fi

echo ""
echo "NOTE: Test data LEFT in database for inspection"
echo "      User ID: $USER_ID"
echo "════════════════════════════════════════════════════════════════"
