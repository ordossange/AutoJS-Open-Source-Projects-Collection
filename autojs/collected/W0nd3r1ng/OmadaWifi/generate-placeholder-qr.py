#!/usr/bin/env python3
"""
Generate placeholder QR code images for GCash payment system
Run this script to create placeholder QR images if PIL is available
"""

try:
    from PIL import Image, ImageDraw, ImageFont
    
    # Create placeholder images for each amount
    for amount in [10, 50, 100]:
        # Create image with dark background
        img = Image.new('RGB', (300, 300), color='#0a0e1a')
        draw = ImageDraw.Draw(img)
        
        # Draw border
        draw.rectangle([10, 10, 290, 290], outline='#0ff', width=3)
        
        # Draw text
        try:
            # Try to use a font (may not be available)
            font_large = ImageFont.truetype("arial.ttf", 36)
            font_small = ImageFont.truetype("arial.ttf", 20)
        except:
            # Use default font if truetype fails
            font_large = ImageFont.load_default()
            font_small = ImageFont.load_default()
        
        # Draw amount
        text = f'₱{amount}'
        bbox = draw.textbbox((0, 0), text, font=font_large)
        text_width = bbox[2] - bbox[0]
        text_height = bbox[3] - bbox[1]
        draw.text((150 - text_width/2, 100), text, fill='#0ff', font=font_large)
        
        # Draw labels
        draw.text((150, 150), 'GCash QR', fill='#0ff', anchor='mm', font=font_small)
        draw.text((150, 180), 'Replace with', fill='#f0f', anchor='mm', font=font_small)
        draw.text((150, 210), 'your QR code', fill='#f0f', anchor='mm', font=font_small)
        
        # Save image
        img.save(f'qr-{amount}.png')
        print(f'Created qr-{amount}.png')
    
    print('\nPlaceholder QR images created successfully!')
    print('Remember to replace these with your actual GCash QR codes.')
    
except ImportError:
    print("PIL (Pillow) not installed. Install it with: pip install Pillow")
    print("\nAlternatively, you can:")
    print("1. Create your GCash QR codes manually")
    print("2. Save them as qr-10.png, qr-50.png, qr-100.png")
    print("3. Place them in the same directory as index.html")
    exit(1)

