# Security Incident Response Playbook

**System**: Claude Code Chrome Bridge
**Version**: 1.0
**Date**: 2025-10-10
**Classification**: CONFIDENTIAL

---

## 1. Overview

This playbook provides step-by-step procedures for responding to security incidents affecting the Chrome-Bridge system. All personnel with system access should be familiar with these procedures.

### Scope

This playbook covers:
- Unauthorized access attempts
- Data breaches
- Denial of Service attacks
- Malware/compromise detection
- Configuration breaches
- Extension compromise

### Objectives

1. **Contain**: Prevent further damage or data loss
2. **Investigate**: Determine scope and root cause
3. **Eradicate**: Remove threat and vulnerabilities
4. **Recover**: Restore normal operations
5. **Learn**: Improve security posture

---

## 2. Incident Severity Classification

### P0 - Critical (Response: Immediate)

**Indicators**:
- Active data breach confirmed
- System fully compromised
- Critical vulnerability actively exploited
- Widespread service outage
- Credentials stolen/leaked

**Response Time**: Immediate (within 15 minutes)
**Escalation**: All hands on deck + Management notification

---

### P1 - High (Response: 1 hour)

**Indicators**:
- Suspicious activity detected
- Possible exploitation attempt
- Security control bypass
- Partial service disruption
- Sensitive data potentially exposed

**Response Time**: Within 1 hour
**Escalation**: Security team + On-call engineer

---

### P2 - Medium (Response: 4 hours)

**Indicators**:
- Anomalous behavior detected
- Policy violations
- Failed intrusion attempts
- Resource usage anomalies
- Configuration drift

**Response Time**: Within 4 hours
**Escalation**: Security team

---

### P3 - Low (Response: 24 hours)

**Indicators**:
- Minor policy violations
- Informational security events
- False positive alerts
- User errors

**Response Time**: Within 24 hours
**Escalation**: Individual responder

---

## 3. Incident Response Team

### Roles and Responsibilities

**Incident Commander (IC)**
- Overall incident coordination
- Decision-making authority
- Communication with stakeholders
- Resource allocation

**Security Analyst**
- Evidence collection
- Log analysis
- Threat assessment
- Attack vector identification

**System Administrator**
- System access control
- Configuration changes
- Service management
- Backup/restoration

**Communications Lead**
- Stakeholder notifications
- Status updates
- External communications
- Documentation

---

## 4. Incident Response Phases

## Phase 1: DETECTION & IDENTIFICATION

### 4.1 Alert Triage

**Step 1: Receive Alert**
```
Alert received from:
□ Monitoring system
□ User report
□ Security scan
□ Manual detection

Alert details:
- Timestamp: _________________
- Source: _____________________
- Severity: ___________________
- Description: ________________
```

**Step 2: Initial Assessment**
```bash
# Check system status
curl http://localhost:3000/api/health

# Review recent logs
tail -n 100 logs/security-$(date +%Y-%m-%d).log

# Check active connections
netstat -an | grep :3000

# Review authentication logs
grep "auth_failure" logs/security-*.log | tail -n 50
```

**Step 3: Severity Classification**
- Determine incident severity (P0-P3)
- Assign Incident Commander
- Initiate response procedures

---

## Phase 2: CONTAINMENT

### 4.2 Immediate Containment (P0/P1)

**CRITICAL: If Active Breach Detected**

```bash
# STEP 1: Disconnect from network (nuclear option)
# sudo systemctl stop networking  # Use only if absolutely necessary

# STEP 2: Block all WebSocket connections
# Add to server code:
wss.clients.forEach((client) => {
  client.close(1001, 'Security incident - service temporarily unavailable');
});

# STEP 3: Stop bridge server
sudo systemctl stop bridge-server
# OR
pm2 stop bridge-server

# STEP 4: Block suspicious IPs in firewall
sudo ufw deny from <MALICIOUS_IP>

# STEP 5: Revoke all authentication tokens
# Update .env file with new tokens
CLAUDE_CODE_TOKEN=<NEW_TOKEN>
EXTENSION_TOKEN=<NEW_TOKEN>
WEB_UI_TOKEN=<NEW_TOKEN>
```

