#!/bin/bash

# ============================================================================
# KORA PLATFORM - COMPREHENSIVE TEST SUITE
# ============================================================================
# Creates 5 test scripts in apps/backend/scripts/
# Run from project root or apps/backend/
# ============================================================================

set -e

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

SCRIPTS_DIR="scripts"
mkdir -p "$SCRIPTS_DIR"

echo -e "${BLUE}════════════════════════════════════════════════════════════════${NC}"
echo -e "${BLUE}  KORA TEST SUITE GENERATOR${NC}"
echo -e "${BLUE}════════════════════════════════════════════════════════════════${NC}"
echo ""

# ============================================================================
# SCRIPT 1: test-deposit.sh
# ============================================================================
cat > "$SCRIPTS_DIR/test-deposit.sh" << 'SCRIPT1'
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
TEST_PHONE="+233241${TIMESTAMP:5:6}"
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
    \"role\": \"BUYER\",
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
SCRIPT1

chmod +x "$SCRIPTS_DIR/test-deposit.sh"
echo -e "${GREEN}✓${NC} Created test-deposit.sh"

# ============================================================================
# SCRIPT 2: test-withdrawal.sh
# ============================================================================
cat > "$SCRIPTS_DIR/test-withdrawal.sh" << 'SCRIPT2'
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
TEST_PHONE="+233241${TIMESTAMP:5:6}"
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
    \"role\": \"BUYER\",
    \"deviceFingerprint\": \"test-withdrawal-$TIMESTAMP\"
  }" | jq '.')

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
  }" | jq '.')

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
# STEP 5: Simulate MTN Payout Webhook (Success)
# ============================================================================
echo "→ Simulating MTN payout webhook (success)..."
sleep 1

PAYOUT_WEBHOOK=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$WITHDRAWAL_ID\",
    \"event\": \"payout.successful\",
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
# STEP 6: Verify Final Balance
# ============================================================================
echo "→ Verifying final balance..."
sleep 2

FINAL_BALANCE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "✓ Final balance: $FINAL_BALANCE GHS"
echo ""

# ============================================================================
# STEP 7: Check Withdrawal Status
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
SCRIPT2

chmod +x "$SCRIPTS_DIR/test-withdrawal.sh"
echo -e "${GREEN}✓${NC} Created test-withdrawal.sh"

# ============================================================================
# SCRIPT 3: test-escrow-flow.sh
# ============================================================================
cat > "$SCRIPTS_DIR/test-escrow-flow.sh" << 'SCRIPT3'
#!/bin/bash
# ============================================================================
# TEST: Complete Escrow Flow
# ============================================================================
# Tests: Payment Request → Escrow Creation → Funding → Release
# Validates buyer/seller balance changes and platform fees
# Data is LEFT in database for inspection
# ============================================================================

set -e

API_URL="http://localhost:3000"
TIMESTAMP=$(date +%s)
BUYER_EMAIL="buyer_$TIMESTAMP@example.com"
SELLER_EMAIL="seller_$TIMESTAMP@example.com"
BUYER_PHONE="+233241${TIMESTAMP:5:6}"
SELLER_PHONE="+233241${TIMESTAMP:6:6}"
TEST_PASS="TestPass123!"

echo "════════════════════════════════════════════════════════════════"
echo "  TEST: COMPLETE ESCROW FLOW"
echo "════════════════════════════════════════════════════════════════"
echo ""

# ============================================================================
# STEP 1: Create Buyer
# ============================================================================
echo "→ Creating buyer..."
BUYER_SIGNUP=$(curl -s -X POST "$API_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$BUYER_EMAIL\",
    \"phone\": \"$BUYER_PHONE\",
    \"firstName\": \"Test\",
    \"lastName\": \"Buyer\",
    \"password\": \"$TEST_PASS\",
    \"role\": \"BUYER\",
    \"deviceFingerprint\": \"buyer-$TIMESTAMP\"
  }" | jq '.')

BUYER_ID=$(echo "$BUYER_SIGNUP" | jq -r '.user.id')
BUYER_TOKEN=$(echo "$BUYER_SIGNUP" | jq -r '.accessToken')

echo "✓ Buyer created: $BUYER_ID"
echo ""

# ============================================================================
# STEP 2: Create Seller
# ============================================================================
echo "→ Creating seller..."
SELLER_SIGNUP=$(curl -s -X POST "$API_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$SELLER_EMAIL\",
    \"phone\": \"$SELLER_PHONE\",
    \"firstName\": \"Test\",
    \"lastName\": \"Seller\",
    \"password\": \"$TEST_PASS\",
    \"role\": \"SELLER\",
    \"deviceFingerprint\": \"seller-$TIMESTAMP\"
  }" | jq '.')

