// apps/mobile/src/screens/auth/SignupOTPVerify.tsx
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
import { ArrowLeftIcon } from 'phosphor-react-native/src/icons/ArrowLeft';
import { ShieldCheckIcon } from 'phosphor-react-native/src/icons/ShieldCheck';
import PremiumModal from '../../components/modals/PremiumModal';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import { authApi } from '../../services/api/auth';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

const OTP_LENGTH = 6;
const RESEND_TIME = 60;

const formatDisplayPhone = (phone: string) => {
  if (phone.length === 10) {
    return `${phone.substring(0, 3)} ${phone.substring(3, 6)} ${phone.substring(6)}`;
  }
  return phone;
};

type SignupOTPVerifyRouteProp = RouteProp<any, 'SignupOTPVerify'>;

export default function SignupOTPVerify() {
  const navigation = useNavigation();
  const route = useRoute<SignupOTPVerifyRouteProp>();
  const phone = route.params?.phone || '';

  const [otp, setOtp] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [resendTimer, setResendTimer] = useState(RESEND_TIME);
  const [canResend, setCanResend] = useState(false);

  const otpInputs = useRef<Array<TextInput | null>>([]);

  useEffect(() => {
    let timer: NodeJS.Timeout | null = null;
    if (resendTimer > 0) {
      timer = setTimeout(() => setResendTimer(resendTimer - 1), 1000);
      setCanResend(false);
    } else {
      setCanResend(true);
    }
    return () => {
      if (timer) clearTimeout(timer);
    };
  }, [resendTimer]);

  const handleOtpChange = (text: string, index: number) => {
    const newOtp = otp.split('');
    if (text.length === 1 && /^\d$/.test(text)) {
      newOtp[index] = text;
      setOtp(newOtp.join(''));
      if (index < OTP_LENGTH - 1) {
        otpInputs.current[index + 1]?.focus();
      } else {
        otpInputs.current[index]?.blur();
      }
    } else if (text.length === 0) {
      newOtp[index] = '';
      setOtp(newOtp.join(''));
      if (index > 0) {
        otpInputs.current[index - 1]?.focus();
      }
    }
  };
  
  const handleFullTextChange = (text: string) => {
    const digits = text.replace(/\D/g, '').substring(0, OTP_LENGTH);
    if (digits.length === OTP_LENGTH) {
      setOtp(digits);
      otpInputs.current[OTP_LENGTH - 1]?.blur();
    } else {
      setOtp(digits);
    }
  };
  

  const handleVerifyOTP = async () => {
    if (otp.length !== OTP_LENGTH) return;

    setIsLoading(true);
    setErrorMessage('');

    try {
      const response = await authApi.verifySignupOTP(phone, otp);
      
      if (response.success && response.phoneVerified) {
        navigation.navigate('SignupConfirmName', {
          phone: phone,
          legalName: response.legalName,
        });
      } else {
        setErrorMessage(response.message || 'OTP verification failed. Please try again.');
        setShowErrorModal(true);
      }
      
    } catch (error: any) {
      console.error('Signup OTP Verify Error:', error);
      setIsLoading(false);
      setShowErrorModal(true);

      let errorMsg = 'An unknown error occurred. Please check your connection and try again.';
      
      const apiResponseData = error.response?.data;
      if (apiResponseData) {
        if (Array.isArray(apiResponseData.message)) {
          errorMsg = apiResponseData.message.join(', ');
        } else if (typeof apiResponseData.message === 'string') {
          errorMsg = apiResponseData.message;
        } else if (apiResponseData.message?.message) {
          if (Array.isArray(apiResponseData.message.message)) {
             errorMsg = apiResponseData.message.message.join(', ');
          } else {
             errorMsg = apiResponseData.message.message;
          }
        }
      } else if (error.message) {
        errorMsg = error.message;
      }
      
      if (errorMsg.includes('Network Error')) {
        errorMsg = 'A network error occurred. Please check your internet connection.';
      }
      
      setErrorMessage(errorMsg);
    } finally {
      setIsLoading(false);
    }
  };

  const handleResendOTP = async () => {
    if (!canResend) return;

    setIsLoading(true);
    setErrorMessage('');
    setOtp('');

    try {
      await authApi.sendSignupOTP(phone);
      setResendTimer(RESEND_TIME);
      setCanResend(false);
    } catch (error: any) {
      console.error('Resend OTP Error:', error);
      let errorMsg = 'Failed to resend OTP.';
      const apiResponseData = error.response?.data;
      if (apiResponseData?.message) {
        if (Array.isArray(apiResponseData.message)) {
          errorMsg = apiResponseData.message.join(', ');
        } else if (typeof apiResponseData.message === 'string') {
          errorMsg = apiResponseData.message;
        } else if (apiResponseData.message?.message) {
          if (Array.isArray(apiResponseData.message.message)) {
             errorMsg = apiResponseData.message.message.join(', ');
          } else {
             errorMsg = apiResponseData.message.message;
          }
        }
      } else if (error.message) {
        errorMsg = error.message;
      }

      setErrorMessage(errorMsg);
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };
  
  const renderOtpInputs = () => {
    const inputs = Array(OTP_LENGTH).fill(0).map((_, index) => (
      <TextInput
        key={index}
        ref={el => otpInputs.current[index] = el}
        style={[
          styles.otpInput,
          otp[index] ? styles.otpInputFilled : {},
          !isLoading && index === otp.length && styles.otpInputFocused,
        ]}
        value={otp[index] || ''}
        onChangeText={(text) => handleOtpChange(text, index)}
        onKeyPress={({ nativeEvent }) => {
          if (nativeEvent.key === 'Backspace' && otp[index] === '' && index > 0) {
            otpInputs.current[index - 1]?.focus();
          }
        }}
        keyboardType="number-pad"
        maxLength={1}
        returnKeyType={index === OTP_LENGTH - 1 ? 'done' : 'next'}
        autoFocus={index === 0}
        editable={!isLoading}
      />
    ));
    
    const hiddenInputStyle = {
      position: 'absolute',
      width: 1, 
      height: 1, 
      opacity: 0,
      zIndex: -1, 
    };

    return (
      <View style={styles.otpContainer}>
        {inputs}
        <TextInput
          style={hiddenInputStyle}
          value={otp}
          onChangeText={handleFullTextChange}
          keyboardType="number-pad"
          maxLength={OTP_LENGTH}
          autoFocus={false}
        />
      </View>
    );
  };


  return (
    <SafeAreaView style={styles.safeArea}>
      <KeyboardAvoidingView
        style={styles.container}
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        keyboardVerticalOffset={Platform.OS === 'ios' ? 0 : 20}
      >
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeftIcon size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>

        <View style={styles.content}>
          <Text style={styles.title}>Verify Phone Number</Text>
          <Text style={styles.subtitle}>
            Enter the 6-digit code sent to {' '}
            <Text style={styles.phoneText}>{formatDisplayPhone(phone)}</Text>
          </Text>

          {renderOtpInputs()}
          
          {isLoading && (
            <View style={styles.loadingContainer}>
              <ActivityIndicator size="small" color={colors.primary.royalBlue} />
              <Text style={styles.loadingText}>Verifying Code...</Text>
            </View>
          )}

          <AnimatedButton
            title="Verify Code"
            onPress={handleVerifyOTP}
            variant="primary"
            size="lg"
            fullWidth
            disabled={otp.length !== OTP_LENGTH || isLoading}
            style={styles.button}
          />
          
          <View style={styles.resendContainer}>
            <Text style={styles.resendText}>Didn't receive the code? </Text>
            <TouchableOpacity onPress={handleResendOTP} disabled={isLoading || !canResend}>
              <Text style={[styles.resendLink, !canResend && { opacity: 0.5 }]}>
                {canResend ? 'Resend Code' : `Resend in ${resendTimer}s`}
              </Text>
            </TouchableOpacity>
          </View>
        </View>
      </KeyboardAvoidingView>

      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="Verification Failed"
        message={errorMessage}
        primaryButtonText="Try Again"
        onPrimaryPress={() => {
          setShowErrorModal(false);
          setErrorMessage('');
          setOtp('');
          otpInputs.current[0]?.focus();
        }}
        onClose={() => {
          setShowErrorModal(false);
          setErrorMessage('');
        }}
      />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  safeArea: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  container: {
    flex: 1,
    paddingHorizontal: spacing['2xl'],
    paddingVertical: spacing.xl,
    justifyContent: 'flex-start',
  },
  backButton: {
    marginBottom: spacing.xl,
    alignSelf: 'flex-start',
    padding: spacing.xs,
    marginLeft: -spacing.xs,
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.full,
    backgroundColor: colors.neutral.white,
    ...shadows.sm,
  },
  content: {
    flex: 1,
    alignItems: 'center',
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
  otpInputFocused: {
    borderColor: colors.primary.royalBlue,
    ...shadows.sm,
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
  button: {
    width: '100%',
    marginBottom: spacing.lg,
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
  },
});