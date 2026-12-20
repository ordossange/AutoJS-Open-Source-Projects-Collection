// apps/backend/src/common/utils/mask-pii.ts
// PII masking utilities for secure logging

/**
 * Mask phone number for logging
 * Example: 233244123456 -> 233****3456
 */
export function maskPhone(phone: string | null | undefined): string {
  if (!phone) return '***';

  const cleaned = phone.replace(/[\s-]/g, '');

  if (cleaned.length < 6) return '***';

  // Show first 3 and last 4 digits
  return cleaned.slice(0, 3) + '****' + cleaned.slice(-4);
}

/**
 * Mask email for logging
 * Example: user@example.com -> u***r@example.com
 */
export function maskEmail(email: string | null | undefined): string {
  if (!email) return '***';

  const [local, domain] = email.split('@');

  if (!local || !domain) return '***';

  if (local.length <= 2) {
    return '*'.repeat(local.length) + '@' + domain;
  }

  return local[0] + '***' + local[local.length - 1] + '@' + domain;
}

/**
 * Mask account number for logging
 * Example: 1234567890 -> ****7890
 */
export function maskAccountNumber(
  accountNumber: string | null | undefined,
): string {
  if (!accountNumber) return '***';

  if (accountNumber.length <= 4) return '***';

  return '****' + accountNumber.slice(-4);
}

/**
 * Mask sensitive object fields for logging
 */
export function maskSensitiveFields<T extends Record<string, any>>(
  obj: T,
  sensitiveFields: string[] = ['password', 'apiKey', 'secret', 'token'],
): T {
  const masked = { ...obj };

  for (const key of Object.keys(masked)) {
    if (sensitiveFields.includes(key)) {
      (masked as any)[key] = '***REDACTED***';
    }
  }

  return masked;
}

/**
 * Redact sensitive data from webhook payload for logging
 */
export function maskWebhookPayload(payload: any): any {
  if (!payload || typeof payload !== 'object') return payload;

  const masked = { ...payload };

  // Common sensitive fields in webhook payloads
  const sensitiveFields = [
    'phone',
    'phoneNumber',
    'msisdn',
    'accountNumber',
    'cardNumber',
    'cvv',
    'pin',
    'otp',
    'password',
    'apiKey',
    'secret',
  ];

  for (const key of Object.keys(masked)) {
    const lowerKey = key.toLowerCase();

    if (
      sensitiveFields.some((field) => lowerKey.includes(field.toLowerCase()))
    ) {
      if (lowerKey.includes('phone') || lowerKey.includes('msisdn')) {
        masked[key] = maskPhone(masked[key]);
      } else {
        masked[key] = '***REDACTED***';
      }
    }

    // Recursively mask nested objects
    if (masked[key] && typeof masked[key] === 'object') {
      masked[key] = maskWebhookPayload(masked[key]);
    }
  }

  return masked;
}