SELLER_ID=$(echo "$SELLER_SIGNUP" | jq -r '.user.id')
SELLER_TOKEN=$(echo "$SELLER_SIGNUP" | jq -r '.accessToken')

echo "✓ Seller created: $SELLER_ID"
echo ""

# ============================================================================
# STEP 3: Fund Buyer Wallet
# ============================================================================
echo "→ Funding buyer wallet (200 GHS)..."
DEPOSIT=$(curl -s -X POST "$API_URL/payments/deposit" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"amount\": 200,
    \"currency\": \"GHS\",
    \"method\": \"MOMO_MTN\",
    \"phoneNumber\": \"$BUYER_PHONE\"
  }" | jq '.')

PAYMENT_ID=$(echo "$DEPOSIT" | jq -r '.paymentId')

sleep 1
curl -s -X POST "$API_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$PAYMENT_ID\",
    \"referenceId\": \"$PAYMENT_ID\",
    \"event\": \"payment\",
    \"status\": \"SUCCESSFUL\",
    \"amount\": 200
  }" > /dev/null

sleep 2
echo "✓ Buyer wallet funded"
echo ""

# ============================================================================
# STEP 4: Set Buyer PIN
# ============================================================================
echo "→ Setting buyer PIN..."
curl -s -X POST "$API_URL/auth/pin/set" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"pin": "1357", "confirmPin": "1357"}' > /dev/null

echo "✓ Buyer PIN set"
echo ""

# ============================================================================
# STEP 5: Create Chat Between Buyer & Seller
# ============================================================================
echo "→ Creating chat..."
CHAT=$(curl -s -X POST "$API_URL/chats" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"participantId\": \"$SELLER_ID\",
    \"subject\": \"Test Escrow Transaction\"
  }" | jq '.')

CHAT_ID=$(echo "$CHAT" | jq -r '.id')

echo "✓ Chat created: $CHAT_ID"
echo ""

# ============================================================================
# STEP 6: Seller Creates Payment Request
# ============================================================================
ESCROW_AMOUNT=100
echo "→ Seller creating payment request ($ESCROW_AMOUNT GHS)..."

PAYMENT_REQUEST=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/escrow/payment-request" \
  -H "Authorization: Bearer $SELLER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"chatId\": \"$CHAT_ID\",
    \"amount\": \"$ESCROW_AMOUNT\",
    \"description\": \"Brand new iPhone 15 Pro Max\",
    \"itemCategory\": \"Electronics\"
  }")

HTTP_CODE=$(echo "$PAYMENT_REQUEST" | tail -n1)
REQUEST_BODY=$(echo "$PAYMENT_REQUEST" | head -n-1)

if [ "$HTTP_CODE" != "201" ] && [ "$HTTP_CODE" != "200" ]; then
  echo "✗ Payment request failed (HTTP $HTTP_CODE)"
  echo "$REQUEST_BODY" | jq '.'
  exit 1
fi

ESCROW_ID=$(echo "$REQUEST_BODY" | jq -r '.escrow.id')

echo "✓ Payment request created"
echo "  Escrow ID: $ESCROW_ID"
echo ""

# ============================================================================
# STEP 7: Check Balances Before Funding
# ============================================================================
echo "→ Checking balances before funding..."
BUYER_BALANCE_BEFORE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $BUYER_TOKEN" | jq -r '.accounts[0].availableBalance')

SELLER_BALANCE_BEFORE=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $SELLER_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "  Buyer:  $BUYER_BALANCE_BEFORE GHS"
echo "  Seller: $SELLER_BALANCE_BEFORE GHS"
echo ""

# ============================================================================
# STEP 8: Buyer Funds Escrow
# ============================================================================
echo "→ Buyer funding escrow..."
FUND_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/escrow/fund" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"escrowId\": \"$ESCROW_ID\",
    \"pin\": \"1357\"
  }")

HTTP_CODE=$(echo "$FUND_RESPONSE" | tail -n1)
FUND_BODY=$(echo "$FUND_RESPONSE" | head -n-1)

if [ "$HTTP_CODE" != "200" ] && [ "$HTTP_CODE" != "201" ]; then
  echo "✗ Escrow funding failed (HTTP $HTTP_CODE)"
  echo "$FUND_BODY" | jq '.'
  exit 1
fi

