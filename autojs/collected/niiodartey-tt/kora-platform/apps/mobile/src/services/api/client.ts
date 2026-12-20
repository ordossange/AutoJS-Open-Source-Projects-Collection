// apps/mobile/src/services/api/client.ts

import axios, { AxiosInstance, AxiosError } from 'axios';
import { handleApiError } from '../../utils/errorHandler';
import * as SecureStore from 'expo-secure-store';
import * as Device from 'expo-device';
import { Platform } from 'react-native';
import { ApiError } from '../../types/api';

// --- NEW IMPORTS ---
import { useAuthStore } from '../../store/authStore';
import { NavigationContainerRef } from '@react-navigation/native';
// -------------------

// --- NEW GLOBAL NAVIGATION HELPER (Needed for redirects outside React components) ---
let navigatorRef: NavigationContainerRef<any> | null = null;
export const setGlobalNavigator = (navRef: NavigationContainerRef<any>) => {
  navigatorRef = navRef;
};
// --------------------------------------------------------------------------------

// DEVELOPMENT: Use your local machine's IP address
// Find it with: ipconfig (Windows) or ifconfig (Mac/Linux)
// Replace 192.168.1.100 with YOUR machine's IP address
const USE_NGROK = process.env.EXPO_PUBLIC_USE_NGROK === 'true';
const NGROK_URL = process.env.EXPO_PUBLIC_API_URL_NGROK; // ✅ FIXED: Match .env variable name
const LOCAL_URL = process.env.EXPO_PUBLIC_API_URL || 'http://192.168.100.3:3000';

const API_BASE_URL = __DEV__ 
  ? (USE_NGROK ? NGROK_URL : LOCAL_URL)
  : process.env.EXPO_PUBLIC_API_URL || 'https://api.kora.com';

class ApiClient {
  private client: AxiosInstance;
  private deviceFingerprint: string | null = null;

