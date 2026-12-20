import {
  Injectable,
  BadRequestException,
  Logger,
  InternalServerErrorException,
  NotFoundException,
} from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import * as AWS from 'aws-sdk';
import { v4 as uuidv4 } from 'uuid';

export interface UploadResult {
  fileKey: string;
  fileUrl: string;
  bucket: string;
  size: number;
}

@Injectable()
export class S3Service {
  private readonly logger = new Logger(S3Service.name);
  private readonly s3: AWS.S3;
  private readonly bucket: string;

  constructor(private config: ConfigService) {
    // Initialize S3 client (supports both AWS S3 and MinIO)
    const s3Config: AWS.S3.ClientConfiguration = {
      accessKeyId: this.config.get('AWS_ACCESS_KEY_ID'),
      secretAccessKey: this.config.get('AWS_SECRET_ACCESS_KEY'),
      region: this.config.get('AWS_REGION', 'us-east-1'),
    };

    // ✅ Add MinIO endpoint if configured (for local development)
    const endpoint = this.config.get('AWS_ENDPOINT');
    if (endpoint) {
      s3Config.endpoint = endpoint;
      s3Config.s3ForcePathStyle = true; // Required for MinIO
      this.logger.log(`Using MinIO/S3-compatible endpoint: ${endpoint}`);
    }

    this.s3 = new AWS.S3(s3Config);
    this.bucket = this.config.get('AWS_S3_BUCKET', 'kora-uploads');
  }

  /**
   * Upload file to S3
   * @param file - File buffer or stream
   * @param folder - S3 folder (e.g., 'rider-licenses', 'trip-proofs')
   * @param fileName - Original filename
   * @param contentType - MIME type
   */
  async uploadFile(
    file: Buffer | NodeJS.ReadableStream,
    folder: string,
    fileName: string,
    contentType: string,
  ): Promise<UploadResult> {
    // Validate file type
    const allowedTypes = [
      'image/jpeg',
      'image/jpg',
      'image/png',
      'image/webp',
      'application/pdf',
    ];

    if (!allowedTypes.includes(contentType)) {
      throw new BadRequestException(
        'Invalid file type. Allowed: JPG, PNG, WEBP, PDF',
      );
    }

    // Generate unique file key
    const fileExt = fileName.split('.').pop();
    const uniqueFileName = `${uuidv4()}.${fileExt}`;
    const fileKey = `${folder}/${uniqueFileName}`;

    try {
      // Upload to S3
      const result = await this.s3
        .upload({
          Bucket: this.bucket,
          Key: fileKey,
          Body: file,
          ContentType: contentType,
          ACL: 'private', // Files are private by default
          ServerSideEncryption: 'AES256',
          Metadata: {
            uploadedAt: new Date().toISOString(),
            originalName: fileName,
          },
        })
        .promise();

      this.logger.log(`File uploaded successfully: ${fileKey}`);

      return {
        fileKey,
        fileUrl: result.Location,
        bucket: this.bucket,
        size: Buffer.isBuffer(file) ? file.length : 0,
      };
    } catch (error) {
      this.logger.error(`S3 upload failed: ${error.message}`, error.stack);
      throw new InternalServerErrorException('File upload failed');
    }
  }

  /**
   * Upload rider license photo
   */
  async uploadRiderLicense(
    file: Buffer,
    fileName: string,
    contentType: string,
    riderId: string,
  ): Promise<UploadResult> {
    return this.uploadFile(
      file,
      `rider-licenses/${riderId}`,
      fileName,
      contentType,
    );
  }

  /**
   * Upload vehicle document
   */
  async uploadVehicleDocument(
    file: Buffer,
    fileName: string,
    contentType: string,
    riderId: string,
    docType: string,
  ): Promise<UploadResult> {
    return this.uploadFile(
      file,
      `vehicle-docs/${riderId}/${docType.toLowerCase()}`,
      fileName,
      contentType,
    );
  }

  /**
   * Upload trip pickup proof photo
   */
  async uploadPickupProof(
    file: Buffer,
    fileName: string,
    contentType: string,
    tripId: string,
  ): Promise<UploadResult> {
    return this.uploadFile(
      file,
      `trip-proofs/pickup/${tripId}`,
      fileName,
      contentType,
    );
  }

  /**
   * Upload trip delivery proof photo
   */
  async uploadDeliveryProof(
    file: Buffer,
    fileName: string,
    contentType: string,
    tripId: string,
  ): Promise<UploadResult> {
    return this.uploadFile(
      file,
      `trip-proofs/delivery/${tripId}`,
      fileName,
      contentType,
    );
  }

  /**
   * Generate signed URL for private file access
   * @param fileKey - S3 file key
   * @param expiresIn - URL expiration in seconds (default 1 hour)
   */
  async getSignedUrl(fileKey: string, expiresIn: number = 3600): Promise<string> {
    try {
      const url = await this.s3.getSignedUrlPromise('getObject', {
        Bucket: this.bucket,
        Key: fileKey,
        Expires: expiresIn,
      });

      return url;
    } catch (error) {
      this.logger.error(
        `Failed to generate signed URL: ${error.message}`,
        error.stack,
      );
      throw new InternalServerErrorException('Failed to generate file URL');
    }
  }

  /**
   * Delete file from S3
   */
  async deleteFile(fileKey: string): Promise<void> {
    try {
      await this.s3
        .deleteObject({
          Bucket: this.bucket,
          Key: fileKey,
        })
        .promise();

      this.logger.log(`File deleted: ${fileKey}`);
    } catch (error) {
      this.logger.error(`S3 delete failed: ${error.message}`, error.stack);
      throw new InternalServerErrorException('File deletion failed');
    }
  }

  /**
   * Check if file exists
   */
  async fileExists(fileKey: string): Promise<boolean> {
    try {
      await this.s3
        .headObject({
          Bucket: this.bucket,
          Key: fileKey,
        })
        .promise();

      return true;
    } catch (error) {
      if (error.code === 'NotFound') {
        return false;
      }
      throw error;
    }
  }

  /**
   * Get file metadata
   */
  async getFileMetadata(fileKey: string) {
    try {
      const result = await this.s3
        .headObject({
          Bucket: this.bucket,
          Key: fileKey,
        })
        .promise();

      return {
        contentType: result.ContentType,
        size: result.ContentLength,
        lastModified: result.LastModified,
        metadata: result.Metadata,
      };
    } catch (error) {
      this.logger.error(
        `Failed to get file metadata: ${error.message}`,
        error.stack,
      );
      throw new NotFoundException('File not found');
    }
  }
}