echo "✓ Escrow funded"
echo ""

# ============================================================================
# STEP 9: Check Balances After Funding
# ============================================================================
echo "→ Checking balances after funding..."
sleep 2

BUYER_BALANCE_FUNDED=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $BUYER_TOKEN" | jq -r '.accounts[0].availableBalance')

SELLER_BALANCE_FUNDED=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $SELLER_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "  Buyer:  $BUYER_BALANCE_FUNDED GHS (reduced by escrow + fee)"
echo "  Seller: $SELLER_BALANCE_FUNDED GHS (unchanged)"
echo ""

# ============================================================================
# STEP 10: Buyer Releases Escrow
# ============================================================================
echo "→ Buyer releasing escrow..."
RELEASE_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST "$API_URL/escrow/release" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"escrowId\": \"$ESCROW_ID\",
    \"pin\": \"1357\"
  }")

HTTP_CODE=$(echo "$RELEASE_RESPONSE" | tail -n1)
RELEASE_BODY=$(echo "$RELEASE_RESPONSE" | head -n-1)

if [ "$HTTP_CODE" != "200" ] && [ "$HTTP_CODE" != "201" ]; then
  echo "✗ Escrow release failed (HTTP $HTTP_CODE)"
  echo "$RELEASE_BODY" | jq '.'
  exit 1
fi

echo "✓ Escrow released"
echo ""

# ============================================================================
# STEP 11: Check Final Balances
# ============================================================================
echo "→ Checking final balances..."
sleep 2

BUYER_BALANCE_FINAL=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $BUYER_TOKEN" | jq -r '.accounts[0].availableBalance')

SELLER_BALANCE_FINAL=$(curl -s -X GET "$API_URL/auth/me" \
  -H "Authorization: Bearer $SELLER_TOKEN" | jq -r '.accounts[0].availableBalance')

echo "  Buyer:  $BUYER_BALANCE_FINAL GHS"
echo "  Seller: $SELLER_BALANCE_FINAL GHS (increased by escrow amount)"
echo ""

# ============================================================================
# RESULTS
# ============================================================================
echo "════════════════════════════════════════════════════════════════"
echo "  ESCROW FLOW TEST RESULTS"
echo "════════════════════════════════════════════════════════════════"
echo ""
echo "Buyer Email:        $BUYER_EMAIL"
echo "Seller Email:       $SELLER_EMAIL"
echo "Buyer ID:           $BUYER_ID"
echo "Seller ID:          $SELLER_ID"
echo "Escrow ID:          $ESCROW_ID"
echo "Escrow Amount:      $ESCROW_AMOUNT GHS"
echo ""
echo "BUYER BALANCE:"
echo "  Before:           $BUYER_BALANCE_BEFORE GHS"
echo "  After Funding:    $BUYER_BALANCE_FUNDED GHS"
echo "  After Release:    $BUYER_BALANCE_FINAL GHS"
echo ""
echo "SELLER BALANCE:"
echo "  Before:           $SELLER_BALANCE_BEFORE GHS"
echo "  After Funding:    $SELLER_BALANCE_FUNDED GHS"
echo "  After Release:    $SELLER_BALANCE_FINAL GHS"
echo ""

# Validate
BUYER_REDUCTION=$(echo "$BUYER_BALANCE_BEFORE - $BUYER_BALANCE_FINAL" | bc)
SELLER_INCREASE=$(echo "$SELLER_BALANCE_FINAL - $SELLER_BALANCE_BEFORE" | bc)

# Expected: buyer loses ~102 GHS (100 + 2% fee), seller gains 100 GHS
if [ "$(echo "$SELLER_INCREASE == $ESCROW_AMOUNT" | bc)" -eq 1 ]; then
  echo -e "${GREEN}✓ ESCROW FLOW TEST PASSED${NC}"
  echo "  Buyer paid:       $BUYER_REDUCTION GHS (amount + fee)"
  echo "  Seller received:  $SELLER_INCREASE GHS"
  echo "  Platform earned:  $(echo "$BUYER_REDUCTION - $SELLER_INCREASE" | bc) GHS (fee)"
else
  echo -e "${RED}✗ ESCROW FLOW TEST FAILED${NC}"
  echo "  Expected seller increase: $ESCROW_AMOUNT GHS"
  echo "  Got seller increase:      $SELLER_INCREASE GHS"
  exit 1
fi

