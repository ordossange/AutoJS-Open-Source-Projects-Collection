// apps/mobile/src/screens/auth/Login.tsx
import React, { useState, useEffect } from 'react'; 
import {
  View,
  Text,
  TextInput,
  KeyboardAvoidingView,
  Platform,
  ScrollView,
  StyleSheet,
  TouchableOpacity,
  ActivityIndicator, 
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useIsFocused } from '@react-navigation/native'; 
// FIX: Reverted to the correct, non-direct import path for phosphor-react-native
import { ArrowLeft, CheckCircle, Lock, ShieldCheck, User } from 'phosphor-react-native';
import AnimatedButton from '../../components/atoms/AnimatedButton';
// NOTE: authApi must expose a clearLastUsedPhone() method for this fix to work.
import { authApi } from '../../services/api/auth'; 
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem'; // New design system

const LOGIN_PIN_ROUTE = 'LoginPIN';

const format9DigitLocalPhone = (value: string) => {
  const digits = value.replace(/\D/g, '').slice(0, 9);
  if (digits.length === 0) return '';
  if (digits.length <= 2) return digits;
  if (digits.length <= 5) return `${digits.slice(0, 2)} ${digits.slice(2)}`;
  return `${digits.slice(0, 2)} ${digits.slice(2, 5)} ${digits.slice(5, 9)}`;
};

const format10DigitLocalPhone = (value: string) => {
  const digits = value.replace(/\D/g, '').slice(0, 10);
  if (digits.length === 0) return '';
  if (digits.length <= 3) return digits;
  if (digits.length <= 6) return `${digits.slice(0, 3)} ${digits.slice(3)}`;
  return `${digits.slice(0, 3)} ${digits.slice(3, 6)} ${digits.slice(6, 10)}`;
};

const get9DigitLocalPhone = (fullPhone: string | null): string => {
  if (!fullPhone) return '';
  let digits = fullPhone.replace(/\D/g, '');
  if (digits.startsWith('233')) {
    digits = digits.substring(3);
  }
  while (digits.length > 0 && digits.startsWith('0')) {
    digits = digits.substring(1);
  }
  // Ensure we return exactly 9 digits for consistency with formatting
  return digits.slice(0, 9); 
}

