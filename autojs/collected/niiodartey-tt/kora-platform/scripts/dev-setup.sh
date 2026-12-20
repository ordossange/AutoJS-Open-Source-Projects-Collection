#!/bin/bash
# scripts/dev-setup.sh
# Run with: chmod +x scripts/dev-setup.sh && ./scripts/dev-setup.sh

set -e  # Exit on any error

echo "🚀 KORA Platform - Development Setup"
echo "======================================"
echo ""

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
  echo -e "${RED}❌ Docker is not running. Please start Docker and try again.${NC}"
  exit 1
fi

echo "✅ Docker is running"

# Start infrastructure
echo ""
echo "📦 Starting infrastructure (PostgreSQL, Redis)..."
docker-compose up -d postgres redis

# Wait for PostgreSQL
echo "⏳ Waiting for PostgreSQL..."
until docker-compose exec -T postgres pg_isready -U kora_user -d kora_db > /dev/null 2>&1; do
  sleep 1
done
echo "✅ PostgreSQL ready"

# Wait for Redis
echo "⏳ Waiting for Redis..."
until docker-compose exec -T redis redis-cli --raw incr ping > /dev/null 2>&1; do
  sleep 1
done
echo "✅ Redis ready"

# Generate secrets if .env doesn't exist
if [ ! -f "apps/backend/.env" ]; then
  echo ""
  echo "🔐 Generating secrets..."
  
  JWT_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
  JWT_REFRESH_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
  ENCRYPTION_KEY=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
  FINGERPRINT_SALT=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
  WEBHOOK_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
  
  cp apps/backend/.env.example apps/backend/.env
  
  # Replace secrets in .env
  if [[ "$OSTYPE" == "darwin"* ]]; then
    # macOS
    sed -i '' "s|JWT_SECRET=.*|JWT_SECRET=\"$JWT_SECRET\"|" apps/backend/.env
    sed -i '' "s|JWT_REFRESH_SECRET=.*|JWT_REFRESH_SECRET=\"$JWT_REFRESH_SECRET\"|" apps/backend/.env
    sed -i '' "s|ENCRYPTION_KEY=.*|ENCRYPTION_KEY=\"$ENCRYPTION_KEY\"|" apps/backend/.env
    sed -i '' "s|FINGERPRINT_SALT=.*|FINGERPRINT_SALT=\"$FINGERPRINT_SALT\"|" apps/backend/.env
    sed -i '' "s|WEBHOOK_SECRET=.*|WEBHOOK_SECRET=\"$WEBHOOK_SECRET\"|" apps/backend/.env
  else
    # Linux
    sed -i "s|JWT_SECRET=.*|JWT_SECRET=\"$JWT_SECRET\"|" apps/backend/.env
    sed -i "s|JWT_REFRESH_SECRET=.*|JWT_REFRESH_SECRET=\"$JWT_REFRESH_SECRET\"|" apps/backend/.env
    sed -i "s|ENCRYPTION_KEY=.*|ENCRYPTION_KEY=\"$ENCRYPTION_KEY\"|" apps/backend/.env
    sed -i "s|FINGERPRINT_SALT=.*|FINGERPRINT_SALT=\"$FINGERPRINT_SALT\"|" apps/backend/.env
    sed -i "s|WEBHOOK_SECRET=.*|WEBHOOK_SECRET=\"$WEBHOOK_SECRET\"|" apps/backend/.env
  fi
  
  echo "✅ Secrets generated and saved to apps/backend/.env"
else
  echo ""
  echo "⚠️  .env file already exists, skipping secret generation"
fi

# Copy mobile .env if doesn't exist
if [ ! -f "apps/mobile/.env" ]; then
  cp apps/mobile/.env.example apps/mobile/.env
  echo "✅ Created apps/mobile/.env"
fi

# Install dependencies
echo ""
echo "📦 Installing dependencies..."
cd apps/backend && npm install
cd ../mobile && npm install
cd ../..
echo "✅ Dependencies installed"

# Run migrations
echo ""
echo "🗄️  Running database migrations..."
cd apps/backend
npx prisma generate
npx prisma migrate deploy
echo "✅ Migrations applied"

# Optional: Seed database
read -p "Do you want to seed the database with test data? (y/n) " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
  echo "🌱 Seeding database..."
  # Create seed script if it doesn't exist
  if [ ! -f "prisma/seed.ts" ]; then
    echo "⚠️  Seed script not found. Skipping..."
  else
    npx prisma db seed
    echo "✅ Database seeded"
  fi
fi

cd ../..

echo ""
echo "================================"
echo -e "${GREEN}✅ Setup Complete!${NC}"
echo "================================"
echo ""
echo "To start development:"
echo "  Backend:  cd apps/backend && npm run start:dev"
echo "  Mobile:   cd apps/mobile && npm start"
echo ""
echo "Infrastructure:"
echo "  PostgreSQL: localhost:5432 (user: kora_user, password: kora_dev_password_change_in_production)"
echo "  Redis:      localhost:6379 (password: kora_redis_password_change_in_production)"
echo "  pgAdmin:    http://localhost:5050 (email: admin@kora.local, password: admin)"
echo "  Redis UI:   http://localhost:8081"
echo ""
echo "Health Check: http://localhost:3000/health"
echo ""