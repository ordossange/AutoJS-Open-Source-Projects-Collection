#!/bin/bash
# Run baseline accounting tests before implementing integrity features

set -e

echo "================================================================"
echo "  ACCOUNTING SYSTEM - BASELINE TEST"
echo "================================================================"
echo ""
echo "This test validates your CURRENT implementation before"
echo "adding integrity enhancements (signatures, sequence IDs, etc.)"
echo ""
echo "Testing:"
echo "  ✓ Double-entry accounting"
echo "  ✓ Idempotency"
echo "  ✓ Balance updates"
echo "  ✓ Hash chains (database)"
echo "  ✓ Frozen account protection"
echo "  ✓ Concurrent transactions"
echo ""

# Check if in correct directory
if [ ! -f "package.json" ]; then
  echo "❌ Error: Must run from backend directory (apps/backend)"
  echo "   cd apps/backend && bash ../../test-accounting-baseline.sh"
  exit 1
fi

# Check Docker services
echo "Checking Docker services..."
if ! docker compose ps | grep -q "postgres.*Up"; then
  echo "❌ PostgreSQL not running. Start with: docker compose up -d"
  exit 1
fi

if ! docker compose ps | grep -q "redis.*Up"; then
  echo "❌ Redis not running. Start with: docker compose up -d"
  exit 1
fi

echo "✅ Docker services running"
echo ""

# Check database connection
echo "Checking database connection..."
if ! npx prisma db push --skip-generate > /dev/null 2>&1; then
  echo "❌ Cannot connect to database"
  exit 1
fi
echo "✅ Database connected"
echo ""

# Run tests
echo "================================================================"
echo "  RUNNING BASELINE TESTS"
echo "================================================================"
echo ""

npm run test:e2e -- accounting-baseline.e2e.spec.ts

echo ""
echo "================================================================"
echo "  BASELINE TEST COMPLETE"
echo "================================================================"
echo ""
echo "Next steps:"
echo "  1. Review test output above"
echo "  2. Ensure all tests pass"
echo "  3. Proceed with integrity enhancements implementation"
echo ""
echo "Implementation guide: IMPLEMENTATION_GUIDE.md"
echo "================================================================"
