# Security Hardening Implementation Guide

**System**: Claude Code Chrome Bridge
**Version**: 2.0.0
**Date**: 2025-10-10
**Estimated Implementation Time**: 2-4 weeks

---

## Quick Start

This guide provides step-by-step instructions for implementing all security hardening measures identified in the security audit.

### Prerequisites

- Node.js 16+ installed
- OpenSSL installed
- npm or yarn package manager
- Linux/Unix system (for some commands)
- Admin/sudo access

---

## Phase 1: Critical Security Fixes (Week 1)

### Day 1-2: TLS/SSL Implementation

**Objective**: Enable encrypted WebSocket communication (wss://)

**Steps**:

1. **Generate SSL Certificate** (Development)
```bash
cd claude-code-chrome-bridge/server
mkdir -p certs
cd certs

# Generate private key
openssl genrsa -out private-key.pem 2048

# Generate self-signed certificate
openssl req -new -x509 -key private-key.pem -out certificate.pem -days 365 \
  -subj "/C=US/ST=State/L=City/O=Dev/CN=localhost"

# Verify certificate
openssl x509 -in certificate.pem -text -noout
```

2. **Install Dependencies**
```bash
cd claude-code-chrome-bridge/server
npm install dotenv
```

3. **Create TLS Configuration**

Create `server/config/tls.js`:
```javascript
const fs = require('fs');
const path = require('path');

module.exports = {
  key: fs.readFileSync(path.join(__dirname, '../certs/private-key.pem')),
  cert: fs.readFileSync(path.join(__dirname, '../certs/certificate.pem')),
  ciphers: [
    'TLS_AES_256_GCM_SHA384',
    'TLS_AES_128_GCM_SHA256',
    'ECDHE-RSA-AES256-GCM-SHA384'
  ].join(':'),
  minVersion: 'TLSv1.2'
};
```

4. **Update Server Code**

Modify `server/server.js`:
```javascript
const express = require('express');
const https = require('https');
const WebSocket = require('ws');
const tlsConfig = require('./config/tls');

const app = express();
const server = https.createServer(tlsConfig, app);
const wss = new WebSocket.Server({ server });

// ... rest of code
```

5. **Update Extension**

Modify `chrome-extension/background.js` (line 14):
```javascript
serverConnection = new WebSocket('wss://localhost:3000');
```

Update `chrome-extension/manifest.json`:
```json
{
  "content_security_policy": {
    "extension_pages": "script-src 'self'; connect-src 'self' wss://localhost:3000;"
  }
}
```

6. **Test**
```bash
# Start server
npm start

# Test connection
node -e "const WebSocket = require('ws'); const ws = new WebSocket('wss://localhost:3000', { rejectUnauthorized: false }); ws.on('open', () => console.log('Connected!'));"
```

---

### Day 3-4: Authentication & Authorization

**Objective**: Implement token-based authentication

**Steps**:

1. **Generate Authentication Tokens**
```bash
# Generate tokens
CLAUDE_TOKEN=$(openssl rand -hex 32)
EXT_TOKEN=$(openssl rand -hex 32)
UI_TOKEN=$(openssl rand -hex 32)

echo "Tokens generated:"
echo "CLAUDE_CODE_TOKEN=$CLAUDE_TOKEN"
echo "EXTENSION_TOKEN=$EXT_TOKEN"
echo "WEB_UI_TOKEN=$UI_TOKEN"
```

2. **Create .env File**

Create `server/.env`:
```env
NODE_ENV=development
PORT=3000
TLS_ENABLED=true

# Authentication (use tokens generated above)
CLAUDE_CODE_TOKEN=your_generated_token_here
EXTENSION_TOKEN=your_generated_token_here
WEB_UI_TOKEN=your_generated_token_here
```

3. **Create Authentication Module**

Create `server/middleware/auth.js`:
```javascript
const tokens = new Map([
  [process.env.CLAUDE_CODE_TOKEN, 'claude_code'],
  [process.env.EXTENSION_TOKEN, 'extension'],
  [process.env.WEB_UI_TOKEN, 'web_ui']
]);

function authenticateWebSocket(token, expectedType) {
  if (!token) {
    throw new Error('Authentication token required');
  }

  const clientType = tokens.get(token);
  if (!clientType || clientType !== expectedType) {
    throw new Error('Invalid authentication token');
  }

  return true;
}

module.exports = { authenticateWebSocket };
```

4. **Update WebSocket Handler**

Modify `server/server.js`:
```javascript
const { authenticateWebSocket } = require('./middleware/auth');

function handleWebSocketMessage(ws, data) {
  // Authentication required for registration
  if (data.type.startsWith('register_')) {
    try {
      const clientType = data.type.replace('register_', '');
      authenticateWebSocket(data.token, clientType);

      // Proceed with registration
      connections[clientType] = ws;
      ws.clientType = clientType;
      ws.authenticated = true;

      ws.send(JSON.stringify({
        type: 'registered',
        role: clientType
      }));
    } catch (error) {
      ws.send(JSON.stringify({
        type: 'error',
        message: 'Authentication failed'
      }));
      ws.close(1008, 'Authentication failed');
      return;
    }
  }

  // Reject unauthenticated messages
  if (!ws.authenticated) {
    ws.send(JSON.stringify({
      type: 'error',
      message: 'Authentication required'
    }));
    ws.close(1008, 'Not authenticated');
    return;
  }

  // ... rest of handler
}
```

5. **Update Extension**

Modify `chrome-extension/background.js`:
```javascript
const EXTENSION_TOKEN = 'your_extension_token_here'; // Store securely

serverConnection.onopen = () => {
  serverConnection.send(JSON.stringify({
    type: 'register_extension',
    token: EXTENSION_TOKEN
  }));
};
```

6. **Test Authentication**
```bash
# Test without token (should fail)
wscat -c wss://localhost:3000 --no-check
> {"type":"register_extension"}

# Test with valid token (should succeed)
> {"type":"register_extension","token":"your_token_here"}
```

---

### Day 5: Input Validation

**Objective**: Validate all user inputs

**Steps**:

1. **Install Joi**
```bash
cd server
npm install joi
```

2. **Create Validation Schemas**

Create `server/validation/schemas.js`:
```javascript
const Joi = require('joi');

// URL validation with SSRF protection
const urlSchema = Joi.string()
  .uri({ scheme: ['http', 'https'] })
  .custom((value, helpers) => {
    const url = new URL(value);

    // Block private IPs
    const blockedPatterns = [
      /^127\./, /^10\./, /^172\.(1[6-9]|2[0-9]|3[0-1])\./,
      /^192\.168\./, /^169\.254\./, /localhost/i,
      /169\.254\.169\.254/ // AWS metadata
    ];

    for (const pattern of blockedPatterns) {
      if (pattern.test(url.hostname)) {
        return helpers.error('url.ssrf');
      }
    }

    return value;
  });

// CSS selector validation
const selectorSchema = Joi.string()
  .pattern(/^[a-zA-Z0-9#.\-_\[\]=:"'\s>+~*|^$]+$/)
  .max(500);

// Action validation
const actionSchema = Joi.object({
  type: Joi.string().valid('click', 'input', 'wait', 'scroll').required(),
  selector: selectorSchema.when('type', {
    is: Joi.valid('click', 'input', 'scroll'),
    then: Joi.required()
  }),
  value: Joi.string().max(10000).when('type', {
    is: 'input',
    then: Joi.required()
  }),
  duration: Joi.number().min(0).max(30000).when('type', {
    is: 'wait',
    then: Joi.required()
  })
});

// Test validation
const testSchema = Joi.object({
  url: urlSchema.required(),
  actions: Joi.array().items(actionSchema).min(1).max(100).required(),
  description: Joi.string().max(1000).optional()
});

module.exports = { testSchema };
```

3. **Add Validation to Handlers**

Modify `server/server.js`:
```javascript
const { testSchema } = require('./validation/schemas');

function handleStartTest(ws, data) {
  // Validate test data
  const { error, value } = testSchema.validate(data, {
    abortEarly: false,
    stripUnknown: true
  });

  if (error) {
    ws.send(JSON.stringify({
      type: 'error',
      message: 'Validation failed',
      details: error.details.map(d => d.message)
    }));
    return;
  }

  // Use validated data
  const test = {
    testId: uuidv4(),
    ...value,
    timestamp: new Date().toISOString(),
    status: 'pending'
  };

  // ... continue
}
```

4. **Test Validation**
```javascript
// Test SSRF protection
{
  "type": "start_test",
  "url": "http://169.254.169.254/latest/meta-data", // Should be blocked
  "actions": [{"type": "click", "selector": "#button"}]
}

// Test XSS protection
{
  "type": "start_test",
  "url": "https://example.com",
  "actions": [{
    "type": "input",
    "selector": "#input",
    "value": "<script>alert('xss')</script>" // Should be escaped
  }]
}
```

---

## Phase 2: High Priority (Week 2)

### Day 6-7: Rate Limiting

**Steps**:

1. **Install Dependencies**
```bash
npm install express-rate-limit express-slow-down
```

2. **Create Rate Limit Middleware**

Create `server/middleware/rateLimit.js`:
```javascript
const rateLimit = require('express-rate-limit');

const apiLimiter = rateLimit({
  windowMs: 15 * 60 * 1000,
  max: 100,
  message: { error: 'Too many requests' },
  standardHeaders: true
});

const testCreationLimiter = rateLimit({
  windowMs: 60 * 1000,
  max: 10,
  message: { error: 'Test creation rate limit exceeded' }
});

// WebSocket rate limiter
class WSRateLimiter {
  constructor() {
    this.connections = new Map();
    this.maxPerMinute = 10;
    this.windowMs = 60000;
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

    if (record.count >= this.maxPerMinute) {
      return false;
    }

    record.count++;
    return true;
  }
}

module.exports = {
  apiLimiter,
  testCreationLimiter,
  wsLimiter: new WSRateLimiter()
};
```

3. **Apply Limiters**

Modify `server/server.js`:
```javascript
const { apiLimiter, testCreationLimiter, wsLimiter } = require('./middleware/rateLimit');

app.use('/api/', apiLimiter);
app.post('/api/tests', testCreationLimiter, (req, res) => {
  // ... handler
});

wss.on('connection', (ws, req) => {
  const ip = req.socket.remoteAddress;

  if (!wsLimiter.checkLimit(ip)) {
    ws.close(1008, 'Rate limit exceeded');
    return;
  }

  // ... continue
});
```

---

### Day 8-9: Security Headers

**Steps**:

1. **Install Helmet**
```bash
npm install helmet
```

2. **Configure Security Headers**

Create `server/middleware/security.js`:
```javascript
const helmet = require('helmet');

const securityHeaders = helmet({
  contentSecurityPolicy: {
    directives: {
      defaultSrc: ["'self'"],
      scriptSrc: ["'self'"],
      styleSrc: ["'self'", "'unsafe-inline'"],
      connectSrc: ["'self'", "wss://localhost:3000"],
      objectSrc: ["'none'"],
      frameSrc: ["'none'"]
    }
  },
  hsts: {
    maxAge: 31536000,
    includeSubDomains: true
  }
});

const customHeaders = (req, res, next) => {
  res.setHeader('X-Content-Type-Options', 'nosniff');
  res.setHeader('X-Frame-Options', 'DENY');
  res.setHeader('X-XSS-Protection', '1; mode=block');
  res.removeHeader('X-Powered-By');
  next();
};

module.exports = { securityHeaders, customHeaders };
```

3. **Apply Headers**
```javascript
const { securityHeaders, customHeaders } = require('./middleware/security');

app.use(securityHeaders);
app.use(customHeaders);
```

---

### Day 10: Audit Logging

**Steps**:

1. **Install Winston**
```bash
npm install winston winston-daily-rotate-file
```

2. **Configure Logging**

Create `server/config/logging.js`:
```javascript
const winston = require('winston');
require('winston-daily-rotate-file');

const securityTransport = new winston.transports.DailyRotateFile({
  filename: 'logs/security-%DATE%.log',
  datePattern: 'YYYY-MM-DD',
  maxFiles: '90d'
});

const securityLogger = winston.createLogger({
  format: winston.format.json(),
  transports: [securityTransport]
});

function logSecurityEvent(event, data = {}) {
  securityLogger.info({
    event,
    ...data,
    timestamp: new Date().toISOString()
  });
}

module.exports = { logSecurityEvent };
```

3. **Add Logging to Handlers**
```javascript
const { logSecurityEvent } = require('./config/logging');

// Log authentication
logSecurityEvent('auth_success', {
  clientType: ws.clientType,
  ip: req.socket.remoteAddress
});

// Log test creation
logSecurityEvent('test_created', {
  testId,
  url: test.url,
  clientType: ws.clientType
});

// Log failures
logSecurityEvent('auth_failure', {
  clientType: data.type,
  ip: req.socket.remoteAddress,
  reason: error.message
});
```

---

## Phase 3: Extension Hardening (Week 3)

### Chrome Extension Security

1. **Reduce Permissions**

Update `manifest.json`:
```json
{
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
  ]
}
```

2. **Add CSP**
```json
{
  "content_security_policy": {
    "extension_pages": "script-src 'self'; object-src 'self'; connect-src 'self' wss://localhost:3000;"
  }
}
```

3. **Secure Content Script**

Modify `chrome-extension/collector.js`:
```javascript
// DON'T expose data on window
// Use chrome.runtime.sendMessage instead

(function() {
  'use strict';

  // Store data internally
  const collectedData = {
    logs: [],
    errors: []
  };

  // Send to background script
  chrome.runtime.sendMessage({
    type: 'test_data',
    data: collectedData
  });
})();
```

---

## Phase 4: Testing & Validation (Week 4)

### Security Testing

1. **Dependency Audit**
```bash
npm audit
npm audit fix
```

2. **TLS Testing**
```bash
# Test TLS configuration
openssl s_client -connect localhost:3000 -tls1_2

# Verify certificate
openssl s_client -connect localhost:3000 -showcerts
```

3. **Authentication Testing**
```bash
# Test without token (should fail)
wscat -c wss://localhost:3000 --no-check
> {"type":"register_extension"}

# Test with invalid token (should fail)
> {"type":"register_extension","token":"invalid"}

# Test with valid token (should succeed)
> {"type":"register_extension","token":"valid_token"}
```

4. **Input Validation Testing**
```javascript
// Test SSRF protection
// Should reject:
- http://localhost/admin
- http://127.0.0.1
- http://169.254.169.254
- http://10.0.0.1

// Test XSS protection
// Should sanitize:
- <script>alert('xss')</script>
- javascript:alert(1)
- <img src=x onerror=alert(1)>
```

5. **Rate Limiting Testing**
```bash
# Test rate limit
for i in {1..150}; do
  curl https://localhost:3000/api/health
done
# Should get 429 after 100 requests
```

---

## Deployment Checklist

Before going live:

```
□ TLS/SSL certificate installed
□ All authentication tokens generated and secured
□ .env file configured properly
□ Input validation implemented
□ Rate limiting configured
□ Security headers active
□ Audit logging enabled
□ Extension permissions minimized
□ CSP configured
□ Dependencies audited
□ Security tests passed
□ Backup procedures tested
□ Monitoring configured
□ Incident response plan reviewed
□ Team trained on new security features
```

---

## Maintenance Schedule

**Daily**:
- Review security logs
- Check for failed auth attempts
- Monitor rate limit hits

**Weekly**:
- Run dependency audit
- Review test execution patterns
- Check resource usage

**Monthly**:
- Rotate authentication tokens
- Review and update firewall rules
- Security configuration review

**Quarterly**:
- Full security audit
- Penetration testing
- Incident response drill
- Update security documentation

---

## Troubleshooting

### TLS Issues

**Problem**: Certificate not trusted
```bash
# For development, add certificate to trusted store
# OR use rejectUnauthorized: false (dev only!)
```

**Problem**: WebSocket connection fails with TLS
```bash
# Check certificate
openssl x509 -in certificate.pem -text

# Check server logs
tail -f logs/error-$(date +%Y-%m-%d).log
```

### Authentication Issues

**Problem**: Token not working
```bash
# Verify token in .env
cat .env | grep TOKEN

# Check token format (should be 64 hex characters)
echo $EXTENSION_TOKEN | wc -c  # Should be 65 (64 + newline)
```

### Rate Limiting Issues

**Problem**: Legitimate users getting rate limited
```bash
# Increase limits in config
export RATE_LIMIT_MAX_REQUESTS=200
export RATE_LIMIT_WINDOW_MS=60000
```

---

## Rollback Procedures

If issues arise:

1. **Immediate Rollback**
```bash
# Stop new version
pm2 stop bridge-server

# Restore backup
rsync -av /backup/pre-security-update/ ./

# Start old version
pm2 start server.js
```

2. **Partial Rollback**

Disable specific features:
```env
# In .env
TLS_ENABLED=false  # Disable TLS
AUTH_REQUIRED=false  # Disable auth
RATE_LIMIT_ENABLED=false  # Disable rate limiting
```

---

## Support & Resources

### Documentation
- SECURITY_AUDIT.md - Full security audit findings
- THREAT_MODEL.md - Threat analysis and attack trees
- SECURITY_CONFIGURATION.md - Detailed configuration guide
- INCIDENT_RESPONSE.md - Incident response procedures

### Commands Reference
```bash
# Generate token
openssl rand -hex 32

# Test WebSocket
wscat -c wss://localhost:3000 --no-check

# Check logs
tail -f logs/security-$(date +%Y-%m-%d).log

# Audit dependencies
npm audit

# Start server
npm start
pm2 start server.js
```

---

**Implementation Guide Version**: 1.0
**Last Updated**: 2025-10-10
**Estimated Total Time**: 2-4 weeks
**Difficulty**: Intermediate to Advanced

For questions or issues, refer to the security documentation or contact the security team.
