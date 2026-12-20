#!/bin/bash

################################################################################
# KORA PLATFORM - DIRECT ESCROW API TEST SCRIPT
# Tests new direct escrow endpoints (no wallet pre-loading)
################################################################################

set -e  # Exit on error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Base URL
BASE_URL="http://localhost:3000"

# Test counters
TOTAL_TESTS=0
PASSED_TESTS=0
FAILED_TESTS=0

################################################################################
# HELPER FUNCTIONS
################################################################################

print_header() {
    echo -e "\n${BLUE}========================================${NC}"
    echo -e "${BLUE}$1${NC}"
    echo -e "${BLUE}========================================${NC}\n"
}

print_test() {
    TOTAL_TESTS=$((TOTAL_TESTS + 1))
    echo -e "${YELLOW}TEST $TOTAL_TESTS: $1${NC}"
}

print_success() {
    PASSED_TESTS=$((PASSED_TESTS + 1))
    echo -e "${GREEN}✅ PASSED: $1${NC}\n"
}

print_error() {
    FAILED_TESTS=$((FAILED_TESTS + 1))
    echo -e "${RED}❌ FAILED: $1${NC}\n"
}

print_info() {
    echo -e "${BLUE}ℹ️  $1${NC}"
}

################################################################################
# TEST 1: SIGNUP BUYER
################################################################################

print_header "1. AUTHENTICATION - BUYER SIGNUP"
print_test "Create buyer account"

BUYER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "buyer.direct@kora.com",
    "password": "Test123!",
    "firstName": "Direct",
    "lastName": "Buyer",
    "phone": "0242222222",
    "deviceFingerprint": "test-direct-buyer"
  }')

BUYER_ID=$(echo "$BUYER_RESPONSE" | jq -r '.user.id')
BUYER_TOKEN=$(echo "$BUYER_RESPONSE" | jq -r '.accessToken')

if [ "$BUYER_ID" != "null" ] && [ "$BUYER_TOKEN" != "null" ]; then
    print_success "Buyer created: $BUYER_ID"
    print_info "Phone: 0242222222 (for MTN payment)"
    export BUYER_ID
    export BUYER_TOKEN
else
    print_error "Failed to create buyer"
    echo "$BUYER_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 2: SIGNUP SELLER
################################################################################

print_header "2. AUTHENTICATION - SELLER SIGNUP"
print_test "Create seller account"

SELLER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "seller.direct@kora.com",
    "password": "Test123!",
    "firstName": "Direct",
    "lastName": "Seller",
    "phone": "0243333333",
    "deviceFingerprint": "test-direct-seller"
  }')

SELLER_ID=$(echo "$SELLER_RESPONSE" | jq -r '.user.id')
SELLER_TOKEN=$(echo "$SELLER_RESPONSE" | jq -r '.accessToken')

if [ "$SELLER_ID" != "null" ] && [ "$SELLER_TOKEN" != "null" ]; then
    print_success "Seller created: $SELLER_ID"
    print_info "Phone: 0243333333 (for MTN payout)"
    export SELLER_ID
    export SELLER_TOKEN
else
    print_error "Failed to create seller"
    echo "$SELLER_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 3: SET BUYER PIN
################################################################################

print_header "3. AUTHENTICATION - SET PIN"
print_test "Set buyer PIN for escrow release"

PIN_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/pin/set" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "pin": "1357",
    "confirmPin": "1357"
  }')

PIN_MESSAGE=$(echo "$PIN_RESPONSE" | jq -r '.message')

if [ "$PIN_MESSAGE" = "PIN set successfully" ]; then
    print_success "PIN set successfully"
else
    print_error "Failed to set PIN"
    echo "$PIN_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 4: CREATE ESCROW
################################################################################

print_header "4. ESCROW SYSTEM - CREATE ESCROW"
print_test "Create escrow for 50 GHS"

ESCROW_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"buyerId\": \"$BUYER_ID\",
    \"sellerId\": \"$SELLER_ID\",
    \"amount\": \"50.00\",
    \"itemDescription\": \"iPhone 13 Pro - Direct Escrow Test\",
    \"itemCategory\": \"ELECTRONICS\"
  }")

ESCROW_ID=$(echo "$ESCROW_RESPONSE" | jq -r '.id')
ESCROW_FEE=$(echo "$ESCROW_RESPONSE" | jq -r '.fee')
ESCROW_STATUS=$(echo "$ESCROW_RESPONSE" | jq -r '.status')
ESCROW_REFERENCE=$(echo "$ESCROW_RESPONSE" | jq -r '.reference')

