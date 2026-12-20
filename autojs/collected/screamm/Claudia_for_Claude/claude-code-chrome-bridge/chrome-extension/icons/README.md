# Chrome Extension Icons

You need to create three PNG icon files for the Chrome Extension:

- `icon16.png` - 16x16 pixels
- `icon48.png` - 48x48 pixels
- `icon128.png` - 128x128 pixels

## How to Create Icons

1. **Design Tool**: Use any image editor (Photoshop, GIMP, Figma, Canva)
2. **Design**: Create a simple icon representing the bridge/connection concept
3. **Export**: Save as PNG files with the exact names above
4. **Color**: Use blue (#2563eb) as primary color to match the UI

## Temporary Workaround

For testing purposes, you can use any placeholder PNG images with the correct dimensions.

## Quick Icon Generation

You can use online tools:
- https://www.favicon-generator.org/
- https://www.iconarchive.com/
- https://www.flaticon.com/

Or generate programmatically:
```bash
# Using ImageMagick
convert -size 16x16 xc:#2563eb icon16.png
convert -size 48x48 xc:#2563eb icon48.png
convert -size 128x128 xc:#2563eb icon128.png
```
