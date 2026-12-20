// apps/backend/src/auth/mtn-name.service.ts
import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';

interface MtnNameResponse {
  legalName: string;
  phoneNumber: string;
}

@Injectable()
export class MtnNameService {
  private readonly logger = new Logger(MtnNameService.name);

  constructor(private readonly config: ConfigService) {}

  /**
   * Fetch legal name from MTN API using phone number
   */
  async fetchLegalName(phone: string): Promise<string> {
    try {
      // Validate phone format
      if (!this.isValidGhanaPhone(phone)) {
        throw new BadRequestException('Invalid Ghana phone number format');
      }

      // **DEVELOPMENT MODE: Return mock name**
      if (this.config.get('NODE_ENV') !== 'production') {
        const mockNames = [
          'Kwame Nkrumah',
          'Yaa Asantewaa',
          'Kofi Annan',
          'Nana Akufo-Addo',
          'John Mahama',
        ];
        const randomName = mockNames[Math.floor(Math.random() * mockNames.length)];
        
        this.logger.log(`[DEV MODE] Mock name for ${this.maskPhone(phone)}: ${randomName}`);
        return randomName;
      }

      // Get MTN API credentials
      const apiUrl = this.config.get('MOMO_MTN_API_URL');
      const apiKey = this.config.get('MOMO_MTN_COLLECTION_API_KEY');
      const apiUser = this.config.get('MOMO_MTN_COLLECTION_API_USER');

      if (!apiUrl || !apiKey || !apiUser) {
        this.logger.error('MTN API credentials not configured');
        throw new BadRequestException('Name verification service unavailable');
      }

      // Get OAuth token first
      const token = await this.getAccessToken();

      // Call MTN Account Holder API
      const response = await fetch(
        `${apiUrl}/collection/v1_0/accountholder/msisdn/${this.formatPhoneForMtn(phone)}/basicuserinfo`,
        {
          method: 'GET',
          headers: {
            'Authorization': `Bearer ${token}`,
            'X-Target-Environment': this.config.get('NODE_ENV') === 'production' ? 'production' : 'sandbox',
            'Ocp-Apim-Subscription-Key': this.config.get('MOMO_MTN_COLLECTION_PRIMARY_KEY'),
          },
        },
      );

      if (!response.ok) {
        const error = await response.text();
        this.logger.error(`MTN API error: ${response.status} - ${error}`);
        
        if (response.status === 404) {
          throw new BadRequestException('Phone number not registered with MTN Mobile Money');
        }
        
        throw new BadRequestException('Failed to verify phone number');
      }

      const data = await response.json();
      
      // Extract name from response
      const legalName = data.name || data.given_name + ' ' + data.family_name;
      
      if (!legalName) {
        throw new BadRequestException('Could not retrieve name from MTN');
      }

      this.logger.log(`Legal name fetched for ${this.maskPhone(phone)}`);
      
      return legalName.trim();
      
    } catch (error) {
      if (error instanceof BadRequestException) {
        throw error;
      }
      
      this.logger.error(`MTN name fetch failed: ${error.message}`);
      throw new BadRequestException('Failed to verify phone number with MTN');
    }
  }

  /**
   * Get OAuth access token from MTN
   */
  private async getAccessToken(): Promise<string> {
    const apiUrl = this.config.get('MOMO_MTN_API_URL');
    const apiUser = this.config.get('MOMO_MTN_COLLECTION_API_USER');
    const apiKey = this.config.get('MOMO_MTN_COLLECTION_API_KEY');
    const subscriptionKey = this.config.get('MOMO_MTN_COLLECTION_PRIMARY_KEY');

    const credentials = Buffer.from(`${apiUser}:${apiKey}`).toString('base64');

    const response = await fetch(
      `${apiUrl}/collection/token/`,
      {
        method: 'POST',
        headers: {
          'Authorization': `Basic ${credentials}`,
          'Ocp-Apim-Subscription-Key': subscriptionKey,
        },
      },
    );

    if (!response.ok) {
      throw new Error('Failed to get MTN access token');
    }

    const data = await response.json();
    return data.access_token;
  }

  /**
   * Validate Ghana phone number format
   */
  private isValidGhanaPhone(phone: string): boolean {
    // Supports: +233XXXXXXXXX, 233XXXXXXXXX, 0XXXXXXXXX
    const regex = /^(\+233|233|0)[2-5][0-9]{8}$/;
    return regex.test(phone);
  }

  /**
   * Format phone for MTN API (expects 233XXXXXXXXX format)
   */
  private formatPhoneForMtn(phone: string): string {
    // Remove any spaces or dashes
    let cleaned = phone.replace(/[\s-]/g, '');
    
    // Convert to 233XXXXXXXXX format
    if (cleaned.startsWith('+233')) {
      return cleaned.substring(1); // Remove +
    } else if (cleaned.startsWith('0')) {
      return '233' + cleaned.substring(1); // Replace 0 with 233
    } else if (cleaned.startsWith('233')) {
      return cleaned; // Already correct
    }
    
    throw new BadRequestException('Invalid phone number format');
  }

  /**
   * Mask phone for logging
   */
  private maskPhone(phone: string): string {
    if (phone.length < 6) return '***';
    return phone.slice(0, 3) + '****' + phone.slice(-4);
  }
}