if [ "$ESCROW_ID" != "null" ] && [ "$ESCROW_STATUS" = "PENDING" ]; then
    print_success "Escrow created: $ESCROW_ID"
    print_info "Reference: $ESCROW_REFERENCE"
    print_info "Amount: 50 GHS, Fee: $ESCROW_FEE GHS, Status: PENDING"
    export ESCROW_ID
    export ESCROW_REFERENCE
else
    print_error "Failed to create escrow"
    echo "$ESCROW_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 5: FUND ESCROW DIRECTLY (NEW ENDPOINT)
################################################################################

print_header "5. DIRECT ESCROW - FUND FROM MTN"
print_test "Fund escrow directly from MTN (no wallet)"

print_info "🆕 NEW ENDPOINT: POST /escrow/fund-direct"
print_info "This skips wallet loading - pays directly from phone"

FUND_DIRECT_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow/fund-direct" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"escrowId\": \"$ESCROW_ID\",
    \"provider\": \"MTN_MOMO\",
    \"phoneNumber\": \"0242222222\"
  }")

PAYMENT_REFERENCE=$(echo "$FUND_DIRECT_RESPONSE" | jq -r '.paymentReference')
FUND_MESSAGE=$(echo "$FUND_DIRECT_RESPONSE" | jq -r '.message')

if [ "$PAYMENT_REFERENCE" != "null" ] && [[ "$PAYMENT_REFERENCE" == ESC-* ]]; then
    print_success "MTN payment request sent"
    print_info "Payment reference: $PAYMENT_REFERENCE"
    print_info "$FUND_MESSAGE"
    export PAYMENT_REFERENCE
else
    print_error "Failed to initiate direct funding"
    echo "$FUND_DIRECT_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 6: SIMULATE MTN WEBHOOK - DIRECT FUNDING
################################################################################

print_header "6. MTN WEBHOOK - CONFIRM DIRECT PAYMENT"
print_test "Simulate buyer approving payment on phone"

print_info "🆕 NEW WEBHOOK: POST /webhooks/momo/mtn-direct"
print_info "Webhook receives: $PAYMENT_REFERENCE"

# Wait 2 seconds to simulate real MTN delay
sleep 2

WEBHOOK_RESPONSE=$(curl -s -X POST "$BASE_URL/webhooks/momo/mtn-direct" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$PAYMENT_REFERENCE\",
    \"status\": \"SUCCESSFUL\",
    \"amount\": 50,
    \"currency\": \"GHS\",
    \"financialTransactionId\": \"MTN-$(date +%s)\"
  }")

WEBHOOK_STATUS=$(echo "$WEBHOOK_RESPONSE" | jq -r '.status')

if [ "$WEBHOOK_STATUS" = "success" ]; then
    print_success "Webhook processed - escrow funded"
    print_info "Escrow status: PENDING → FUNDED"
    print_info "Money locked in escrow hold"
else
    print_error "Failed to process webhook"
    echo "$WEBHOOK_RESPONSE" | jq .
    exit 1
fi

# Wait for database to update
sleep 1

################################################################################
# TEST 7: VERIFY ESCROW FUNDED
################################################################################

print_header "7. ESCROW VERIFICATION - CHECK STATUS"
print_test "Verify escrow is now FUNDED"

ESCROW_CHECK=$(curl -s -X GET "$BASE_URL/escrow/$ESCROW_ID" \
  -H "Authorization: Bearer $BUYER_TOKEN")

CURRENT_STATUS=$(echo "$ESCROW_CHECK" | jq -r '.status')

if [ "$CURRENT_STATUS" = "FUNDED" ]; then
    print_success "Escrow successfully funded via direct payment"
    print_info "Status: FUNDED ✅"
    print_info "Auto-release: 30 days from now"
else
    print_error "Escrow not funded. Status: $CURRENT_STATUS"
    echo "$ESCROW_CHECK" | jq .
    exit 1
fi

################################################################################
# TEST 8: RELEASE ESCROW DIRECTLY (NEW ENDPOINT)
################################################################################

print_header "8. DIRECT ESCROW - RELEASE TO SELLER MTN"
print_test "Release escrow directly to seller phone (no wallet)"

print_info "🆕 NEW ENDPOINT: POST /escrow/release-direct"
print_info "This pays directly to seller phone - no wallet credit"

RELEASE_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow/release-direct" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"escrowId\": \"$ESCROW_ID\",
    \"pin\": \"1357\"
  }")

RELEASE_STATUS=$(echo "$RELEASE_RESPONSE" | jq -r '.status')
RELEASE_MESSAGE=$(echo "$RELEASE_RESPONSE" | jq -r '.message')

if [ "$RELEASE_STATUS" = "COMPLETED" ]; then
    print_success "🎉 DIRECT ESCROW RELEASED!"
    print_info "Status: FUNDED → COMPLETED"
    print_info "$RELEASE_MESSAGE"
    print_info "MTN payout initiated to seller: 0243333333"
