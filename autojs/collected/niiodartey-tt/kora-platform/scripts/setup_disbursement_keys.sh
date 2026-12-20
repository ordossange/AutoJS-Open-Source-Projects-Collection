#!/bin/bash

# Setup MTN Disbursement Keys (for withdrawals)

SUBSCRIPTION_KEY="$1"

if [ -z "$SUBSCRIPTION_KEY" ]; then
  echo "Usage: ./setup_disbursement_keys.sh YOUR_SUBSCRIPTION_KEY"
  exit 1
fi

API_URL="https://sandbox.momodeveloper.mtn.com"
API_USER=$(uuidgen | tr '[:upper:]' '[:lower:]')

echo "Creating Disbursement API User: $API_USER"

# Create API User
curl -s -X POST "${API_URL}/v1_0/apiuser" \
  -H "Content-Type: application/json" \
  -H "Ocp-Apim-Subscription-Key: ${SUBSCRIPTION_KEY}" \
  -H "X-Reference-Id: ${API_USER}" \
  -d '{"providerCallbackHost":"webhook.example.com"}' > /dev/null

echo "✓ API User created"
sleep 2

# Generate API Key
echo "Generating API Key..."
API_KEY=$(curl -s -X POST "${API_URL}/v1_0/apiuser/${API_USER}/apikey" \
  -H "Ocp-Apim-Subscription-Key: ${SUBSCRIPTION_KEY}" \
  -H "Content-Length: 0" \
  -d '' | jq -r '.apiKey')

if [ -z "$API_KEY" ] || [ "$API_KEY" = "null" ]; then
  echo "✗ Failed to generate API Key"
  exit 1
fi

echo "✓ API Key generated"
echo ""
echo "# Disbursement Keys (for withdrawals) - Add to .env:"
echo "MOMO_MTN_DISBURSEMENT_API_USER=\"${API_USER}\""
echo "MOMO_MTN_DISBURSEMENT_API_KEY=\"${API_KEY}\""
echo ""
echo "# For your withdrawal service, also set these as defaults:"
echo "MOMO_MTN_API_USER=\"${API_USER}\""
echo "MOMO_MTN_API_KEY=\"${API_KEY}\""
