#!/bin/bash
# scripts/migrate-add-fingerprint-salt.sh
# 
# CRITICAL MIGRATION: Add FINGERPRINT_SALT to existing deployments
# 
# This script:
# 1. Checks if FINGERPRINT_SALT exists in .env
# 2. Generates a secure salt if missing
# 3. Updates .env file
# 4. Restarts backend service
#
# IMPORTANT: Run this BEFORE deploying the fixed code
# All existing device fingerprints will be invalidated (users must re-login)

set -e  # Exit on any error

echo "================================================================"
echo "  KORA PLATFORM - FINGERPRINT SALT MIGRATION"
echo "================================================================"
echo ""
echo "⚠️  WARNING: This will invalidate all existing device fingerprints"
echo "    Users will need to log in again after this migration"
echo ""
read -p "Continue? (y/n) " -n 1 -r
echo
if [[ ! $REPLY =~ ^[Yy]$ ]]; then
  echo "Migration cancelled"
  exit 0
fi

# Detect environment
if [ -f "apps/backend/.env" ]; then
  ENV_FILE="apps/backend/.env"
elif [ -f ".env" ]; then
  ENV_FILE=".env"
else
  echo "❌ Error: .env file not found"
  exit 1
fi

echo ""
echo "📝 Found .env file: $ENV_FILE"

# Check if FINGERPRINT_SALT already exists
if grep -q "^FINGERPRINT_SALT=" "$ENV_FILE"; then
  EXISTING_SALT=$(grep "^FINGERPRINT_SALT=" "$ENV_FILE" | cut -d '=' -f2- | tr -d '"')
  
  # Check if it's a placeholder value
  if [[ "$EXISTING_SALT" == *"CHANGE_THIS"* ]] || [[ "$EXISTING_SALT" == *"fingerprint_salt_here"* ]]; then
    echo "⚠️  Found placeholder FINGERPRINT_SALT, will regenerate..."
    NEEDS_GENERATION=true
  elif [ ${#EXISTING_SALT} -lt 64 ]; then
    echo "⚠️  Existing FINGERPRINT_SALT is too short (${#EXISTING_SALT} chars), need 64+"
    NEEDS_GENERATION=true
  else
    echo "✅ FINGERPRINT_SALT already exists and is valid (${#EXISTING_SALT} chars)"
    NEEDS_GENERATION=false
  fi
else
  echo "❌ FINGERPRINT_SALT not found in .env"
  NEEDS_GENERATION=true
fi

# Generate new salt if needed
if [ "$NEEDS_GENERATION" = true ]; then
  echo ""
  echo "🔐 Generating secure FINGERPRINT_SALT..."
  
  # Generate 64 hex characters (32 bytes)
  NEW_SALT=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
  
  echo "Generated: ${NEW_SALT:0:20}... (truncated for security)"
  
  # Check if line exists and update, or append if missing
  if grep -q "^FINGERPRINT_SALT=" "$ENV_FILE"; then
    # Update existing line (macOS and Linux compatible)
    if [[ "$OSTYPE" == "darwin"* ]]; then
      # macOS
      sed -i '' "s|^FINGERPRINT_SALT=.*|FINGERPRINT_SALT=\"$NEW_SALT\"|" "$ENV_FILE"
    else
      # Linux
      sed -i "s|^FINGERPRINT_SALT=.*|FINGERPRINT_SALT=\"$NEW_SALT\"|" "$ENV_FILE"
    fi
    echo "✅ Updated FINGERPRINT_SALT in $ENV_FILE"
  else
    # Append to file
    echo "" >> "$ENV_FILE"
    echo "# Device Fingerprinting Salt (Added by migration)" >> "$ENV_FILE"
    echo "FINGERPRINT_SALT=\"$NEW_SALT\"" >> "$ENV_FILE"
    echo "✅ Added FINGERPRINT_SALT to $ENV_FILE"
  fi
else
  echo "✅ No changes needed - FINGERPRINT_SALT is valid"
fi

# Validate the final value
echo ""
echo "🔍 Validating configuration..."
FINAL_SALT=$(grep "^FINGERPRINT_SALT=" "$ENV_FILE" | cut -d '=' -f2- | tr -d '"')

if [ ${#FINAL_SALT} -ge 64 ]; then
  echo "✅ FINGERPRINT_SALT validation passed (${#FINAL_SALT} characters)"
else
  echo "❌ FINGERPRINT_SALT validation failed (${#FINAL_SALT} characters, need 64+)"
  exit 1
fi

# Check if running in Docker/production
echo ""
if docker ps | grep -q "kora-backend"; then
  echo "🐳 Detected Docker deployment"
  read -p "Restart backend container? (y/n) " -n 1 -r
  echo
  if [[ $REPLY =~ ^[Yy]$ ]]; then
    echo "🔄 Restarting backend container..."
    docker-compose restart backend
    echo "✅ Backend restarted"
  fi
elif pm2 list | grep -q "kora-backend"; then
  echo "📦 Detected PM2 deployment"
  read -p "Restart PM2 process? (y/n) " -n 1 -r
  echo
  if [[ $REPLY =~ ^[Yy]$ ]]; then
    echo "🔄 Restarting PM2 process..."
    pm2 restart kora-backend
    echo "✅ PM2 process restarted"
  fi
else
  echo "⚠️  No running deployment detected"
  echo "   Please manually restart your backend service"
fi

# Database cleanup (optional)
echo ""
read -p "Clean up old device fingerprints from database? (y/n) " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
  echo "🗄️  Cleaning up database..."
  
  # Check if we can connect to database
  if command -v psql &> /dev/null; then
    # Extract database credentials from .env
    DB_URL=$(grep "^DATABASE_URL=" "$ENV_FILE" | cut -d '=' -f2- | tr -d '"')
    
    # Delete all devices (users will re-register on next login)
    psql "$DB_URL" -c "DELETE FROM devices;" 2>/dev/null || echo "⚠️  Could not connect to database"
    
    # Revoke all refresh tokens (force re-login)
    psql "$DB_URL" -c "UPDATE refresh_tokens SET is_revoked = true WHERE is_revoked = false;" 2>/dev/null
    
    # Delete all sessions
    psql "$DB_URL" -c "DELETE FROM sessions;" 2>/dev/null
    
    echo "✅ Database cleaned up"
  else
    echo "⚠️  psql not available, skipping database cleanup"
    echo "   Run manually: DELETE FROM devices; UPDATE refresh_tokens SET is_revoked = true;"
  fi
fi

echo ""
echo "================================================================"
echo "  MIGRATION COMPLETE"
echo "================================================================"
echo ""
echo "✅ FINGERPRINT_SALT has been configured"
echo "⚠️  All users will need to log in again"
echo ""
echo "Next steps:"
echo "1. Deploy updated backend code"
echo "2. Monitor Sentry for any authentication errors"
echo "3. Notify users if needed (optional)"
echo ""
echo "Security notes:"
echo "- Never commit FINGERPRINT_SALT to version control"
echo "- Back up this value to AWS Secrets Manager"
echo "- Rotate annually (will require all users to re-login)"
echo ""