#!/bin/bash

# ============================================================================
# KORA PLATFORM - COMPLETE E2E TEST RUNNER
# ============================================================================
# This script handles the ENTIRE test lifecycle from scratch:
# 1. Stops any running Docker containers
# 2. Cleans up Docker volumes (fresh database)
# 3. Starts Docker containers (PostgreSQL + Redis)
# 4. Waits for services to be healthy
# 5. Generates Prisma client
# 6. Resets and migrates the database
# 7. Seeds required system accounts
# 8. Runs the comprehensive e2e test
# 9. Optionally cleans up after completion
# ============================================================================

set -e  # Exit on error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
MAGENTA='\033[0;35m'
CYAN='\033[0;36m'
NC='\033[0m' # No Color

# Configuration
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BACKEND_DIR="$(dirname "$SCRIPT_DIR")"
PROJECT_ROOT="$(dirname "$(dirname "$BACKEND_DIR")")"
DOCKER_COMPOSE_FILE="$PROJECT_ROOT/docker-compose.yml"

# Timeouts
POSTGRES_TIMEOUT=60
REDIS_TIMEOUT=30
BACKEND_TIMEOUT=120

# Options
CLEANUP_AFTER=false
SKIP_DOCKER=false
KEEP_DATA=false
VERBOSE=false

# Parse command line arguments
while [[ $# -gt 0 ]]; do
    case $1 in
        --cleanup)
            CLEANUP_AFTER=true
            shift
            ;;
        --skip-docker)
            SKIP_DOCKER=true
            shift
            ;;
        --keep-data)
            KEEP_DATA=true
            shift
            ;;
        --verbose|-v)
            VERBOSE=true
            shift
            ;;
        --help|-h)
            echo "Usage: $0 [OPTIONS]"
            echo ""
            echo "Options:"
            echo "  --cleanup      Stop Docker containers after test completes"
            echo "  --skip-docker  Skip Docker operations (assume services are running)"
            echo "  --keep-data    Don't reset database (keep existing data)"
            echo "  --verbose, -v  Show verbose output"
            echo "  --help, -h     Show this help message"
            exit 0
            ;;
        *)
            echo -e "${RED}Unknown option: $1${NC}"
            exit 1
            ;;
    esac
done

# ============================================================================
# UTILITY FUNCTIONS
# ============================================================================

print_header() {
    echo ""
    echo -e "${CYAN}═══════════════════════════════════════════════════════════════════════════════${NC}"
    echo -e "${CYAN}  $1${NC}"
    echo -e "${CYAN}═══════════════════════════════════════════════════════════════════════════════${NC}"
    echo ""
}

print_step() {
    echo -e "${BLUE}▶ $1${NC}"
}

print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

print_error() {
    echo -e "${RED}✗ $1${NC}"
}

print_info() {
    echo -e "${MAGENTA}ℹ $1${NC}"
}

wait_for_postgres() {
    print_step "Waiting for PostgreSQL to be ready..."
    local count=0
    until docker exec kora-postgres pg_isready -U kora_user -d kora_db > /dev/null 2>&1; do
        count=$((count + 1))
        if [ $count -ge $POSTGRES_TIMEOUT ]; then
            print_error "PostgreSQL failed to start within ${POSTGRES_TIMEOUT}s"
            exit 1
        fi
        echo -n "."
        sleep 1
    done
    echo ""
    print_success "PostgreSQL is ready!"
}

wait_for_redis() {
    print_step "Waiting for Redis to be ready..."
    local count=0
    until docker exec kora-redis redis-cli ping > /dev/null 2>&1; do
        count=$((count + 1))
        if [ $count -ge $REDIS_TIMEOUT ]; then
            print_error "Redis failed to start within ${REDIS_TIMEOUT}s"
            exit 1
        fi
        echo -n "."
        sleep 1
    done
    echo ""
    print_success "Redis is ready!"
}

