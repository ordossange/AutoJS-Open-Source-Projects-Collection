#!/bin/bash

# MTN MoMo Sandbox Setup Script
# Generates NEW API credentials after Nov 18, 2025 reset

set -e

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
BLUE='\033[0;34m'
NC='\033[0m'

echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}MTN MoMo Sandbox Credential Setup${NC}"
echo -e "${BLUE}Post Nov 18, 2025 Reset${NC}"
echo -e "${BLUE}========================================${NC}"
echo ""

# Step 1: Get Subscription Key
echo -e "${YELLOW}Step 1: Get your Subscription Key${NC}"
echo ""
echo "1. Go to: https://momodeveloper.mtn.com/developer"
echo "2. Sign in / Create account"
echo "3. Go to 'My Profile' → 'Primary Key' or 'Secondary Key'"
echo "4. Copy your subscription key"
echo ""
read -p "Enter your Subscription Key: " SUBSCRIPTION_KEY

if [ -z "$SUBSCRIPTION_KEY" ]; then
  echo -e "${RED}Error: Subscription key cannot be empty${NC}"
  exit 1
fi

echo ""
echo -e "${YELLOW}Step 2: Which product do you need?${NC}"
echo "1) Collections (for deposits) - Already working"
echo "2) Disbursements (for withdrawals) - NEW"
echo "3) Both (recommended)"
echo ""
read -p "Select option (1-3): " PRODUCT_CHOICE

API_URL="https://sandbox.momodeveloper.mtn.com"

# Function to create API user and key
create_credentials() {
  local PRODUCT=$1
  local PRODUCT_NAME=$2
  
  echo ""
  echo -e "${YELLOW}Creating ${PRODUCT_NAME} credentials...${NC}"
  
  # Generate UUID for API User
  API_USER=$(uuidgen 2>/dev/null || cat /proc/sys/kernel/random/uuid | tr '[:upper:]' '[:lower:]')
  echo "  API User: $API_USER"
  
  # Create API User
  echo "  Creating API user..."
  RESPONSE=$(curl -s -w "\n%{http_code}" -X POST \
    "${API_URL}/${PRODUCT}/v1_0/apiuser" \
    -H "Content-Type: application/json" \
    -H "Ocp-Apim-Subscription-Key: ${SUBSCRIPTION_KEY}" \
    -H "X-Reference-Id: ${API_USER}" \
    -d '{
      "providerCallbackHost": "webhook.example.com"
    }')
  
  HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
  
  if [ "$HTTP_CODE" != "201" ]; then
    echo -e "${RED}  ✗ Failed to create API User (HTTP $HTTP_CODE)${NC}"
    echo "$RESPONSE" | head -n -1
    return 1
  fi
  
  echo -e "${GREEN}  ✓ API User created${NC}"
  
  # Generate API Key
  echo "  Generating API key..."
  RESPONSE=$(curl -s -w "\n%{http_code}" -X POST \
    "${API_URL}/${PRODUCT}/v1_0/apiuser/${API_USER}/apikey" \
    -H "Ocp-Apim-Subscription-Key: ${SUBSCRIPTION_KEY}")
  
  HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
  BODY=$(echo "$RESPONSE" | head -n -1)
  
  if [ "$HTTP_CODE" != "201" ]; then
    echo -e "${RED}  ✗ Failed to generate API Key (HTTP $HTTP_CODE)${NC}"
    echo "$BODY"
    return 1
  fi
  
  API_KEY=$(echo "$BODY" | jq -r '.apiKey')
  echo -e "${GREEN}  ✓ API Key generated${NC}"
  
  # Export for use
  if [ "$PRODUCT" = "collection" ]; then
    COLLECTION_API_USER="$API_USER"
    COLLECTION_API_KEY="$API_KEY"
  else
    DISBURSEMENT_API_USER="$API_USER"
    DISBURSEMENT_API_KEY="$API_KEY"
  fi
}

# Create credentials based on choice
case $PRODUCT_CHOICE in
  1)
    create_credentials "collection" "Collections"
    ;;
  2)
    create_credentials "disbursement" "Disbursements"
    ;;
  3)
    create_credentials "collection" "Collections"
    create_credentials "disbursement" "Disbursements"
    ;;
  *)
    echo -e "${RED}Invalid choice${NC}"
    exit 1
    ;;
esac

echo ""
echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}CREDENTIALS GENERATED SUCCESSFULLY${NC}"
echo -e "${BLUE}========================================${NC}"
echo ""

# Generate .env content
ENV_FILE="mtn_credentials.env"

cat > "$ENV_FILE" << EOF
# ========================================
# MTN MoMo Sandbox Credentials
# Generated: $(date)
# ========================================

# API Base URL
MOMO_MTN_API_URL="https://sandbox.momodeveloper.mtn.com"

# Subscription Key (same for all products)
MOMO_MTN_SUBSCRIPTION_KEY="${SUBSCRIPTION_KEY}"

EOF

if [ ! -z "$COLLECTION_API_USER" ]; then
  cat >> "$ENV_FILE" << EOF
# Collections (Deposits) - For receiving payments
MOMO_MTN_COLLECTION_API_USER="${COLLECTION_API_USER}"
MOMO_MTN_COLLECTION_API_KEY="${COLLECTION_API_KEY}"

EOF
fi

if [ ! -z "$DISBURSEMENT_API_USER" ]; then
  cat >> "$ENV_FILE" << EOF
# Disbursements (Withdrawals) - For sending payouts
MOMO_MTN_DISBURSEMENT_API_USER="${DISBURSEMENT_API_USER}"
MOMO_MTN_DISBURSEMENT_API_KEY="${DISBURSEMENT_API_KEY}"

EOF
fi

cat >> "$ENV_FILE" << EOF
# For backward compatibility, use disbursement creds as default
# (Your withdrawal service uses these)
MOMO_MTN_API_USER="${DISBURSEMENT_API_USER:-$COLLECTION_API_USER}"
MOMO_MTN_API_KEY="${DISBURSEMENT_API_KEY:-$COLLECTION_API_KEY}"

# Callback URL (will be registered with MTN)
MOMO_MTN_CALLBACK_URL="https://your-domain.com/webhooks/momo/mtn"
EOF

echo -e "${GREEN}✓ Credentials saved to: ${ENV_FILE}${NC}"
echo ""
echo -e "${YELLOW}========================================${NC}"
echo -e "${YELLOW}ADD TO YOUR .env FILE:${NC}"
echo -e "${YELLOW}========================================${NC}"
echo ""
cat "$ENV_FILE"
echo ""
echo -e "${YELLOW}========================================${NC}"
echo -e "${YELLOW}NEXT STEPS:${NC}"
echo -e "${YELLOW}========================================${NC}"
echo ""
echo "1. Copy the content above to: apps/backend/.env"
echo ""
echo "2. Update your config (apps/backend/src/config/app.config.ts):"
echo "   Make sure it reads these env variables"
echo ""
echo "3. Restart your backend:"
echo "   cd apps/backend"
echo "   npm run start:dev"
echo ""
echo "4. Test the credentials:"
echo "   ./test_mtn_connection.sh"
echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}IMPORTANT NOTES:${NC}"
echo -e "${GREEN}========================================${NC}"
echo ""
echo "• These are SANDBOX credentials only"
echo "• They will work for testing withdrawals"
echo "• Sandbox uses EUR currency (automatically handled)"
echo "• Test phone: +233241234567 (sandbox test number)"
echo ""
echo "For production:"
echo "• You'll need to register as a business partner"
echo "• Production credentials use different endpoints"
echo "• Production uses local currency (GHS)"
echo ""