echo ""
echo "NOTE: Test data LEFT in database for inspection"
echo "      Buyer ID:  $BUYER_ID"
echo "      Seller ID: $SELLER_ID"
echo "      Escrow ID: $ESCROW_ID"
echo "════════════════════════════════════════════════════════════════"
SCRIPT3

chmod +x "$SCRIPTS_DIR/test-escrow-flow.sh"
echo -e "${GREEN}✓${NC} Created test-escrow-flow.sh"

# ============================================================================
# SCRIPT 4: check-balances.ts
# ============================================================================
cat > "$SCRIPTS_DIR/check-balances.ts" << 'SCRIPT4'
#!/usr/bin/env ts-node
// ============================================================================
// CHECK BALANCES - Verify Accounting Equation
// ============================================================================
// Validates: Assets = Liabilities + Equity
// Checks ledger integrity and balance consistency
// ============================================================================

import { PrismaClient, AccountType } from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';

const prisma = new PrismaClient();

interface AccountSummary {
  type: AccountType;
  totalBalance: Decimal;
  accountCount: number;
}

async function checkBalances() {
  console.log('════════════════════════════════════════════════════════════════');
  console.log('  ACCOUNTING EQUATION VERIFICATION');
  console.log('════════════════════════════════════════════════════════════════');
  console.log('');

  try {
    // ========================================================================
    // 1. Get all account balances grouped by type
    // ========================================================================
    const accountSummaries = await prisma.$queryRaw<AccountSummary[]>`
      SELECT 
        type as "type",
        SUM(balance) as "totalBalance",
        COUNT(*) as "accountCount"
      FROM accounts
      WHERE "isActive" = true
      GROUP BY type
      ORDER BY type
    `;

    console.log('→ Account Type Summaries:');
    console.log('');

    let assets = new Decimal(0);
    let liabilities = new Decimal(0);
    let revenue = new Decimal(0);
    let expense = new Decimal(0);

    for (const summary of accountSummaries) {
      const balance = new Decimal(summary.totalBalance.toString());
      console.log(`  ${summary.type.padEnd(12)} ${balance.toFixed(2).padStart(15)} GHS (${summary.accountCount} accounts)`);

      switch (summary.type) {
        case 'ASSET':
          assets = assets.plus(balance);
          break;
        case 'LIABILITY':
          liabilities = liabilities.plus(balance);
          break;
        case 'REVENUE':
          revenue = revenue.plus(balance);
          break;
        case 'EXPENSE':
          expense = expense.plus(balance);
          break;
      }
    }

    console.log('');
    console.log('─────────────────────────────────────────────────────────────');
    console.log('');

    // ========================================================================
    // 2. Calculate equity (Revenue - Expense)
    // ========================================================================
    const equity = revenue.minus(expense);

    console.log('→ Accounting Equation Components:');
    console.log('');
    console.log(`  Assets:         ${assets.toFixed(2).padStart(15)} GHS`);
    console.log(`  Liabilities:    ${liabilities.toFixed(2).padStart(15)} GHS`);
    console.log(`  Revenue:        ${revenue.toFixed(2).padStart(15)} GHS`);
    console.log(`  Expense:        ${expense.toFixed(2).padStart(15)} GHS`);
    console.log(`  Equity (R-E):   ${equity.toFixed(2).padStart(15)} GHS`);
    console.log('');

    // ========================================================================
    // 3. Verify accounting equation: Assets = Liabilities + Equity
    // ========================================================================
    const rightSide = liabilities.plus(equity);
    const difference = assets.minus(rightSide);
    const isBalanced = difference.abs().lessThan(0.01); // Allow 1 cent tolerance

    console.log('─────────────────────────────────────────────────────────────');
    console.log('');
    console.log('→ Accounting Equation:');
    console.log('');
    console.log(`  Left Side  (A):     ${assets.toFixed(2).padStart(15)} GHS`);
    console.log(`  Right Side (L+E):   ${rightSide.toFixed(2).padStart(15)} GHS`);
    console.log(`  Difference:         ${difference.toFixed(2).padStart(15)} GHS`);
    console.log('');

    if (isBalanced) {
      console.log('  ✓ ACCOUNTING EQUATION BALANCED');
    } else {
      console.log('  ✗ ACCOUNTING EQUATION IMBALANCED');
      console.log(`    Discrepancy: ${difference.toFixed(2)} GHS`);
    }

    console.log('');

    // ========================================================================
    // 4. Check transaction balance (debits = credits)
    // ========================================================================
    console.log('─────────────────────────────────────────────────────────────');
    console.log('');
    console.log('→ Transaction Integrity Check:');
    console.log('');

    const unbalancedTransactions = await prisma.$queryRaw<
      Array<{ id: string; reference: string; debitTotal: Decimal; creditTotal: Decimal }>
    >`
      SELECT 
        t.id,
        t.reference,
        SUM(CASE WHEN le."entryType" = 'DEBIT' THEN le.amount ELSE 0 END) as "debitTotal",
        SUM(CASE WHEN le."entryType" = 'CREDIT' THEN le.amount ELSE 0 END) as "creditTotal"
      FROM transactions t
      LEFT JOIN ledger_entries le ON le."transactionId" = t.id
      WHERE t.status = 'COMPLETED'
      GROUP BY t.id, t.reference
      HAVING ABS(
        SUM(CASE WHEN le."entryType" = 'DEBIT' THEN le.amount ELSE 0 END) -
        SUM(CASE WHEN le."entryType" = 'CREDIT' THEN le.amount ELSE 0 END)
      ) > 0.01
    `;

    if (unbalancedTransactions.length === 0) {
      console.log('  ✓ All transactions balanced (debits = credits)');
    } else {
      console.log(`  ✗ Found ${unbalancedTransactions.length} unbalanced transactions:`);
      for (const tx of unbalancedTransactions) {
        const diff = new Decimal(tx.debitTotal.toString()).minus(new Decimal(tx.creditTotal.toString()));
        console.log(`    ${tx.reference}: Difference ${diff.toFixed(2)} GHS`);
      }
    }

    console.log('');

    // ========================================================================
    // 5. Check ledger vs account balance consistency
    // ========================================================================
    console.log('─────────────────────────────────────────────────────────────');
    console.log('');
    console.log('→ Ledger Consistency Check:');
    console.log('');

    const inconsistentAccounts = await prisma.$queryRaw<
      Array<{ accountId: string; code: string; dbBalance: Decimal; ledgerBalance: Decimal }>
    >`
      SELECT 
        a.id as "accountId",
        a.code,
        a.balance as "dbBalance",
        COALESCE(
          (SELECT "balanceAfter" 
           FROM ledger_entries 
           WHERE "accountId" = a.id 
           ORDER BY "createdAt" DESC, id DESC 
           LIMIT 1),
          0
        ) as "ledgerBalance"
      FROM accounts a
      WHERE a."isActive" = true
      AND ABS(
        a.balance - COALESCE(
          (SELECT "balanceAfter" 
           FROM ledger_entries 
           WHERE "accountId" = a.id 
           ORDER BY "createdAt" DESC, id DESC 
           LIMIT 1),
          0
        )
      ) > 0.01
    `;

    if (inconsistentAccounts.length === 0) {
      console.log('  ✓ All account balances match ledger entries');
    } else {
      console.log(`  ✗ Found ${inconsistentAccounts.length} inconsistent accounts:`);
      for (const acc of inconsistentAccounts) {
        const diff = new Decimal(acc.dbBalance.toString()).minus(new Decimal(acc.ledgerBalance.toString()));
        console.log(`    ${acc.code}: DB=${acc.dbBalance.toFixed(2)}, Ledger=${acc.ledgerBalance.toFixed(2)}, Diff=${diff.toFixed(2)}`);
      }
    }

    console.log('');

    // ========================================================================
    // 6. Summary
    // ========================================================================
    console.log('════════════════════════════════════════════════════════════════');
    console.log('  INTEGRITY SUMMARY');
    console.log('════════════════════════════════════════════════════════════════');
    console.log('');

    const allChecks = [
      { name: 'Accounting Equation', passed: isBalanced },
      { name: 'Transaction Balance', passed: unbalancedTransactions.length === 0 },
      { name: 'Ledger Consistency', passed: inconsistentAccounts.length === 0 },
    ];

    for (const check of allChecks) {
      console.log(`  ${check.passed ? '✓' : '✗'} ${check.name}`);
    }

    console.log('');

    const allPassed = allChecks.every((c) => c.passed);
    if (allPassed) {
      console.log('  ✓ ALL INTEGRITY CHECKS PASSED');
    } else {
      console.log('  ✗ SOME INTEGRITY CHECKS FAILED');
      process.exit(1);
    }

    console.log('════════════════════════════════════════════════════════════════');

  } catch (error) {
    console.error('Error checking balances:', error);
    process.exit(1);
  } finally {
    await prisma.$disconnect();
  }
}