check_env_file() {
    if [ ! -f "$BACKEND_DIR/.env" ]; then
        print_warning ".env file not found. Creating from .env.example..."
        if [ -f "$BACKEND_DIR/.env.example" ]; then
            cp "$BACKEND_DIR/.env.example" "$BACKEND_DIR/.env"

            # Generate test secrets
            JWT_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
            JWT_REFRESH_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('base64'))")
            ENCRYPTION_KEY=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
            FINGERPRINT_SALT=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")
            WEBHOOK_SECRET=$(node -e "console.log(require('crypto').randomBytes(32).toString('hex'))")

            # Update .env with generated secrets (macOS compatible sed)
            if [[ "$OSTYPE" == "darwin"* ]]; then
                sed -i '' "s|CHANGE_THIS_TO_64_CHAR_RANDOM_STRING_abcdef1234567890|$JWT_SECRET|g" "$BACKEND_DIR/.env"
                sed -i '' "s|CHANGE_THIS_TO_ANOTHER_64_CHAR_RANDOM_STRING_xyz123|$JWT_REFRESH_SECRET|g" "$BACKEND_DIR/.env"
                sed -i '' "s|CHANGE_THIS_TO_64_HEX_CHARS_0123456789abcdef0123456789abcdef|$ENCRYPTION_KEY|g" "$BACKEND_DIR/.env"
                sed -i '' "s|CHANGE_THIS_TO_64_HEX_CHARS_fingerprint_salt_here123456|$FINGERPRINT_SALT|g" "$BACKEND_DIR/.env"
            else
                sed -i "s|CHANGE_THIS_TO_64_CHAR_RANDOM_STRING_abcdef1234567890|$JWT_SECRET|g" "$BACKEND_DIR/.env"
                sed -i "s|CHANGE_THIS_TO_ANOTHER_64_CHAR_RANDOM_STRING_xyz123|$JWT_REFRESH_SECRET|g" "$BACKEND_DIR/.env"
                sed -i "s|CHANGE_THIS_TO_64_HEX_CHARS_0123456789abcdef0123456789abcdef|$ENCRYPTION_KEY|g" "$BACKEND_DIR/.env"
                sed -i "s|CHANGE_THIS_TO_64_HEX_CHARS_fingerprint_salt_here123456|$FINGERPRINT_SALT|g" "$BACKEND_DIR/.env"
            fi

            print_success ".env file created with generated secrets"
        else
            print_error ".env.example not found!"
            exit 1
        fi
    else
        print_success ".env file exists"
    fi
}

# ============================================================================
# MAIN SCRIPT
# ============================================================================

print_header "🚀 KORA PLATFORM - COMPLETE E2E TEST RUNNER"

echo -e "${YELLOW}Configuration:${NC}"
echo "  Project Root:    $PROJECT_ROOT"
echo "  Backend Dir:     $BACKEND_DIR"
echo "  Skip Docker:     $SKIP_DOCKER"
echo "  Keep Data:       $KEEP_DATA"
echo "  Cleanup After:   $CLEANUP_AFTER"
echo ""

# ============================================================================
# STEP 1: Stop existing Docker containers
# ============================================================================

if [ "$SKIP_DOCKER" = false ]; then
    print_header "1️⃣  STOPPING EXISTING DOCKER CONTAINERS"

    cd "$PROJECT_ROOT"

    print_step "Stopping all Kora containers..."
    docker-compose down --remove-orphans 2>/dev/null || true

    # Also stop any containers by name (in case docker-compose changed)
    docker stop kora-postgres kora-redis kora-backend-dev kora-redis-commander kora-pgadmin 2>/dev/null || true
    docker rm kora-postgres kora-redis kora-backend-dev kora-redis-commander kora-pgadmin 2>/dev/null || true

    print_success "All containers stopped"

    # ============================================================================
    # STEP 2: Clean up Docker volumes (optional)
    # ============================================================================

    if [ "$KEEP_DATA" = false ]; then
        print_header "2️⃣  CLEANING UP DOCKER VOLUMES"

        print_step "Removing Docker volumes for fresh database..."
        docker volume rm kora-platform_postgres_data kora-platform_redis_data kora-platform_pgadmin_data 2>/dev/null || true

        print_success "Docker volumes cleaned"
    else
        print_header "2️⃣  KEEPING EXISTING DATA"
        print_info "Skipping volume cleanup (--keep-data flag)"
    fi

    # ============================================================================
    # STEP 3: Start Docker containers
    # ============================================================================

    print_header "3️⃣  STARTING DOCKER CONTAINERS"

    print_step "Starting PostgreSQL and Redis containers..."
    docker-compose up -d postgres redis

    # Wait for services
    wait_for_postgres
    wait_for_redis

    print_success "All Docker services are running!"
