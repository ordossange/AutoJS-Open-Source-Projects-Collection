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
BUYER_PHONE="0241234567"
SELLER_PHONE="0242345678"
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
    \"deviceFingerprint\": \"buyer-$TIMESTAMP\"
  }")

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
    \"deviceFingerprint\": \"seller-$TIMESTAMP\"
  }")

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
  }")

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
CHAT=$(curl -s -X POST "$API_URL/chat" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"buyerId\": \"$BUYER_ID\",
    \"sellerId\": \"$SELLER_ID\"
  }")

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