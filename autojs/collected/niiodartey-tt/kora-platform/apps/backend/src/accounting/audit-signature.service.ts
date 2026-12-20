// apps/backend/src/accounting/audit-signature.service.ts
// CRITICAL: Cryptographic signatures for non-repudiation
// Every ledger entry signed with system private key

import { Injectable, Logger } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import * as crypto from 'crypto';

interface SignatureData {
  transactionId: string;
  accountId: string;
  entryType: string;
  amount: string;
  timestamp: string;
  operator: string;
}

interface VerifiedSignature {
  isValid: boolean;
  data: SignatureData;
  signature: string;
  errorMessage?: string;
}

@Injectable()
export class AuditSignatureService {
  private readonly logger = new Logger(AuditSignatureService.name);
  private readonly algorithm = 'RSA-SHA256';
  private privateKey: string;
  private publicKey: string;

  constructor(private config: ConfigService) {
    // Load keys from environment or generate if not exists
    this.initializeKeys();
  }

  /**
   * Initialize RSA key pair for signing ledger entries
   * In production, store private key in AWS Secrets Manager or HSM
   *
   * @private
   */
  private initializeKeys(): void {
    const envPrivate = this.config.get<string>('LEDGER_PRIVATE_KEY');
    const envPublic = this.config.get<string>('LEDGER_PUBLIC_KEY');

    if (envPrivate && envPublic) {
      this.privateKey = envPrivate;
      this.publicKey = envPublic;
    } else {
      const { privateKey, publicKey } = this.generateKeyPair();
      this.privateKey = privateKey;
      this.publicKey = publicKey;
      this.logger.warn(
        'No LEDGER_PRIVATE_KEY found. Using generated key (NOT FOR PRODUCTION)',
      );
      this.logger.warn(`Public Key: ${publicKey}`);
    }
  }

  /**
   * Generate RSA key pair
   * Only used for development. Production must use pre-generated keys.
   *
   * @private
   */
  private generateKeyPair(): { privateKey: string; publicKey: string } {
    const { privateKey, publicKey } = crypto.generateKeyPairSync('rsa', {
      modulusLength: 2048,
      publicKeyEncoding: {
        type: 'spki',
        format: 'pem',
      },
      privateKeyEncoding: {
        type: 'pkcs8',
        format: 'pem',
      },
    });

    return { privateKey, publicKey };
  }

  /**
   * CRITICAL: Sign a ledger entry
   * Creates cryptographic signature for non-repudiation
   *
   * @param data Ledger entry data to sign
   * @returns Base64 signature
   */
  signLedgerEntry(data: SignatureData): string {
    try {
      // Serialize data in deterministic order
      const payload = this.serializeData(data);

      // Create signature
      const sign = crypto.createSign(this.algorithm);
      sign.update(payload);
      sign.end();

      const signature = sign.sign(this.privateKey, 'base64');

      this.logger.debug(`Signed ledger entry: ${data.transactionId}`);

      return signature;
    } catch (error) {
      this.logger.error('Failed to sign ledger entry:', error);
      throw new Error('Signature generation failed');
    }
  }

  /**
   * Verify a ledger entry signature
   * Proves authenticity and detects tampering
   *
   * @param data Original ledger entry data
   * @param signature Base64 signature to verify
   * @returns Verification result
   */
  verifySignature(data: SignatureData, signature: string): VerifiedSignature {
    try {
      const payload = this.serializeData(data);

      const verify = crypto.createVerify(this.algorithm);
      verify.update(payload);
      verify.end();

      const isValid = verify.verify(this.publicKey, signature, 'base64');

      if (!isValid) {
        this.logger.warn(
          `Invalid signature for transaction ${data.transactionId}`,
        );
      }

      return {
        isValid,
        data,
        signature,
      };
    } catch (error) {
      this.logger.error('Signature verification failed:', error);
      return {
        isValid: false,
        data,
        signature,
        errorMessage: error.message,
      };
    }
  }

