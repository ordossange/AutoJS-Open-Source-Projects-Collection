#!/bin/sh

echo "Cleaning TypeScript incremental build cache..."
rm -rf /app/dist
rm -rf /app/.tsbuildinfo
rm -rf /app/tsconfig.tsbuildinfo
find /app/src -name "*.tsbuildinfo" -delete 2>/dev/null || true

echo "Regenerating Prisma Client with latest schema..."
npx prisma generate

echo "Running database migrations..."
npx prisma migrate deploy

echo "Starting application..."
npm run start:dev
