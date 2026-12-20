// apps/mobile/src/screens/auth/LoginOTPVerify.tsx
import React, { useState, useRef, useEffect } from 'react';
import {
  View,
  Text,
  TextInput,
  StyleSheet,
  TouchableOpacity,
  KeyboardAvoidingView,
  Platform,
  ActivityIndicator, 
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { ArrowLeft } from 'phosphor-react-native';
import PremiumModal from '../../components/modals/PremiumModal';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import { useAuthStore } from '../../store/authStore'; 
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';
import { authApi } from '../../services/api/auth';

const OTP_LENGTH = 6;
const RESEND_TIME = 60; 

type LoginOTPVerifyRouteProp = RouteProp<any, 'LoginOTPVerify'>;

export default function LoginOTPVerify() {
  const navigation = useNavigation();
  const route = useRoute<LoginOTPVerifyRouteProp>();
  const phone = route.params?.phone || '';

  const { setUser } = useAuthStore(); 

  const [otp, setOtp] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [resendTimer, setResendTimer] = useState(RESEND_TIME);
  const [canResend, setCanResend] = useState(false);

  const otpInputs = useRef<Array<TextInput | null>>([]);

  useEffect(() => {
    if (resendTimer > 0) {
      setCanResend(false);
      const timer = setTimeout(() => setResendTimer(resendTimer - 1), 1000);
      return () => clearTimeout(timer);
    } else {
      setCanResend(true);
    }
  }, [resendTimer]);

  const formatPhoneDisplay = (value: string) => {
    if (!value) return '';
    return `+233 ${value.slice(0, 3)} ${value.slice(3, 6)} ${value.slice(6)}`;
  };

  const handleOTPChange = (text: string, index: number) => {
    const digit = text.replace(/\D/g, '').slice(-1);
    
    const newOtp = otp.slice(0, index) + digit + otp.slice(index + 1);
    setOtp(newOtp);

    if (digit) {
      if (index < OTP_LENGTH - 1) {
        otpInputs.current[index + 1]?.focus();
      } else {
        otpInputs.current[index]?.blur();
        handleVerifyOTP(newOtp);
      }
    } else if (text === '') {
      if (index > 0) {
        otpInputs.current[index - 1]?.focus();
      }
    }
  };
  
  const handleBackspace = (e: any, index: number) => {
    if (e.nativeEvent.key === 'Backspace' && otp.length === index) {
      if (index > 0) {
        otpInputs.current[index - 1]?.focus();
      }
    }
  }

  const handleVerifyOTP = async (finalOtp: string) => {
    if (finalOtp.length !== OTP_LENGTH) return;

    setIsLoading(true);
    setErrorMessage('');

    try {
      const apiPhone = `0${phone}`;
      const response = await authApi.verifyLoginOTP(apiPhone, finalOtp);

      if (response.success && response.data?.user) {
        setUser(response.data.user);
      } else {
        setErrorMessage(response.message || 'The OTP is incorrect or has expired.');
        setShowErrorModal(true);
        setOtp('');
        otpInputs.current[0]?.focus();
      }
    } catch (apiError: any) {
      console.error('Login OTP Verify Error:', apiError);
      setErrorMessage(apiError.message || 'Network error during OTP verification. Please try again.');
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };

  const handleResendOTP = async () => {
    if (!canResend) return;

    setIsLoading(true);
    setErrorMessage('');
    
    try {
      const apiPhone = `0${phone}`;
      const response = await authApi.resendLoginOTP(apiPhone);

      if (response.success) {
        setResendTimer(RESEND_TIME);
        setCanResend(false);
        setOtp('');
        otpInputs.current[0]?.focus();
      } else {
        setErrorMessage(response.message || 'Failed to resend OTP. Please try again.');
        setShowErrorModal(true);
      }
    } catch (apiError: any) {
      console.error('Resend OTP Error:', apiError);
      setErrorMessage(apiError.message || 'Network error during OTP resend. Please try again.');
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };

  const otpArray = Array(OTP_LENGTH).fill(0);
  const maskedPhone = formatPhoneDisplay(phone);
  const isComplete = otp.length === OTP_LENGTH;
  
  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <View style={styles.content}>
          <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton} disabled={isLoading}>
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>

          <View style={styles.textContainer}>
            <Text style={styles.title}>Enter OTP Code</Text>
            <Text style={styles.subtitle}>
              We sent a 6-digit code to <Text style={styles.phoneText}>{maskedPhone}</Text>
            </Text>
          </View>

          <View style={styles.otpContainer}>
            {otpArray.map((_, index) => (
              <TextInput
                key={index}
                ref={el => (otpInputs.current[index] = el)}
                style={[
                  styles.otpInput,
                  otp.length > index && styles.otpInputFilled,
                  otp.length === OTP_LENGTH && !isLoading && styles.otpInputFilled,
                ]}
                keyboardType="number-pad"
                maxLength={1}
                value={otp[index] || ''}
                onChangeText={text => handleOTPChange(text, index)}
                onKeyPress={e => handleBackspace(e, index)}
                editable={!isLoading}
                autoFocus={index === 0 && !isLoading}
                pointerEvents={isLoading ? 'none' : 'auto'}
                returnKeyType={index === OTP_LENGTH - 1 ? 'done' : 'next'}
              />
            ))}
          </View>

          {isLoading ? (
            <View style={styles.loadingContainer}>
              <ActivityIndicator size="small" color={colors.primary.royalBlue} />
              <Text style={styles.loadingText}>Verifying Code...</Text>
            </View>
          ) : null}

          <View style={styles.resendContainer}>
            <Text style={styles.resendText}>
              Didn't receive the code?{' '}
            </Text>
            {canResend ? (
              <TouchableOpacity onPress={handleResendOTP}>
                <Text style={styles.resendLink}>Resend Code</Text>
              </TouchableOpacity>
            ) : (
              <Text style={styles.resendText}>
                Resend in {resendTimer}s
              </Text>
            )}
          </View>
          
          <AnimatedButton
            title={isLoading ? 'Verifying...' : 'Verify & Log In'}
            onPress={() => handleVerifyOTP(otp)}
            variant="primary"
            size="lg"
            fullWidth
            disabled={!isComplete || isLoading}
            style={{ marginTop: spacing['2xl'] }}
          />
        </View>

        <PremiumModal
          visible={showErrorModal}
          onClose={() => setShowErrorModal(false)}
          type="error"
          title="Verification Failed"
          message={errorMessage}
          primaryButtonText="Try Again"
          onPrimaryPress={() => setShowErrorModal(false)}
          secondaryButtonText="Change Number"
          onSecondaryPress={() => {
            setShowErrorModal(false);
            navigation.navigate('Login' as never);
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
  },
  backButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.full,
    backgroundColor: colors.neutral.white,
    ...shadows.sm,
    marginBottom: spacing.xl,
  },
  textContainer: {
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
    marginBottom: spacing.lg,
  },
  phoneText: {
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
  },
  otpContainer: {
    flexDirection: 'row',
    justifyContent: 'center',
    gap: spacing.sm,
    marginBottom: spacing['2xl'],
  },
  otpInput: {
    width: 48,
    height: 56,
    borderWidth: 2,
    borderColor: colors.border.default,
    borderRadius: borderRadius.lg,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.bold,
    textAlign: 'center',
    backgroundColor: colors.neutral.white,
    color: colors.text.primary,
  },
  otpInputFilled: {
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
  resendContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: spacing.lg,
  },
  resendText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  resendLink: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
    textDecorationLine: 'underline',
  },
});