**Quick Containment Checklist**:
```
□ Suspicious connections terminated
□ Malicious IPs blocked
□ Authentication tokens revoked
□ Service stopped/isolated
□ Evidence preserved
□ Incident team notified
```

---

### 4.3 Long-term Containment (All Severities)

**Network Isolation**
```bash
# Isolate server to localhost only
sudo ufw delete allow 3000/tcp
sudo ufw delete allow 8080/tcp
sudo ufw allow from 127.0.0.1 to any port 3000
sudo ufw allow from 127.0.0.1 to any port 8080
```

**Access Restriction**
```javascript
// Add to server code - IP whitelist
const ALLOWED_IPS = [
  '127.0.0.1',
  '::1',
  // Add trusted IPs only
];

wss.on('connection', (ws, req) => {
  const ip = req.socket.remoteAddress;
  if (!ALLOWED_IPS.includes(ip)) {
    ws.close(1008, 'Unauthorized IP');
    logSecurityEvent('unauthorized_ip_blocked', { ip });
    return;
  }
  // ... continue
});
```

**Data Protection**
```bash
# Encrypt sensitive test data
node scripts/encrypt-test-data.js

# Backup current state before remediation
tar -czf backup-$(date +%Y%m%d-%H%M%S).tar.gz \
  logs/ \
  server/ \
  .env
```

---

## Phase 3: INVESTIGATION

### 4.4 Evidence Collection

**Preserve Logs** (DO THIS FIRST)
```bash
# Create incident evidence directory
mkdir -p /evidence/incident-$(date +%Y%m%d-%H%M%S)
cd /evidence/incident-$(date +%Y%m%d-%H%M%S)

# Copy all logs
cp -r /path/to/bridge/logs ./logs

# System logs
journalctl -u bridge-server > systemd.log
dmesg > dmesg.log

# Network connections at time of incident
netstat -an > netstat.log
ss -tulpn > sockets.log

# Process list
ps aux > processes.log

# File integrity
find /path/to/bridge -type f -exec md5sum {} \; > checksums.txt
```

**Network Analysis**
```bash
# Review WebSocket connections from logs
grep "ws_connected" logs/security-*.log > ws-connections.txt
grep "ws_disconnected" logs/security-*.log >> ws-connections.txt

# Failed authentication attempts
grep "auth_failure" logs/security-*.log > auth-failures.txt

# Rate limiting events
grep "rate_limit_exceeded" logs/security-*.log > rate-limits.txt

# SSRF attempts
grep "ssrf_blocked" logs/security-*.log > ssrf-attempts.txt
```

**Attack Timeline Construction**
```bash
# Extract timeline from logs (adjust dates as needed)
grep "2025-10-10" logs/security-*.log | sort > timeline.log

# Analyze timeline for attack patterns
cat timeline.log | \
  jq -r '[.timestamp, .event, .ip, .clientType] | @csv' \
  > timeline.csv
```

---

### 4.5 Root Cause Analysis

**Investigation Questions**:

1. **How did the attacker gain access?**
   - Review authentication logs
   - Check for credential leaks
   - Analyze network traffic logs

2. **What was the attack vector?**
   - SSRF attempts?
   - XSS injection?
   - Extension compromise?
   - Stolen tokens?

3. **What data was accessed/exfiltrated?**
   - Review test execution logs
   - Check result access logs
   - Analyze network traffic for data exfiltration patterns

4. **What was the attacker's goal?**
   - Data theft?
   - Service disruption?
   - Reconnaissance?
   - Lateral movement?

5. **Was the attack automated or manual?**
   - Analyze timing patterns
   - Check for bot signatures
   - Review User-Agent headers

**Analysis Commands**:
```bash
# Find unique IPs in logs
grep -h "ip" logs/security-*.log | \
  jq -r '.ip' | sort | uniq -c | sort -rn

# Timeline of events from specific IP
grep "192.168.1.100" logs/security-*.log | sort

# Failed authentication attempts by IP
grep "auth_failure" logs/security-*.log | \
  jq -r '.ip' | sort | uniq -c | sort -rn

# Suspicious URLs accessed
grep "test_created" logs/security-*.log | \
  jq -r '.url' | grep -E "(localhost|127\.0\.0\.1|metadata|169\.254)"
```

---

## Phase 4: ERADICATION

### 4.6 Threat Removal

