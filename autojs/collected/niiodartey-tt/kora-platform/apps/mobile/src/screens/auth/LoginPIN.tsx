// apps/mobile/src/screens/auth/LoginPIN.tsx
import React, { useState, useRef, useEffect } from 'react';
import {
  View,
  Text,
  TextInput,
  StyleSheet,
  TouchableOpacity,
  ActivityIndicator,
  KeyboardAvoidingView,
  Platform,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { ArrowLeft, Fingerprint, FaceMask } from 'phosphor-react-native';
import * as LocalAuthentication from 'expo-local-authentication';
import * as SecureStore from 'expo-secure-store';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import { authApi } from '../../services/api/auth';
import { useAuthStore } from '../../store/authStore';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

const PIN_LENGTH = 4;

type LoginPINRouteProp = RouteProp<any, 'LoginPIN'>;

/**
 * CRITICAL FIX: Check biometric preference from local storage
 * instead of calling backend API (which requires authentication)
 */
const checkBiometricEnabledStatus = async (phone: string): Promise<{ isEnabled: boolean }> => {
  console.log(`📡 Checking locally stored biometric preference for phone: ${phone}`);
  
  try {
    // OPTION 1: Check phone-specific biometric preference
    const phoneKey = `biometric_enabled_${phone}`;
    const storedPreference = await SecureStore.getItemAsync(phoneKey);
    
    if (storedPreference === 'true') {
      console.log('✅ Biometric enabled for this phone (local storage)');
      return { isEnabled: true };
    }
    
    // OPTION 2: Check general biometric preference (fallback)
    const generalPreference = await SecureStore.getItemAsync('biometricEnabled');
    if (generalPreference === 'true') {
      console.log('✅ Biometric enabled (general preference)');
      return { isEnabled: true };
    }
    
    console.log('ℹ️ No biometric preference found in local storage');
    return { isEnabled: false };
  } catch (error) {
    console.error('❌ Error checking biometric preference:', error);
    return { isEnabled: false };
  }
};

export default function LoginPIN() {
  const navigation = useNavigation();
  const route = useRoute<LoginPINRouteProp>();
  const phone = route.params?.phone || ''; 
  const { setUser } = useAuthStore();

  const [pin, setPin] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [isBiometricAvailable, setIsBiometricAvailable] = useState(false);
  const [isBiometricEnabled, setIsBiometricEnabled] = useState(false);
  const [biometricType, setBiometricType] = useState<'fingerprint' | 'faceId' | null>(null);

  const pinInputs = useRef<Array<TextInput | null>>([]);
  
  const formatPhoneDisplay = (value: string) => {
    if (!value) return '';
    let digits = value.replace(/\D/g, '');
    while (digits.length > 0 && digits.startsWith('0')) {
        digits = digits.substring(1);
    }
    digits = digits.slice(0, 9); 
    if (digits.length <= 2) return digits;
    if (digits.length <= 5) return `${digits.slice(0, 2)} ${digits.slice(2)}`;
    return `${digits.slice(0, 2)} ${digits.slice(2, 5)} ${digits.slice(5, 9)}`;
  };
  
  const checkBiometricStatus = async () => {
    try {
      // STEP 1: Check device capability (local check - no API call)
      const hasHardware = await LocalAuthentication.hasHardwareAsync();
      const isEnrolled = await LocalAuthentication.isEnrolledAsync();

      if (hasHardware && isEnrolled) {
        setIsBiometricAvailable(true);
        
        // Determine biometric type
        const supportedTypes = await LocalAuthentication.supportedAuthenticationTypesAsync();
        if (supportedTypes.includes(LocalAuthentication.AuthenticationType.FINGERPRINT)) {
          setBiometricType('fingerprint');
        } else if (supportedTypes.includes(LocalAuthentication.AuthenticationType.FACIAL_RECOGNITION)) {
          setBiometricType('faceId');
        }
        
        // STEP 2: Check locally stored biometric preference (no API call)
        const localCheck = await checkBiometricEnabledStatus(phone);
        setIsBiometricEnabled(localCheck.isEnabled);
        
        console.log('✅ Biometric check complete:', {
          available: true,
          enabled: localCheck.isEnabled,
          type: biometricType
        });

      } else {
        console.log('ℹ️ Biometric not available on device');
        setIsBiometricAvailable(false);
        setIsBiometricEnabled(false);
      }
    } catch (error) {
      console.error('❌ Biometric check failed:', error);
      setIsBiometricAvailable(false);
      setIsBiometricEnabled(false);
    }
  };

  useEffect(() => {
    checkBiometricStatus();
  }, []);

  const handlePinChange = (text: string, index: number) => {
    const digit = text.replace(/\D/g, '').slice(-1);

    const newPin = pin.slice(0, index) + digit + pin.slice(index + 1);
    setPin(newPin);

    if (digit) {
      if (index < PIN_LENGTH - 1) {
        pinInputs.current[index + 1]?.focus();
      } else {
        pinInputs.current[index]?.blur();
        if (newPin.length === PIN_LENGTH) {
            handleVerifyPIN(newPin);
        }
      }
    } else if (text === '') {
      if (index > 0) {
        pinInputs.current[index - 1]?.focus();
      }
    }
  };
  
  const handleVerifyPIN = async (finalPin: string) => {
    if (finalPin.length !== PIN_LENGTH || isLoading) return;

    setIsLoading(true);
    setErrorMessage('');

    try {
      const apiPhone = `0${phone}`; 
      const response = await authApi.loginWithPIN(apiPhone, finalPin);

      if (response.success && response.data?.user) {
        // CRITICAL: Store biometric preference after successful login
        const user = response.data.user;
        
        if (user.biometricEnabled) {
          // Store phone-specific preference
          const phoneKey = `biometric_enabled_${phone}`;
          await SecureStore.setItemAsync(phoneKey, 'true');
          
          // Store general preference as backup
          await SecureStore.setItemAsync('biometricEnabled', 'true');
          
          console.log('✅ Biometric preference stored for future logins');
        } else {
          // Clear biometric preference if disabled
          const phoneKey = `biometric_enabled_${phone}`;
          await SecureStore.deleteItemAsync(phoneKey);
          console.log('ℹ️ Biometric preference cleared');
        }
        
        setUser(user);
      } else {
        setPin('');
        pinInputs.current[0]?.focus();
        setErrorMessage(response.message || 'Incorrect PIN. Please try again.');
        setShowErrorModal(true);
      }
    } catch (apiError: any) {
      console.error('Login PIN Verify Error:', apiError);
      setPin('');
      pinInputs.current[0]?.focus();
      
      // CRITICAL FIX: Parse account locked error from backend
      let errorMsg = apiError.message || 'Network error during PIN verification. Please try again.';
      
      // Check if this is an account locked error
      if (errorMsg.includes('Account locked')) {
        // Extract the time remaining from the error message
        const match = errorMsg.match(/Try again in (\d+) minute/);
        if (match) {
          const minutes = match[1];
          errorMsg = `Too many failed attempts. Your account is locked for ${minutes} minute${minutes === '1' ? '' : 's'}. Please try again later or use "Forgot PIN".`;
        } else {
          errorMsg = 'Too many failed attempts. Your account is temporarily locked. Please try again later or use "Forgot PIN".';
        }
      }
      // Check if this is invalid PIN error
      else if (errorMsg.includes('Invalid PIN')) {
        errorMsg = 'Incorrect PIN. Please try again. Your account will be locked after 5 failed attempts.';
      }
      
      setErrorMessage(errorMsg);
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };

  const handleBiometricLogin = async () => {
    if (isLoading || !isBiometricEnabled) return;

    const authResult = await LocalAuthentication.authenticateAsync({
      promptMessage: `Log in with ${biometricType === 'faceId' ? 'Face ID' : 'Fingerprint'}`,
      cancelLabel: 'Use PIN',
      disableDeviceFallback: true,
      fallbackLabel: '', 
    });

    if (!authResult.success) {
      console.log('Biometric authentication failed or cancelled:', authResult.error);
      return; 
    }
    
    setIsLoading(true);

    try {
      const apiPhone = `0${phone}`;
      const response = await authApi.biometricLogin(apiPhone);
      
      if (response.success && response.data?.user) {
        // CRITICAL: Store biometric preference after successful biometric login
        const user = response.data.user;
        
        if (user.biometricEnabled) {
          const phoneKey = `biometric_enabled_${phone}`;
          await SecureStore.setItemAsync(phoneKey, 'true');
          await SecureStore.setItemAsync('biometricEnabled', 'true');
          console.log('✅ Biometric preference stored after biometric login');
        }
        
        setUser(user);
      } else {
        setErrorMessage(response.message || 'Biometric login failed on the server. Please use your PIN.');
        setShowErrorModal(true);
      }
    } catch (apiError: any) {
      console.error('❌ Biometric Login Error:', apiError);
      setErrorMessage(apiError.message || 'A network error occurred during biometric login.');
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };

  const handleForgotPassword = () => {
    navigation.navigate('LoginOTPVerify' as never, { phone } as never);
  };

  const handleGoBack = () => {
    navigation.goBack();
  };
  
  const BiometricIcon = biometricType === 'faceId' ? FaceMask : Fingerprint;
  const biometricText = biometricType === 'faceId' ? 'Face ID' : 'Fingerprint';
  const maskedPhoneDisplay = formatPhoneDisplay(phone);

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <View style={styles.content}>
          
          <TouchableOpacity onPress={handleGoBack} style={styles.backButton} disabled={isLoading}>
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>

          <View style={styles.headerContainer}>
            <Text style={styles.title}>Enter PIN</Text>
            <Text style={styles.subtitle}>
              Accessing <Text style={styles.phoneText}>+233 {maskedPhoneDisplay}</Text>
            </Text>
          </View>

          <View style={styles.pinContainer}>
            {Array(PIN_LENGTH).fill(0).map((_, index) => (
              <TextInput
                key={index}
                ref={el => (pinInputs.current[index] = el)}
                style={[
                  styles.pinInput,
                  pin.length > index && styles.pinInputFilled,
                ]}
                keyboardType="number-pad"
                maxLength={1}
                value={pin[index] || ''}
                onChangeText={text => handlePinChange(text, index)}
                secureTextEntry
                caretHidden
                editable={!isLoading}
                autoFocus={index === 0 && !isLoading}
                pointerEvents={isLoading ? 'none' : 'auto'}
              />
            ))}
          </View>

          {isLoading ? (
            <View style={styles.loadingContainer}>
              <ActivityIndicator size="small" color={colors.primary.royalBlue} />
              <Text style={styles.loadingText}>Verifying PIN...</Text>
            </View>
          ) : null}

          {isBiometricAvailable && isBiometricEnabled && !isLoading ? (
            <TouchableOpacity onPress={handleBiometricLogin} style={styles.biometricButton}>
              <BiometricIcon size={20} color={colors.primary.royalBlue} weight="light" />
              <Text style={styles.biometricText}>Log in with {biometricText}</Text>
            </TouchableOpacity>
          ) : null}

          <TouchableOpacity onPress={handleForgotPassword} style={styles.forgotButton}>
            <Text style={styles.forgotText}>Forgot PIN?</Text>
          </TouchableOpacity>

        </View>
        
        <PremiumModal
          visible={showErrorModal}
          onClose={() => setShowErrorModal(false)}
          type="error"
          title="Login Failed"
          message={errorMessage}
          primaryButtonText="Try Again"
          onPrimaryPress={() => setShowErrorModal(false)}
          secondaryButtonText="Use OTP"
          onSecondaryPress={() => {
            setShowErrorModal(false);
            handleForgotPassword();
          }}
          showCloseButton={false}
        />
      </KeyboardAvoidingView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  content: {
    flex: 1,
    padding: spacing.xl,
    alignItems: 'center',
  },
  backButton: {
    alignSelf: 'flex-start',
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.full,
    backgroundColor: colors.neutral.white,
    ...shadows.sm,
    marginBottom: spacing.xl,
  },
  headerContainer: {
    alignItems: 'center',
    marginBottom: spacing['2xl'],
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
    marginBottom: spacing.xs,
  },
  subtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    textAlign: 'center',
  },
  phoneText: {
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
  },
  pinContainer: {
    flexDirection: 'row',
    justifyContent: 'center',
    gap: spacing.md,
    marginBottom: spacing.xl,
  },
  pinInput: {
    width: 64,
    height: 72,
    borderWidth: 2,
    borderColor: colors.border.default,
    borderRadius: borderRadius.lg,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    textAlign: 'center',
    backgroundColor: colors.neutral.white,
    color: colors.text.primary,
  },
  pinInputFilled: {
    borderColor: colors.primary.royalBlue,
  },
  loadingContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    gap: spacing.sm,
    marginBottom: spacing.lg,
  },
  loadingText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.primary.royalBlue,
  },
  biometricButton: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.sm,
    backgroundColor: colors.background.glass,
    paddingVertical: spacing.md,
    paddingHorizontal: spacing.xl,
    borderRadius: borderRadius.full,
    marginBottom: spacing.lg,
    ...shadows.sm,
  },
  biometricText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
  },
  forgotButton: {
    padding: spacing.sm,
  },
  forgotText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
    textDecorationLine: 'underline',
  },
});