else
    print_header "1️⃣  SKIPPING DOCKER OPERATIONS"
    print_info "Using existing Docker containers (--skip-docker flag)"
fi

# ============================================================================
# STEP 4: Setup Backend Environment
# ============================================================================

print_header "4️⃣  SETTING UP BACKEND ENVIRONMENT"

cd "$BACKEND_DIR"

# Check/create .env file
check_env_file

# Install dependencies if needed
if [ ! -d "node_modules" ] || [ "$VERBOSE" = true ]; then
    print_step "Installing npm dependencies..."
    npm install
    print_success "Dependencies installed"
else
    print_info "node_modules exists, skipping npm install"
fi

# ============================================================================
# STEP 5: Generate Prisma Client
# ============================================================================

print_header "5️⃣  GENERATING PRISMA CLIENT"

print_step "Generating Prisma client..."
PRISMA_ENGINES_CHECKSUM_IGNORE_MISSING=1 npx prisma generate
print_success "Prisma client generated"

# ============================================================================
# STEP 6: Reset and Migrate Database
# ============================================================================

print_header "6️⃣  DATABASE SETUP"

if [ "$KEEP_DATA" = false ]; then
    print_step "Resetting database (dropping all tables)..."
    npx prisma migrate reset --force --skip-seed
    print_success "Database reset complete"

    print_step "Running migrations..."
    npx prisma migrate deploy
    print_success "Migrations applied"
else
    print_step "Running pending migrations only..."
    npx prisma migrate deploy
    print_success "Migrations applied (existing data preserved)"
fi

# ============================================================================
# STEP 7: Seed Database
# ============================================================================

print_header "7️⃣  SEEDING DATABASE"

print_step "Creating system accounts and initial data..."
npx prisma db seed
print_success "Database seeded with system accounts"

# Verify system accounts
print_step "Verifying system accounts..."
ACCOUNTS=$(npx prisma db execute --stdin <<< "SELECT code FROM accounts WHERE code IN ('FLOAT_MTN', 'PLATFORM_FEES', 'BANK_CASH');" 2>/dev/null | grep -c "FLOAT_MTN\|PLATFORM_FEES\|BANK_CASH" || echo "0")

if [ "$ACCOUNTS" -ge 1 ]; then
    print_success "System accounts verified"
else
    print_warning "Could not verify system accounts (may still be OK)"
fi

# ============================================================================
# STEP 8: Run Comprehensive E2E Test
# ============================================================================

print_header "8️⃣  RUNNING COMPREHENSIVE E2E TEST"

print_info "Test file: test/e2e/complete-platform.e2e-spec.ts"
print_info "This test covers ALL platform features from scratch"
echo ""

print_step "Starting test execution..."
echo ""

# Run the test
TEST_START_TIME=$(date +%s)

if [ "$VERBOSE" = true ]; then
    npm run test:e2e -- complete-platform.e2e-spec.ts --verbose --detectOpenHandles
else
    npm run test:e2e -- complete-platform.e2e-spec.ts
fi

TEST_EXIT_CODE=$?
TEST_END_TIME=$(date +%s)
TEST_DURATION=$((TEST_END_TIME - TEST_START_TIME))

echo ""

