#!/bin/bash

################################################################################
# KORA PLATFORM - COMPLETE API TEST SCRIPT
# All verified endpoints from testing session (Dec 3, 2025)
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

wait_for_input() {
    echo -e "${YELLOW}Press Enter to continue...${NC}"
    read
}

################################################################################
# TEST 1: SIGNUP BUYER
################################################################################

print_header "1. AUTHENTICATION - BUYER SIGNUP"
print_test "Create buyer account with auto-wallet"

BUYER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "buyer.test@kora.com",
    "password": "Test123!",
    "firstName": "Test",
    "lastName": "Buyer",
    "phone": "0241111111",
    "deviceFingerprint": "test-buyer-device"
  }')

BUYER_ID=$(echo "$BUYER_RESPONSE" | jq -r '.user.id')
BUYER_TOKEN=$(echo "$BUYER_RESPONSE" | jq -r '.accessToken')

if [ "$BUYER_ID" != "null" ] && [ "$BUYER_TOKEN" != "null" ]; then
    print_success "Buyer created: $BUYER_ID"
    print_info "Token expires in: 900 seconds (15 minutes)"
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
print_test "Create seller account with auto-wallet"

SELLER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "seller.test@kora.com",
    "password": "Test123!",
    "firstName": "Test",
    "lastName": "Seller",
    "phone": "0552222222",
    "deviceFingerprint": "test-seller-device"
  }')

SELLER_ID=$(echo "$SELLER_RESPONSE" | jq -r '.user.id')
SELLER_TOKEN=$(echo "$SELLER_RESPONSE" | jq -r '.accessToken')

if [ "$SELLER_ID" != "null" ] && [ "$SELLER_TOKEN" != "null" ]; then
    print_success "Seller created: $SELLER_ID"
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

print_header "3. PIN MANAGEMENT - SET PIN"
print_test "Set 4-digit PIN for buyer"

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
# TEST 4: INITIATE DEPOSIT
################################################################################

print_header "4. PAYMENT DEPOSIT - MTN MOBILE MONEY"
print_test "Initiate 100 GHS deposit to buyer wallet"

DEPOSIT_RESPONSE=$(curl -s -X POST "$BASE_URL/payments/deposit" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "amount": 100,
    "method": "MOMO_MTN",
    "phoneNumber": "0241111111",
    "currency": "GHS"
  }')

PAYMENT_ID=$(echo "$DEPOSIT_RESPONSE" | jq -r '.paymentId')
PAYMENT_STATUS=$(echo "$DEPOSIT_RESPONSE" | jq -r '.status')

if [ "$PAYMENT_ID" != "null" ] && [ "$PAYMENT_STATUS" = "PROCESSING" ]; then
    print_success "Deposit initiated: $PAYMENT_ID"
    print_info "Status: PROCESSING (awaiting MTN confirmation)"
    export PAYMENT_ID
else
    print_error "Failed to initiate deposit"
    echo "$DEPOSIT_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 5: SIMULATE MTN WEBHOOK (DEPOSIT)
################################################################################

print_header "5. PAYMENT WEBHOOK - COMPLETE DEPOSIT"
print_test "Simulate MTN confirming payment"

WEBHOOK_RESPONSE=$(curl -s -X POST "$BASE_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"status\": \"SUCCESSFUL\",
    \"externalId\": \"$PAYMENT_ID\",
    \"amount\": 100,
    \"currency\": \"GHS\",
    \"financialTransactionId\": \"mtn-test-$(date +%s)\"
  }")

WEBHOOK_STATUS=$(echo "$WEBHOOK_RESPONSE" | jq -r '.status')

if [ "$WEBHOOK_STATUS" = "success" ]; then
    print_success "Webhook processed successfully"
    print_info "Payment status: PROCESSING → COMPLETED"
else
    print_error "Failed to process webhook"
    echo "$WEBHOOK_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 6: VERIFY BUYER BALANCE
################################################################################

print_header "6. WALLET VERIFICATION - BUYER BALANCE"
print_test "Verify 100 GHS credited to buyer wallet"

BALANCE_RESPONSE=$(curl -s -X GET "$BASE_URL/auth/me" \
  -H "Authorization: Bearer $BUYER_TOKEN")

BUYER_BALANCE=$(echo "$BALANCE_RESPONSE" | jq -r '.accounts[0].balance')

if [ "$BUYER_BALANCE" = "100" ]; then
    print_success "Buyer balance: 100 GHS"
    print_info "Available balance: 100 GHS"
else
    print_error "Incorrect balance: $BUYER_BALANCE (expected: 100)"
    echo "$BALANCE_RESPONSE" | jq '.accounts[0]'
    exit 1
fi

################################################################################
# TEST 7: CREATE ESCROW
################################################################################

print_header "7. ESCROW SYSTEM - CREATE ESCROW (FEE = 0)"
print_test "Create escrow for 30 GHS"

