#!/bin/bash
# Fix critical issues and start development environment

set -e

echo "🔧 KORA Platform - Critical Fixes & Startup"
echo "============================================"

# 1. Create .env if missing
if [ ! -f "apps/backend/.env" ]; then
  echo "❌ Missing apps/backend/.env"
  echo "📝 Creating from .env.example..."
  cd apps/backend
  cp .env.example .env
  cd ../..
  echo "✅ Created apps/backend/.env"
else
  echo "✅ apps/backend/.env exists"
fi

# 2. Validate required secrets are NOT defaults
echo ""
echo "🔐 Checking secrets..."
if grep -q "CHANGE_THIS" apps/backend/.env; then
  echo "⚠️  WARNING: Found CHANGE_THIS in .env"
  echo "   Generating secure secrets..."
  
  JWT_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
  JWT_REFRESH_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
  ENCRYPTION_KEY=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
  FINGERPRINT_SALT=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
  WEBHOOK_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
  
  # Replace secrets (macOS and Linux compatible)
  if [[ "$OSTYPE" == "darwin"* ]]; then
    sed -i '' "s|JWT_SECRET=.*|JWT_SECRET=\"$JWT_SECRET\"|" apps/backend/.env
    sed -i '' "s|JWT_REFRESH_SECRET=.*|JWT_REFRESH_SECRET=\"$JWT_REFRESH_SECRET\"|" apps/backend/.env
    sed -i '' "s|ENCRYPTION_KEY=.*|ENCRYPTION_KEY=\"$ENCRYPTION_KEY\"|" apps/backend/.env
    sed -i '' "s|FINGERPRINT_SALT=.*|FINGERPRINT_SALT=\"$FINGERPRINT_SALT\"|" apps/backend/.env
    sed -i '' "s|WEBHOOK_SECRET=.*|WEBHOOK_SECRET=\"$WEBHOOK_SECRET\"|" apps/backend/.env
  else
    sed -i "s|JWT_SECRET=.*|JWT_SECRET=\"$JWT_SECRET\"|" apps/backend/.env
    sed -i "s|JWT_REFRESH_SECRET=.*|JWT_REFRESH_SECRET=\"$JWT_REFRESH_SECRET\"|" apps/backend/.env
    sed -i "s|ENCRYPTION_KEY=.*|ENCRYPTION_KEY=\"$ENCRYPTION_KEY\"|" apps/backend/.env
    sed -i "s|FINGERPRINT_SALT=.*|FINGERPRINT_SALT=\"$FINGERPRINT_SALT\"|" apps/backend/.env
    sed -i "s|WEBHOOK_SECRET=.*|WEBHOOK_SECRET=\"$WEBHOOK_SECRET\"|" apps/backend/.env
  fi
  
  echo "✅ Secrets generated and saved"
else
  echo "✅ Secrets look good"
fi

# 3. Start Docker services
echo ""
echo "🐳 Starting Docker services..."
docker-compose up -d postgres redis

# Wait for services
echo "⏳ Waiting for PostgreSQL..."
until docker exec kora-postgres pg_isready -U kora_user -d kora_db > /dev/null 2>&1; do
  sleep 1
done
echo "✅ PostgreSQL ready"

echo "⏳ Waiting for Redis..."
until docker exec kora-redis redis-cli --raw incr ping > /dev/null 2>&1; do
  sleep 1
done
echo "✅ Redis ready"

# 4. Run migrations
echo ""
echo "📦 Running database migrations..."
cd apps/backend
npx prisma generate
npx prisma migrate dev --name init
cd ../..
echo "✅ Migrations complete"

# 5. Start backend
echo ""
echo "🚀 Starting backend server..."
echo "   Backend will start at http://localhost:3000"
echo "   Press Ctrl+C to stop"
echo ""
cd apps/backend
npm run start:dev