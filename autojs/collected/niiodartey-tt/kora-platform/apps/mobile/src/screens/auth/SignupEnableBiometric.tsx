// apps/mobile/src/screens/auth/SignupEnableBiometric.tsx
import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ActivityIndicator,
  TouchableOpacity,
  ScrollView,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { Fingerprint, FaceMask, ShieldCheck, Lightning } from 'phosphor-react-native'; 
import * as LocalAuthentication from 'expo-local-authentication';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import { authApi } from '../../services/api/auth';
import { useAuthStore } from '../../store/authStore'; 
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

type SignupEnableBiometricRouteProp = RouteProp<any, 'SignupEnableBiometric'>;

export default function SignupEnableBiometric() {
  // CRITICAL FIX: The useNavigation hook is not needed for the final transition 
  // if we rely on the state change, but kept for useRoute.
  const navigation = useNavigation(); 
  const route = useRoute<SignupEnableBiometricRouteProp>();
  const userFromRoute = route.params?.user; 
  
  const { setUser } = useAuthStore(); 

  const [biometricType, setBiometricType] = useState<'fingerprint' | 'faceId' | null>(null);
  const [isBiometricAvailable, setIsBiometricAvailable] = useState(false);
  const [isEnabling, setIsEnabling] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const checkBiometricAvailability = async () => {
    try {
      const isAvailable = await LocalAuthentication.hasHardwareAsync();
      const enrolled = await LocalAuthentication.isEnrolledAsync();

      if (isAvailable && enrolled) {
        setIsBiometricAvailable(true);
        const supportedTypes = await LocalAuthentication.supportedAuthenticationTypesAsync();
        
        if (supportedTypes.includes(LocalAuthentication.AuthenticationType.FINGERPRINT)) {
          setBiometricType('fingerprint');
        } else if (supportedTypes.includes(LocalAuthentication.AuthenticationType.FACIAL_RECOGNITION)) {
          setBiometricType('faceId');
        }
      }
    } catch (error) {
      console.error('Biometric check error:', error);
      setIsBiometricAvailable(false);
    }
  };

  useEffect(() => {
    checkBiometricAvailability();
  }, []);

  // CRITICAL FIX: Removed navigateToHomeTabs function. Rely on setUser state change.
  // const navigateToHomeTabs = () => {
  //   navigation.reset({
  //     index: 0,
  //     routes: [{ name: 'Main', params: { screen: 'HomeTabs' } as never }],
  //   });
  // };

  const handleEnableBiometric = async () => {
    if (!isBiometricAvailable) {
      setErrorMessage('Biometric authentication is not supported or enrolled on this device.');
      setShowErrorModal(true);
      return;
    }

    setIsEnabling(true);
    setErrorMessage('');
    
    try {
      const result = await LocalAuthentication.authenticateAsync({
        promptMessage: `Enable ${biometricType === 'faceId' ? 'Face ID' : 'Fingerprint'}`,
        cancelLabel: 'Use PIN',
        disableDeviceFallback: true,
      });

      if (result.success) {
        console.log('✅ Local biometric auth successful');
        
        const apiResponse = await authApi.enableBiometrics(); 

        const updatedUser = apiResponse.user 
          ? apiResponse.user 
          : { ...userFromRoute, biometricEnabled: true };
          
        // Update user state
        setUser(updatedUser); 
        
        console.log('✅ Biometrics enabled on backend and local user updated');
        
        // CRITICAL FIX: Explicit navigation ensures transition completes
        navigation.reset({
          index: 0,
          routes: [{ name: 'Main' as never }],
        });

      } else if (result.error === 'user_cancel') {
        setErrorMessage('Biometric setup cancelled. You can enable it later in settings.');
        setShowErrorModal(true);
      } else {
        setErrorMessage(`Biometric authentication failed: ${result.error}`);
        setShowErrorModal(true);
      }
    } catch (apiError: any) {
      console.error('❌ API Biometric enable failed:', apiError);
      setErrorMessage(apiError.message || 'Failed to link biometrics to your account.');
      setShowErrorModal(true);
    } finally {
      setIsEnabling(false);
    }
  };

  const handleSkip = () => {
    console.log('⏭️ Skipping biometric setup - navigating to main app');
    
    // CRITICAL FIX: Explicit navigation reset ensures reliable transition
    // setUser alone may not trigger re-render if user object reference is identical
    if (userFromRoute) {
      setUser(userFromRoute);
    }
    
    // Force navigation to Main stack
    navigation.reset({
      index: 0,
      routes: [{ name: 'Main' as never }],
    });
  };
  
  const handleTryPin = () => {
    console.log('🔐 Biometric failed - navigating to main app with PIN');
    
    // Same robust navigation pattern
    if (userFromRoute) {
      setUser(userFromRoute);
    }
    
    navigation.reset({
      index: 0,
      routes: [{ name: 'Main' as never }],
    });
  };
  
  const IconComponent = biometricType === 'faceId' ? FaceMask : Fingerprint;
  const iconText = biometricType === 'faceId' ? 'Face ID' : 'Fingerprint';
  const buttonTitle = isEnabling 
    ? `Enabling ${iconText}...` 
    : `Enable ${iconText}`;

  return (
    <SafeAreaView style={styles.container} edges={['top', 'bottom']}>
      <ScrollView contentContainerStyle={styles.scrollContent}>
        <View style={styles.iconWrapper}>
          {IconComponent && <IconComponent size={64} color={colors.primary.royalBlue} weight="light" />}
        </View>

        <Text style={styles.title}>
          Secure Your Account with {iconText}
        </Text>
        <Text style={styles.subtitle}>
          Use your {iconText} to log in quickly and securely without entering your PIN.
        </Text>

        <View style={styles.benefitsCard}>
          <Text style={styles.benefitsTitle}>Benefits</Text>
          <View style={styles.benefitsList}>
            <View style={styles.benefitItem}>
              <View style={styles.benefitIcon}>
                <ShieldCheck size={20} color={colors.primary.royalBlue} weight="light" />
              </View>
              <View style={styles.benefitContent}>
                <Text style={styles.benefitTitle}>Enhanced Security</Text>
                <Text style={styles.benefitText}>Protects your account with unique biological data.</Text>
              </View>
            </View>
            <View style={styles.benefitItem}>
              <View style={styles.benefitIcon}>
                <Lightning size={20} color={colors.primary.royalBlue} weight="light" />
              </View>
              <View style={styles.benefitContent}>
                <Text style={styles.benefitTitle}>Faster Access</Text>
                <Text style={styles.benefitText}>Log in with a single touch or glance.</Text>
              </View>
            </View>
          </View>
        </View>

        <View style={styles.buttonContainer}>
          <AnimatedButton
            title={buttonTitle}
            onPress={handleEnableBiometric}
            variant="primary"
            size="lg"
            fullWidth
            disabled={!isBiometricAvailable || isEnabling}
            loading={isEnabling}
          />
          <TouchableOpacity style={styles.skipButton} onPress={handleSkip}>
            <Text style={styles.skipText}>No thanks, I'll use my PIN</Text>
          </TouchableOpacity>
        </View>
      </ScrollView>

      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="Biometric Setup Failed"
        message={errorMessage}
        primaryButtonText="Continue to App"
        onPrimaryPress={handleTryPin}
        onClose={() => setShowErrorModal(false)}
      />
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
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing['2xl'],
    alignItems: 'center',
  },
  iconWrapper: {
    width: 120,
    height: 120,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing['2xl'],
    ...shadows.sm,
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
    textAlign: 'center',
    marginBottom: spacing.xs,
  },
  subtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    textAlign: 'center',
    marginBottom: spacing['2xl'],
  },
  benefitsCard: {
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.xl,
    padding: spacing.lg,
    marginBottom: spacing['2xl'],
    ...shadows.sm,
    width: '100%',
  },
  benefitsTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.md,
  },
  benefitsList: {
    gap: spacing.md,
  },
  benefitItem: {
    flexDirection: 'row',
    gap: spacing.sm,
  },
  benefitIcon: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
  },
  benefitContent: {
    flex: 1,
  },
  benefitTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  benefitText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
    lineHeight: 18,
  },
  buttonContainer: {
    width: '100%',
    marginTop: 'auto',
  },
  skipButton: {
    paddingVertical: spacing.md,
    alignItems: 'center',
    marginTop: spacing.sm,
  },
  skipText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
  },
});