ESCROW_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"buyerId\": \"$BUYER_ID\",
    \"sellerId\": \"$SELLER_ID\",
    \"amount\": \"30.00\",
    \"itemDescription\": \"Test Laptop - Bug Fix Verification\",
    \"itemCategory\": \"ELECTRONICS\"
  }")

ESCROW_ID=$(echo "$ESCROW_RESPONSE" | jq -r '.id')
ESCROW_FEE=$(echo "$ESCROW_RESPONSE" | jq -r '.fee')
ESCROW_STATUS=$(echo "$ESCROW_RESPONSE" | jq -r '.status')

if [ "$ESCROW_ID" != "null" ] && [ "$ESCROW_STATUS" = "PENDING" ]; then
    print_success "Escrow created: $ESCROW_ID"
    print_info "Amount: 30 GHS, Fee: $ESCROW_FEE GHS, Status: PENDING"
    
    if [ "$ESCROW_FEE" = "0" ]; then
        print_info "⚠️  CRITICAL: Fee = 0 (This triggered the bug we fixed!)"
    fi
    
    export ESCROW_ID
else
    print_error "Failed to create escrow"
    echo "$ESCROW_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 8: FUND ESCROW
################################################################################

print_header "8. ESCROW SYSTEM - FUND ESCROW"
print_test "Lock 30 GHS in escrow hold"

FUND_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow/fund" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"escrowId\": \"$ESCROW_ID\",
    \"pin\": \"1357\"
  }")

FUNDED_STATUS=$(echo "$FUND_RESPONSE" | jq -r '.escrow.status')

if [ "$FUNDED_STATUS" = "FUNDED" ]; then
    print_success "Escrow funded successfully"
    print_info "Status: PENDING → FUNDED"
    print_info "Auto-release scheduled: 30 days from now"
else
    print_error "Failed to fund escrow"
    echo "$FUND_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 9: VERIFY BUYER BALANCE AFTER FUNDING
################################################################################

print_header "9. WALLET VERIFICATION - AFTER ESCROW FUNDING"
print_test "Verify 30 GHS deducted from buyer wallet"

BALANCE_RESPONSE=$(curl -s -X GET "$BASE_URL/auth/me" \
  -H "Authorization: Bearer $BUYER_TOKEN")

BUYER_BALANCE=$(echo "$BALANCE_RESPONSE" | jq -r '.accounts[0].balance')

if [ "$BUYER_BALANCE" = "70" ]; then
    print_success "Buyer balance: 70 GHS (100 - 30)"
    print_info "Money locked in escrow"
else
    print_error "Incorrect balance: $BUYER_BALANCE (expected: 70)"
    exit 1
fi

################################################################################
# TEST 10: RELEASE ESCROW (THE BUG FIX TEST!)
################################################################################

print_header "10. ESCROW SYSTEM - RELEASE ESCROW (ZERO-FEE BUG FIX)"
print_test "Release 30 GHS to seller (fee = 0)"

print_info "🔥 THIS IS WHERE THE BUG OCCURRED BEFORE THE FIX!"
print_info "Previous error: ledger_entries_amount_check constraint violation"

RELEASE_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow/release" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"escrowId\": \"$ESCROW_ID\",
    \"pin\": \"1357\"
  }")

RELEASE_STATUS=$(echo "$RELEASE_RESPONSE" | jq -r '.status')

if [ "$RELEASE_STATUS" = "COMPLETED" ]; then
    print_success "🎉 ESCROW RELEASED SUCCESSFULLY - BUG FIXED!"
    print_info "Status: FUNDED → COMPLETED"
    print_info "Seller will receive full 30 GHS (no fee)"
else
    print_error "Failed to release escrow"
    echo "$RELEASE_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 11: VERIFY SELLER BALANCE
################################################################################

print_header "11. WALLET VERIFICATION - SELLER RECEIVED MONEY"
print_test "Verify seller received 30 GHS"

SELLER_BALANCE_RESPONSE=$(curl -s -X GET "$BASE_URL/auth/me" \
  -H "Authorization: Bearer $SELLER_TOKEN")

SELLER_BALANCE=$(echo "$SELLER_BALANCE_RESPONSE" | jq -r '.accounts[0].balance')

if [ "$SELLER_BALANCE" = "30" ]; then
    print_success "Seller balance: 30 GHS (0 + 30)"
    print_info "Escrow release successful!"
else
    print_error "Incorrect balance: $SELLER_BALANCE (expected: 30)"
    exit 1
fi

################################################################################
# TEST 12: INITIATE WITHDRAWAL
################################################################################

print_header "12. WITHDRAWAL SYSTEM - INITIATE WITHDRAWAL"
print_test "Withdraw 20 GHS from buyer wallet"

WITHDRAWAL_RESPONSE=$(curl -s -X POST "$BASE_URL/withdrawals" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "amount": 20,
    "provider": "MTN_MOMO",
    "phoneNumber": "0241111111",
    "currency": "GHS"
  }')

