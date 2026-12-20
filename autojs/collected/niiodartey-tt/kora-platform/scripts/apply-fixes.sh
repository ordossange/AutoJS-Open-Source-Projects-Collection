#!/bin/bash
# Quick script to apply all MTN deposit test fixes
# DO NOT RUN unless you've reviewed the fixes!

set -e

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m'

echo "=========================================="
echo "MTN DEPOSIT TEST - APPLY FIXES"
echo "=========================================="
echo ""

cd apps/backend

# Check if .FIXED files exist
if [ ! -f "src/payment/payment.service.FIXED.ts" ]; then
  echo -e "${RED}✗ payment.service.FIXED.ts not found${NC}"
  exit 1
fi

if [ ! -f "src/common/middleware/webhook-verification.middleware.FIXED.ts" ]; then
  echo -e "${RED}✗ webhook-verification.middleware.FIXED.ts not found${NC}"
  exit 1
fi

echo -e "${YELLOW}This will:${NC}"
echo "1. Backup current payment.service.ts"
echo "2. Backup current webhook-verification.middleware.ts"
echo "3. Apply fixed versions"
echo "4. Make test script executable"
echo ""
echo -e "${YELLOW}Files to modify:${NC}"
echo "  - src/payment/payment.service.ts"
echo "  - src/common/middleware/webhook-verification.middleware.ts"
echo ""
read -p "Continue? (y/N) " -n 1 -r
echo ""

if [[ ! $REPLY =~ ^[Yy]$ ]]; then
  echo "Aborted."
  exit 1
fi

echo ""
echo -e "${YELLOW}Step 1: Creating backups...${NC}"

# Create backups
cp src/payment/payment.service.ts src/payment/payment.service.ts.backup
echo "  ✓ Backed up payment.service.ts"

cp src/common/middleware/webhook-verification.middleware.ts \
   src/common/middleware/webhook-verification.middleware.ts.backup
echo "  ✓ Backed up webhook-verification.middleware.ts"

echo ""
echo -e "${YELLOW}Step 2: Applying fixes...${NC}"

# Apply fixes
cp src/payment/payment.service.FIXED.ts src/payment/payment.service.ts
echo "  ✓ Applied payment.service.ts fix (added autoComplete parameter)"

cp src/common/middleware/webhook-verification.middleware.FIXED.ts \
   src/common/middleware/webhook-verification.middleware.ts
echo "  ✓ Applied webhook-verification.middleware.ts fix (added debug logging)"

echo ""
echo -e "${YELLOW}Step 3: Making test script executable...${NC}"

chmod +x scripts/test-mtn-deposit-FINAL-FIX.sh
echo "  ✓ Made test-mtn-deposit-FINAL-FIX.sh executable"

echo ""
echo -e "${GREEN}=========================================="
echo "FIXES APPLIED SUCCESSFULLY!"
echo "==========================================${NC}"
echo ""
echo "Next steps:"
echo "1. Restart your backend:"
echo "   ${YELLOW}npm run start:dev${NC}"
echo ""
echo "2. Run the fixed test:"
echo "   ${YELLOW}./scripts/test-mtn-deposit-FINAL-FIX.sh${NC}"
echo ""
echo "Backup files created (in case you need to revert):"
echo "  - src/payment/payment.service.ts.backup"
echo "  - src/common/middleware/webhook-verification.middleware.ts.backup"
echo ""
