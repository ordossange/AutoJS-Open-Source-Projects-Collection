// apps/mobile/src/screens/auth/SignupSetPIN.tsx
import React, { useState, useRef } from 'react';
import {
  View,
  Text,
  StyleSheet,
  TouchableOpacity,
  ActivityIndicator,
  TextInput,
  Platform, 
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
// CRITICAL FIX: Changed deep imports to top-level imports to prevent Invariant Violation error 
// on component rendering in the next screen (which may be using the same library).
import { ArrowLeft, Backspace, ShieldCheck, Lock } from 'phosphor-react-native'; 
import PremiumModal from '../../components/modals/PremiumModal';
import { authApi } from '../../services/api/auth';
import { useAuthStore } from '../../store/authStore';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

const PIN_LENGTH = 4;

type SignupSetPINRouteProp = RouteProp<any, 'SignupSetPIN'>;

export default function SignupSetPIN() {
  const navigation = useNavigation();
  const route = useRoute<SignupSetPINRouteProp>();
  const { user: userFromRoute } = (route.params as { user?: any }) || {};
  const phoneFromRoute = userFromRoute?.phone; 
  const { setUser, clearAuth } = useAuthStore(); 

  const [step, setStep] = useState<1 | 2>(1);
  const [pin, setPin] = useState('');
  const [confirmPin, setConfirmPin] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const pinInputs = useRef<(TextInput | null)[]>([]);
  
  const currentPin = step === 1 ? pin : confirmPin;
  const setCurrentPin = step === 1 ? setPin : setConfirmPin;

  const handlePinChange = (value: string) => {
    const digits = value.replace(/\D/g, '');
    setCurrentPin(digits.substring(0, PIN_LENGTH));
  };

  const handlePinPress = (digit: string) => {
    if (currentPin.length < PIN_LENGTH) {
      const newPin = currentPin + digit;
      setCurrentPin(newPin);
      if (newPin.length === PIN_LENGTH) {
        if (step === 1) {
          pinInputs.current[PIN_LENGTH - 1]?.blur();
          setTimeout(() => {
            setStep(2);
            setConfirmPin(''); 
            setPin(newPin);
          }, 100); 
        } else {
          handleVerifyPin(pin, newPin);
        }
      }
    }
  };

  const handleDelete = () => {
    if (currentPin.length > 0) {
      setCurrentPin(currentPin.slice(0, -1));
    }
  };

  const handleVerifyPin = async (firstPin: string, secondPin: string) => {
    if (firstPin !== secondPin) {
      setErrorMessage('The confirmation PIN does not match the original PIN. Please try again.');
      setShowErrorModal(true);
      setPin('');
      setConfirmPin('');
      setStep(1);
      return;
    }

    setIsLoading(true);
    try {
      const user = await authApi.setPinForSignup(firstPin, secondPin, phoneFromRoute);
      
      // The session is established by the successful token switch in auth.ts.
      // We navigate to the next screen.
      navigation.replace('SignupEnableBiometric' as never, { user } as never);

    } catch (error: any) {
      console.error('Set PIN Error:', error);
      setIsLoading(false);
      
      await clearAuth(); 
      
      let errorMsg = 'Failed to set PIN. Please try again.';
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
      
      setErrorMessage(errorMsg);
      setShowErrorModal(true);
      setPin('');
      setConfirmPin('');
      setStep(1);
      
      navigation.reset({
        index: 0,
        routes: [{ name: 'SignupPhoneEntry' as never }],
      });
      
    } finally {
      setIsLoading(false);
    }
  };

  const renderPinInputs = () => {
    const pinToDisplay = step === 1 ? pin : confirmPin;
    const inputs = Array(PIN_LENGTH).fill(0).map((_, index) => (
      <TextInput
        key={index}
        ref={el => pinInputs.current[index] = el}
        style={[
          styles.pinInput,
          pinToDisplay[index] ? styles.pinInputFilled : {},
        ]}
        value={pinToDisplay[index] || ''}
        onChangeText={handlePinChange} 
        keyboardType="number-pad"
        maxLength={PIN_LENGTH}
        secureTextEntry={true}
        caretHidden={true}
        editable={false}
      />
    ));
    
    return (
      <View style={styles.pinContainer}>
        {inputs}
      </View>
    );
  };
  
  const renderNumberPad = () => {
    const digits = [
      [1, 2, 3],
      [4, 5, 6],
      [7, 8, 9],
      ['', 0, 'delete'],
    ];

    return (
      <View style={styles.numberPad}>
        {digits.map((row, rowIndex) => (
          <View key={rowIndex} style={styles.numberRow}>
            {row.map((item, colIndex) => {
              if (item === '') {
                return <View key={`empty-${colIndex}`} style={styles.numberButtonPlaceholder} />;
              }
              
              const isDelete = item === 'delete';
              const buttonText = isDelete ? '' : String(item);
              const isDisabled = isLoading;

              return (
                <TouchableOpacity
                  key={item}
                  style={[
                    styles.numberButton,
                    isDisabled && { opacity: 0.5 }
                  ]}
                  onPress={() => isDelete ? handleDelete() : handlePinPress(buttonText)}
                  disabled={isDisabled}
                  activeOpacity={0.7}
                >
                  {isDelete ? (
                    // Use the top-level import component
                    <Backspace size={24} color={colors.text.primary} weight="light" /> 
                  ) : (
                    <Text style={styles.numberText}>{buttonText}</Text>
                  )}
                </TouchableOpacity>
              );
            })}
          </View>
        ))}
      </View>
    );
  };
  

  return (
    <SafeAreaView style={styles.safeArea}>
      <View style={styles.container}>
        <TouchableOpacity 
          onPress={() => navigation.goBack()} 
          style={styles.backButton}
          disabled={isLoading}
        >
          {/* Use the top-level import component */}
          <ArrowLeft size={24} color={colors.text.primary} weight="light" /> 
        </TouchableOpacity>

        <View style={styles.content}>
          <Text style={styles.title}>
            {step === 1 ? 'Create PIN' : 'Confirm PIN'}
          </Text>
          <Text style={styles.subtitle}>
            {step === 1 
              ? 'This 4-digit PIN will be used for logging in and approving transactions.'
              : 'Re-enter your 4-digit PIN to confirm.'
            }
          </Text>

          {renderPinInputs()}
          
          {isLoading && (
            <View style={styles.loadingTextContainer}>
              <ActivityIndicator size="small" color={colors.primary.royalBlue} />
              <Text style={styles.loadingText}>
                {step === 1 ? 'Creating PIN...' : 'Confirming PIN...'}
              </Text>
            </View>
          )}

          <View style={styles.tipsCard}>
            <Text style={styles.tipsTitle}>PIN Security Tips</Text>
            <View style={styles.tipsList}>
              <View style={styles.tipItem}>
                {/* Use the top-level import component */}
                <Lock size={16} color={colors.text.muted} weight="light" />
                <Text style={styles.tipText}>Avoid using sequential numbers (e.g., 1234).</Text>
              </View>
              <View style={styles.tipItem}>
                {/* Use the top-level import component */}
                <ShieldCheck size={16} color={colors.text.muted} weight="light" />
                <Text style={styles.tipText}>Do not use your date of birth or year (e.g., 1990).</Text>
              </View>
            </View>
          </View>
          
          {renderNumberPad()}
        </View>
      </View>
      
      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="PIN Error"
        description={errorMessage}
        primaryButtonText="Try Again"
        onPrimaryPress={() => {
          setShowErrorModal(false);
          setErrorMessage('');
          
          navigation.reset({
            index: 0,
            routes: [{ name: 'SignupPhoneEntry' as never }],
          });
        }}
        onClose={() => {
          setShowErrorModal(false);
          setErrorMessage('');
          
          navigation.reset({
            index: 0,
            routes: [{ name: 'SignupPhoneEntry' as never }],
          });
        }}
      />
      
      {isLoading && <View style={styles.loadingOverlay} />}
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
  },
  backButton: {
    marginBottom: spacing.xl,
    alignSelf: 'flex-start',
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
    marginBottom: spacing['2xl'],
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
  loadingTextContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.sm,
    marginBottom: spacing.lg,
  },
  loadingText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.primary.royalBlue,
  },
  tipsCard: {
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.xl,
    padding: spacing.lg,
    marginBottom: spacing.xl,
    ...shadows.sm,
    width: '100%',
  },
  tipsTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.sm,
  },
  tipsList: {
    gap: spacing.sm,
  },
  tipItem: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.sm,
  },
  tipText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  numberPad: {
    marginTop: 'auto',
    width: '100%',
    alignSelf: 'center',
  },
  numberRow: {
    flexDirection: 'row',
    justifyContent: 'center',
    gap: spacing.lg,
    marginBottom: spacing.md,
  },
  numberButton: {
    width: 72,
    height: 72,
    borderRadius: borderRadius.full,
    backgroundColor: colors.neutral.white,
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.sm,
  },
  numberButtonPlaceholder: {
    width: 72,
    height: 72,
  },
  numberText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  loadingOverlay: {
    position: 'absolute',
    ...StyleSheet.absoluteFillObject,
    backgroundColor: colors.background.glass,
    zIndex: 10,
  },
});