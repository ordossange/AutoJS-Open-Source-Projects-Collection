# Security Configuration Guide

**System**: Claude Code Chrome Bridge
**Version**: 2.0.0 (Hardened)
**Date**: 2025-10-10

---

## Table of Contents

1. [TLS/SSL Configuration](#1-tlsssl-configuration)
2. [Authentication Setup](#2-authentication-setup)
3. [Input Validation](#3-input-validation)
4. [Rate Limiting](#4-rate-limiting)
5. [Security Headers](#5-security-headers)
6. [Content Security Policy](#6-content-security-policy)
7. [Logging and Monitoring](#7-logging-and-monitoring)
8. [Environment Variables](#8-environment-variables)
9. [Chrome Extension Security](#9-chrome-extension-security)
10. [Network Security](#10-network-security)

---

## 1. TLS/SSL Configuration

### Generate Self-Signed Certificate (Development)

```bash
# Create certificates directory
mkdir -p server/certs
cd server/certs

# Generate private key
openssl genrsa -out private-key.pem 2048

# Generate certificate signing request
openssl req -new -key private-key.pem -out csr.pem \
  -subj "/C=US/ST=State/L=City/O=Organization/CN=localhost"

# Generate self-signed certificate (valid for 1 year)
openssl x509 -req -days 365 -in csr.pem \
  -signkey private-key.pem -out certificate.pem

# Clean up CSR
rm csr.pem
```

### Production Certificate

For production, obtain a certificate from a trusted CA (Let's Encrypt, DigiCert, etc.):

```bash
# Install Certbot
sudo apt-get install certbot

# Obtain certificate
sudo certbot certonly --standalone -d your-domain.com

# Certificate files will be at:
# /etc/letsencrypt/live/your-domain.com/fullchain.pem
# /etc/letsencrypt/live/your-domain.com/privkey.pem
```

### Server Configuration

Create `server/config/tls.js`:

```javascript
const fs = require('fs');
const path = require('path');

module.exports = {
  enabled: process.env.TLS_ENABLED === 'true',
  key: fs.readFileSync(
    process.env.TLS_KEY_PATH || path.join(__dirname, '../certs/private-key.pem')
  ),
  cert: fs.readFileSync(
    process.env.TLS_CERT_PATH || path.join(__dirname, '../certs/certificate.pem')
  ),
  ciphers: [
    'TLS_AES_256_GCM_SHA384',
    'TLS_CHACHA20_POLY1305_SHA256',
    'TLS_AES_128_GCM_SHA256',
    'ECDHE-RSA-AES256-GCM-SHA384',
    'ECDHE-RSA-AES128-GCM-SHA256'
  ].join(':'),
  minVersion: 'TLSv1.2',
  maxVersion: 'TLSv1.3',
  honorCipherOrder: true,
  requestCert: false,
  rejectUnauthorized: process.env.NODE_ENV === 'production'
};
```

---

## 2. Authentication Setup

### Token Generation

```bash
# Generate secure authentication token
node -e "console.log(require('crypto').randomBytes(32).toString('hex'))"

# Example output:
# a7f3c8e9d2b4f6a1c3e5d7f9b2c4e6f8a1c3e5d7f9b2c4e6f8a1c3e5d7f9b2c4
```

### Authentication Configuration

Create `server/config/auth.js`:

```javascript
const crypto = require('crypto');

// Generate tokens on server start or load from secure storage
const tokens = new Map();

// Generate token for Claude Code
tokens.set(process.env.CLAUDE_CODE_TOKEN || generateToken(), 'claude_code');

// Generate token for Extension
tokens.set(process.env.EXTENSION_TOKEN || generateToken(), 'extension');

// Generate token for Web UI
tokens.set(process.env.WEB_UI_TOKEN || generateToken(), 'web_ui');

function generateToken() {
  return crypto.randomBytes(32).toString('hex');
}

function validateToken(token, expectedClientType) {
  if (!token) return false;

  const clientType = tokens.get(token);
  return clientType === expectedClientType;
}

function revokeToken(token) {
  tokens.delete(token);
}

module.exports = {
  tokens,
  validateToken,
  revokeToken,
  generateToken
};
```

### Environment Variables

Add to `.env`:

```env
# Authentication Tokens (Generate with: openssl rand -hex 32)
CLAUDE_CODE_TOKEN=your_generated_token_here
EXTENSION_TOKEN=your_generated_token_here
WEB_UI_TOKEN=your_generated_token_here

# Token rotation interval (in milliseconds, default 24 hours)
TOKEN_ROTATION_INTERVAL=86400000
```

---

## 3. Input Validation

### Validation Schema

Create `server/validation/schemas.js`:

```javascript
const Joi = require('joi');

// URL validation with SSRF protection
const urlSchema = Joi.string()
  .uri({ scheme: ['http', 'https'] })
  .custom((value, helpers) => {
    const url = new URL(value);

    // Block private IP ranges
    const blockedPatterns = [
      /^127\./,         // Loopback
      /^10\./,          // Private class A
      /^172\.(1[6-9]|2[0-9]|3[0-1])\./, // Private class B
      /^192\.168\./,    // Private class C
      /^169\.254\./,    // Link-local
      /^::1$/,          // IPv6 loopback
      /^fe80:/,         // IPv6 link-local
      /^fc00:/,         // IPv6 private
      /localhost/i,     // Localhost
      /^metadata\.google\.internal$/,  // GCP metadata
      /^169\.254\.169\.254$/           // AWS metadata
    ];

    for (const pattern of blockedPatterns) {
      if (pattern.test(url.hostname)) {
        return helpers.error('url.ssrf');
      }
    }

    return value;
  }, 'SSRF protection');

// Selector validation (CSS selectors only)
const selectorSchema = Joi.string()
  .pattern(/^[a-zA-Z0-9#.\-_\[\]=:"'\s>+~*|^$]+$/)
  .max(500)
  .required();

// Action validation
const actionSchema = Joi.object({
  type: Joi.string()
    .valid('click', 'input', 'wait', 'scroll', 'screenshot')
    .required(),
  selector: selectorSchema.when('type', {
    is: Joi.valid('click', 'input', 'scroll'),
    then: Joi.required(),
    otherwise: Joi.optional()
  }),
  value: Joi.string()
    .max(10000)
    .when('type', {
      is: 'input',
      then: Joi.required(),
      otherwise: Joi.forbidden()
    }),
  duration: Joi.number()
    .integer()
    .min(0)
    .max(30000)
    .when('type', {
      is: 'wait',
      then: Joi.required(),
      otherwise: Joi.forbidden()
    })
});

// Test definition validation
const testSchema = Joi.object({
  url: urlSchema.required(),
  actions: Joi.array()
    .items(actionSchema)
    .min(1)
    .max(100)
    .required(),
  description: Joi.string()
    .max(1000)
    .optional(),
  timeout: Joi.number()
    .integer()
    .min(1000)
    .max(300000)
    .default(30000)
});

module.exports = {
  testSchema,
  actionSchema,
  selectorSchema,
  urlSchema
};
```

### Validation Middleware

Create `server/middleware/validation.js`:

```javascript
const { testSchema } = require('../validation/schemas');

function validateTest(req, res, next) {
  const { error, value } = testSchema.validate(req.body, {
    abortEarly: false,
    stripUnknown: true
  });

  if (error) {
    const errors = error.details.map(detail => ({
      field: detail.path.join('.'),
      message: detail.message
    }));

    return res.status(400).json({
      error: 'Validation failed',
      details: errors
    });
  }

  req.validatedData = value;
  next();
}

module.exports = { validateTest };
```

---

## 4. Rate Limiting

### Installation

```bash
npm install express-rate-limit express-slow-down
```

### Configuration

Create `server/middleware/rateLimit.js`:

```javascript
const rateLimit = require('express-rate-limit');
const slowDown = require('express-slow-down');

// General API rate limiter
const apiLimiter = rateLimit({
  windowMs: 15 * 60 * 1000, // 15 minutes
  max: 100, // limit each IP to 100 requests per windowMs
  message: {
    error: 'Too many requests from this IP, please try again later.',
    retryAfter: '15 minutes'
  },
  standardHeaders: true,
  legacyHeaders: false,
  handler: (req, res) => {
    res.status(429).json({
      error: 'Rate limit exceeded',
      retryAfter: Math.ceil(req.rateLimit.resetTime / 1000)
    });
  }
});

// Strict limiter for test creation
const testCreationLimiter = rateLimit({
  windowMs: 60 * 1000, // 1 minute
  max: 10, // limit each IP to 10 test creations per minute
  message: {
    error: 'Test creation rate limit exceeded',
    retryAfter: '1 minute'
  },
  skipSuccessfulRequests: false
});

// Speed limiter (slows down requests rather than blocking)
const speedLimiter = slowDown({
  windowMs: 15 * 60 * 1000,
  delayAfter: 50,
  delayMs: 500,
  maxDelayMs: 20000
});

// WebSocket connection limiter
class WebSocketRateLimiter {
  constructor(options = {}) {
    this.windowMs = options.windowMs || 60000; // 1 minute
    this.maxConnections = options.maxConnections || 10;
    this.connections = new Map(); // IP -> { count, resetTime }
  }

  checkLimit(ip) {
    const now = Date.now();
    const record = this.connections.get(ip);

    if (!record || now > record.resetTime) {
      this.connections.set(ip, {
        count: 1,
        resetTime: now + this.windowMs
      });
      return true;
    }

    if (record.count >= this.maxConnections) {
      return false;
    }

    record.count++;
    return true;
  }

  reset(ip) {
    this.connections.delete(ip);
  }

  cleanup() {
    const now = Date.now();
    for (const [ip, record] of this.connections) {
      if (now > record.resetTime) {
        this.connections.delete(ip);
      }
    }
  }
}

// Cleanup old records every 5 minutes
const wsLimiter = new WebSocketRateLimiter();
setInterval(() => wsLimiter.cleanup(), 5 * 60 * 1000);

module.exports = {
  apiLimiter,
  testCreationLimiter,
  speedLimiter,
  wsLimiter: new WebSocketRateLimiter()
};
```

---

## 5. Security Headers

### Installation

```bash
npm install helmet
```

### Configuration

Create `server/middleware/security.js`:

```javascript
const helmet = require('helmet');

const securityHeaders = helmet({
  contentSecurityPolicy: {
    directives: {
      defaultSrc: ["'self'"],
      scriptSrc: ["'self'"],
      styleSrc: ["'self'", "'unsafe-inline'"], // Allow inline styles for UI
      imgSrc: ["'self'", "data:", "https:"],
      connectSrc: ["'self'", "ws://localhost:3000", "wss://localhost:3000"],
      fontSrc: ["'self'"],
      objectSrc: ["'none'"],
      mediaSrc: ["'self'"],
      frameSrc: ["'none'"],
      upgradeInsecureRequests: []
    }
  },
  hsts: {
    maxAge: 31536000,
    includeSubDomains: true,
    preload: true
  },
  frameguard: {
    action: 'deny'
  },
  noSniff: true,
  xssFilter: true,
  referrerPolicy: {
    policy: 'strict-origin-when-cross-origin'
  }
});

// Additional custom headers
const customHeaders = (req, res, next) => {
  res.setHeader('X-Content-Type-Options', 'nosniff');
  res.setHeader('X-Frame-Options', 'DENY');
  res.setHeader('X-XSS-Protection', '1; mode=block');
  res.setHeader('Permissions-Policy', 'geolocation=(), microphone=(), camera=()');

  // Remove server fingerprinting
  res.removeHeader('X-Powered-By');

  next();
};

module.exports = {
  securityHeaders,
  customHeaders
};
```

---

## 6. Content Security Policy

### Extension CSP

Update `chrome-extension/manifest.json`:

```json
{
  "content_security_policy": {
    "extension_pages": "script-src 'self'; object-src 'self'; connect-src 'self' ws://localhost:3000 wss://localhost:3000; style-src 'self' 'unsafe-inline';"
  }
}
```

### Server CSP

Already configured in security headers (see Section 5).

---

## 7. Logging and Monitoring

### Installation

```bash
npm install winston winston-daily-rotate-file
```

### Configuration

Create `server/config/logging.js`:

```javascript
const winston = require('winston');
require('winston-daily-rotate-file');
const path = require('path');

// Define log format
const logFormat = winston.format.combine(
  winston.format.timestamp({ format: 'YYYY-MM-DD HH:mm:ss' }),
  winston.format.errors({ stack: true }),
  winston.format.json()
);

// Security log transport
const securityTransport = new winston.transports.DailyRotateFile({
  filename: path.join(__dirname, '../../logs/security-%DATE%.log'),
  datePattern: 'YYYY-MM-DD',
  maxFiles: '90d',
  maxSize: '100m',
  level: 'info'
});

// Error log transport
const errorTransport = new winston.transports.DailyRotateFile({
  filename: path.join(__dirname, '../../logs/error-%DATE%.log'),
  datePattern: 'YYYY-MM-DD',
  maxFiles: '30d',
  maxSize: '100m',
  level: 'error'
});

// Combined log transport
const combinedTransport = new winston.transports.DailyRotateFile({
  filename: path.join(__dirname, '../../logs/combined-%DATE%.log'),
  datePattern: 'YYYY-MM-DD',
  maxFiles: '30d',
  maxSize: '100m'
});

// Security logger
const securityLogger = winston.createLogger({
  format: logFormat,
  transports: [securityTransport]
});

// Application logger
const appLogger = winston.createLogger({
  format: logFormat,
  transports: [
    errorTransport,
    combinedTransport,
    new winston.transports.Console({
      format: winston.format.combine(
        winston.format.colorize(),
        winston.format.simple()
      )
    })
  ]
});

// Security event logging
function logSecurityEvent(event, data = {}) {
  securityLogger.info({
    event,
    ...data,
    timestamp: new Date().toISOString()
  });
}

module.exports = {
  securityLogger,
  appLogger,
  logSecurityEvent
};
```

### Security Events to Log

```javascript
// Authentication events
logSecurityEvent('auth_success', { clientType, ip, userAgent });
logSecurityEvent('auth_failure', { clientType, ip, userAgent, reason });

// Connection events
logSecurityEvent('ws_connected', { ip, origin, clientType });
logSecurityEvent('ws_disconnected', { ip, clientType, reason });

// Rate limiting events
logSecurityEvent('rate_limit_exceeded', { ip, endpoint, limit });

// Validation failures
logSecurityEvent('validation_failed', { ip, field, value, reason });

// SSRF attempts
logSecurityEvent('ssrf_blocked', { ip, url, reason });

// Test execution
logSecurityEvent('test_created', { testId, url, clientType });
logSecurityEvent('test_completed', { testId, duration, success });
```

---

## 8. Environment Variables

### Complete `.env` File

```env
# Server Configuration
NODE_ENV=production
PORT=3000
WS_PORT=8080
HOST=localhost

# TLS Configuration
TLS_ENABLED=true
TLS_KEY_PATH=./server/certs/private-key.pem
TLS_CERT_PATH=./server/certs/certificate.pem

# Authentication Tokens (Generate with: openssl rand -hex 32)
CLAUDE_CODE_TOKEN=generate_and_replace_this_token
EXTENSION_TOKEN=generate_and_replace_this_token
WEB_UI_TOKEN=generate_and_replace_this_token

# Token rotation interval (24 hours in milliseconds)
TOKEN_ROTATION_INTERVAL=86400000

# Security Configuration
MAX_CONNECTIONS_PER_IP=10
RATE_LIMIT_WINDOW_MS=60000
RATE_LIMIT_MAX_REQUESTS=100

# Test Configuration
MAX_TEST_DURATION=300000
MAX_ACTIONS_PER_TEST=100
MAX_CONCURRENT_TESTS=5

# Logging
LOG_LEVEL=info
LOG_DIR=./logs

# CORS Configuration
ALLOWED_ORIGINS=http://localhost:3000,chrome-extension://YOUR_EXTENSION_ID

# Data Retention
TEST_RETENTION_HOURS=24
RESULT_RETENTION_HOURS=72
LOG_RETENTION_DAYS=90
```

### Loading Environment Variables

```javascript
require('dotenv').config();

const config = {
  env: process.env.NODE_ENV || 'development',
  port: parseInt(process.env.PORT) || 3000,
  tlsEnabled: process.env.TLS_ENABLED === 'true',
  tlsKeyPath: process.env.TLS_KEY_PATH,
  tlsCertPath: process.env.TLS_CERT_PATH,
  tokens: {
    claudeCode: process.env.CLAUDE_CODE_TOKEN,
    extension: process.env.EXTENSION_TOKEN,
    webUI: process.env.WEB_UI_TOKEN
  },
  rateLimit: {
    windowMs: parseInt(process.env.RATE_LIMIT_WINDOW_MS) || 60000,
    maxRequests: parseInt(process.env.RATE_LIMIT_MAX_REQUESTS) || 100
  },
  test: {
    maxDuration: parseInt(process.env.MAX_TEST_DURATION) || 300000,
    maxActions: parseInt(process.env.MAX_ACTIONS_PER_TEST) || 100,
    maxConcurrent: parseInt(process.env.MAX_CONCURRENT_TESTS) || 5
  }
};

module.exports = config;
```

---

## 9. Chrome Extension Security

### Manifest Updates

```json
{
  "manifest_version": 3,
  "name": "Claude Code Chrome Bridge",
  "version": "2.0.0",
  "permissions": [
    "tabs",
    "scripting",
    "storage",
    "alarms"
  ],
  "host_permissions": [
    "http://localhost/*",
    "https://localhost/*"
  ],
  "optional_host_permissions": [
    "<all_urls>"
  ],
  "content_security_policy": {
    "extension_pages": "script-src 'self'; object-src 'self'; connect-src 'self' wss://localhost:3000;"
  }
}
```

### Secure Communication

Create `chrome-extension/lib/secure-communication.js`:

```javascript
// Secure WebSocket communication
class SecureWebSocket {
  constructor(url, token) {
    this.url = url;
    this.token = token;
    this.ws = null;
  }

  connect() {
    return new Promise((resolve, reject) => {
      this.ws = new WebSocket(this.url);

      this.ws.onopen = () => {
        // Send authentication token
        this.send({
          type: 'auth',
          token: this.token
        });
        resolve();
      };

      this.ws.onerror = (error) => {
        reject(error);
      };
    });
  }

  send(data) {
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      this.ws.send(JSON.stringify(data));
    }
  }
}
```

---

## 10. Network Security

### Firewall Rules

```bash
# Allow only localhost connections (development)
sudo ufw allow from 127.0.0.1 to any port 3000

# For production with external access
sudo ufw allow 3000/tcp
sudo ufw allow 8080/tcp

# Enable firewall
sudo ufw enable
```

### Network Isolation

For maximum security, run bridge server in isolated network:

```bash
# Docker network isolation
docker network create --internal bridge-network

docker run -d \
  --name bridge-server \
  --network bridge-network \
  -p 127.0.0.1:3000:3000 \
  bridge-server:latest
```

---

## Security Checklist

Before deploying to production:

- [ ] TLS/SSL certificate installed and configured
- [ ] All authentication tokens generated and secured
- [ ] Environment variables properly configured
- [ ] Rate limiting enabled and tested
- [ ] Security headers configured
- [ ] Input validation implemented
- [ ] Logging and monitoring active
- [ ] Chrome extension permissions minimized
- [ ] Firewall rules configured
- [ ] Security audit completed
- [ ] Penetration testing performed
- [ ] Incident response procedures documented
- [ ] Regular security updates scheduled

---

**Document Version**: 1.0
**Last Updated**: 2025-10-10
**Review Schedule**: Monthly
