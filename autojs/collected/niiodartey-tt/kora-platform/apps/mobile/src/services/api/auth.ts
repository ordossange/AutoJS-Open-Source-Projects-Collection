// apps/mobile/src/services/api/auth.ts
import { apiClient } from './client';
import { extractErrorMessage } from '../../utils/errorHandler';
import { User, AuthTokens } from '../../types/user';
import { ApiResponse } from '../../types/api';
import * as SecureStore from 'expo-secure-store';
import * as Device from 'expo-device';
import * as Crypto from 'expo-crypto';

/**
 * Constant for the key used to store the last successfully logged-in phone number.
 * This is CRITICAL for resolving the navigation issue.
 */
const LAST_USED_PHONE_KEY = 'lastUsedPhoneNumber';

/**
 * Utility function to introduce a delay
 */
const delay = (ms: number) => new Promise(resolve => setTimeout(resolve, ms));

/**
 * ✅ BUG #1 FIX: Validate token size to prevent iOS SecureStore failures
 */
const validateTokenSize = (token: string, maxSize: number = 2000): void => {
  if (token.length > maxSize) {
    console.warn(`⚠️ Token size (${token.length} bytes) exceeds limit (${maxSize})`);
    throw new Error('Token too large. Please contact support.');
  }
};

/**
 * ✅ BUG #3 FIX: Sequential storage with atomic rollback
 */
const storeTokensPair = async (
  accessToken: string, 
  refreshToken: string
): Promise<boolean> => {
  try {
    // Validate sizes before storing
    validateTokenSize(accessToken);
    validateTokenSize(refreshToken);
    
    // Store access token first
    await SecureStore.setItemAsync('accessToken', accessToken);
    
    try {
      // Store refresh token
      await SecureStore.setItemAsync('refreshToken', refreshToken);
      return true;
    } catch (refreshError) {
      // Rollback: Delete access token if refresh fails
      console.error('❌ Refresh token storage failed, rolling back...');
      try {
        await SecureStore.deleteItemAsync('accessToken');
        console.log('✅ Rollback completed - access token deleted');
      } catch (rollbackError) {
        console.error('🔥 CRITICAL: Rollback failed - manual cleanup required', rollbackError);
      }
      throw refreshError;
    }
  } catch (error) {
    console.error('❌ Token storage failed:', error);
    return false;
  }
};

/**
 * ✅ BUG #5 FIX: Robustly formats phone with STRICT validation
 */
const formatGhanaianPhone = (phone: string): string => {
  // 1. Strip all non-digits
  let digits = phone.replace(/\D/g, ''); 

  // 2. Strip Ghana country code if present
  if (digits.startsWith('233')) {
    digits = digits.substring(3);
  }
  
  // 3. Strip ALL leading zeros (e.g., 0024... -> 24...)
  while (digits.startsWith('0')) {
    digits = digits.substring(1); 
  }

  // ✅ STRICT VALIDATION - Don't send invalid phones
  if (digits.length !== 9) {
    throw new Error(`Invalid phone number format. Expected 9 digits, got ${digits.length}. Please enter a valid Ghanaian phone number.`);
  }

  return `+233${digits}`;
};