else
    print_error "Failed to release escrow"
    echo "$RELEASE_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 9: SIMULATE MTN DISBURSEMENT WEBHOOK
################################################################################

print_header "9. MTN WEBHOOK - CONFIRM SELLER PAYOUT"
print_test "Simulate MTN confirming seller received money"

DISBURSEMENT_REF="REL-${ESCROW_ID:0:8}"

DISBURSEMENT_WEBHOOK=$(curl -s -X POST "$BASE_URL/webhooks/momo/mtn-direct" \
  -H "Content-Type: application/json" \
  -d "{
    \"externalId\": \"$DISBURSEMENT_REF\",
    \"status\": \"SUCCESSFUL\",
    \"amount\": 50,
    \"currency\": \"GHS\",
    \"financialTransactionId\": \"MTN-PAYOUT-$(date +%s)\"
  }")

DISBURSEMENT_STATUS=$(echo "$DISBURSEMENT_WEBHOOK" | jq -r '.status')

if [ "$DISBURSEMENT_STATUS" = "success" ]; then
    print_success "Seller payout confirmed"
    print_info "Seller received GHS 50 on phone: 0243333333"
else
    print_error "Failed to process disbursement webhook"
    echo "$DISBURSEMENT_WEBHOOK" | jq .
fi

################################################################################
# TEST 10: VERIFY FINAL ESCROW STATUS
################################################################################

print_header "10. FINAL VERIFICATION"
print_test "Verify complete escrow lifecycle"

FINAL_CHECK=$(curl -s -X GET "$BASE_URL/escrow/$ESCROW_ID" \
  -H "Authorization: Bearer $BUYER_TOKEN")

FINAL_STATUS=$(echo "$FINAL_CHECK" | jq -r '.status')
COMPLETED_AT=$(echo "$FINAL_CHECK" | jq -r '.completedAt')

if [ "$FINAL_STATUS" = "COMPLETED" ] && [ "$COMPLETED_AT" != "null" ]; then
    print_success "Escrow lifecycle complete"
    print_info "Final status: COMPLETED ✅"
    print_info "Completed at: $COMPLETED_AT"
else
    print_error "Escrow not in expected state"
    echo "$FINAL_CHECK" | jq .
    exit 1
fi

################################################################################
# TEST 11: HEALTH CHECK
################################################################################

print_header "11. SYSTEM HEALTH CHECK"
print_test "Verify backend is healthy"

HEALTH_RESPONSE=$(curl -s -X GET "$BASE_URL/health/liveness")
HEALTH_STATUS=$(echo "$HEALTH_RESPONSE" | jq -r '.status')

if [ "$HEALTH_STATUS" = "ok" ]; then
    print_success "System health: OK"
else
    print_error "System health check failed"
    echo "$HEALTH_RESPONSE" | jq .
fi

################################################################################
# SUMMARY
################################################################################

echo -e "\n${BLUE}========================================${NC}"
echo -e "${BLUE}TEST SUMMARY${NC}"
echo -e "${BLUE}========================================${NC}"
echo -e "${GREEN}✅ Passed: $PASSED_TESTS${NC}"
echo -e "${RED}❌ Failed: $FAILED_TESTS${NC}"
echo -e "${BLUE}📊 Total:  $TOTAL_TESTS${NC}"
echo ""

if [ $FAILED_TESTS -eq 0 ]; then
    echo -e "${GREEN}🎉 ALL DIRECT ESCROW TESTS PASSED!${NC}\n"
    echo -e "${BLUE}============================================${NC}"
    echo -e "${BLUE}DIRECT ESCROW FLOW VERIFIED${NC}"
    echo -e "${BLUE}============================================${NC}"
    echo ""
    echo -e "${GREEN}✅ Buyer pays directly from MTN (no wallet)${NC}"
    echo -e "${GREEN}✅ Money locked in escrow${NC}"
    echo -e "${GREEN}✅ Seller receives directly on phone${NC}"
    echo -e "${GREEN}✅ Zero wallet pre-loading required${NC}"
    echo -e "${GREEN}✅ Webhooks processed correctly${NC}"
    echo ""
    echo -e "${BLUE}Key Differences from Old Flow:${NC}"
    echo -e "  OLD: Deposit → Wallet → Fund Escrow → Release → Wallet → Withdraw"
    echo -e "  ${GREEN}NEW: MTN Pay → Escrow → MTN Payout (Direct!)${NC}"
    echo ""
    exit 0
else
    echo -e "${RED}❌ SOME TESTS FAILED${NC}\n"
    exit 1
fi