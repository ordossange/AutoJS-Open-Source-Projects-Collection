#!/bin/bash

# KORA MONOREPO ROOT FIX
# Run this at kora-platform root (not in apps/mobile)

set -e

echo "🚨 KORA MONOREPO ROOT FIX"
echo "================================"
echo ""

# Verify we're in root
if [ ! -d "apps/mobile" ]; then
    echo "❌ ERROR: Not in monorepo root"
    echo "   Run this from kora-platform/ directory"
    exit 1
fi

echo "✅ Confirmed: In monorepo root"
echo ""

# Backup root package.json
echo "💾 Backing up root package.json..."
cp package.json package.json.backup
echo "✅ Backup created: package.json.backup"
echo ""

# Add nohoist configuration
echo "📝 Adding nohoist configuration to package.json..."
node << 'NODEJS'
const fs = require('fs');
const pkg = JSON.parse(fs.readFileSync('package.json', 'utf8'));

// Ensure workspaces exists
if (!pkg.workspaces) {
    pkg.workspaces = { packages: ["apps/*", "packages/*"] };
} else if (Array.isArray(pkg.workspaces)) {
    pkg.workspaces = { packages: pkg.workspaces };
}

// Add nohoist - CRITICAL for mobile app
pkg.workspaces.nohoist = [
    // React - MUST be exact version in mobile
    "**/react",
    "**/react/**",
    "**/react-dom",
    "**/react-dom/**",
    
    // React Native - MUST be exact version
    "**/react-native",
    "**/react-native/**",
    "**/@react-native/**",
    
    // Worklets - Version conflict
    "**/react-native-worklets",
    "**/react-native-worklets/**",
    
    // Reanimated - Depends on worklets
    "**/react-native-reanimated",
    "**/react-native-reanimated/**",
    
    // Other RN native modules
    "**/react-native-gesture-handler",
    "**/react-native-gesture-handler/**",
    "**/react-native-screens",
    "**/react-native-screens/**",
    "**/react-native-safe-area-context",
    "**/react-native-safe-area-context/**",
    
    // Expo modules
    "**/expo",
    "**/expo/**",
    "**/@expo/**",
    "**/expo-*"
];

// Add resolutions for mobile app specifically
if (!pkg.resolutions) pkg.resolutions = {};
pkg.resolutions["apps/mobile/react"] = "19.1.0";
pkg.resolutions["apps/mobile/react-native"] = "0.81.5";
pkg.resolutions["apps/mobile/react-native-worklets"] = "0.6.1";

fs.writeFileSync('package.json', JSON.stringify(pkg, null, 2));
console.log('✅ package.json updated with nohoist configuration');
NODEJS

echo ""

# Show what was added
echo "📋 Added nohoist configuration:"
cat package.json | grep -A 30 "nohoist"
echo ""

# Clean EVERYTHING
echo "💣 NUCLEAR CLEANUP: Removing all node_modules..."
rm -rf node_modules
rm -rf apps/*/node_modules
rm -rf packages/*/node_modules
rm -rf package-lock.json
rm -rf apps/*/package-lock.json
rm -rf packages/*/package-lock.json
echo "✅ Cleanup complete"
echo ""

# Fresh install at ROOT
echo "📥 Installing dependencies at ROOT..."
npm install
echo "✅ Root dependencies installed"
echo ""

# Install mobile dependencies
echo "📱 Installing mobile app dependencies..."
cd apps/mobile
npm install
echo "✅ Mobile dependencies installed"
echo ""

# Verify
echo "🔍 Verifying mobile app..."
npx expo-doctor
echo ""

echo "================================"
echo "🎉 ROOT FIX COMPLETE"
echo ""
echo "Next steps:"
echo "1. Check if expo-doctor passes all checks"
echo "2. If still failing, use OPTION 2 (extract mobile app)"
echo ""
echo "================================"