**Malware/Compromise**
```bash
# Check for modified files
find /path/to/bridge -type f -newer /backup/reference -ls

# Restore from clean backup
rsync -av /backup/clean-version/ /path/to/bridge/

# Reinstall dependencies
cd /path/to/bridge/server
rm -rf node_modules package-lock.json
npm install
```

**Vulnerability Patching**
```bash
# Update dependencies
npm audit fix
npm audit fix --force  # If necessary

# Apply security patches
git pull origin security-patches

# Rebuild application
npm run build
```

**Credential Rotation**
```bash
# Generate new authentication tokens
NEW_CLAUDE_TOKEN=$(openssl rand -hex 32)
NEW_EXT_TOKEN=$(openssl rand -hex 32)
NEW_UI_TOKEN=$(openssl rand -hex 32)

# Update .env file
cat > .env << EOF
CLAUDE_CODE_TOKEN=$NEW_CLAUDE_TOKEN
EXTENSION_TOKEN=$NEW_EXT_TOKEN
WEB_UI_TOKEN=$NEW_UI_TOKEN
EOF

# Restart service with new tokens
pm2 restart bridge-server --update-env
```

**Configuration Hardening**
```bash
# Apply security hardening
./scripts/security-hardening.sh

# Enable all security features
export TLS_ENABLED=true
export RATE_LIMIT_ENABLED=true
export AUTH_REQUIRED=true

# Verify configuration
npm run security-check
```

---

## Phase 5: RECOVERY

### 4.7 Service Restoration

**Pre-Recovery Checklist**:
```
□ Threat confirmed eradicated
□ Vulnerabilities patched
□ Credentials rotated
□ Security controls validated
□ Monitoring enhanced
□ Backup verified
□ Team ready for monitoring
```

**Recovery Procedure**:
```bash
# Step 1: Verify system integrity
npm run test
npm run security-check

# Step 2: Start service in safe mode (localhost only)
export SAFE_MODE=true
pm2 start server.js --name bridge-server

# Step 3: Monitor for 15 minutes
watch -n 10 'tail -n 20 logs/security-$(date +%Y-%m-%d).log'

# Step 4: Run health checks
curl http://localhost:3000/api/health

# Step 5: Gradually restore access
# Remove localhost-only restriction
sudo ufw allow 3000/tcp
sudo ufw allow 8080/tcp

# Step 6: Notify users service is restored
echo "Service restored at $(date)" >> RECOVERY_LOG.txt
```

**Post-Recovery Monitoring** (48 hours intensive):
```bash
# Monitor authentication failures
watch -n 60 'grep auth_failure logs/security-*.log | tail -n 10'

# Monitor rate limit hits
watch -n 60 'grep rate_limit_exceeded logs/security-*.log | tail -n 10'

# Monitor resource usage
watch -n 30 'systemctl status bridge-server'

# Alert on suspicious activity
./scripts/monitor-suspicious-activity.sh
```

---

## Phase 6: POST-INCIDENT REVIEW

### 4.8 Lessons Learned

**Post-Incident Report Template**:

```markdown
# Security Incident Report

## Incident Details
- **Incident ID**: INC-YYYYMMDD-NNN
- **Date/Time**: YYYY-MM-DD HH:MM:SS UTC
- **Severity**: P0 / P1 / P2 / P3
- **Duration**: X hours
- **Status**: Resolved / Ongoing / Monitoring

## Executive Summary
[Brief description of incident, impact, and resolution]

## Timeline
| Time (UTC) | Event | Action Taken |
|------------|-------|--------------|
| HH:MM | Alert received | |
| HH:MM | Investigation started | |
| HH:MM | Threat confirmed | |
| HH:MM | Containment initiated | |
| HH:MM | Service restored | |

## Root Cause
[Detailed analysis of how incident occurred]

## Impact Assessment
- **Systems Affected**: [List]
- **Data Compromised**: [Yes/No/Unknown]
- **Service Downtime**: [Duration]
- **Users Affected**: [Count]
- **Financial Impact**: [Estimate]

## Response Evaluation
### What Went Well
- [Success point 1]
- [Success point 2]

### What Could Be Improved
- [Improvement area 1]
- [Improvement area 2]

## Remediation Actions
| Action | Owner | Due Date | Status |
|--------|-------|----------|--------|
| [Action 1] | [Name] | YYYY-MM-DD | [ ] |
| [Action 2] | [Name] | YYYY-MM-DD | [ ] |

## Recommendations
1. [Recommendation 1]
2. [Recommendation 2]

## Attachments
- Evidence archive: /evidence/incident-YYYYMMDD-HHMMSS.tar.gz
- Log files: [Paths]
- Network captures: [Files]
```