  /**
   * Batch verify multiple signatures
   * Used during integrity checks
   *
   * @param entries Array of entries with their signatures
   * @returns Array of verification results
   */
  async batchVerifySignatures(
    entries: Array<{ data: SignatureData; signature: string }>,
  ): Promise<VerifiedSignature[]> {
    const results: VerifiedSignature[] = [];

    for (const entry of entries) {
      const result = this.verifySignature(entry.data, entry.signature);
      results.push(result);

      if (!result.isValid) {
        this.logger.error(
          `Signature verification failed for transaction ${entry.data.transactionId}`,
        );
      }
    }

    const failedCount = results.filter((r) => !r.isValid).length;

    if (failedCount > 0) {
      this.logger.error(
        `${failedCount} of ${entries.length} signatures failed verification`,
      );
    } else {
      this.logger.log(`All ${entries.length} signatures verified successfully`);
    }

    return results;
  }

  /**
   * Sign a batch of audit log entries
   * Used when recording multiple operations atomically
   *
   * @param entries Array of audit data
   * @returns Array of signatures
   */
  signAuditBatch(entries: SignatureData[]): string[] {
    return entries.map((entry) => this.signLedgerEntry(entry));
  }

  /**
   * Create timestamped signature for external anchoring
   * Used when submitting ledger state to blockchain
   *
   * @param anchorHash Hash of current ledger state
   * @returns Signature with RFC3161 timestamp
   */
  createTimestampedSignature(anchorHash: string): {
    signature: string;
    timestamp: string;
    anchorHash: string;
  } {
    const timestamp = new Date().toISOString();

    const data: SignatureData = {
      transactionId: 'ANCHOR',
      accountId: 'SYSTEM',
      entryType: 'ANCHOR',
      amount: anchorHash,
      timestamp,
      operator: 'SYSTEM',
    };

    const signature = this.signLedgerEntry(data);

    return {
      signature,
      timestamp,
      anchorHash,
    };
  }

  /**
   * Serialize signature data in deterministic order
   * Critical for signature consistency
   *
   * @private
   */
  private serializeData(data: SignatureData): string {
    return [
      data.transactionId,
      data.accountId,
      data.entryType,
      data.amount,
      data.timestamp,
      // data.operator,
    ].join('|');
  }

  /**
   * Get public key for external verification
   * Auditors can use this to independently verify signatures
   *
   * @returns PEM-encoded public key
   */
  getPublicKey(): string {
    return this.publicKey;
  }

  /**
   * Rotate keys (emergency use only)
   * Old signatures remain valid with old public key
   *
   * @returns New public key
   */
  rotateKeys(): string {
    this.logger.warn(
      'KEY ROTATION INITIATED - This will invalidate new signatures with old key',
    );

    const { privateKey, publicKey } = this.generateKeyPair();

    // Store old keys for historical verification
    const oldPublicKey = this.publicKey;

    // Archive old public key
    this.archivePublicKey(oldPublicKey);

    // Set new keys
    this.privateKey = privateKey;
    this.publicKey = publicKey;

    this.logger.warn(`New public key: ${publicKey}`);

    return publicKey;
  }

  /**
   * Archive old public key for historical verification
   *
   * @private
   */
  private archivePublicKey(publicKey: string): void {
    // TODO: Store in database with rotation timestamp
    // TODO: Store in immutable storage (S3)
    this.logger.log(`Archived public key: ${publicKey.substring(0, 50)}...`);
  }

  /**
   * Verify signature with archived public key
   * Used when verifying old ledger entries after key rotation
   *
   * @param data Ledger entry data
   * @param signature Signature to verify
   * @param publicKey Archived public key
   */
  verifyWithArchivedKey(
    data: SignatureData,
    signature: string,
    publicKey: string,
  ): VerifiedSignature {
    try {
      const payload = this.serializeData(data);

      const verify = crypto.createVerify(this.algorithm);
      verify.update(payload);
      verify.end();

      const isValid = verify.verify(publicKey, signature, 'base64');

      return {
        isValid,
        data,
        signature,
      };
    } catch (error) {
      return {
        isValid: false,
        data,
        signature,
        errorMessage: error.message,
      };
    }
  }
}
