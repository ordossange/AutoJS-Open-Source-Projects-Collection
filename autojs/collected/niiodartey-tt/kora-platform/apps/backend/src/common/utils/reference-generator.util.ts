import * as crypto from 'crypto';

export class ReferenceGenerator {
  static transaction(): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = crypto.randomBytes(4).toString('hex').toUpperCase();
    return `TXN${timestamp}${random}`;
  }

  static escrow(): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = crypto.randomBytes(3).toString('hex').toUpperCase();
    return `ESC${timestamp}${random}`;
  }

  static dispute(): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = crypto.randomBytes(3).toString('hex').toUpperCase();
    return `DIS${timestamp}${random}`;
  }

  static payment(): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = crypto.randomBytes(4).toString('hex').toUpperCase();
    return `PAY${timestamp}${random}`;
  }
}
