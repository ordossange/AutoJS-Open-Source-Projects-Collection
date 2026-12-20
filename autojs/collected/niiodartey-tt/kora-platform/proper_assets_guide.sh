#!/bin/bash

# CREATE PROPER EXPO ASSETS
# Generates valid placeholder assets that pass validation

set -e

echo "🎨 CREATING PROPER EXPO ASSETS"
echo "================================"
echo ""

# Install ImageMagick if needed (for convert command)
if ! command -v convert &> /dev/null; then
    echo "⚠️  ImageMagick not installed"
    echo "   Installing on macOS: brew install imagemagick"
    echo "   Installing on Ubuntu: sudo apt-get install imagemagick"
    echo ""
    echo "   Or use online tool: https://easyappicon.com/"
    exit 1
fi

# Create assets directory
mkdir -p assets

# Function to create colored PNG
create_colored_png() {
    local width=$1
    local height=$2
    local output=$3
    local color="#009155"  # Kora green
    
    convert -size ${width}x${height} xc:${color} \
        -gravity center \
        -fill white \
        -pointsize 200 \
        -annotate +0+0 "K" \
        "$output"
}

echo "📱 Creating app icon (1024x1024)..."
create_colored_png 1024 1024 "assets/icon.png"
echo "✅ icon.png created"
echo ""

echo "🤖 Creating adaptive icon (512x512)..."
create_colored_png 512 512 "assets/adaptive-icon.png"
echo "✅ adaptive-icon.png created"
echo ""

echo "🖼️  Creating splash screen (1242x2436)..."
create_colored_png 1242 2436 "assets/splash.png"
echo "✅ splash.png created"
echo ""

echo "🌐 Creating favicon (48x48)..."
create_colored_png 48 48 "assets/favicon.png"
echo "✅ favicon.png created"
echo ""

# Verify files
echo "🔍 Verifying assets..."
for file in icon.png adaptive-icon.png splash.png favicon.png; do
    if [ -f "assets/$file" ]; then
        size=$(wc -c < "assets/$file")
        if [ $size -gt 1000 ]; then
            echo "✅ assets/$file (${size} bytes)"
        else
            echo "❌ assets/$file is too small (${size} bytes)"
        fi
    else
        echo "❌ assets/$file missing"
    fi
done

echo ""
echo "================================"
echo "🎉 ASSETS CREATED"
echo ""
echo "These are PLACEHOLDER assets with Kora green + 'K' letter"
echo ""
echo "For production, replace with your actual designs:"
echo "1. Use a design tool (Figma, Illustrator, etc.)"
echo "2. Export at exact sizes:"
echo "   - icon.png: 1024x1024 (square)"
echo "   - adaptive-icon.png: 512x512 (square)"
echo "   - splash.png: 1242x2436 (portrait)"
echo "   - favicon.png: 48x48 (square)"
echo ""
echo "Quick resize existing logo:"
echo "   convert your-logo.png -resize 1024x1024 assets/icon.png"
echo ""
echo "================================"