// Helper function to safely handle token switch
const moveTempTokensToPermanent = async (): Promise<boolean> => {
  console.log('🔄 Moving temp tokens to permanent...');
  
  const MAX_RETRIES = 3;
  
  for (let attempt = 1; attempt <= MAX_RETRIES; attempt++) {
    try {
      // Step 1: Read temp tokens
      const [tempAccessToken, tempRefreshToken] = await Promise.all([
        SecureStore.getItemAsync('tempAccessToken'),
        SecureStore.getItemAsync('tempRefreshToken'),
      ]);

      if (!tempAccessToken || !tempRefreshToken) {
        console.error(`❌ Missing temp tokens (attempt ${attempt})`);
        if (attempt < MAX_RETRIES) {
          await delay(200);
          continue;
        }
        return false;
      }

      // ✅ BUG #1 & #3 FIX: Use atomic storage with validation
      const stored = await storeTokensPair(tempAccessToken, tempRefreshToken);
      if (!stored) {
        console.error(`❌ Token storage failed (attempt ${attempt})`);
        if (attempt < MAX_RETRIES) {
          await delay(200);
          continue;
        }
        return false;
      }
      
      if (__DEV__) {
        console.log('✅ Permanent tokens written');
      }

      // Step 3: Verify write succeeded BEFORE cleanup
      const [verifyAccess, verifyRefresh] = await Promise.all([
        SecureStore.getItemAsync('accessToken'),
        SecureStore.getItemAsync('refreshToken'),
      ]);

      if (!verifyAccess || !verifyRefresh) {
        console.error(`❌ Token verification failed (attempt ${attempt})`);
        if (attempt < MAX_RETRIES) {
          await delay(200);
          continue;
        }
        return false;
      }

      if (verifyAccess !== tempAccessToken || verifyRefresh !== tempRefreshToken) {
        console.error(`❌ Token mismatch detected (attempt ${attempt})`);
        if (attempt < MAX_RETRIES) {
          await delay(200);
          continue;
        }
        return false;
      }

      if (__DEV__) {
        console.log('✅ Permanent tokens verified');
      }
      
      // Step 4: Only NOW delete temp tokens (safe because permanent ones verified)
      await Promise.all([
        SecureStore.deleteItemAsync('tempAccessToken'),
        SecureStore.deleteItemAsync('tempRefreshToken'),
      ]);
      
      if (__DEV__) {
        console.log('✅ Temp tokens cleaned up');
        console.log('✅ Token switch completed successfully');
      }
      return true;

    } catch (error) {
      console.error(`❌ Error moving tokens (attempt ${attempt}):`, error);
      if (attempt < MAX_RETRIES) {
        await delay(200);
        continue;
      }
      return false;
    }
  }
  
  return false;
};

// Helper to clean up temp tokens on error
const cleanupTempTokens = async (): Promise<void> => {
  try {
    await Promise.all([
      SecureStore.deleteItemAsync('tempAccessToken'),
      SecureStore.deleteItemAsync('tempRefreshToken'),
    ]);
    console.log('🧹 Temp tokens cleaned up');
  } catch (error) {
    console.error('Error cleaning up temp tokens:', error);
  }
};

// Old getApiErrorMessage function removed - now using shared extractErrorMessage utility from utils/errorHandler.ts

