# Production Deployment Guide

**Version**: 1.0.0
**Last Updated**: 2025-10-10
**Target Audience**: System Administrators, DevOps Engineers

---

## Table of Contents

1. [Prerequisites](#prerequisites)
2. [System Requirements](#system-requirements)
3. [Pre-Deployment Checklist](#pre-deployment-checklist)
4. [Deployment Steps](#deployment-steps)
5. [SSL/TLS Configuration](#ssltls-configuration)
6. [Health Checks and Monitoring](#health-checks-and-monitoring)
7. [Backup and Recovery](#backup-and-recovery)
8. [Upgrade Procedures](#upgrade-procedures)
9. [Rollback Procedures](#rollback-procedures)
10. [Security Hardening](#security-hardening)

---

## Prerequisites

### Required Software

| Software | Minimum Version | Recommended Version | Purpose |
|----------|----------------|---------------------|---------|
| Node.js | 18.0.0 | 20.x LTS | Server runtime |
| npm | 9.0.0 | 10.x | Package management |
| Python | 3.9 | 3.11+ | Client library |
| Chrome/Chromium | 116+ | Latest | Browser automation |

### System Access Requirements

- Administrative/sudo access for port binding
- Network access to deployment environment
- Permission to install system services
- Firewall configuration access

### Network Requirements

- **HTTP Port**: 3000 (configurable)
- **WebSocket Port**: 8080 (configurable)
- **Localhost binding** for security (production default)
- **SSL/TLS certificates** (for production wss://)

---

## System Requirements

### Minimum Specifications

- **CPU**: 2 cores
- **RAM**: 4GB
- **Storage**: 2GB free space
- **Network**: 10 Mbps
- **OS**: Windows 10+, macOS 11+, Ubuntu 20.04+

### Recommended Specifications

- **CPU**: 4+ cores
- **RAM**: 8GB+
- **Storage**: 10GB free space (for logs and test data)
- **Network**: 100 Mbps
- **OS**: Latest stable release

### Port Requirements

```
Port 3000  - HTTP API and Web UI
Port 8080  - WebSocket connections
```

**Note**: Ports must not be in use by other services. Verify with:
```bash
# Linux/macOS
netstat -an | grep -E ':(3000|8080)'

# Windows
netstat -an | findstr ":3000 :8080"
```

---

## Pre-Deployment Checklist

### Environment Preparation

- [ ] System meets minimum requirements
- [ ] Required ports are available
- [ ] Node.js and Python installed
- [ ] Firewall rules configured
- [ ] User accounts created
- [ ] Log directories created
- [ ] Backup directories created

### Security Preparation

- [ ] SSL/TLS certificates obtained
- [ ] Environment variables configured
- [ ] Authentication tokens generated
- [ ] Security headers configured
- [ ] Rate limiting configured
- [ ] CORS policies defined

### Testing Preparation

- [ ] Development deployment tested
- [ ] Integration tests passed
- [ ] Load tests completed
- [ ] Security scan passed
- [ ] Rollback procedure tested
- [ ] Documentation reviewed

---

## Deployment Steps

### Step 1: Clone and Prepare Repository

```bash
# Clone repository
git clone <repository-url>
cd claude-code-chrome-bridge

# Verify version
git describe --tags

# Checkout stable release
git checkout tags/v1.0.0
```

### Step 2: Install Server Dependencies

```bash
cd server

# Install production dependencies only
npm ci --only=production

# Verify installation
npm list --depth=0
```

**Expected output**:
```
server@1.0.0
├── cors@2.8.5
├── express@4.18.2
├── uuid@9.0.0
└── ws@8.14.2
```

### Step 3: Configure Environment

Create `.env` file in `server/` directory:

```bash
# server/.env
NODE_ENV=production
PORT=3000
WS_PORT=8080
HOST=localhost

# Logging
LOG_LEVEL=info
LOG_FILE=/var/log/chrome-bridge/server.log

# Security
ENABLE_RATE_LIMIT=true
MAX_REQUESTS_PER_MINUTE=100

# Data retention (in milliseconds)
TEST_RETENTION_TIME=3600000

# Session
SESSION_SECRET=<generate-strong-secret>
```

**Generate SESSION_SECRET**:
```bash
node -e "console.log(require('crypto').randomBytes(32).toString('hex'))"
```

### Step 4: Install Python Client (Optional)

```bash
cd ../claude-code-client

# Create virtual environment
python3 -m venv venv
source venv/bin/activate  # Windows: venv\Scripts\activate

# Install dependencies
pip install -r requirements.txt

# Verify installation
python -c "import websockets; print(f'WebSockets version: {websockets.__version__}')"
```

### Step 5: Install Chrome Extension

#### Method 1: Development Load (Testing)

1. Open Chrome → `chrome://extensions/`
2. Enable "Developer mode"
3. Click "Load unpacked"
4. Select `chrome-extension/` directory

#### Method 2: Package for Production

```bash
cd chrome-extension

# Create package
zip -r chrome-bridge-extension-v1.0.0.zip . -x "*.md" "*.git*"

# Distribute ZIP to users for manual installation
```

**Note**: For production Chrome Web Store distribution, follow [Chrome Web Store Developer Guidelines](https://developer.chrome.com/docs/webstore/publish/).

### Step 6: Create System Service (Linux)

Create systemd service file:

```bash
sudo nano /etc/systemd/system/chrome-bridge.service
```

```ini
[Unit]
Description=Claude Code Chrome Bridge Server
After=network.target

[Service]
Type=simple
User=chrome-bridge
Group=chrome-bridge
WorkingDirectory=/opt/chrome-bridge/server
Environment="NODE_ENV=production"
EnvironmentFile=/opt/chrome-bridge/server/.env
ExecStart=/usr/bin/node server.js
Restart=always
RestartSec=10
StandardOutput=append:/var/log/chrome-bridge/server.log
StandardError=append:/var/log/chrome-bridge/error.log

# Security
NoNewPrivileges=true
PrivateTmp=true
ProtectSystem=strict
ProtectHome=true
ReadWritePaths=/var/log/chrome-bridge

[Install]
WantedBy=multi-user.target
```

Enable and start service:

```bash
# Create log directory
sudo mkdir -p /var/log/chrome-bridge
sudo chown chrome-bridge:chrome-bridge /var/log/chrome-bridge

# Enable service
sudo systemctl daemon-reload
sudo systemctl enable chrome-bridge.service
sudo systemctl start chrome-bridge.service

# Check status
sudo systemctl status chrome-bridge.service
```

### Step 7: Windows Service (Windows)

Use [node-windows](https://github.com/coreybutler/node-windows):

```bash
npm install -g node-windows

# Create service script
node install-service.js
```

**install-service.js**:
```javascript
const Service = require('node-windows').Service;

const svc = new Service({
  name: 'Claude Chrome Bridge',
  description: 'Chrome Bridge Server for Claude Code',
  script: 'C:\\path\\to\\chrome-bridge\\server\\server.js',
  env: {
    name: 'NODE_ENV',
    value: 'production'
  }
});

svc.on('install', () => {
  svc.start();
});

svc.install();
```

### Step 8: Verify Deployment

```bash
# Check server is running
curl http://localhost:3000/api/health

# Expected response
{
  "status": "ok",
  "connections": {
    "claudeCode": false,
    "webUI": 0,
    "extension": false
  },
  "activeTests": 0,
  "completedTests": 0
}

# Check WebSocket
wscat -c ws://localhost:8080
# Should connect successfully
```

### Step 9: Configure Monitoring

Set up health check monitoring:

```bash
# Add cron job for health checks
crontab -e

# Add line:
*/5 * * * * curl -f http://localhost:3000/api/health || systemctl restart chrome-bridge.service
```

---

## SSL/TLS Configuration

### Generate Self-Signed Certificates (Development)

```bash
# Create certificates directory
mkdir -p server/certs
cd server/certs

# Generate private key
openssl genrsa -out server-key.pem 2048

# Generate certificate
openssl req -new -key server-key.pem -out server-csr.pem

# Self-sign certificate
openssl x509 -req -in server-csr.pem -signkey server-key.pem -out server-cert.pem -days 365
```

### Production Certificates (Let's Encrypt)

```bash
# Install certbot
sudo apt-get install certbot

# Generate certificates
sudo certbot certonly --standalone -d your-domain.com

# Certificates will be in:
# /etc/letsencrypt/live/your-domain.com/fullchain.pem
# /etc/letsencrypt/live/your-domain.com/privkey.pem
```

### Configure Server for HTTPS/WSS

Update `server/server.js`:

```javascript
const https = require('https');
const fs = require('fs');

// Load certificates
const serverOptions = {
  key: fs.readFileSync(process.env.SSL_KEY_PATH),
  cert: fs.readFileSync(process.env.SSL_CERT_PATH)
};

// Create HTTPS server
const server = https.createServer(serverOptions, app);

// WebSocket server automatically uses HTTPS
const wss = new WebSocket.Server({ server });
```

Update `.env`:

```bash
SSL_KEY_PATH=/etc/letsencrypt/live/your-domain.com/privkey.pem
SSL_CERT_PATH=/etc/letsencrypt/live/your-domain.com/fullchain.pem
ENABLE_SSL=true
```

Update extension configuration:

```javascript
// chrome-extension/config.js
const config = {
  serverUrl: 'wss://your-domain.com:8080'  // Use wss:// for secure WebSocket
};
```

---

## Health Checks and Monitoring

### Health Check Endpoints

#### Basic Health Check

```bash
GET /api/health
```

**Response**:
```json
{
  "status": "ok",
  "uptime": 3600,
  "timestamp": "2025-10-10T12:00:00.000Z"
}
```

#### Detailed Status Check

```bash
GET /api/health/detailed
```

**Response**:
```json
{
  "status": "ok",
  "server": {
    "uptime": 3600,
    "memory": {
      "used": 128000000,
      "total": 512000000
    }
  },
  "connections": {
    "claudeCode": true,
    "webUI": 2,
    "extension": true
  },
  "tests": {
    "active": 3,
    "completed": 150,
    "failed": 2
  }
}
```

### Monitoring Setup

#### Prometheus Metrics (Optional)

Install prom-client:

```bash
npm install prom-client
```

Add metrics endpoint:

```javascript
// server/metrics.js
const client = require('prom-client');
const register = new client.Registry();

// Metrics
const httpRequestDuration = new client.Histogram({
  name: 'http_request_duration_seconds',
  help: 'Duration of HTTP requests in seconds',
  registers: [register]
});

const wsConnections = new client.Gauge({
  name: 'websocket_connections_total',
  help: 'Total WebSocket connections',
  registers: [register]
});

module.exports = { register, httpRequestDuration, wsConnections };
```

Expose metrics:

```javascript
app.get('/metrics', async (req, res) => {
  res.set('Content-Type', register.contentType);
  res.end(await register.metrics());
});
```

#### Log Monitoring

Configure log rotation:

```bash
# /etc/logrotate.d/chrome-bridge
/var/log/chrome-bridge/*.log {
  daily
  rotate 7
  compress
  delaycompress
  notifempty
  missingok
  create 0640 chrome-bridge chrome-bridge
  postrotate
    systemctl reload chrome-bridge.service > /dev/null 2>&1 || true
  endscript
}
```

---

## Backup and Recovery

### Automated Backup Strategy

#### Backup Script

```bash
#!/bin/bash
# /usr/local/bin/backup-chrome-bridge.sh

BACKUP_DIR="/backup/chrome-bridge"
DATE=$(date +%Y%m%d_%H%M%S)
BACKUP_FILE="chrome-bridge-backup-$DATE.tar.gz"

# Create backup directory
mkdir -p "$BACKUP_DIR"

# Backup configuration and logs
tar -czf "$BACKUP_DIR/$BACKUP_FILE" \
  /opt/chrome-bridge/server/.env \
  /var/log/chrome-bridge/ \
  /opt/chrome-bridge/server/package.json

# Keep only last 7 days
find "$BACKUP_DIR" -name "chrome-bridge-backup-*.tar.gz" -mtime +7 -delete

echo "Backup completed: $BACKUP_FILE"
```

Make executable and schedule:

```bash
chmod +x /usr/local/bin/backup-chrome-bridge.sh

# Add to crontab
crontab -e
0 2 * * * /usr/local/bin/backup-chrome-bridge.sh
```

### Recovery Procedures

#### Service Recovery

```bash
# Stop service
sudo systemctl stop chrome-bridge.service

# Restore from backup
tar -xzf /backup/chrome-bridge/chrome-bridge-backup-YYYYMMDD_HHMMSS.tar.gz -C /

# Verify configuration
cat /opt/chrome-bridge/server/.env

# Restart service
sudo systemctl start chrome-bridge.service

# Verify
curl http://localhost:3000/api/health
```

#### Database Recovery (if applicable)

Currently, the system uses in-memory storage. For persistent storage:

1. Implement database layer (PostgreSQL, MongoDB)
2. Configure automated database backups
3. Test restore procedures

---

## Upgrade Procedures

### Pre-Upgrade Checklist

- [ ] Review changelog and breaking changes
- [ ] Backup current deployment
- [ ] Test upgrade in staging environment
- [ ] Schedule maintenance window
- [ ] Notify users of downtime
- [ ] Prepare rollback plan

### Upgrade Steps

```bash
# 1. Backup current version
sudo systemctl stop chrome-bridge.service
cp -r /opt/chrome-bridge /opt/chrome-bridge.backup

# 2. Pull new version
cd /opt/chrome-bridge
git fetch --all --tags
git checkout tags/v1.1.0

# 3. Update dependencies
cd server
npm ci --only=production

# 4. Run database migrations (if any)
npm run migrate

# 5. Update configuration
# Review .env.example for new variables
diff .env.example .env

# 6. Restart service
sudo systemctl start chrome-bridge.service

# 7. Verify upgrade
curl http://localhost:3000/api/health
tail -f /var/log/chrome-bridge/server.log

# 8. Test functionality
# Run integration tests
npm test
```

### Post-Upgrade Verification

```bash
# Check version
curl http://localhost:3000/api/version

# Test WebSocket connection
wscat -c ws://localhost:8080

# Run health checks
curl http://localhost:3000/api/health/detailed

# Monitor logs
journalctl -u chrome-bridge.service -f
```

---

## Rollback Procedures

### Immediate Rollback

```bash
# 1. Stop current service
sudo systemctl stop chrome-bridge.service

# 2. Restore backup
rm -rf /opt/chrome-bridge
mv /opt/chrome-bridge.backup /opt/chrome-bridge

# 3. Restart service
sudo systemctl start chrome-bridge.service

# 4. Verify rollback
curl http://localhost:3000/api/health
```

### Rollback with Data Preservation

```bash
# 1. Export current data (if applicable)
# For future database implementation

# 2. Rollback code
cd /opt/chrome-bridge
git checkout tags/v1.0.0

# 3. Restore dependencies
cd server
npm ci --only=production

# 4. Import data (if applicable)

# 5. Restart
sudo systemctl restart chrome-bridge.service
```

---

## Security Hardening

### Recommended Security Measures

#### 1. Enable Authentication

**Not yet implemented**. See [Security Configuration](SECURITY_CONFIGURATION.md) for planned authentication implementation.

#### 2. Configure Firewall

```bash
# UFW (Ubuntu)
sudo ufw allow 3000/tcp
sudo ufw allow 8080/tcp
sudo ufw enable

# iptables
sudo iptables -A INPUT -p tcp --dport 3000 -j ACCEPT
sudo iptables -A INPUT -p tcp --dport 8080 -j ACCEPT
sudo iptables-save
```

#### 3. Restrict to Localhost (Recommended)

Update `server/server.js`:

```javascript
// Only accept connections from localhost
server.listen(PORT, 'localhost', () => {
  console.log(`Server running on http://localhost:${PORT}`);
});
```

#### 4. Enable Rate Limiting

```javascript
const rateLimit = require('express-rate-limit');

const limiter = rateLimit({
  windowMs: 15 * 60 * 1000,
  max: 100,
  message: 'Too many requests, please try again later.'
});

app.use('/api/', limiter);
```

#### 5. Security Headers

```javascript
const helmet = require('helmet');
app.use(helmet());
```

### Security Monitoring

```bash
# Monitor failed connections
journalctl -u chrome-bridge.service | grep -i "error\|failed\|unauthorized"

# Check for suspicious activity
tail -f /var/log/chrome-bridge/security.log
```

---

## Production Best Practices

### 1. Separate Environments

Maintain separate deployments:
- **Development**: `localhost:3000`
- **Staging**: `staging-server:3000`
- **Production**: `prod-server:3000`

### 2. Environment Variables

Never hardcode secrets:

```bash
# Use environment variables
NODE_ENV=production
SESSION_SECRET=${SESSION_SECRET}
DATABASE_URL=${DATABASE_URL}
```

### 3. Monitoring and Alerting

Set up automated alerts:
- Service downtime
- High error rates
- Memory/CPU usage
- Failed health checks

### 4. Regular Updates

Schedule regular updates:
- Weekly security patches
- Monthly feature updates
- Quarterly major upgrades

### 5. Documentation

Maintain updated documentation:
- Deployment procedures
- Configuration changes
- Incident logs
- Performance metrics

---

## Troubleshooting

### Service Won't Start

```bash
# Check logs
journalctl -u chrome-bridge.service -n 50

# Common issues:
# - Port already in use
# - Missing dependencies
# - Configuration errors
# - Permission issues
```

### WebSocket Connection Fails

```bash
# Verify server is listening
netstat -an | grep 8080

# Check firewall
sudo ufw status

# Test WebSocket
wscat -c ws://localhost:8080
```

### High Memory Usage

```bash
# Check process memory
ps aux | grep node

# Restart service
sudo systemctl restart chrome-bridge.service

# Consider increasing limits
ulimit -v unlimited
```

---

## Support and Maintenance

### Regular Maintenance Tasks

- **Daily**: Check logs, monitor health
- **Weekly**: Review security logs, update dependencies
- **Monthly**: Performance analysis, capacity planning
- **Quarterly**: Security audit, disaster recovery test

### Getting Help

- Review [Operations Manual](OPERATIONS_MANUAL.md)
- Check [Troubleshooting Guide](../TROUBLESHOOTING.md)
- Consult [API Reference](API.md)

---

**Document Version**: 1.0.0
**Last Updated**: 2025-10-10
**Next Review**: 2025-11-10
