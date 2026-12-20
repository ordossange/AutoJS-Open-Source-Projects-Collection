// apps/mobile/src/screens/auth/SignupPhoneEntry.tsx
import React, { useState } from 'react';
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
import { useNavigation } from '@react-navigation/native';
// ✅ FIX #1: Import Path Bug - Use top-level imports
import { ArrowLeft, Check, CheckCircle, Lock, ShieldCheck } from 'phosphor-react-native';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import { authApi } from '../../services/api/auth';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

export default function SignupPhoneEntry() {
  const navigation = useNavigation();
  const [phone, setPhone] = useState('');
  const [error, setError] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [acceptedTerms, setAcceptedTerms] = useState(false);

  const handlePhoneChange = (text: string) => {
    const digits = text.replace(/\D/g, '');
    if (digits.length <= 10) {
      setPhone(digits);
      if (error) setError('');
    }
  };

  const formatPhoneDisplay = (value: string) => {
    const digits = value.replace(/\D/g, '').slice(0, 10);
    if (digits.length === 0) return '';
    if (digits.length <= 3) return digits;
    if (digits.length <= 6) return `${digits.slice(0, 3)} ${digits.slice(3)}`;
    return `${digits.slice(0, 3)} ${digits.slice(3, 6)} ${digits.slice(6, 10)}`;
  };

  const handleToggleTerms = () => {
    setAcceptedTerms((prev) => {
      if (!prev && error === 'Please accept the terms and conditions') {
        setError('');
      }
      return !prev;
    });
  };

  const handleContinue = async () => {
    // Validate phone length
    if (phone.length !== 10) {
      setError('Please enter a valid 10-digit phone number');
      return;
    }

    // Validate terms acceptance
    if (!acceptedTerms) {
      setError('Please accept the terms and conditions');
      return;
    }

    setIsLoading(true);
    setError('');

    try {
      // ✅ FIX #2: Phone Formatting - Format to API format (0XXXXXXXXX) before API call
      // The phone state is already 10 digits from the input validation
      const apiPhone = phone.startsWith('0') ? phone : `0${phone}`;
      
      console.log('📤 Formatted phone for API:', apiPhone);
      
      // Send OTP with properly formatted phone
      const response = await authApi.sendSignupOTP(apiPhone); 
      
      if (response.success) {
        // ✅ FIX #3: Extract 9-digit local format for navigation
        // Remove leading 0 to get 9-digit format for screens
        const localPhone = apiPhone.startsWith('0') ? apiPhone.substring(1) : apiPhone;
        
        console.log('✅ Navigating with local phone format:', localPhone);
        
        navigation.navigate('SignupOTPVerify' as never, { phone: localPhone } as never);
      } else {
        setError(response.message || 'Failed to send OTP. Please try again.');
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
      setIsLoading(false);
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <ScrollView contentContainerStyle={styles.scrollContent}>
          <View style={styles.header}>
            <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
              {/* ✅ FIX #1: Updated icon usage */}
              <ArrowLeft size={24} color={colors.text.primary} weight="light" />
            </TouchableOpacity>
          </View>

          <View style={styles.textContainer}>
            <Text style={styles.title}>What's your number?</Text>
            <Text style={styles.subtitle}>We'll send you a verification code to confirm your number</Text>
          </View>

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
                value={formatPhoneDisplay(phone)}
                onChangeText={handlePhoneChange}
                keyboardType="phone-pad"
                maxLength={12}
                autoFocus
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
              <Text style={styles.hintText}>Your information is safe and secure</Text>
            </View>
          )}

          <TouchableOpacity 
            style={styles.termsRow} 
            onPress={handleToggleTerms}
            activeOpacity={0.7}
          >
            <View style={[styles.checkbox, acceptedTerms && styles.checkboxChecked]}>
              {acceptedTerms && (
                <Check size={16} color={colors.neutral.white} weight="light" />
              )}
            </View>
            <Text style={styles.termsText}>
              I have read and agree to the{' '}
              <Text style={styles.termsLink}>Terms and Conditions</Text>
            </Text>
          </TouchableOpacity>

          <View style={styles.buttonContainer}>
            <AnimatedButton
              title={isLoading ? 'Sending OTP...' : 'Continue'}
              onPress={handleContinue}
              variant="primary"
              size="lg"
              fullWidth
              disabled={phone.length !== 10 || isLoading || !acceptedTerms}
              loading={isLoading}
            />
          </View>

          <View style={styles.footer}>
            <Text style={styles.footerText}>Already have an account? </Text>
            <TouchableOpacity onPress={() => navigation.navigate('Login' as never)}>
              <Text style={styles.footerLink}>Log In</Text>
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
  textContainer: {
    alignItems: 'center',
    marginBottom: spacing['3xl'],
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
  },
  phoneContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: spacing.md,
    gap: spacing.sm,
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
    ...shadows.sm,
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
  },
  hintText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  termsRow: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    gap: spacing.sm,
    marginBottom: spacing['2xl'],
    width: '100%',
  },
  checkbox: {
    width: 20,
    height: 20,
    borderRadius: borderRadius.sm,
    borderWidth: 2,
    borderColor: colors.border.default,
    justifyContent: 'center',
    alignItems: 'center',
    marginTop: 2,
  },
  checkboxChecked: {
    backgroundColor: colors.primary.royalBlue,
    borderColor: colors.primary.royalBlue,
  },
  termsText: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
    lineHeight: 20,
  },
  termsLink: {
    color: colors.primary.royalBlue,
    fontWeight: typography.weight.semibold,
  },
  buttonContainer: {
    marginTop: 'auto',
    marginBottom: spacing.xl,
    width: '100%',
  },
  footer: {
    flexDirection: 'row',
    justifyContent: 'center',
    alignItems: 'center',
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