---

## 5. Incident-Specific Playbooks

### 5.1 Unauthorized Access Attempt

**Detection Indicators**:
- Multiple failed authentication attempts
- Authentication from unexpected IP
- Token brute force attempts

**Response Steps**:
```bash
# 1. Identify source IP
grep "auth_failure" logs/security-*.log | jq -r '.ip' | sort | uniq -c

# 2. Block IP immediately
sudo ufw deny from <IP_ADDRESS>

# 3. Revoke potentially compromised tokens
# Generate and update new tokens in .env

# 4. Review all recent access from that IP
grep "<IP_ADDRESS>" logs/*.log

# 5. Check for successful authentications
grep "auth_success.*<IP_ADDRESS>" logs/security-*.log
```

---

### 5.2 Data Breach

**Detection Indicators**:
- Unauthorized test result access
- Large data transfers
- Suspicious result queries

**Response Steps**:
```bash
# 1. IMMEDIATELY stop service
pm2 stop bridge-server

# 2. Identify compromised data
grep "test_results" logs/security-*.log | \
  jq -r 'select(.ip == "<ATTACKER_IP>")'

# 3. Encrypt all test data
node scripts/encrypt-all-data.js

# 4. Notify affected parties
# Follow breach notification procedures

# 5. Generate incident report
./scripts/generate-breach-report.sh
```

---

### 5.3 Denial of Service Attack

**Detection Indicators**:
- High connection rate from single IP
- Resource exhaustion
- Service unresponsive

**Response Steps**:
```bash
# 1. Identify attack source
netstat -an | grep :3000 | awk '{print $5}' | cut -d: -f1 | sort | uniq -c | sort -rn

# 2. Block attacking IPs
for ip in $(cat attacking-ips.txt); do
  sudo ufw deny from $ip
done

# 3. Enable aggressive rate limiting
export RATE_LIMIT_MAX_REQUESTS=10
export RATE_LIMIT_WINDOW_MS=60000

# 4. Restart service with new limits
pm2 restart bridge-server --update-env

# 5. Monitor for continued attack
watch -n 10 'netstat -an | grep :3000 | wc -l'
```

---

### 5.4 Chrome Extension Compromise

**Detection Indicators**:
- Unexpected extension behavior
- Suspicious test execution requests
- Extension making unauthorized API calls

**Response Steps**:
```bash
# 1. Revoke extension authentication token
# Update EXTENSION_TOKEN in .env

# 2. Identify compromised extension instances
grep "extension.*suspicious" logs/security-*.log

# 3. Block extension connections temporarily
# Add to server code:
if (clientType === 'extension') {
  ws.close(1008, 'Extension temporarily disabled for security');
}

# 4. Investigate extension package
unzip chrome-extension.zip -d /tmp/extension-inspect
grep -r "eval\|Function\|setTimeout" /tmp/extension-inspect

# 5. Release patched extension version
```

---

## 6. Communication Templates

### 6.1 Internal Notification

```
Subject: [P0 SECURITY INCIDENT] Chrome-Bridge - Unauthorized Access

Team,

A P0 security incident has been detected on the Chrome-Bridge system.

INCIDENT DETAILS:
- Severity: P0 (Critical)
- Detection Time: 2025-10-10 14:30 UTC
- Current Status: Containment in progress
- Incident Commander: [Name]

IMMEDIATE ACTIONS:
- Bridge server has been isolated
- All authentication tokens revoked
- Investigation underway

EXPECTED IMPACT:
- Service temporarily unavailable
- Expected restoration: Within 2 hours

Please stand by for updates every 30 minutes.

War room: #incident-response-chrome-bridge

[Incident Commander Name]
```

---

### 6.2 Status Update