export default function Login() {
  const navigation = useNavigation();
  const isFocused = useIsFocused(); 
  
  const [phone, setPhone] = useState('');
  const [error, setError] = useState('');
  const [isInitialLoading, setIsInitialLoading] = useState(true); 
  const [isApiLoading, setIsApiLoading] = useState(false);
  const [lastUsedPhone, setLastUsedPhone] = useState<string | null>(null);

  useEffect(() => {
    const checkLastUsedPhone = async () => {
      if (isFocused) {
        // Reset state only if coming back to the screen
        setError('');
        setIsApiLoading(false);
        setPhone('');
        
        try {
          // This fetches the phone from local storage (AsyncStorage), which persists.
          const storedPhone = await authApi.getLastUsedPhone();
          if (storedPhone) {
            setLastUsedPhone(storedPhone);
          } else {
            setLastUsedPhone(null);
          }
        } catch (e) {
          console.error('Failed to retrieve last used phone:', e);
          setLastUsedPhone(null);
        } finally {
          setIsInitialLoading(false);
        }
      }
    };
    checkLastUsedPhone();
  }, [isFocused]);

  const handlePhoneChange = (text: string) => {
    const digits = text.replace(/\D/g, '');
    if (digits.length <= 10) {
      setPhone(digits);
      if (error) setError('');
    }
  };

  // This function clears the local storage item and resets component state to show the main form.
  const handleStartNewLogin = async () => {
    setLastUsedPhone(null);
    setPhone('');
    setIsInitialLoading(false);
    setError('');
    
    // THE CRITICAL STEP: Clear the locally stored phone number.
    try {
        await authApi.clearLastUsedPhone(); 
    } catch (e) {
        console.error('Failed to clear last used phone from storage:', e);
    }
  };


  const handleQuickPinLogin = () => {
    if (lastUsedPhone) {
      const local9DigitPhone = get9DigitLocalPhone(lastUsedPhone);
      // Validate it's exactly 9 digits
      if (local9DigitPhone.length === 9 && /^\d{9}$/.test(local9DigitPhone)) {
        navigation.navigate(LOGIN_PIN_ROUTE as never, { phone: local9DigitPhone } as never);
      } else {
        console.warn('Stored last used phone number is corrupted. Starting new login.');
        handleStartNewLogin(); 
      }
    }
  };
  

  const handleContinue = async () => {
    if (phone.length !== 10) {
      setError('Please enter a valid 10-digit phone number');
      return;
    }
    
    setIsApiLoading(true);
    setError('');

    try {
      // Format to API format: 0XXXXXXXXX (10 digits starting with 0)
      const apiPhone = phone.startsWith('0') ? phone : `0${phone}`;
      const userExists = await authApi.checkIfUserExists(apiPhone);

      // Extract 9-digit local format by removing leading 0
      const localPhone = apiPhone.startsWith('0') ? apiPhone.substring(1) : apiPhone;

      if (userExists) {
        navigation.navigate(LOGIN_PIN_ROUTE as never, { phone: localPhone } as never);
      } else {
        const response = await authApi.sendSignupOTP(apiPhone); 
        if (response.success) {
          navigation.navigate('SignupOTPVerify' as never, { phone: localPhone } as never); 
        } else {
          setError(response.message || 'Login failed. Please check your number and try again.');
        }
      }

    } // In SignupPhoneEntry.tsx handleContinue()
      catch (error: any) {
        console.error('❌ sendSignupOTP error:', error);
        
        let errorMessage = 'Could not connect to the server. Please check your network and try again.';
        
        // Handle 502 specifically
        if (error.statusCode === 502 || error.code === 'HTTP_502') {
          errorMessage = 'Our servers are temporarily unavailable. Please try again in a few moments.';
        }
        // Handle 503 (Service Unavailable)
        else if (error.statusCode === 503 || error.code === 'HTTP_503') {
          errorMessage = 'Service maintenance in progress. Please try again shortly.';
        }
        // Handle timeout
        else if (error.code === 'ECONNABORTED') {
          errorMessage = 'Request timeout. Please check your internet connection and try again.';
        }
        else if (error.message) {
          errorMessage = error.message;
        }
        
        setError(errorMessage);
      } finally {
      setIsApiLoading(false);
    }
  };
  
  if (isInitialLoading) {
    return (
      <SafeAreaView style={styles.loadingContainer}>
        <ActivityIndicator size="large" color={colors.primary.royalBlue} />
        <Text style={styles.loadingText}>Checking session...</Text>
      </SafeAreaView>
    );
  }
  
  if (lastUsedPhone) {
    const local9DigitPhone = get9DigitLocalPhone(lastUsedPhone);
    
    return (
      <SafeAreaView style={styles.container} edges={['top']}>
        <View style={styles.quickLoginContent}>
          <View style={styles.header}>
            {/* FIX: The back button in the Quick Login state should trigger the same logic as 'Start a new login'
                to clear the state and show the full form, rather than navigating back in the stack. */}
            <TouchableOpacity onPress={handleStartNewLogin} style={styles.backButton}>
              <ArrowLeft size={24} color={colors.text.primary} weight="light" />
            </TouchableOpacity>
          </View>
          
          <View style={styles.quickLoginCard}>
            <User size={48} color={colors.primary.royalBlue} weight="light" style={styles.quickIcon} />
            <Text style={styles.title}>Welcome Back</Text>
            <Text style={styles.subtitle}>Quick login for:</Text>
            <Text style={styles.quickPhoneText}>+233 {format9DigitLocalPhone(local9DigitPhone)}</Text>
            <AnimatedButton
              title="Enter PIN"
              onPress={handleQuickPinLogin}
              variant="primary"
              size="lg"
              fullWidth
              style={styles.quickButton}
            />
          </View>
          
          <TouchableOpacity onPress={handleStartNewLogin} style={styles.startNewButton}>
            <Text style={styles.footerLink}>Not you? Start a new login</Text>
          </TouchableOpacity>
        </View>
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <ScrollView contentContainerStyle={styles.scrollContent}>
          <View style={styles.header}>
            <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
              <ArrowLeft size={24} color={colors.text.primary} weight="light" />
            </TouchableOpacity>
          </View>

          <View style={styles.phoneLoginCard}>
            <Text style={styles.title}>Welcome Back</Text>
            <Text style={styles.subtitle}>Sign in or continue your journey</Text>

            <View style={styles.phoneContainer}>
              <View style={styles.countryCodePill}>
                <Text style={styles.flagText}>🇬🇭</Text>
                <Text style={styles.countryCodeText}>+233</Text>
              </View>
              <View style={styles.inputWrapper}>
                <TextInput
                  style={[styles.phoneInput, error ? styles.phoneInputError : null]}
                  placeholder="024 123 4567"
                  placeholderTextColor={colors.text.muted}
                  value={format10DigitLocalPhone(phone)} 
                  onChangeText={handlePhoneChange}
                  keyboardType="phone-pad"
                  maxLength={12}
                  autoFocus={!lastUsedPhone}
                />
                {phone.length === 10 && (
                  <CheckCircle size={20} color={colors.accent.mintSage} weight="light" style={styles.checkIcon} />
                )}
              </View>
            </View>

            {error ? (
              <View style={styles.errorContainer}>
                <ShieldCheck size={16} color={colors.error.red} weight="light" />
                <Text style={styles.errorText}>{error}</Text>
              </View>
            ) : (
              <View style={styles.hintContainer}>
                <Lock size={14} color={colors.text.muted} weight="light" />
                <Text style={styles.hintText}>Your number is secure with us</Text>
              </View>
            )}

            <AnimatedButton
              title={isApiLoading ? 'Checking...' : 'Continue'}
              onPress={handleContinue}
              variant="primary"
              size="lg"
              fullWidth
              disabled={phone.length !== 10 || isApiLoading}
              style={{ marginTop: spacing.xl }}
            />
          </View>

          <View style={styles.footer}>
            <Text style={styles.footerText}>Don't have an account? </Text>
            <TouchableOpacity onPress={() => navigation.navigate('SignupPhoneEntry' as never)}>
              <Text style={styles.footerLink}>Sign Up</Text>
            </TouchableOpacity>
          </View>
        </ScrollView>
      </KeyboardAvoidingView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  quickLoginContent: {
    flex: 1,
    padding: spacing.xl,
    justifyContent: 'center',
    alignItems: 'center',
  },
  quickLoginCard: {
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.xl,
    padding: spacing['2xl'],
    alignItems: 'center',
    ...shadows.sm,
    width: '100%',
  },
  quickIcon: {
    marginBottom: spacing.lg,
  },
  quickButton: {
    marginTop: spacing.lg,
  },
  quickPhoneText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xl,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.lg,
  },
  startNewButton: {
    marginTop: spacing['2xl'],
  },
  loadingContainer: {
    flex: 1,
    backgroundColor: colors.background.default,
    justifyContent: 'center',
    alignItems: 'center',
  },
  loadingText: {
    marginTop: spacing.md,
    color: colors.primary.royalBlue,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.regular,
  },
  scrollContent: {
    flexGrow: 1,
    padding: spacing.xl,
  },
  header: {
    paddingVertical: spacing.md,
  },
  backButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.full,
    backgroundColor: colors.neutral.white,
    ...shadows.sm,
  },
  phoneLoginCard: {
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.xl,
    padding: spacing['2xl'],
    alignItems: 'center',
    ...shadows.sm,
    marginTop: spacing['3xl'],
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
    fontWeight: typography.weight.regular,
    color: colors.text.secondary,
    textAlign: 'center',
    marginBottom: spacing.lg,
  },
  phoneContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: spacing.md,
    gap: spacing.sm,
    width: '100%',
  },
  countryCodePill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.xs,
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.lg,
    paddingVertical: 14,
    paddingHorizontal: spacing.md,
    borderWidth: 2,
    borderColor: colors.border.default,
  },
  flagText: {
    fontSize: typography.fontSize.body,
  },
  countryCodeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
  },
  inputWrapper: {
    flex: 1,
    position: 'relative',
  },
  phoneInput: {
    flex: 1,
    backgroundColor: colors.background.default,
    borderWidth: 2,
    borderColor: colors.border.default,
    borderRadius: borderRadius.lg,
    paddingVertical: 14,
    paddingHorizontal: spacing.md,
    paddingRight: 40,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.regular,
    color: colors.text.primary,
  },
  phoneInputError: {
    borderColor: colors.error.red,
    backgroundColor: '#FEF2F2',
  },
  checkIcon: {
    position: 'absolute',
    right: spacing.md,
    top: '50%',
    marginTop: -10,
  },
  errorContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.xs,
    backgroundColor: '#FEF2F2',
    paddingVertical: spacing.sm,
    paddingHorizontal: spacing.md,
    borderRadius: borderRadius.md,
    marginBottom: spacing.sm,
    width: '100%',
  },
  errorText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.error.red,
    flex: 1,
  },
  hintContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.xs,
    marginBottom: spacing.lg,
    width: '100%',
  },
  hintText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  footer: {
    flexDirection: 'row',
    justifyContent: 'center',
    alignItems: 'center',
    marginTop: 'auto',
    marginBottom: spacing.xl,
  },
  footerText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
  },
  footerLink: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
  },
});