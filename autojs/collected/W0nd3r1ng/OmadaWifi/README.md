# Omada WiFi Captive Portal - GCash Payment System

A complete, zero-fee GCash payment integration for TP-Link Omada WiFi captive portals (EAP110-Outdoor controller).

## Features

- 🎨 **Futuristic Cyberpunk Design** - Dark theme with neon cyan/magenta accents, Orbitron font, glassmorphism effects
- 💰 **Direct GCash Integration** - Zero fees, payments go directly to your personal GCash account
- 🔄 **Real-time Payment Detection** - AutoJs script automatically detects GCash notifications
- 🎫 **Automatic Voucher Generation** - Omada vouchers generated automatically upon payment confirmation
- 👥 **Multi-user Support** - Handles multiple simultaneous payments with session differentiation
- 📱 **Mobile Responsive** - Optimized for mobile devices connecting to WiFi

## System Flow

1. User connects to WiFi → Portal loads
2. User selects plan (₱10/1hr, ₱50/8hr, ₱100/24hr) and enters GCash number
3. System generates unique session and displays QR code
4. User scans QR and pays via GCash
5. AutoJs script detects payment notification
6. Server matches payment to session and generates Omada voucher
7. Portal polls server and displays voucher code
8. User connects to WiFi using voucher code

## Files Structure

```
op2/
├── index.html              # Main portal page
├── notify.php              # Session registration & payment notification handler
├── generate.php            # Voucher status polling endpoint
├── autojs-script.js        # Android AutoJs notification monitor
├── setup-instructions.txt  # Complete deployment guide
├── QR-CODE-README.txt      # Instructions for QR code setup
├── README.md               # This file
├── .gitignore             # Git ignore rules
├── qr-10.png              # GCash QR for ₱10 (REPLACE WITH YOUR QR)
├── qr-50.png              # GCash QR for ₱50 (REPLACE WITH YOUR QR)
└── qr-100.png             # GCash QR for ₱100 (REPLACE WITH YOUR QR)
```

## Quick Start

1. **Prepare QR Codes**: Generate your GCash QR codes for ₱10, ₱50, and ₱100
2. **Deploy PHP Files**: Upload `notify.php` and `generate.php` to your PHP hosting
3. **Deploy Static Files**: Upload `index.html` and QR images to GitHub Pages or same server
4. **Configure Omada**: Set portal URL in Omada controller settings
5. **Setup AutoJs**: Install AutoJs on Android phone and run `autojs-script.js`
6. **Test**: Connect to WiFi and test the complete payment flow

See `setup-instructions.txt` for detailed deployment steps.

## Requirements

- Omada Controller (EAP110-Outdoor) with captive portal enabled
- PHP hosting (InfinityFree, 000webhost, etc.)
- Static file hosting (GitHub Pages or same server)
- Android phone with GCash app
- AutoJs app installed on Android

## Configuration

### Update Server URLs

In `index.html`, update the fetch URLs to point to your PHP server:
```javascript
const response = await fetch('https://yourdomain.epizy.com/notify.php?action=register', {
```

In `autojs-script.js`, update the SERVER_URL:
```javascript
const SERVER_URL = 'https://yourdomain.epizy.com/notify.php?action=notify';
```

### Omada API Integration

Replace the placeholder `generateOmadaVoucher()` function in `notify.php` with your actual Omada API call. See `setup-instructions.txt` for details.

## Security Notes

- Sessions directory should be protected (add .htaccess)
- Never commit API credentials to version control
- Implement rate limiting for production use
- Clean up old session files regularly

## Troubleshooting

See `setup-instructions.txt` for detailed troubleshooting guide.

## License

This project is for educational/capstone purposes.

## Support

For issues or questions, refer to the troubleshooting section in `setup-instructions.txt`.

---

**Note**: This is a demo system for capstone proposal. Replace placeholder functions with actual Omada API integration before production use.

