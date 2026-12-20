# Operations Manual

**Version**: 1.0.0
**Last Updated**: 2025-10-10
**Target Audience**: System Operators, Support Engineers, Site Reliability Engineers

---

## Table of Contents

1. [Daily Operations](#daily-operations)
2. [Monitoring and Alerting](#monitoring-and-alerting)
3. [Common Operational Tasks](#common-operational-tasks)
4. [Troubleshooting](#troubleshooting)
5. [Performance Tuning](#performance-tuning)
6. [Capacity Planning](#capacity-planning)
7. [Incident Response](#incident-response)
8. [Maintenance Procedures](#maintenance-procedures)

---

## Daily Operations

### Morning Checklist

**Time Required**: 5-10 minutes

#### 1. Service Health Verification

```bash
# Check service status
systemctl status chrome-bridge.service

# Expected output:
# ● chrome-bridge.service - Claude Code Chrome Bridge Server
#    Active: active (running) since...
#    Main PID: 1234
```

#### 2. Health Endpoint Check

```bash
curl http://localhost:3000/api/health
```

**Expected Response**:
```json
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
```

**Status Codes**:
- `200 OK` - Service healthy
- `500 Internal Server Error` - Service degraded
- Connection refused - Service down

#### 3. Log Review

```bash
# Check for errors in last 24 hours
journalctl -u chrome-bridge.service --since "24 hours ago" | grep -i error

# Review summary
tail -n 100 /var/log/chrome-bridge/server.log | grep -E "ERROR|WARN"
```

**Action Items**:
- 0 errors: Normal operation
- 1-5 errors: Review and monitor
- 6+ errors: Investigate immediately

#### 4. Resource Usage Check

```bash
# CPU and Memory usage
ps aux | grep "node.*server.js" | awk '{print "CPU: " $3 "%, Memory: " $4 "%"}'

# Disk space
df -h /var/log/chrome-bridge
```

**Thresholds**:
- CPU > 80%: Investigation needed
- Memory > 85%: Consider restart
- Disk > 90%: Log rotation needed

---

### End-of-Day Tasks

**Time Required**: 5 minutes

#### 1. Test Statistics Review

```bash
curl http://localhost:3000/api/tests | jq '.tests | length'
```

**Metrics to Track**:
- Total tests executed
- Test completion rate
- Average test duration
- Error rate

#### 2. Connection Status

```bash
curl http://localhost:3000/api/health
```

**Verify**:
- All connections stable
- No stuck tests
- Normal resource usage

#### 3. Log Rotation Verification

```bash
ls -lh /var/log/chrome-bridge/
```

**Expected**: Logs rotated daily, compressed files present

---

## Monitoring and Alerting

### Key Metrics to Monitor

#### 1. Service Availability

**Metric**: Uptime percentage
**Target**: 99.9%
**Alert Threshold**: < 99%

**Monitoring Script**:
```bash
#!/bin/bash
# /usr/local/bin/check-chrome-bridge.sh

if ! curl -sf http://localhost:3000/api/health > /dev/null; then
  echo "CRITICAL: Chrome Bridge is down!"
  # Send alert (email, Slack, PagerDuty, etc.)
  exit 2
fi

echo "OK: Chrome Bridge is running"
exit 0
```

#### 2. WebSocket Connections

**Metrics**:
- Active connections count
- Connection duration
- Connection failures

**Monitoring**:
```bash
# Check current connections
curl http://localhost:3000/api/health | jq '.connections'

# Count WebSocket connections
netstat -an | grep -c 8080
```

**Alert Thresholds**:
- Claude Code disconnected > 5 minutes
- Extension disconnected > 10 minutes
- WebSocket failures > 10/hour

#### 3. Test Execution

**Metrics**:
- Tests per hour
- Test success rate
- Average test duration
- Stuck tests

**Monitoring**:
```bash
# Active tests
curl http://localhost:3000/api/tests | jq '[.tests[] | select(.status=="pending")] | length'

# Completed tests
curl http://localhost:3000/api/health | jq '.completedTests'
```

**Alert Thresholds**:
- Test stuck > 15 minutes
- Success rate < 90%
- Test queue > 20

#### 4. System Resources

**Metrics**:
- CPU usage
- Memory usage
- Disk space
- Network bandwidth

**Monitoring**:
```bash
# Resource check script
#!/bin/bash
CPU=$(ps aux | grep "node.*server.js" | awk '{sum+=$3} END {print sum}')
MEM=$(ps aux | grep "node.*server.js" | awk '{sum+=$4} END {print sum}')
DISK=$(df -h /var/log/chrome-bridge | awk 'NR==2 {print $5}' | tr -d '%')

echo "CPU: ${CPU}%, Memory: ${MEM}%, Disk: ${DISK}%"

# Alert if thresholds exceeded
if (( $(echo "$CPU > 80" | bc -l) )); then
  echo "WARNING: High CPU usage"
fi

if (( $(echo "$MEM > 85" | bc -l) )); then
  echo "WARNING: High memory usage"
fi

if [ "$DISK" -gt 90 ]; then
  echo "CRITICAL: Disk space low"
fi
```

### Alerting Configuration

#### Email Alerts

```bash
# Install mailutils
sudo apt-get install mailutils

# Configure alerts
cat > /usr/local/bin/alert-chrome-bridge.sh << 'EOF'
#!/bin/bash
ALERT_TYPE=$1
MESSAGE=$2
TO_EMAIL="ops@example.com"

echo "$MESSAGE" | mail -s "Chrome Bridge Alert: $ALERT_TYPE" "$TO_EMAIL"
EOF

chmod +x /usr/local/bin/alert-chrome-bridge.sh
```

#### Slack Integration

```bash
# Webhook-based alerting
SLACK_WEBHOOK="https://hooks.slack.com/services/YOUR/WEBHOOK/URL"

curl -X POST -H 'Content-type: application/json' \
  --data "{\"text\":\"Chrome Bridge Alert: Service Down\"}" \
  "$SLACK_WEBHOOK"
```

#### Monitoring Dashboard (Grafana)

Configure Prometheus + Grafana:

1. Install Prometheus exporter in server
2. Configure Grafana datasource
3. Import dashboard template
4. Set up alert rules

**Key Dashboard Panels**:
- Service uptime graph
- Request rate (req/sec)
- Response time (ms)
- Error rate (%)
- Active connections
- Resource usage

---

## Common Operational Tasks

### Starting and Stopping Services

#### Start Service

```bash
# Linux (systemd)
sudo systemctl start chrome-bridge.service

# Verify
sudo systemctl status chrome-bridge.service

# Check logs
journalctl -u chrome-bridge.service -f
```

#### Stop Service

```bash
# Graceful stop
sudo systemctl stop chrome-bridge.service

# Force stop if needed
sudo pkill -9 -f "node.*server.js"

# Verify
ps aux | grep "node.*server.js"
```

#### Restart Service

```bash
# Graceful restart
sudo systemctl restart chrome-bridge.service

# Or reload configuration only
sudo systemctl reload chrome-bridge.service
```

### Log Management

#### View Live Logs

```bash
# All logs
journalctl -u chrome-bridge.service -f

# Error logs only
journalctl -u chrome-bridge.service -p err -f

# Last 100 lines
journalctl -u chrome-bridge.service -n 100
```

#### Search Logs

```bash
# Search by date
journalctl -u chrome-bridge.service --since "2025-10-10" --until "2025-10-11"

# Search for specific test ID
journalctl -u chrome-bridge.service | grep "test-id-12345"

# Search for errors
journalctl -u chrome-bridge.service | grep -i "error\|fail"
```

#### Log Rotation

```bash
# Manual rotation
sudo logrotate /etc/logrotate.d/chrome-bridge

# Verify rotation
ls -lh /var/log/chrome-bridge/

# Expected files:
# server.log
# server.log.1.gz
# server.log.2.gz
```

### Connection Management

#### List Active Connections

```bash
# WebSocket connections
netstat -an | grep 8080 | grep ESTABLISHED

# HTTP connections
netstat -an | grep 3000 | grep ESTABLISHED

# Count connections
echo "WebSocket: $(netstat -an | grep 8080 | grep -c ESTABLISHED)"
echo "HTTP: $(netstat -an | grep 3000 | grep -c ESTABLISHED)"
```

#### Close Stuck Connection

```bash
# Find process ID
lsof -i :8080

# Kill specific connection (use with caution)
# This will disconnect and allow reconnection
sudo kill -HUP <PID>
```

### Test Management

#### List Active Tests

```bash
curl http://localhost:3000/api/tests | jq '.tests[] | select(.status=="pending")'
```

#### Get Test Details

```bash
TEST_ID="your-test-id"
curl http://localhost:3000/api/tests/$TEST_ID | jq '.'
```

#### Clear Completed Tests (Manual)

**Note**: Currently tests remain in memory. For production, implement cleanup:

```javascript
// Add to server/server.js
function cleanupOldTests() {
  const cutoff = Date.now() - (24 * 60 * 60 * 1000); // 24 hours
  for (const [testId, test] of tests.entries()) {
    if (test.status === 'completed' && new Date(test.completedAt) < cutoff) {
      tests.delete(testId);
      results.delete(testId);
    }
  }
}

setInterval(cleanupOldTests, 60 * 60 * 1000); // Every hour
```

### Configuration Updates

#### Update Environment Variables

```bash
# Edit configuration
sudo nano /opt/chrome-bridge/server/.env

# Example changes:
PORT=3001
LOG_LEVEL=debug

# Restart to apply
sudo systemctl restart chrome-bridge.service

# Verify
curl http://localhost:3001/api/health
```

#### Update Server Settings

```bash
# Backup current config
cp /opt/chrome-bridge/server/server.js /opt/chrome-bridge/server/server.js.backup

# Make changes
nano /opt/chrome-bridge/server/server.js

# Test configuration
cd /opt/chrome-bridge/server
node -c server.js

# If valid, restart
sudo systemctl restart chrome-bridge.service
```

---

## Troubleshooting

### Service Won't Start

#### Symptom
```bash
systemctl status chrome-bridge.service
# Output: failed (Result: exit-code)
```

#### Diagnosis

```bash
# Check detailed error
journalctl -u chrome-bridge.service -n 50

# Common errors:
# - "EADDRINUSE" - Port already in use
# - "MODULE_NOT_FOUND" - Missing dependencies
# - "EACCES" - Permission denied
# - "ENOENT" - File not found
```

#### Solutions

**Port Already in Use**:
```bash
# Find process using port
sudo lsof -i :3000
sudo lsof -i :8080

# Kill process
sudo kill -9 <PID>

# Or change port in .env
```

**Missing Dependencies**:
```bash
cd /opt/chrome-bridge/server
npm ci --only=production
```

**Permission Issues**:
```bash
# Fix ownership
sudo chown -R chrome-bridge:chrome-bridge /opt/chrome-bridge

# Fix log directory
sudo chown -R chrome-bridge:chrome-bridge /var/log/chrome-bridge
```

### WebSocket Connection Failures

#### Symptom
Extension or client shows "Disconnected" status

#### Diagnosis

```bash
# Test WebSocket connection
wscat -c ws://localhost:8080

# Check server logs
journalctl -u chrome-bridge.service | grep -i "websocket\|error"

# Verify port is listening
netstat -an | grep 8080
```

#### Solutions

**Server Not Listening**:
```bash
# Restart service
sudo systemctl restart chrome-bridge.service
```

**Firewall Blocking**:
```bash
# Check firewall
sudo ufw status

# Allow port
sudo ufw allow 8080/tcp
```

**SSL/TLS Issues** (if using wss://):
```bash
# Verify certificates
openssl s_client -connect localhost:8080

# Check certificate paths in .env
cat /opt/chrome-bridge/server/.env | grep SSL
```

### High Memory Usage

#### Symptom
```bash
ps aux | grep node
# Shows high %MEM (>80%)
```

#### Diagnosis

```bash
# Check Node.js memory
node -e "console.log(process.memoryUsage())"

# Check for memory leaks
# Enable memory profiling (development only)
node --inspect server.js
```

#### Solutions

**Immediate**:
```bash
# Restart service
sudo systemctl restart chrome-bridge.service
```

**Long-term**:
- Implement test cleanup (remove old completed tests)
- Add memory limits to Node.js
- Monitor for memory leaks
- Consider moving to database storage

```javascript
// Add to server startup
node --max-old-space-size=4096 server.js  // 4GB limit
```

### Tests Stuck in "Pending"

#### Symptom
Tests remain in pending status indefinitely

#### Diagnosis

```bash
# List pending tests
curl http://localhost:3000/api/tests | jq '.tests[] | select(.status=="pending") | {testId, timestamp, description}'

# Check test age
curl http://localhost:3000/api/tests | jq '.tests[] | select(.status=="pending") | .timestamp'
```

#### Solutions

**Extension Disconnected**:
```bash
# Verify extension connection
curl http://localhost:3000/api/health | jq '.connections.extension'

# Reconnect extension
# Open chrome://extensions/ → Reload extension
```

**Test Timeout**:
- Default timeout is 300 seconds (5 minutes)
- Check if test actions are valid
- Verify target URL is accessible

**Manual Cleanup**:
```javascript
// Future feature: Add timeout mechanism
// Tests older than 15 minutes automatically marked as timed out
```

### Connection Drops

#### Symptom
Frequent disconnections from clients

#### Diagnosis

```bash
# Check connection duration
netstat -an | grep 8080

# Review connection logs
journalctl -u chrome-bridge.service | grep -i "disconnect\|close"
```

#### Causes and Solutions

**Network Issues**:
- Check network stability
- Verify no proxy/firewall interference

**Server Overload**:
- Check CPU/memory usage
- Consider horizontal scaling

**WebSocket Timeout**:
```javascript
// Add keepalive to server
wss.on('connection', (ws) => {
  const interval = setInterval(() => {
    if (ws.readyState === WebSocket.OPEN) {
      ws.ping();
    }
  }, 30000); // Every 30 seconds

  ws.on('close', () => clearInterval(interval));
});
```

---

## Performance Tuning

### Node.js Optimization

#### Memory Settings

```bash
# Increase heap size
node --max-old-space-size=4096 server.js

# Optimize garbage collection
node --expose-gc --optimize-for-size server.js
```

#### Cluster Mode (Multi-core)

```javascript
// server/cluster.js
const cluster = require('cluster');
const os = require('os');

if (cluster.isMaster) {
  const numCPUs = os.cpus().length;

  for (let i = 0; i < numCPUs; i++) {
    cluster.fork();
  }

  cluster.on('exit', (worker) => {
    console.log(`Worker ${worker.process.pid} died`);
    cluster.fork();
  });
} else {
  require('./server.js');
}
```

### Database Optimization (Future)

When implementing persistent storage:

**PostgreSQL**:
- Index test_id, status, timestamp
- Partition by date
- Regular VACUUM operations

**MongoDB**:
- Index queries on testId, status
- TTL index for automatic cleanup
- Replica sets for redundancy

### WebSocket Optimization

```javascript
// Compression
const wss = new WebSocket.Server({
  server,
  perMessageDeflate: {
    zlibDeflateOptions: {
      chunkSize: 1024,
      memLevel: 7,
      level: 3
    },
    zlibInflateOptions: {
      chunkSize: 10 * 1024
    },
    threshold: 1024
  }
});

// Connection pooling
const maxConnections = 100;
let connectionCount = 0;

wss.on('connection', (ws) => {
  if (connectionCount >= maxConnections) {
    ws.close(1008, 'Server at capacity');
    return;
  }

  connectionCount++;
  ws.on('close', () => connectionCount--);
});
```

### Caching Strategy

```javascript
// Cache test results
const NodeCache = require('node-cache');
const cache = new NodeCache({ stdTTL: 3600 }); // 1 hour

app.get('/api/tests/:testId', (req, res) => {
  const cached = cache.get(req.params.testId);
  if (cached) return res.json(cached);

  // Fetch from storage
  const test = tests.get(req.params.testId);
  cache.set(req.params.testId, test);
  res.json(test);
});
```

---

## Capacity Planning

### Current Limits

**Default Configuration**:
- Concurrent tests: Unlimited (recommend max 20)
- WebSocket connections: Unlimited (recommend max 100)
- Memory usage: ~100MB baseline + 10MB per active test
- CPU usage: < 10% idle, 30-50% under load

### Scaling Thresholds

| Metric | Warning | Critical | Action |
|--------|---------|----------|--------|
| Active Tests | > 15 | > 20 | Queue or reject new tests |
| Memory Usage | > 85% | > 95% | Restart service |
| CPU Usage | > 70% | > 90% | Scale horizontally |
| WebSocket Connections | > 80 | > 100 | Rate limit |

### Horizontal Scaling

For high-load scenarios, deploy multiple instances:

```
          ┌─────────────────┐
          │   Load Balancer │
          │   (HAProxy)     │
          └────────┬────────┘
                   │
        ┌──────────┼──────────┐
        │          │          │
        ▼          ▼          ▼
   ┌────────┐ ┌────────┐ ┌────────┐
   │Bridge 1│ │Bridge 2│ │Bridge 3│
   │:3000   │ │:3001   │ │:3002   │
   └────────┘ └────────┘ └────────┘
```

**HAProxy Configuration**:
```
backend chrome_bridge
  balance roundrobin
  server bridge1 127.0.0.1:3000 check
  server bridge2 127.0.0.1:3001 check
  server bridge3 127.0.0.1:3002 check
```

### Capacity Estimation

**Per Instance**:
- Handles 10-20 concurrent tests
- Supports 50-100 WebSocket connections
- Requires 2GB RAM minimum
- Needs 2 CPU cores

**Example Scenarios**:
- 50 tests/hour: 1 instance
- 200 tests/hour: 2-3 instances
- 1000 tests/hour: 10+ instances + load balancer

---

## Incident Response

### Severity Levels

| Level | Description | Response Time | Escalation |
|-------|-------------|---------------|------------|
| P1 - Critical | Service down, all users affected | 15 minutes | Immediate |
| P2 - High | Major feature unavailable | 1 hour | Within 30 min |
| P3 - Medium | Minor issue, workaround available | 4 hours | Next business day |
| P4 - Low | Cosmetic or enhancement | 1 week | Not required |

### Incident Response Procedure

#### 1. Detection

**Automated**:
- Monitoring alerts
- Health check failures
- User reports

**Manual**:
- Log review
- Performance degradation

#### 2. Initial Response (5 minutes)

```bash
# Quick assessment
systemctl status chrome-bridge.service
curl http://localhost:3000/api/health
journalctl -u chrome-bridge.service -n 50

# Document findings
echo "$(date): Incident detected - <description>" >> /var/log/incidents.log
```

#### 3. Diagnosis (15 minutes)

- Review logs for errors
- Check resource usage
- Test connectivity
- Identify root cause

#### 4. Mitigation (30 minutes)

**Immediate Actions**:
```bash
# Service restart
sudo systemctl restart chrome-bridge.service

# Clear stuck connections
sudo pkill -HUP -f "node.*server.js"

# Free resources
# Clear old logs, restart server, etc.
```

#### 5. Resolution

- Apply permanent fix
- Test thoroughly
- Update documentation
- Inform users

#### 6. Post-Incident Review

Document in incident report:
- Timeline of events
- Root cause analysis
- Actions taken
- Preventive measures
- Lessons learned

**Template**:
```markdown
# Incident Report - YYYY-MM-DD

## Summary
Brief description of incident

## Timeline
- HH:MM - Incident detected
- HH:MM - Investigation started
- HH:MM - Root cause identified
- HH:MM - Fix applied
- HH:MM - Service restored

## Root Cause
Detailed explanation

## Resolution
Steps taken to resolve

## Prevention
Measures to prevent recurrence

## Action Items
- [ ] Item 1
- [ ] Item 2
```

---

## Maintenance Procedures

### Scheduled Maintenance

#### Weekly Maintenance (30 minutes)

**Sunday 02:00 AM**

```bash
#!/bin/bash
# /usr/local/bin/weekly-maintenance.sh

echo "=== Weekly Maintenance - $(date) ===" | tee -a /var/log/maintenance.log

# 1. Update dependencies
cd /opt/chrome-bridge/server
npm audit fix --only=production

# 2. Clear old logs
find /var/log/chrome-bridge -name "*.log.*" -mtime +7 -delete

# 3. Restart service
systemctl restart chrome-bridge.service

# 4. Health check
sleep 10
curl -f http://localhost:3000/api/health || echo "ERROR: Service unhealthy"

# 5. Backup configuration
tar -czf /backup/chrome-bridge-$(date +%Y%m%d).tar.gz /opt/chrome-bridge/server/.env

echo "=== Maintenance Complete ===" | tee -a /var/log/maintenance.log
```

#### Monthly Maintenance (1 hour)

**First Sunday 02:00 AM**

- Review and analyze logs
- Check for available updates
- Security patch application
- Performance analysis
- Capacity review

#### Quarterly Maintenance (2 hours)

- Major version upgrades
- Security audit
- Disaster recovery test
- Documentation review
- Training updates

---

## Best Practices

### DO's

✓ Monitor service health regularly
✓ Review logs daily
✓ Keep documentation updated
✓ Test backups regularly
✓ Maintain change log
✓ Follow incident response procedures
✓ Apply security patches promptly
✓ Rotate credentials regularly

### DON'Ts

✗ Make configuration changes without backup
✗ Ignore warning alerts
✗ Skip scheduled maintenance
✗ Delete logs without archiving
✗ Bypass monitoring
✗ Make changes in production without testing
✗ Share credentials insecurely

---

## Emergency Contacts

```
Primary On-Call: [Name] - [Phone]
Secondary On-Call: [Name] - [Phone]
Team Lead: [Name] - [Email]
Emergency Escalation: [Name] - [Phone]

Vendor Support:
- Node.js: community support
- Chrome: chromium-discuss@
- Hosting: [Provider support contact]
```

---

## Useful Commands Reference

```bash
# Service Management
sudo systemctl start/stop/restart/status chrome-bridge.service

# Health Check
curl http://localhost:3000/api/health

# View Logs
journalctl -u chrome-bridge.service -f

# Resource Usage
ps aux | grep "node.*server.js"
netstat -an | grep -E '3000|8080'

# Test Management
curl http://localhost:3000/api/tests | jq '.tests'

# WebSocket Test
wscat -c ws://localhost:8080

# Find Process
lsof -i :3000
pgrep -f "node.*server.js"

# Backup
tar -czf backup-$(date +%Y%m%d).tar.gz /opt/chrome-bridge
```

---

**Document Version**: 1.0.0
**Last Updated**: 2025-10-10
**Next Review**: 2025-11-10