if [ $TEST_EXIT_CODE -eq 0 ]; then
    print_success "All tests passed! (Duration: ${TEST_DURATION}s)"
else
    print_error "Tests failed with exit code: $TEST_EXIT_CODE (Duration: ${TEST_DURATION}s)"
fi

# ============================================================================
# STEP 9: Cleanup (Optional)
# ============================================================================

if [ "$CLEANUP_AFTER" = true ]; then
    print_header "9️⃣  CLEANUP"

    cd "$PROJECT_ROOT"

    print_step "Stopping Docker containers..."
    docker-compose down

    print_step "Removing Docker volumes..."
    docker volume rm kora-platform_postgres_data kora-platform_redis_data kora-platform_pgadmin_data 2>/dev/null || true

    print_success "Cleanup complete"
else
    print_header "9️⃣  POST-TEST INFO"
    print_info "Docker containers are still running"
    print_info "To stop: docker-compose down"
    print_info "To view DB: npx prisma studio"
fi

# ============================================================================
# SUMMARY
# ============================================================================

print_header "📊 TEST SUMMARY"

echo -e "${CYAN}Test Duration:${NC} ${TEST_DURATION}s"
echo ""

if [ $TEST_EXIT_CODE -eq 0 ]; then
    echo -e "${GREEN}╔═══════════════════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║                                                               ║${NC}"
    echo -e "${GREEN}║   🎉 ALL E2E TESTS PASSED SUCCESSFULLY!                       ║${NC}"
    echo -e "${GREEN}║                                                               ║${NC}"
    echo -e "${GREEN}║   Features Tested:                                            ║${NC}"
    echo -e "${GREEN}║   ✓ Authentication & User Management                          ║${NC}"
    echo -e "${GREEN}║   ✓ Wallet Funding & Double-Entry Accounting                  ║${NC}"
    echo -e "${GREEN}║   ✓ Health & Monitoring                                       ║${NC}"
    echo -e "${GREEN}║   ✓ Real-Time Chat System (WebSocket + Encryption)            ║${NC}"
    echo -e "${GREEN}║   ✓ Complete Escrow Flow (Fund, Release, Fees)                ║${NC}"
    echo -e "${GREEN}║   ✓ Withdrawal System                                         ║${NC}"
    echo -e "${GREEN}║   ✓ Accounting Integrity & Ledger Verification                ║${NC}"
    echo -e "${GREEN}║   ✓ Admin Ledger Operations                                   ║${NC}"
    echo -e "${GREEN}║   ✓ Security Controls (Immutability, Frozen, Idempotency)     ║${NC}"
    echo -e "${GREEN}║                                                               ║${NC}"
    echo -e "${GREEN}║   Platform Status: PRODUCTION READY! 🚀                       ║${NC}"
    echo -e "${GREEN}║                                                               ║${NC}"
    echo -e "${GREEN}╚═══════════════════════════════════════════════════════════════╝${NC}"
else
    echo -e "${RED}╔═══════════════════════════════════════════════════════════════╗${NC}"
    echo -e "${RED}║                                                               ║${NC}"
    echo -e "${RED}║   ❌ E2E TESTS FAILED                                         ║${NC}"
    echo -e "${RED}║                                                               ║${NC}"
    echo -e "${RED}║   Please check the test output above for details.             ║${NC}"
    echo -e "${RED}║                                                               ║${NC}"
    echo -e "${RED}║   Debugging tips:                                             ║${NC}"
    echo -e "${RED}║   1. Run with --verbose for more output                       ║${NC}"
    echo -e "${RED}║   2. Check Docker logs: docker-compose logs                   ║${NC}"
    echo -e "${RED}║   3. Check database: npx prisma studio                        ║${NC}"
    echo -e "${RED}║   4. Run individual tests to isolate failures                 ║${NC}"
    echo -e "${RED}║                                                               ║${NC}"
    echo -e "${RED}╚═══════════════════════════════════════════════════════════════╝${NC}"
fi

echo ""

exit $TEST_EXIT_CODE
