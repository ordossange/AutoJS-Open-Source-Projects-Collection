// apps/backend/src/common/utils/device-fingerprint.util.ts
import * as crypto from 'crypto';

export interface DeviceInfo {
  userAgent: string;
  acceptLanguage?: string;
  acceptEncoding?: string;
  ip: string;
  screenResolution?: string;
  timezone?: string;
}

// FIX: Generate server-side salt on first boot (or load from env)
// This MUST be 64 hex characters and stored in .env
function getFingerprintSalt(): string {
  const salt = process.env.FINGERPRINT_SALT;

  if (!salt || salt.length < 64) {
    // In production, this should throw an error
    if (process.env.NODE_ENV === 'production') {
      throw new Error(
        'FATAL: FINGERPRINT_SALT must be 64+ hex characters in production. ' +
          "Generate with: node -e \"console.log(require('crypto').randomBytes(32).toString('hex'))\"",
      );
    }

    // Development: Use a consistent salt (still secure for dev)
    console.warn('⚠️  FINGERPRINT_SALT not set, using development default');
    return '0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef';
  }

  return salt;
}

const FINGERPRINT_SALT = getFingerprintSalt();

/**
 * Generate secure device fingerprint using HMAC-SHA256
 *
 * Security features:
 * - HMAC prevents rainbow table attacks
 * - Server-side salt (never exposed to client)
 * - Time-bound (daily rotation prevents replay attacks)
 * - Constant-time comparison safe
 *
 * @param deviceInfo Device characteristics from client
 * @returns 64-character hex fingerprint
 */
export function generateDeviceFingerprint(deviceInfo: DeviceInfo): string {
  // Get current day timestamp (rotates daily at midnight UTC)
  const dayTimestamp = Math.floor(Date.now() / (1000 * 60 * 60 * 24));

  // Combine all device characteristics
  // Order matters - changing order changes fingerprint
  const components = [
    FINGERPRINT_SALT, // Server-side secret
    deviceInfo.userAgent, // Browser/app identifier
    deviceInfo.acceptLanguage || '', // User language preference
    deviceInfo.acceptEncoding || '', // Supported encodings
    deviceInfo.ip, // IP address (changes with network)
    deviceInfo.screenResolution || '', // Screen size
    deviceInfo.timezone || '', // Timezone offset
    dayTimestamp.toString(), // Daily rotation
  ].join('|');

  // Use HMAC-SHA256 with server-side salt
  const hmac = crypto.createHmac('sha256', FINGERPRINT_SALT);
  hmac.update(components);

  return hmac.digest('hex'); // Returns 64-character hex string
}

/**
 * Verify device fingerprint matches expected value
 *
 * Uses constant-time comparison to prevent timing attacks
 *
 * @param fingerprint Fingerprint from client (via header/token)
 * @param deviceInfo Current device characteristics
 * @returns true if fingerprint is valid
 */
export function verifyDeviceFingerprint(
  fingerprint: string,
  deviceInfo: DeviceInfo,
): boolean {
  // Validate fingerprint format (must be 64 hex chars)
  if (!/^[0-9a-f]{64}$/i.test(fingerprint)) {
    return false;
  }

  try {
    const expectedFingerprint = generateDeviceFingerprint(deviceInfo);

    // Constant-time comparison (prevents timing attacks)
    return crypto.timingSafeEqual(
      Buffer.from(fingerprint, 'hex'),
      Buffer.from(expectedFingerprint, 'hex'),
    );
  } catch (error) {
    // timingSafeEqual throws if lengths differ
    return false;
  }
}

/**
 * Parse user agent string to extract device type, OS, browser
 *
 * @param userAgent Raw user agent string
 * @returns Parsed device information
 */