```
Subject: [UPDATE] Chrome-Bridge Security Incident

Status Update #X - 2025-10-10 15:00 UTC

CURRENT STATUS: [Containment/Investigation/Recovery]

PROGRESS:
- [Completed action 1]
- [Completed action 2]
- [In progress action 3]

NEXT STEPS:
- [Planned action 1]
- [Planned action 2]

ESTIMATED RESOLUTION: [Time]

Next update in 30 minutes or sooner if significant developments.

[Incident Commander Name]
```

---

### 6.3 Resolution Notification

```
Subject: [RESOLVED] Chrome-Bridge Security Incident

Team,

The Chrome-Bridge security incident has been resolved.

INCIDENT SUMMARY:
- Duration: X hours
- Root Cause: [Brief description]
- Impact: [Description]

REMEDIATION ACTIONS TAKEN:
- [Action 1]
- [Action 2]
- [Action 3]

SERVICE STATUS:
- Service fully restored
- Enhanced monitoring active
- All security controls verified

FOLLOW-UP:
- Post-incident review scheduled for [Date/Time]
- Additional hardening measures to be implemented

Thank you all for your quick response.

[Incident Commander Name]
```

---

## 7. Contact Information

### Emergency Contacts

**Incident Commander**: [Name] - [Phone] - [Email]
**Security Team Lead**: [Name] - [Phone] - [Email]
**System Administrator**: [Name] - [Phone] - [Email]
**Management**: [Name] - [Phone] - [Email]

### Escalation Path

```
L1: Security Analyst (Initial response)
  ↓ (if P1/P0)
L2: Security Team Lead (Coordination)
  ↓ (if P0 or >2 hours)
L3: Management (Executive decision-making)
```

### External Resources

- **Security Consultant**: [Contact Info]
- **Legal Counsel**: [Contact Info]
- **Law Enforcement**: [Contact Info]
- **Cyber Insurance**: [Policy #] [Contact Info]

---

## 8. Tools and Resources

### Investigation Tools
```bash
# Log analysis
grep, awk, sed, jq

# Network analysis
tcpdump, wireshark, netstat, ss

# Process analysis
ps, lsof, strace

# File integrity
md5sum, sha256sum, diff

# Forensics
volatility, foremost, sleuthkit
```

### Recovery Tools
```bash
# Backup/restore
rsync, tar, pg_dump

# Service management
systemctl, pm2

# Security scanning
npm audit, nmap, nikto

# Certificate management
openssl, certbot
```

---

## 9. Testing and Drills

### Tabletop Exercise Schedule

- **Quarterly**: Full incident response drill
- **Monthly**: Tabletop scenario discussion
- **Weekly**: Tool familiarity check

### Drill Scenarios

1. **Unauthorized Access Drill**
   - Simulate failed auth attempts
   - Practice IP blocking
   - Token rotation drill

2. **Data Breach Simulation**
   - Simulate data exfiltration
   - Practice notification procedures
   - Test encryption processes

3. **DoS Attack Response**
   - Simulate connection flood
   - Test rate limiting
   - Practice service recovery

---

## 10. Continuous Improvement

### Post-Incident Actions

After every incident (regardless of severity):

1. **Document thoroughly** - Complete incident report
2. **Update playbook** - Add new procedures learned
3. **Patch vulnerabilities** - Implement identified fixes
4. **Enhance monitoring** - Add new detection rules
5. **Train team** - Share lessons learned
6. **Test changes** - Verify improvements work

### Metrics to Track

- Mean time to detection (MTTD)
- Mean time to containment (MTTC)
- Mean time to recovery (MTTR)
- False positive rate
- Detection coverage
- Response effectiveness

---

## Appendix A: Quick Reference Commands

```bash
# Stop service immediately
pm2 stop bridge-server
systemctl stop bridge-server

# Block IP
sudo ufw deny from <IP>

# View security logs
tail -f logs/security-$(date +%Y-%m-%d).log

# Generate new token
openssl rand -hex 32

# Check active connections
netstat -an | grep :3000

# Create evidence backup
tar -czf evidence-$(date +%Y%m%d-%H%M%S).tar.gz logs/

# Rotate all tokens
./scripts/rotate-all-tokens.sh

# Run security validation
npm run security-check
```

---

**Document Version**: 1.0
**Last Updated**: 2025-10-10
**Next Review**: Quarterly
**Owner**: Security Team

**Distribution**: CONFIDENTIAL - Authorized Personnel Only
