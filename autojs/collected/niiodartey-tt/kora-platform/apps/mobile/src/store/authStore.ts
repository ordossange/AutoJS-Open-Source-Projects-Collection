// apps/mobile/src/store/authStore.ts
import { create } from 'zustand';
import * as SecureStore from 'expo-secure-store';

interface User {
  id: string;
  phone: string;
  firstName?: string;
  lastName?: string;
  legalName?: string;
  email?: string;
  status: string;
  kycStatus: string;
  role: string;
  biometricEnabled: boolean;
  phoneVerified: boolean;
  nameVerified: boolean;
}

interface AuthState {
  user: User | null;
  isAuthenticated: boolean;
  isLoading: boolean;
  
  // New: Status indicating if the user has a temporary token (signup flow)
  hasTempToken: boolean;

  // Actions
  setUser: (user: User) => void;
  clearAuth: () => Promise<void>;
  logout: (apiLogoutCallback?: () => Promise<void>) => Promise<void>;
  checkAuth: (apiGetCurrentUserCallback: () => Promise<User>) => Promise<void>;
  immediateLogout: () => void;
  
  // New: Check if user is in signup flow
  isInSignupFlow: () => Promise<boolean>;
}

export const useAuthStore = create<AuthState>((set, get) => ({
  user: null,
  isAuthenticated: false,
  isLoading: true,
  hasTempToken: false, // Initialize new state

  setUser: (user) => {
    console.log('✅ Setting user in auth store:', user.id);
    set({ user, isAuthenticated: true, hasTempToken: false }); // Ensure hasTempToken is false on successful login
  },

  clearAuth: async () => {
    console.log('🧹 Clearing authentication...');
    
    // Clear local state first (synchronous)
    set({ user: null, isAuthenticated: false, hasTempToken: false });
    
    // Then clear secure storage
    await Promise.all([
      SecureStore.deleteItemAsync('accessToken'),
      SecureStore.deleteItemAsync('refreshToken'),
      SecureStore.deleteItemAsync('sessionToken'),
      SecureStore.deleteItemAsync('tempAccessToken'),
      SecureStore.deleteItemAsync('tempRefreshToken'),
    ]);
    console.log('✅ Secure storage cleared');
  },

  immediateLogout: () => {
    console.log('⚡ Immediate logout - clearing state only');
    set({ user: null, isAuthenticated: false, hasTempToken: false });
  },

  logout: async (apiLogoutCallback) => {
    console.log('🚪 Full logout initiated...');
    // Clear state immediately
    get().immediateLogout();

    // Clear tokens in background
    await get().clearAuth();

    // Call API logout if provided
    if (apiLogoutCallback) {
      try {
        await apiLogoutCallback();
      } catch (error) {
        console.warn('⚠️ API logout failed (may already be logged out):', error);
      }
    }
    console.log('✅ Logout sequence complete');
  },

  checkAuth: async (apiGetCurrentUserCallback) => {
    console.log('🔍 Running Auth Check...');
    set({ isLoading: true });
    
    try {
      const [accessToken, refreshToken, tempToken] = await Promise.all([
        SecureStore.getItemAsync('accessToken'),
        SecureStore.getItemAsync('refreshToken'),
        SecureStore.getItemAsync('tempAccessToken'),
      ]);
      
      set({
        // Update hasTempToken state
        hasTempToken: !!tempToken,
      });
      
      // Only authenticated if we have REAL tokens, not temp tokens
      if (accessToken && !tempToken) {
        try {
          console.log('📡 Fetching current user...');
          const user = await apiGetCurrentUserCallback();
          console.log('✅ User authenticated:', user.id);
          set({ user, isAuthenticated: true, hasTempToken: false });
        } catch (error) {
          console.error('❌ Token validation failed:', error);
          
          // CRITICAL FIX: Token invalid or expired - use comprehensive clearAuth method 
          // to ensure ALL tokens (access, refresh, session, temp) are removed.
          await get().clearAuth(); 
          
          // Note: clearAuth also updates the store state to logged out (user: null, isAuthenticated: false)
          console.log('✅ Authentication failure handled via full cleanup.');
        }
      } else if (tempToken) {
        console.log('⏳ User in signup flow (has temp token)');
        set({ user: null, isAuthenticated: false, hasTempToken: true });
      } else {
        console.log('❌ No valid tokens found');
        set({ user: null, isAuthenticated: false, hasTempToken: false });
      }
    } catch (error) {
      console.error('❌ Auth check error:', error);
      set({ user: null, isAuthenticated: false, hasTempToken: false });
    } finally {
      set({ isLoading: false });
      console.log('✅ Auth check complete');
    }
  },
  
  isInSignupFlow: async () => {
    try {
      const tempToken = await SecureStore.getItemAsync('tempAccessToken');
      return !!tempToken;
    } catch (error) {
      console.error('Error checking signup flow:', error);
      return false;
    }
  },
}));