export function parseUserAgent(userAgent: string) {
  const isMobile = /mobile|android|iphone|ipad/i.test(userAgent);
  const isTablet = /ipad|tablet/i.test(userAgent);
  const isDesktop = !isMobile && !isTablet;

  const osMatch = userAgent.match(/(Windows|Mac OS|Linux|Android|iOS)/i);
  const browserMatch = userAgent.match(/(Chrome|Firefox|Safari|Edge|Opera)/i);

  // Extract versions
  let osVersion: string | undefined;
  let browserVersion: string | undefined;

  if (osMatch) {
    const versionMatch = userAgent.match(
      new RegExp(`${osMatch[1]}[/ ]([\\d.]+)`, 'i'),
    );
    osVersion = versionMatch ? versionMatch[1] : undefined;
  }

  if (browserMatch) {
    const versionMatch = userAgent.match(
      new RegExp(`${browserMatch[1]}[/ ]([\\d.]+)`, 'i'),
    );
    browserVersion = versionMatch ? versionMatch[1] : undefined;
  }

  return {
    deviceType: isMobile ? 'mobile' : isTablet ? 'tablet' : 'desktop',
    osName: osMatch ? osMatch[1] : 'Unknown',
    osVersion,
    browserName: browserMatch ? browserMatch[1] : 'Unknown',
    browserVersion,
    isMobile,
    isTablet,
    isDesktop,
  };
}

/**
 * Calculate risk score for device based on characteristics
 *
 * @param deviceInfo Device information
 * @param userAgent Parsed user agent
 * @returns Risk score (0-100, higher = riskier)
 */
export function calculateDeviceRiskScore(
  deviceInfo: DeviceInfo,
  userAgent: ReturnType<typeof parseUserAgent>,
): number {
  let riskScore = 0;

  // Headless browser detection (high risk)
  if (/headless|phantom|selenium|puppeteer/i.test(deviceInfo.userAgent)) {
    riskScore += 50;
  }

  // Missing common headers (medium risk)
  if (!deviceInfo.acceptLanguage) riskScore += 10;
  if (!deviceInfo.acceptEncoding) riskScore += 10;

  // Suspicious IP patterns (example - expand with real patterns)
  if (deviceInfo.ip.startsWith('10.') || deviceInfo.ip.startsWith('127.')) {
    riskScore += 15; // Local/private IP
  }

  // Uncommon OS/Browser combinations (low risk)
  if (userAgent.osName === 'Unknown' || userAgent.browserName === 'Unknown') {
    riskScore += 5;
  }

  // Outdated browser (low risk, but worth noting)
  if (userAgent.browserVersion) {
    const majorVersion = parseInt(userAgent.browserVersion.split('.')[0], 10);
    if (
      (userAgent.browserName === 'Chrome' && majorVersion < 100) ||
      (userAgent.browserName === 'Firefox' && majorVersion < 100)
    ) {
      riskScore += 5;
    }
  }

  return Math.min(riskScore, 100); // Cap at 100
}

/**
 * Generate fingerprint salt (run once, save to .env)
 *
 * This is a utility function for initial setup
 * DO NOT call this in production code
 */
export function generateFingerprintSalt(): string {
  return crypto.randomBytes(32).toString('hex');
}

/**
 * Middleware helper to extract device info from Express request
 *
 * @param req Express request object
 * @returns DeviceInfo object
 */
export function extractDeviceInfo(req: any): DeviceInfo {
  return {
    userAgent: req.get('user-agent') || 'Unknown',
    acceptLanguage: req.get('accept-language'),
    acceptEncoding: req.get('accept-encoding'),
    ip: req.ip || req.connection.remoteAddress || 'Unknown',
    // Client should send these in custom headers
    screenResolution: req.get('x-screen-resolution'),
    timezone: req.get('x-timezone'),
  };
}

/**
 * Check if device fingerprint needs rotation (after 24h)
 *
 * @param lastGenerated When fingerprint was last generated
 * @returns true if fingerprint should be regenerated
 */
export function shouldRotateFingerprint(lastGenerated: Date): boolean {
  const hoursSinceGeneration =
    (Date.now() - lastGenerated.getTime()) / (1000 * 60 * 60);
  return hoursSinceGeneration >= 24;
}