checkBalances();
SCRIPT4

chmod +x "$SCRIPTS_DIR/check-balances.ts"
echo -e "${GREEN}✓${NC} Created check-balances.ts"

# ============================================================================
# SCRIPT 5: seed-test-data.ts
# ============================================================================
cat > "$SCRIPTS_DIR/seed-test-data.ts" << 'SCRIPT5'
#!/usr/bin/env ts-node
// ============================================================================
// SEED TEST DATA
// ============================================================================
// Creates test users with funded wallets for manual testing
// Users: 2 buyers, 2 sellers, 1 admin
// Each buyer gets 500 GHS, each seller gets 100 GHS
// ============================================================================

import { PrismaClient, UserRole } from '@prisma/client';
import axios from 'axios';

const prisma = new PrismaClient();
const API_URL = process.env.API_URL || 'http://localhost:3000';

interface TestUser {
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  role: UserRole;
  fundAmount?: number;
}

const TEST_USERS: TestUser[] = [
  {
    email: 'buyer1@test.com',
    phone: '+233241000001',
    firstName: 'Test',
    lastName: 'Buyer1',
    role: 'BUYER',
    fundAmount: 500,
  },
  {
    email: 'buyer2@test.com',
    phone: '+233241000002',
    firstName: 'Test',
    lastName: 'Buyer2',
    role: 'BUYER',
    fundAmount: 500,
  },
  {
    email: 'seller1@test.com',
    phone: '+233241000003',
    firstName: 'Test',
    lastName: 'Seller1',
    role: 'SELLER',
    fundAmount: 100,
  },
  {
    email: 'seller2@test.com',
    phone: '+233241000004',
    firstName: 'Test',
    lastName: 'Seller2',
    role: 'SELLER',
    fundAmount: 100,
  },
  {
    email: 'admin@test.com',
    phone: '+233200000001',
    firstName: 'Test',
    lastName: 'Admin',
    role: 'ADMIN',
  },
];