  constructor() {
    this.client = axios.create({
      baseURL: API_BASE_URL,
      timeout: 15000,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    this.initializeDeviceFingerprint();
    this.setupInterceptors();
  }

  /**
   * Generate unique device fingerprint for security
   */
  private async initializeDeviceFingerprint() {
    try {
      // Try to get existing fingerprint
      let fingerprint = await SecureStore.getItemAsync('deviceFingerprint');
      
      if (!fingerprint) {
        // Generate new fingerprint from device info
        const deviceInfo = {
          brand: Device.brand || 'unknown',
          model: Device.modelId || 'unknown',
          os: Platform.OS,
          osVersion: Platform.Version,
        };
        fingerprint = JSON.stringify(deviceInfo);
        await SecureStore.setItemAsync('deviceFingerprint', fingerprint);
      }
      this.deviceFingerprint = fingerprint;
      
    } catch (error) {
      console.error('Error initializing device fingerprint:', error);
      this.deviceFingerprint = 'default_fingerprint';
    }
  }

  private setupInterceptors() {
    // Request interceptor: Attach token and device fingerprint
    this.client.interceptors.request.use(async (config) => {
      // Try regular access token first
      let accessToken = await SecureStore.getItemAsync('accessToken');

      // If no regular token, try temp token (for signup flow)
      if (!accessToken) {
        accessToken = await SecureStore.getItemAsync('tempAccessToken');
        if (accessToken) {
          console.log('Using temp token for authentication');
        }
      }

      if (accessToken) {
        config.headers.Authorization = `Bearer ${accessToken}`;
      }
      if (this.deviceFingerprint) {
        config.headers['X-Device-Fingerprint'] = this.deviceFingerprint;
      }
      return config;
    });

    // Response interceptor: Handle token refresh and 401 error
    this.client.interceptors.response.use(
      (response) => response,
      async (error: AxiosError) => {
        const originalRequest = error.config;

        // --- 401 GLOBAL HANDLING LOGIC ---
        if (error.response?.status === 401 && originalRequest && !(originalRequest as any)._retry) {
            
            // Check if this is the refresh request itself failing (to prevent loop)
            if (originalRequest.url?.includes('/auth/refresh')) {
                // If refresh token fails, force immediate logout and redirect
                useAuthStore.getState().immediateLogout();
                this.clearAuth(); // Clear secure storage asynchronously
                if (navigatorRef?.isReady()) {
                    // Navigate to the 'Auth' stack
                    try {
                        navigatorRef.reset({
                            index: 0,
                            routes: [{ name: 'Auth' }],
                        });
                    } catch (navError) {
                        console.error('Navigation reset failed:', navError);
                        // Fallback: try to navigate directly
                        try {
                            navigatorRef.navigate('Auth');
                        } catch (navError2) {
                            console.error('Direct navigation also failed:', navError2);
                        }
                    }
                }
                return Promise.reject(this.handleError(error));
            }
            
            // For ALL OTHER 401s (expired access token):
            // 1. Mark request for retry
            (originalRequest as any)._retry = true;

            try {
                // 2. Attempt token refresh
                const refreshToken = await SecureStore.getItemAsync('refreshToken');
                console.log('Token refresh - refreshToken:', refreshToken ? 'FOUND' : 'NOT FOUND');

                if (!refreshToken) {
                    console.error('Token refresh failed: No refresh token available in SecureStore');
                    throw new Error('No refresh token available');
                }

                console.log('Attempting token refresh with device fingerprint:', this.deviceFingerprint);

                const { data } = await axios.post<{ accessToken: string }>(
                    `${API_BASE_URL}/auth/refresh`,
                    {
                        refreshToken: refreshToken,
                        deviceFingerprint: this.deviceFingerprint
                    },
                    {
                        headers: {
                            Authorization: `Bearer ${refreshToken}`,
                        },
                    }
                );

                if (__DEV__) {
                  console.log('Token refresh response:', { success: true, tokenLength: data.accessToken?.length });
                }
                
                // 3. Save new token
                await SecureStore.setItemAsync('accessToken', data.accessToken);

                // 4. Update header for original request and retry
                originalRequest.headers.Authorization = `Bearer ${data.accessToken}`;
                return this.client(originalRequest);

            } catch (refreshError) {
                // 5. If refresh fails, log out and redirect
                console.error('Token refresh failed. Logging out.');
                useAuthStore.getState().immediateLogout();
                await this.clearAuth();
                if (navigatorRef?.isReady()) {
                    // Navigate to the 'Auth' stack
                    try {
                        navigatorRef.reset({
                            index: 0,
                            routes: [{ name: 'Auth' }],
                        });
                    } catch (navError) {
                        console.error('Navigation reset failed:', navError);
                        // Fallback: try to navigate directly
                        try {
                            navigatorRef.navigate('Auth');
                        } catch (navError2) {
                            console.error('Direct navigation also failed:', navError2);
                        }
                    }
                }
                // Reject the promise to stop the original failed request
                throw this.handleError(refreshError);
            }
        }
        // --- END 401 GLOBAL HANDLING LOGIC ---

        // Handle general errors (not 401 token issues)
        throw this.handleError(error);
      }
    );
  }

  private handleError(error: any): ApiError {
    return handleApiError(error);
  }

  private async clearAuth() {
    await SecureStore.deleteItemAsync('accessToken');
    await SecureStore.deleteItemAsync('refreshToken');
    // Note: sessionToken clearing should be handled by authStore's clearAuth/logout if used
  }

  // Public methods
  get<T>(url: string, params?: any) {
    return this.client.get<T>(url, { params });
  }

  post<T>(url: string, data?: any) {
    return this.client.post<T>(url, data);
  }

  put<T>(url: string, data?: any) {
    return this.client.put<T>(url, data);
  }

  delete<T>(url: string) {
    return this.client.delete<T>(url);
  }
}

export const apiClient = new ApiClient();