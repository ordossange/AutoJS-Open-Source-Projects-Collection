#!/bin/bash
# Apply USER_WALLET → LIABILITY migration to all code files

set -e

echo "=========================================="
echo "Applying USER_WALLET → LIABILITY Migration"
echo "=========================================="
echo ""

cd ~/Projects/kora-platform/apps/backend

# Backup files first
echo "Creating backups..."
cp src/accounting/accounting.service.ts src/accounting/accounting.service.ts.backup
cp src/withdrawal/withdrawal.service.ts src/withdrawal/withdrawal.service.ts.backup
cp src/payment/payment.service.ts src/payment/payment.service.ts.backup
[ -f src/auth/auth.service.ts ] && cp src/auth/auth.service.ts src/auth/auth.service.ts.backup
echo "✅ Backups created (.backup files)"
echo ""

# 1. Update accounting.service.ts - getUserWallet method
echo "1. Updating accounting.service.ts..."
sed -i '/getUserWallet/,/^  }$/ s/type: AccountType\.ASSET,/type: AccountType.LIABILITY,/' src/accounting/accounting.service.ts
echo "   ✅ getUserWallet method updated"

# 2. Update withdrawal.service.ts - raw SQL query
echo "2. Updating withdrawal.service.ts..."
sed -i "s/AND type = 'ASSET'/AND type = 'LIABILITY'/g" src/withdrawal/withdrawal.service.ts
echo "   ✅ Raw SQL queries updated"

# 3. Update payment.service.ts - userAccount queries
echo "3. Updating payment.service.ts..."
# Find and replace in deposit/payment functions
sed -i '/const userAccount = await this.prisma.account.findFirst/,/});/ s/type: '\''ASSET'\''/type: '\''LIABILITY'\''/' src/payment/payment.service.ts
sed -i '/const userAccount = await this.prisma.account.findFirst/,/});/ s/type: AccountType\.ASSET/type: AccountType.LIABILITY/' src/payment/payment.service.ts
echo "   ✅ User account queries updated"

# 4. Update auth.service.ts if it exists
if [ -f src/auth/auth.service.ts ]; then
    echo "4. Updating auth.service.ts..."
    # Update account creation in signup/registration
    sed -i '/accounts:.*create:/,/}/ s/type: AccountType\.ASSET/type: AccountType.LIABILITY/' src/auth/auth.service.ts
    sed -i '/accounts:.*create:/,/}/ s/type: '\''ASSET'\''/type: '\''LIABILITY'\''/' src/auth/auth.service.ts
    echo "   ✅ Auth service updated"
else
    echo "4. auth.service.ts not found - skipping"
fi

echo ""
echo "=========================================="
echo "Migration Applied Successfully"
echo "=========================================="
echo ""
echo "Changes made:"
echo "  ✅ accounting.service.ts - getUserWallet uses LIABILITY"
echo "  ✅ withdrawal.service.ts - SQL queries use LIABILITY"
echo "  ✅ payment.service.ts - user queries use LIABILITY"
echo "  ✅ auth.service.ts - account creation uses LIABILITY (if exists)"
echo ""
echo "Backup files created with .backup extension"
echo ""
echo "Next steps:"
echo "  1. Copy updated seed.ts:  cp /path/to/seed.ts prisma/seed.ts"
echo "  2. Reset database:        npx prisma migrate reset --force"
echo "  3. Run seed:              npx prisma db seed"
echo "  4. Test deposits:         USE_EXISTING_USER=true ./scripts/test-mtn-deposit-fixed.sh (2x)"
echo "  5. Test withdrawal:       ./scripts/test-mtn-withdrawal.sh"
echo "  6. Check balances:        npx ts-node scripts/check-all-accounts.ts"
echo ""