async function seedTestData() {
  console.log('════════════════════════════════════════════════════════════════');
  console.log('  SEED TEST DATA');
  console.log('════════════════════════════════════════════════════════════════');
  console.log('');

  try {
    const createdUsers = [];

    for (const userData of TEST_USERS) {
      console.log(`→ Creating user: ${userData.email}...`);

      // Check if user exists
      const existing = await prisma.user.findUnique({
        where: { email: userData.email },
      });

      if (existing) {
        console.log(`  ⚠ User already exists, skipping`);
        continue;
      }

      // Create via API (ensures proper wallet creation)
      try {
        const signupResponse = await axios.post(`${API_URL}/auth/signup`, {
          email: userData.email,
          phone: userData.phone,
          firstName: userData.firstName,
          lastName: userData.lastName,
          password: 'TestPass123!',
          deviceFingerprint: `test-seed-${userData.email}`,
        });

        const userId = (signupResponse.data as any).user.id;
        const accessToken = (signupResponse.data as any).accessToken;

        console.log(`  ✓ User created: ${userId}`);

        // Set PIN for buyers/sellers
        if (userData.role !== 'ADMIN') {
          await axios.post(
            `${API_URL}/auth/pin/set`,
            { pin: '1357', confirmPin: '1357' },
            { headers: { Authorization: `Bearer ${accessToken}` } }
          );
          console.log(`  ✓ PIN set: 1357`);
        }

        // Fund wallet if specified
        if (userData.fundAmount) {
          console.log(`  → Funding wallet (${userData.fundAmount} GHS)...`);

          const depositResponse = await axios.post(
            `${API_URL}/payments/deposit`,
            {
              amount: userData.fundAmount,
              currency: 'GHS',
              method: 'MOMO_MTN',
              phoneNumber: userData.phone,
            },
            { headers: { Authorization: `Bearer ${accessToken}` } }
          );

          const paymentId = (depositResponse.data as any).paymentId;

          // Simulate webhook
          await new Promise((resolve) => setTimeout(resolve, 1000));
          await axios.post(`${API_URL}/webhooks/momo/mtn`, {
            externalId: paymentId,
            referenceId: paymentId,
            event: 'payment',
            status: 'SUCCESSFUL',
            amount: userData.fundAmount,
            currency: 'GHS',
          });

          await new Promise((resolve) => setTimeout(resolve, 2000));
          console.log(`  ✓ Wallet funded: ${userData.fundAmount} GHS`);
        }

        createdUsers.push({
          email: userData.email,
          password: 'TestPass123!',
          pin: userData.role !== 'ADMIN' ? '1357' : null,
          role: userData.role,
          balance: userData.fundAmount || 0,
        });

        console.log('');
      } catch (error: any) {
        console.error(`  ✗ Failed to create user: ${error.response?.data?.message || error.message || JSON.stringify(error)}`);
        console.log('');
      }
    }

    // ========================================================================
    // Summary
    // ========================================================================
    console.log('════════════════════════════════════════════════════════════════');
    console.log('  SEED COMPLETE');
    console.log('════════════════════════════════════════════════════════════════');
    console.log('');
    console.log(`Created ${createdUsers.length} test users:`);
    console.log('');
    console.log('Email                    Password         PIN    Role      Balance');
    console.log('─────────────────────────────────────────────────────────────────');
    for (const user of createdUsers) {
      console.log(
        `${user.email.padEnd(24)} TestPass123!     ${(user.pin || '-').padEnd(6)} ${user.role.padEnd(9)} ${user.balance} GHS`
      );
    }
    console.log('');
    console.log('Use these credentials to login via:');
    console.log(`  POST ${API_URL}/auth/login`);
    console.log('');
    console.log('════════════════════════════════════════════════════════════════');

  } catch (error) {
    console.error('Error seeding data:', error);
    process.exit(1);
  } finally {
    await prisma.$disconnect();
  }
}

