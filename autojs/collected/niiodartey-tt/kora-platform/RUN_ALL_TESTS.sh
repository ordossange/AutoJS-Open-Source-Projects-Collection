#!/bin/bash

# Script to run all E2E test suites and verify nothing broke
# Run this from the project root directory

set -e

echo "========================================="
echo "Running All E2E Test Suites"
echo "========================================="
echo ""

# Rebuild backend to ensure latest code
echo "Step 1: Rebuilding backend container..."
sudo docker-compose down
sudo docker-compose up --build -d backend
echo "✓ Backend container rebuilt"
echo ""

# Wait for services to be ready
echo "Step 2: Waiting for services to be ready..."
sleep 5
echo "✓ Services ready"
echo ""

# Run each test suite individually for clearer results
echo "========================================="
echo "Test Suite 1: Ledger Integrity (23 tests)"
echo "========================================="
sudo docker-compose exec backend npm run test:e2e -- ledger-integrity.e2e-spec.ts
echo ""

echo "========================================="
echo "Test Suite 2: Accounting Baseline"
echo "========================================="
sudo docker-compose exec backend npm run test:e2e -- accounting-baseline.e2e-spec.ts
echo ""

echo "========================================="
echo "Test Suite 3: Current Ledger"
echo "========================================="
sudo docker-compose exec backend npm run test:e2e -- current-ledger.e2e-spec.ts
echo ""

echo "========================================="
echo "Test Suite 4: Authentication"
echo "========================================="
sudo docker-compose exec backend npm run test:e2e -- auth.e2e-spec.ts
echo ""

echo "========================================="
echo "SUMMARY: All Test Suites Completed"
echo "========================================="
echo ""
echo "If all tests passed, the fixes are verified!"
echo "If any failed, check the output above for details."