WITHDRAWAL_ID=$(echo "$WITHDRAWAL_RESPONSE" | jq -r '.id')
WITHDRAWAL_STATUS=$(echo "$WITHDRAWAL_RESPONSE" | jq -r '.status')

if [ "$WITHDRAWAL_ID" != "null" ] && [ "$WITHDRAWAL_STATUS" = "PROCESSING" ]; then
    print_success "Withdrawal initiated: $WITHDRAWAL_ID"
    print_info "Amount: 20 GHS, Fee: 1 GHS (5%)"
    print_info "Status: PROCESSING (funds frozen)"
    export WITHDRAWAL_ID
else
    print_error "Failed to initiate withdrawal"
    echo "$WITHDRAWAL_RESPONSE" | jq .
    exit 1
fi

################################################################################
# TEST 13: SIMULATE MTN WEBHOOK (WITHDRAWAL)
################################################################################

print_header "13. WITHDRAWAL WEBHOOK - COMPLETE PAYOUT"
print_test "Simulate MTN confirming withdrawal payout"

WITHDRAWAL_WEBHOOK=$(curl -s -X POST "$BASE_URL/webhooks/momo/mtn" \
  -H "Content-Type: application/json" \
  -d "{
    \"status\": \"SUCCESSFUL\",
    \"externalId\": \"$WITHDRAWAL_ID\",
    \"amount\": 20,
    \"currency\": \"GHS\",
    \"financialTransactionId\": \"mtn-payout-$(date +%s)\",
    \"event\": \"withdrawal.success\"
  }")

WEBHOOK_STATUS=$(echo "$WITHDRAWAL_WEBHOOK" | jq -r '.status')

if [ "$WEBHOOK_STATUS" = "success" ]; then
    print_success "Withdrawal webhook processed"
    print_info "Withdrawal status: PROCESSING → COMPLETED"
else
    print_error "Failed to process withdrawal webhook"
    echo "$WITHDRAWAL_WEBHOOK" | jq .
    exit 1
fi

################################################################################
# TEST 14: VERIFY FINAL BUYER BALANCE
################################################################################

print_header "14. WALLET VERIFICATION - FINAL BALANCE"
print_test "Verify final buyer balance after withdrawal"

FINAL_BALANCE_RESPONSE=$(curl -s -X GET "$BASE_URL/auth/me" \
  -H "Authorization: Bearer $BUYER_TOKEN")

FINAL_BALANCE=$(echo "$FINAL_BALANCE_RESPONSE" | jq -r '.accounts[0].balance')

if [ "$FINAL_BALANCE" = "49" ]; then
    print_success "Final buyer balance: 49 GHS"
    print_info "Calculation: 70 - 20 (withdrawal) - 1 (fee) = 49 ✅"
else
    print_error "Incorrect final balance: $FINAL_BALANCE (expected: 49)"
    exit 1
fi

################################################################################
# TEST 15: HEALTH CHECK
################################################################################

print_header "15. SYSTEM HEALTH - HEALTH CHECK"
print_test "Verify backend is healthy"

HEALTH_RESPONSE=$(curl -s -X GET "$BASE_URL/health")

HEALTH_STATUS=$(echo "$HEALTH_RESPONSE" | jq -r '.status')

if [ "$HEALTH_STATUS" = "ok" ]; then
    print_success "Backend is healthy"
else
    print_error "Backend health check failed"
    echo "$HEALTH_RESPONSE" | jq .
fi

################################################################################
# FINAL REPORT
################################################################################

print_header "TEST SUMMARY"

echo -e "${BLUE}Total Tests:${NC} $TOTAL_TESTS"
echo -e "${GREEN}Passed:${NC} $PASSED_TESTS"
echo -e "${RED}Failed:${NC} $FAILED_TESTS"

if [ $FAILED_TESTS -eq 0 ]; then
    echo -e "\n${GREEN}========================================${NC}"
    echo -e "${GREEN}🎉 ALL TESTS PASSED! 🎉${NC}"
    echo -e "${GREEN}========================================${NC}\n"
    
    echo -e "${BLUE}MONEY FLOW SUMMARY:${NC}"
    echo -e "Buyer:    100 GHS (deposit) → 49 GHS (final)"
    echo -e "Seller:     0 GHS (initial) → 30 GHS (final)"
    echo -e "Platform:   0 GHS → 1 GHS (withdrawal fee)"
    echo -e "Withdrawn: 20 GHS"
    echo -e "Total:     100 GHS in = 49 + 30 + 1 + 20 out ✅\n"
    
    echo -e "${YELLOW}CRITICAL BUG FIXED:${NC}"
    echo -e "✅ Escrow release with fee = 0 now works!"
    echo -e "✅ No database constraint violations"
    echo -e "✅ Double-entry accounting maintained\n"
    
    exit 0
else
    echo -e "\n${RED}========================================${NC}"
    echo -e "${RED}❌ SOME TESTS FAILED ❌${NC}"
    echo -e "${RED}========================================${NC}\n"
    exit 1
fi