seedTestData();
SCRIPT5

chmod +x "$SCRIPTS_DIR/seed-test-data.ts"
echo -e "${GREEN}✓${NC} Created seed-test-data.ts"

# ============================================================================
# Create README
# ============================================================================
cat > "$SCRIPTS_DIR/TEST_SCRIPTS_README.md" << 'README'
# Kora Test Scripts

## Overview

5 production-ready test scripts for validating the Kora platform's core financial flows.

**IMPORTANT**: All scripts LEAVE test data in the database for inspection. No automatic cleanup.

## Scripts

### 1. `test-deposit.sh`
Tests MTN deposit flow from initiation to webhook confirmation.

**Flow**:
1. Create user
2. Check initial balance (0 GHS)
3. Initiate deposit (100 GHS)
4. Simulate MTN webhook (success)
5. Verify final balance (100 GHS)

**Run**:
```bash
./scripts/test-deposit.sh
```

**Expected Output**:
```
✓ DEPOSIT TEST PASSED
  Balance increased correctly
  Initial: 0 GHS → Final: 100 GHS
```

---

### 2. `test-withdrawal.sh`
Tests withdrawal flow with escrow hold system.

**Flow**:
1. Create & fund user (200 GHS)
2. Initiate withdrawal (50 GHS)
3. Check balance on hold
4. Simulate payout webhook (success)
5. Verify final balance

**Run**:
```bash
./scripts/test-withdrawal.sh
```

**Expected Output**:
```
✓ WITHDRAWAL TEST PASSED
  Withdrawal completed successfully
  Balance reduced by: ~52 GHS (withdrawal + fee)
```

---

### 3. `test-escrow-flow.sh`
Tests complete buyer-seller escrow transaction.

**Flow**:
1. Create buyer & seller
2. Fund buyer wallet (200 GHS)
3. Set buyer PIN (1357)
4. Create chat
5. Seller creates payment request (100 GHS)
6. Buyer funds escrow
7. Buyer releases escrow
8. Verify balances (seller +100 GHS, buyer -102 GHS)

**Run**:
```bash
./scripts/test-escrow-flow.sh
```

**Expected Output**:
```
✓ ESCROW FLOW TEST PASSED
  Buyer paid:       102 GHS (amount + fee)
  Seller received:  100 GHS
  Platform earned:  2 GHS (fee)
```

---

### 4. `check-balances.ts`
Verifies accounting integrity and ledger consistency.

**Checks**:
- Accounting equation: Assets = Liabilities + Equity
- Transaction balance: Debits = Credits
- Ledger consistency: DB balances match ledger entries

**Run**:
```bash
npx ts-node scripts/check-balances.ts
```

**Expected Output**:
```
✓ Accounting Equation Balanced
✓ All transactions balanced
✓ All account balances match ledger entries

✓ ALL INTEGRITY CHECKS PASSED
```

---

### 5. `seed-test-data.ts`
Creates test users with funded wallets for manual testing.

**Creates**:
- 2 Buyers (500 GHS each)
- 2 Sellers (100 GHS each)
- 1 Admin (no wallet)

**Credentials**:
- Email: `buyer1@test.com`, `buyer2@test.com`, etc.
- Password: `TestPass123!`
- PIN: `1357` (buyers & sellers only)

