#!/bin/bash

################################################################################
# DEBUG: Why is escrow.fee = 0?
# This script checks all the places where fee could be getting lost
################################################################################

set -e

RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

BASE_URL="http://localhost:3000"

print_header() {
    echo -e "\n${BLUE}========================================${NC}"
    echo -e "${BLUE}$1${NC}"
    echo -e "${BLUE}========================================${NC}\n"
}

print_info() {
    echo -e "${YELLOW}ℹ️  $1${NC}"
}

print_error() {
    echo -e "${RED}❌ $1${NC}"
}

print_success() {
    echo -e "${GREEN}✅ $1${NC}"
}

################################################################################
# CHECK 1: Database schema - does escrow table have fee column?
################################################################################

print_header "1. CHECK DATABASE SCHEMA"

echo "Checking escrow table columns..."
SCHEMA=$(sudo docker exec -it kora-postgres psql -U kora_user -d kora_db -c "
SELECT column_name, data_type, column_default
FROM information_schema.columns
WHERE table_name = 'escrows' 
AND column_name IN ('fee', 'baseFee', 'vat', 'amount')
ORDER BY column_name;
")

echo "$SCHEMA"

# Check if fee column has a default value of 0
FEE_DEFAULT=$(echo "$SCHEMA" | grep "fee" | awk '{print $3}')
if [[ "$FEE_DEFAULT" == "0" || "$FEE_DEFAULT" == "'0'" ]]; then
    print_error "WARNING: fee column has DEFAULT 0 - this might override calculated fees!"
else
    print_success "fee column has no problematic default"
fi

################################################################################
# CHECK 2: Recent escrows - what fees are actually stored?
################################################################################

print_header "2. CHECK RECENT ESCROWS IN DATABASE"

echo "Fetching last 5 escrows..."
RECENT_ESCROWS=$(sudo docker exec -it kora-postgres psql -U kora_user -d kora_db -t -c "
SELECT 
  id,
  reference,
  amount,
  fee,
  \"baseFee\",
  vat,
  status,
  created_at
FROM escrows
ORDER BY created_at DESC
LIMIT 5;
")

echo "$RECENT_ESCROWS"

# Count how many have fee = 0
ZERO_FEE_COUNT=$(sudo docker exec -it kora-postgres psql -U kora_user -d kora_db -t -A -c "
SELECT COUNT(*) FROM escrows WHERE fee = 0;
")

TOTAL_ESCROWS=$(sudo docker exec -it kora-postgres psql -U kora_user -d kora_db -t -A -c "
SELECT COUNT(*) FROM escrows;
")

echo ""
print_info "Escrows with fee = 0: $ZERO_FEE_COUNT / $TOTAL_ESCROWS"

################################################################################
# CHECK 3: Test API endpoint directly with verbose logging
################################################################################

print_header "3. TEST ESCROW CREATION WITH VERBOSE OUTPUT"

# Create test users
echo "Creating test buyer..."
BUYER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "debug.buyer.'$(date +%s)'@kora.com",
    "password": "Test123!",
    "firstName": "Debug",
    "lastName": "Buyer",
    "phone": "024'$(date +%s | tail -c 8)'",
    "deviceFingerprint": "debug-buyer"
  }')

BUYER_ID=$(echo "$BUYER_RESPONSE" | jq -r '.user.id')
BUYER_TOKEN=$(echo "$BUYER_RESPONSE" | jq -r '.accessToken')

echo "Creating test seller..."
SELLER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/signup" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "debug.seller.'$(date +%s)'@kora.com",
    "password": "Test123!",
    "firstName": "Debug",
    "lastName": "Seller",
    "phone": "025'$(date +%s | tail -c 8)'",
    "deviceFingerprint": "debug-seller"
  }')

SELLER_ID=$(echo "$SELLER_RESPONSE" | jq -r '.user.id')

if [ "$BUYER_ID" = "null" ] || [ "$SELLER_ID" = "null" ]; then
    print_error "Failed to create test users"
    exit 1
fi

print_success "Test users created"
echo "  Buyer: $BUYER_ID"
echo "  Seller: $SELLER_ID"

echo ""
echo "Creating escrow for GH₵ 100 (should have ~GH₵ 3.45 fee)..."
echo ""

ESCROW_RESPONSE=$(curl -s -X POST "$BASE_URL/escrow" \
  -H "Authorization: Bearer $BUYER_TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"buyerId\": \"$BUYER_ID\",
    \"sellerId\": \"$SELLER_ID\",
    \"amount\": \"100.00\",
    \"itemDescription\": \"Debug Test Item\",
    \"itemCategory\": \"ELECTRONICS\"
  }")

echo "FULL API RESPONSE:"
echo "$ESCROW_RESPONSE" | jq .

echo ""
echo "FEE DETAILS FROM RESPONSE:"
ESCROW_ID=$(echo "$ESCROW_RESPONSE" | jq -r '.id')
ESCROW_AMOUNT=$(echo "$ESCROW_RESPONSE" | jq -r '.amount')
ESCROW_FEE=$(echo "$ESCROW_RESPONSE" | jq -r '.fee')
ESCROW_BASE_FEE=$(echo "$ESCROW_RESPONSE" | jq -r '.baseFee')
ESCROW_VAT=$(echo "$ESCROW_RESPONSE" | jq -r '.vat')

echo "  Escrow ID: $ESCROW_ID"
echo "  Amount: $ESCROW_AMOUNT"
echo "  Fee: $ESCROW_FEE"
echo "  Base Fee: $ESCROW_BASE_FEE"
echo "  VAT: $ESCROW_VAT"

################################################################################
# CHECK 4: Verify what's actually in database
################################################################################

print_header "4. VERIFY DATABASE RECORD"

echo "Querying database for escrow $ESCROW_ID..."
DB_RECORD=$(sudo docker exec -it kora-postgres psql -U kora_user -d kora_db -c "
SELECT 
  id,
  reference,
  amount,
  fee,
  \"baseFee\",
  vat,
  \"feePercentage\"
FROM escrows
WHERE id = '$ESCROW_ID';
")

echo "$DB_RECORD"

################################################################################
# CHECK 5: Check application logs for fee calculation
################################################################################

print_header "5. CHECK APPLICATION LOGS"

print_info "Checking backend logs for fee calculation..."
print_info "Look for log entries like:"
echo "  - 'No fee configuration found, using fallback 2%'"
echo "  - 'Created escrow ...'"
echo ""
echo "Recent logs (last 20 lines):"
echo ""
docker logs kora-backend --tail 20 2>&1 | grep -i "fee\|escrow\|created" || echo "No fee-related logs found"

################################################################################
# SUMMARY
################################################################################

print_header "6. DIAGNOSIS SUMMARY"

if [ "$ESCROW_FEE" = "0" ] || [ "$ESCROW_FEE" = "0.00" ]; then
    print_error "PROBLEM CONFIRMED: Fee is still 0"
    echo ""
    echo "Possible causes:"
    echo "  1. ❌ CreateEscrowDto includes 'fee: 0' override"
    echo "  2. ❌ Fee calculation try-catch fails silently"
    echo "  3. ❌ Database schema has DEFAULT 0 constraint"
    echo "  4. ❌ FeesService not properly injected"
    echo "  5. ❌ Fee configuration missing from database"
    echo ""
    echo "Next steps:"
    echo "  1. Check if dto.fee is being passed in CreateEscrowDto"
    echo "  2. Add logging to escrow.service.ts createEscrow method"
    echo "  3. Verify FeesService is in EscrowModule imports"
else
    print_success "FEE IS CALCULATED CORRECTLY: GH₵ $ESCROW_FEE"
    echo ""
    echo "Fee breakdown:"
    echo "  Base Fee: GH₵ $ESCROW_BASE_FEE"
    echo "  VAT: GH₵ $ESCROW_VAT"
    echo "  Total Fee: GH₵ $ESCROW_FEE"
    echo ""
    echo "Check fee_history table:"
    FEE_HISTORY=$(sudo docker exec -it kora-postgres psql -U kora_user -d kora_db -t -c "
    SELECT COUNT(*) FROM fee_history WHERE \"escrowId\" = '$ESCROW_ID';
    ")
    
    if [ "$FEE_HISTORY" -gt 0 ]; then
        print_success "Fee history recorded ✅"
    else
        print_error "Fee history NOT recorded ❌"
    fi
fi

echo ""
print_header "DEBUG COMPLETE"