export const authApi = {
  /**
   * Get the last used phone number from SecureStore
   */
  async getLastUsedPhone(): Promise<string | null> {
    return SecureStore.getItemAsync(LAST_USED_PHONE_KEY);
  },
  
  /**
   * CRITICAL FIX: Clears the last used phone number from SecureStore.
   * This is called by Login.tsx when the user selects 'Start a new login'.
   */
  async clearLastUsedPhone(): Promise<void> {
    return SecureStore.deleteItemAsync(LAST_USED_PHONE_KEY);
  },

  /**
   * Generate device fingerprint
   */
  async getDeviceFingerprint(): Promise<string> {
    const deviceName = Device.deviceName || 'unknown';
    const osName = Device.osName || 'unknown';
    const osVersion = Device.osVersion || 'unknown';
    const modelName = Device.modelName || 'unknown';
    
    const fingerprintData = `${deviceName}-${osName}-${osVersion}-${modelName}`;
    const fingerprint = await Crypto.digestStringAsync(
      Crypto.CryptoDigestAlgorithm.SHA256,
      fingerprintData
    );
    
    return fingerprint;
  },

  /**
   * Check if user exists without sending OTP (uses dedicated endpoint)
   */
  async checkIfUserExists(phone: string): Promise<boolean> {
      if (__DEV__) {
        console.log('📡 Checking user existence for:', phone);
      }
      
      const formattedPhone = formatGhanaianPhone(phone);

      try {
          const { data } = await apiClient.post<ApiResponse<{
              exists: boolean;
              canLogin?: boolean;
              phoneVerified?: boolean;
              message: string;
          }>>('/auth/user/status', {
              phone: formattedPhone,
          });

          console.log('✅ User status check completed:', data);
          
          // Handle both wrapped and unwrapped response formats
          const responseData = data.data || data;
          
          return responseData.exists === true;
          
      } catch (error: any) {
          const errorMessage = extractErrorMessage(error);
          console.error('❌ checkIfUserExists failed:', errorMessage);
          
          // If endpoint returns 404 or explicit "not found", user doesn't exist
          if (error.response?.status === 404) {
              return false;
          }
          
          // Re-throw network/server errors
          throw new Error(errorMessage);
      }
  },

  /**
   * SIGNUP FLOW - Step 1: Send OTP to phone number
   */
  async sendSignupOTP(phone: string) {
    console.log('📤 Sending signup OTP to:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);
    if (__DEV__) {
      console.log('📤 Formatted phone (after formatGhanaianPhone):', formattedPhone);
    }

    try {
      const { data } = await apiClient.post<ApiResponse<{
        success: boolean;
        message: string;
        expiresIn: number;
      }>>('/auth/signup/send-otp', {
        phone: formattedPhone,
      });
      
      console.log('✅ Signup OTP sent');
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ sendSignupOTP failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * SIGNUP FLOW - Resend OTP
   */
  async resendSignupOTP(phone: string) {
    console.log('📤 Resending signup OTP to:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);

    try {
      const { data } = await apiClient.post<ApiResponse<{
        success: boolean;
        message: string;
        expiresIn: number;
      }>>('/auth/signup/resend-otp', {
        phone: formattedPhone,
      });
      
      console.log('✅ Signup OTP resent');
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ resendSignupOTP failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * SIGNUP FLOW - Step 2: Verify OTP
   */
  async verifySignupOTP(phone: string, otp: string) {
    console.log('🔍 Verifying signup OTP for:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);

    try {
      const { data } = await apiClient.post<ApiResponse<{
        success: boolean;
        message: string;
        legalName?: string;
      }>>('/auth/signup/verify-otp', {
        phone: formattedPhone,
        otp,
      });
      
      console.log('✅ Signup OTP verified');
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ verifySignupOTP failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * SIGNUP FLOW - Step 3: Confirm name and create user
   * Returns temp tokens that will be converted to permanent after PIN setup
   */
  async confirmNameAndSignup(
    phone: string,
    firstName: string,
    lastName: string,
    legalName: string
  ) {
    console.log('👤 Confirming name and creating user:', firstName, lastName);
    
    const formattedPhone = formatGhanaianPhone(phone);

    const deviceFingerprint = await this.getDeviceFingerprint();

    try {
      const { data } = await apiClient.post<ApiResponse<any>>('/auth/signup/confirm-name', {
        phone: formattedPhone,
        firstName,
        lastName,
        legalName,
        deviceFingerprint,
      });

      console.log('📦 Confirm name response received');

      // Handle both response formats: nested (data.data) and flat (data)
      let accessToken, refreshToken, user, requiresPinSetup;

      // Try nested format first
      if (data.success && data.data) {
        accessToken = data.data.accessToken;
        refreshToken = data.data.refreshToken;
        user = data.data.user;
        requiresPinSetup = data.data.requiresPinSetup;
      }
      // Try flat format
      else if ((data as any).accessToken && (data as any).refreshToken) {
        accessToken = (data as any).accessToken;
        refreshToken = (data as any).refreshToken;
        user = (data as any).user;
        requiresPinSetup = (data as any).requiresPinSetup;
      }

      if (!accessToken || !refreshToken) {
        console.error('❌ No tokens in response');
        throw new Error('Authentication tokens not received from server');
      }

      if (!user) {
        console.error('❌ No user data in response');
        throw new Error('User data not received from server');
      }

      console.log('💾 Storing temp tokens...');
      
      // ✅ BUG #1 & #3 FIX: Validate and store with atomic rollback
      validateTokenSize(accessToken);
      validateTokenSize(refreshToken);
      
      let accessStored = false;
      let refreshStored = false;
      
      try {
        await SecureStore.setItemAsync('tempAccessToken', accessToken);
        accessStored = true;
        
        await SecureStore.setItemAsync('tempRefreshToken', refreshToken);
        refreshStored = true;
        
        // Verify storage succeeded
        const storedAccess = await SecureStore.getItemAsync('tempAccessToken');
        const storedRefresh = await SecureStore.getItemAsync('tempRefreshToken');
        
        if (!storedAccess || !storedRefresh) {
          throw new Error('Token storage verification failed');
        }
        
        console.log('✅ Temp tokens stored and verified successfully');
      } catch (storageError) {
        console.error('❌ CRITICAL: Token storage failed, attempting rollback', storageError);
        
        // Attempt rollback - wrap in try-catch to log rollback failures
        try {
          if (accessStored) {
            await SecureStore.deleteItemAsync('tempAccessToken');
            console.log('✅ Rolled back tempAccessToken');
          }
          if (refreshStored) {
            await SecureStore.deleteItemAsync('tempRefreshToken');
            console.log('✅ Rolled back tempRefreshToken');
          }
        } catch (rollbackError) {
          console.error('🔥 CRITICAL: Rollback failed - manual cleanup required', rollbackError);
        }
        
        throw new Error('Failed to securely store authentication tokens');
      }

      // CRITICAL FIX: Store phone immediately after successful name confirmation
      // This ensures phone is available even if PIN setup fails
      try {
        await SecureStore.setItemAsync(LAST_USED_PHONE_KEY, formattedPhone);
        if (__DEV__) {
          console.log(`✅ Stored last used phone after name confirmation: ${formattedPhone}`);
        }
      } catch (storageError) {
        console.warn('⚠️ Failed to store last used phone:', storageError);
        // Don't throw - user was created successfully, storage is secondary
      }

      return {
        success: true,
        user,
        requiresPinSetup: requiresPinSetup !== false, // Default to true if not specified
      };
    } catch (error: any) {
      console.error('❌ Confirm name error:', error);
      const errorMessage = extractErrorMessage(error);
      // Clean up any partial state
      await cleanupTempTokens();
      throw new Error(errorMessage);
    }
  },

  /**
   * SIGNUP FLOW - Step 4: Set PIN and complete signup
   * This switches from temp tokens to permanent tokens
   */
  async setPinForSignup(pin: string, confirmPin: string, phone: string) {
    console.log('🔐 Setting PIN for signup...');
    
    // Verify temp token exists
    const tempAccessToken = await SecureStore.getItemAsync('tempAccessToken');
    
    if (!tempAccessToken) {
      console.error('❌ No temp token found');
      throw new Error('Session expired. Please restart signup process.');
    }

    console.log('✅ Temp token verified, setting PIN...');

    try {
      const { data } = await apiClient.post<{
        success?: boolean;
        message: string;
        user?: User;
      }>('/auth/pin/set', {
        pin,
        confirmPin,
      });
      
      console.log('✅ PIN set successfully on backend');

      // Move tokens from temp to permanent (already uses atomic storage)
      const tokensSwitched = await moveTempTokensToPermanent();
      
      if (!tokensSwitched) {
        throw new Error('Failed to complete authentication. Please try logging in.');
      }
      
      // CRITICAL FIX: Store the phone number after successful PIN setup
      await SecureStore.setItemAsync(LAST_USED_PHONE_KEY, phone);
      if (__DEV__) {
        console.log(`✅ Stored last used phone: ${phone}`);
      }

      console.log('✅ Authentication complete');

      // Get user data from response or fetch it
      let user = data.user;
      if (!user) {
        // If user not in response, fetch current user
        user = await this.getCurrentUser();
      }

      return user;
    } catch (error: any) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ Set PIN error:', errorMessage);
      // Don't clean up tokens here - user might want to retry
      throw new Error(errorMessage);
    }
  },

  /**
   * Enable or Disable Biometric Authentication
   */
  async enableBiometric(enabled: boolean = true) {
    console.log(`🔒 ${enabled ? 'Enabling' : 'Disabling'} biometric authentication...`);
    
    const deviceFingerprint = await this.getDeviceFingerprint();

    try {
      const { data } = await apiClient.post<ApiResponse<{
        biometricEnabled: boolean;
        user?: User;
      }>>('/auth/biometric/toggle', {
        enabled,
        deviceFingerprint,
      });
      
      console.log(`✅ Biometric ${enabled ? 'enabled' : 'disabled'}`);
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error(`❌ ${enabled ? 'enable' : 'disable'}Biometric failed:`, errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * Enable Biometrics (alias for compatibility)
   */
  async enableBiometrics() {
    return this.enableBiometric();
  },

  /**
   * Get biometric status
   */
  async getBiometricStatus() {
    try {
      const { data } = await apiClient.get<ApiResponse<{
        biometricEnabled: boolean;
      }>>('/auth/biometric/status');
      
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ getBiometricStatus failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * LOGIN FLOW - Step 1: Send OTP for login
   * Note: This is now used by checkIfUserExists.
   */
  async sendLoginOtp(phone: string) {
    console.log('📤 Sending login OTP to:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);

    try {
      const { data } = await apiClient.post<ApiResponse<{
        success: boolean;
        message: string;
        expiresIn: number;
      }>>('/auth/login/send-otp', {
        phone: formattedPhone,
      });
      
      console.log('✅ Login OTP sent');
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ sendLoginOtp failed:', errorMessage);
      // Re-throw the full error object for checkIfUserExists to inspect status code
      throw error; 
    }
  },
  
  /**
   * LOGIN FLOW - Resend OTP for login
   */
  async resendLoginOTP(phone: string) {
    console.log('📤 Resending login OTP to:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);

    try {
      const { data } = await apiClient.post<ApiResponse<{
        success: boolean;
        message: string;
        expiresIn: number;
      }>>('/auth/login/resend-otp', {
        phone: formattedPhone,
      });
      
      console.log('✅ Login OTP resent');
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ resendLoginOTP failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },
  
  /**
   * LOGIN FLOW - Step 2: Verify OTP for login (PIN Recovery)
   */
  async verifyLoginOTP(phone: string, code: string) {
    console.log('🔍 Verifying login OTP for:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);
    const deviceFingerprint = await this.getDeviceFingerprint();

    try {
      const { data } = await apiClient.post<any>('/auth/login', {
        phone: formattedPhone,
        pin: code, 
        deviceFingerprint,
      });

      console.log('📦 Login OTP verify response received');

      // Store tokens - handle both wrapped and unwrapped responses
      let accessToken, refreshToken, user;
      
      if (data.data && data.data.accessToken && data.data.refreshToken) {
        accessToken = data.data.accessToken;
        refreshToken = data.data.refreshToken;
        user = data.data.user;
      } else if (data.accessToken && data.refreshToken) {
        accessToken = data.accessToken;
        refreshToken = data.refreshToken;
        user = data.user;
      }

      if (!accessToken || !refreshToken) {
        console.error('❌ No tokens in verify OTP response');
        throw new Error('Authentication failed - no tokens received');
      }

      console.log('💾 Storing login tokens...');
      
      // ✅ BUG #3 FIX: Use atomic storage
      const stored = await storeTokensPair(accessToken, refreshToken);
      if (!stored) {
        throw new Error('Failed to store authentication tokens');
      }
      
      console.log('✅ Login successful via OTP, tokens stored');

      return {
        success: true,
        user,
        accessToken,
        refreshToken,
        data: { user, accessToken, refreshToken },
      };
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ verifyLoginOTP failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * LOGIN FLOW - Step 2: Login with PIN
   */
  async loginWithPin(phone: string, pin: string) {
    console.log('🔐 Logging in with PIN for:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);
    const deviceFingerprint = await this.getDeviceFingerprint();

    try {
      const { data } = await apiClient.post<any>('/auth/login', {
        phone: formattedPhone,
        pin,
        deviceFingerprint,
      });

      console.log('📦 Login response received');

      // Store tokens - handle both wrapped and unwrapped responses
      let accessToken, refreshToken, user;
      
      if (data.data && data.data.accessToken && data.data.refreshToken) {
        accessToken = data.data.accessToken;
        refreshToken = data.data.refreshToken;
        user = data.data.user;
      } else if (data.accessToken && data.refreshToken) {
        accessToken = data.accessToken;
        refreshToken = data.refreshToken;
        user = data.user;
      }

      if (!accessToken || !refreshToken) {
        console.error('❌ No tokens in login response');
        throw new Error('Authentication failed - no tokens received');
      }

      console.log('💾 Storing login tokens...');
      
      // ✅ BUG #3 FIX: Use atomic storage
      const stored = await storeTokensPair(accessToken, refreshToken);
      if (!stored) {
        throw new Error('Failed to store authentication tokens');
      }
      
      // Verify storage
      const storedToken = await SecureStore.getItemAsync('accessToken');
      if (!storedToken) {
        throw new Error('Failed to store access token');
      }

      // CRITICAL FIX: Store the phone number after successful PIN login
      await SecureStore.setItemAsync(LAST_USED_PHONE_KEY, phone);
      console.log(`✅ Stored last used phone: ${phone}`);

      console.log('✅ Login successful, tokens stored');

      return {
        success: true,
        user,
        accessToken,
        refreshToken,
        data: { user, accessToken, refreshToken },
      };
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ loginWithPin failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * LOGIN FLOW - Login with PIN (alias for compatibility)
   */
  async loginWithPIN(phone: string, pin: string) {
    return this.loginWithPin(phone, pin);
  },

  /**
   * LOGIN FLOW - Biometric Login
   */
  async biometricLogin(phone: string) {
    console.log('🔐 Logging in with biometrics for:', phone);
    
    const formattedPhone = formatGhanaianPhone(phone);
    const deviceFingerprint = await this.getDeviceFingerprint();

    try {
      const { data } = await apiClient.post<any>('/auth/biometric/login', {
        phone: formattedPhone,
        deviceFingerprint,
      });

      console.log('📦 Biometric login response received');

      // Store tokens - handle both wrapped and unwrapped responses
      let accessToken, refreshToken, user;
      
      if (data.data && data.data.accessToken && data.data.refreshToken) {
        accessToken = data.data.accessToken;
        refreshToken = data.data.refreshToken;
        user = data.data.user;
      } else if (data.accessToken && data.refreshToken) {
        accessToken = data.accessToken;
        refreshToken = data.refreshToken;
        user = data.user;
      }

      if (!accessToken || !refreshToken) {
        console.error('❌ No tokens in biometric login response');
        throw new Error('Authentication failed - no tokens received');
      }

      console.log('💾 Storing login tokens...');
      
      // ✅ BUG #3 FIX: Use atomic storage
      const stored = await storeTokensPair(accessToken, refreshToken);
      if (!stored) {
        throw new Error('Failed to store authentication tokens');
      }
      
      // CRITICAL FIX: Store the phone number after successful biometric login
      await SecureStore.setItemAsync(LAST_USED_PHONE_KEY, phone);
      console.log(`✅ Stored last used phone: ${phone}`);

      console.log('✅ Biometric login successful, tokens stored');

      return {
        success: true,
        user,
        accessToken,
        refreshToken,
        data: { user, accessToken, refreshToken },
      };
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ biometricLogin failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * Refresh access token
   */
  async refreshToken() {
    console.log('🔄 Refreshing token...');
    
    const refreshToken = await SecureStore.getItemAsync('refreshToken');
    const deviceFingerprint = await this.getDeviceFingerprint();
    
    if (!refreshToken) {
      console.error('Token refresh - refreshToken: NOT FOUND');
      throw new Error('No refresh token available');
    }

    try {
      const { data } = await apiClient.post<ApiResponse<AuthTokens>>('/auth/refresh', {
        refreshToken,
        deviceFingerprint,
      });
      
      if (data.success && data.data) {
        // ✅ BUG #3 FIX: Use atomic storage
        const stored = await storeTokensPair(data.data.accessToken, data.data.refreshToken);
        if (!stored) {
          throw new Error('Failed to store refreshed tokens');
        }
        console.log('✅ Token refreshed');
      }
      
      return data;
    } catch (error) {
      const errorMessage = extractErrorMessage(error);
      console.error('❌ refreshToken failed:', errorMessage);
      throw new Error(errorMessage);
    }
  },

  /**
   * Logout
   * CRITICAL FIX: Clears the last used phone number to ensure a fresh app load 
   * goes to the phone entry screen, not the PIN screen.
   */
  async logout() {
    console.log('🚪 Logging out...');
    
    const deviceFingerprint = await this.getDeviceFingerprint();

    try {
      // Attempt API logout. It may fail if the token is already expired (401), but we proceed anyway.
      await apiClient.post('/auth/logout', { deviceFingerprint });
      console.log('✅ Backend logout successful');
    } catch (error: any) {
      const errorMessage = extractErrorMessage(error);
      console.warn(`⚠️ API logout failed (May be due to expired token): ${errorMessage}`);
      // Proceed to clear local tokens, as the client's session must end regardless.
    } finally {
      // Always clear ALL local tokens and the last used phone number
      await Promise.all([
        SecureStore.deleteItemAsync('accessToken'),
        SecureStore.deleteItemAsync('refreshToken'),
        SecureStore.deleteItemAsync('sessionToken'),
        SecureStore.deleteItemAsync('tempAccessToken'),
        SecureStore.deleteItemAsync('tempRefreshToken'),
        // CRITICAL FIX: Clear the phone number used for direct PIN login
        SecureStore.deleteItemAsync(LAST_USED_PHONE_KEY), 
      ]);
      console.log('✅ Local tokens and last used phone cleared');
    }
  },

  /**
   * Get current user
   */
  async getCurrentUser() {
    const MAX_RETRIES = 3;
    const RETRY_DELAY = 500; // ms

    for (let i = 0; i < MAX_RETRIES; i++) {
      try {
        const { data } = await apiClient.get<ApiResponse<User>>('/auth/profile');
        
        let user: User | undefined;

        // Case 3: Wrapped response { user: User }
        if ((data as any).user) {
          user = (data as any).user as User;
        } 
        // Case 1: Standard wrapped response { success: true, data: User }
        else if (data.success && data.data) {
          user = data.data;
        } 
        // Case 2: Unwrapped response where 'data' *is* the User object (Check for a known user property like 'id')
        else if ((data as any).id && (data as any).firstName) { 
          user = data as User;
        }
        
        if (!user) {
          console.error('❌ getCurrentUser: Response data structure is invalid.', data);
          throw new Error('API response format invalid.');
        }

        return user;
        
      } catch (error: any) {
        const errorMessage = extractErrorMessage(error);

        if (i < MAX_RETRIES - 1) {
          console.warn(`⚠️ getCurrentUser failed on attempt ${i + 1}, retrying in ${RETRY_DELAY}ms...`);
          await delay(RETRY_DELAY);
        } else {
          console.error('❌ getCurrentUser failed after all retries:', errorMessage);
          throw new Error(errorMessage);
        }
      }
    }
    throw new Error('Failed to fetch user'); 
  },
};