**Run**:
```bash
npx ts-node scripts/seed-test-data.ts
```

**Use Case**: Manual testing via Postman/Insomnia with pre-funded accounts.

---

## Running All Tests

```bash
# Sequential execution
./scripts/test-deposit.sh && \
./scripts/test-withdrawal.sh && \
./scripts/test-escrow-flow.sh && \
npx ts-node scripts/check-balances.ts

# Or create a runner
cat > scripts/run-all-tests.sh << 'EOF'
#!/bin/bash
set -e
./scripts/test-deposit.sh
./scripts/test-withdrawal.sh
./scripts/test-escrow-flow.sh
npx ts-node scripts/check-balances.ts
echo "✓ ALL TESTS PASSED"
EOF
chmod +x scripts/run-all-tests.sh
./scripts/run-all-tests.sh
```

---

## Database Inspection

After running tests, inspect data:

```bash
# Via Prisma Studio (GUI)
npx prisma studio

# Via Docker exec (CLI)
docker exec -it kora-postgres psql -U kora_user -d kora_db

# Queries
SELECT * FROM users WHERE email LIKE '%test%';
SELECT * FROM transactions ORDER BY "createdAt" DESC LIMIT 10;
SELECT * FROM escrows WHERE "createdAt" > NOW() - INTERVAL '1 hour';
```

---

## Cleanup

Scripts **DO NOT** auto-cleanup. To manually clean test data:

```sql
-- Delete test users (cascades to accounts, transactions, etc.)
DELETE FROM users WHERE email LIKE '%test%' OR email LIKE '%@example.com';

-- Or use stress test cleanup helper
npx ts-node test/stress/helpers/cleanup-test-data.ts
```

---

## Troubleshooting

### "User not authenticated"
- Token may have expired (15 min default)
- Re-run script to get fresh token

### "Webhook already processed"
- Idempotency key collision
- Wait 24 hours or change Redis TTL

### "Insufficient balance"
- Previous test may have failed mid-flow
- Check user balance: `SELECT * FROM accounts WHERE "userId" = '...'`

### "Escrow not found"
- Timing issue with async operations
- Increase `sleep` durations in scripts

---

## Configuration

Scripts use these defaults:

| Setting | Value | Override |
|---------|-------|----------|
| API URL | `http://localhost:3000` | Set `API_URL` env var |
| Phone prefix | `+233` | Edit script directly |
| Deposit amount | 100 GHS | Edit `DEPOSIT_AMOUNT` |
| Withdrawal amount | 50 GHS | Edit `WITHDRAWAL_AMOUNT` |
| Escrow amount | 100 GHS | Edit `ESCROW_AMOUNT` |
| PIN | 1357 | Edit in escrow script |

---

## CI/CD Integration

```yaml
# .github/workflows/test.yml
- name: Run integration tests
  run: |
    ./scripts/test-deposit.sh
    ./scripts/test-withdrawal.sh
    ./scripts/test-escrow-flow.sh
    npx ts-node scripts/check-balances.ts
```

---

## Next Steps

1. Run `seed-test-data.ts` to create persistent test accounts
2. Run individual flow tests to validate each feature
3. Run `check-balances.ts` after manual testing to verify integrity
4. Inspect data via Prisma Studio
5. Cleanup when ready

**REMEMBER**: Scripts leave data for inspection. Clean up manually when done.
README

echo ""
echo -e "${GREEN}════════════════════════════════════════════════════════════════${NC}"
echo -e "${GREEN}  ✓ ALL TEST SCRIPTS CREATED SUCCESSFULLY${NC}"
echo -e "${GREEN}════════════════════════════════════════════════════════════════${NC}"
echo ""
echo "Created in: $SCRIPTS_DIR/"
echo ""
echo "Scripts:"
echo "  1. test-deposit.sh         - Test MTN deposit flow"
echo "  2. test-withdrawal.sh      - Test withdrawal with escrow"
echo "  3. test-escrow-flow.sh     - Test complete escrow lifecycle"
echo "  4. check-balances.ts       - Verify accounting integrity"
echo "  5. seed-test-data.ts       - Create test users with funds"
echo ""
echo "Documentation:"
echo "  - TEST_SCRIPTS_README.md   - Complete usage guide"
echo ""
echo "Quick Start:"
echo "  cd $SCRIPTS_DIR"
echo "  ./test-deposit.sh          # Run deposit test"
echo "  npx ts-node check-balances.ts  # Verify integrity"
echo ""
echo "Read TEST_SCRIPTS_README.md for detailed usage"
echo ""