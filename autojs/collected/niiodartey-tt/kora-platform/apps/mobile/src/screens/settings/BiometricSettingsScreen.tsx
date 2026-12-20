import React, { useState, useEffect } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity, Switch, Platform, ActivityIndicator, Alert } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, Fingerprint, Shield } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import * as LocalAuthentication from 'expo-local-authentication';
import * as SecureStore from 'expo-secure-store';
import Constants from 'expo-constants';
import { authApi } from '../../services/api/auth';
import { useAuth } from '../../hooks/useAuth';
import PremiumModal from '../../components/modals/PremiumModal';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

export default function BiometricSettingsScreen() {
  const navigation = useNavigation();
  const { user, isAuthenticated, setUser } = useAuth();

  const [biometricEnabled, setBiometricEnabled] = useState(false);
  const [isLoading, setIsLoading] = useState(true);
  const [isSaving, setIsSaving] = useState(false);
  const [isBiometricAvailable, setIsBiometricAvailable] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  // Check biometric availability and current status on mount
  useEffect(() => {
    const initBiometricStatus = async () => {
      try {
        // Check device capability first
        const hasHardware = await LocalAuthentication.hasHardwareAsync();
        const isEnrolled = await LocalAuthentication.isEnrolledAsync();
        setIsBiometricAvailable(hasHardware && isEnrolled);

        if (!hasHardware || !isEnrolled) {
          console.log('ℹ️ Biometric hardware not available or not enrolled');
          setBiometricEnabled(false);
          setIsLoading(false);
          return;
        }

        // CRITICAL FIX: Always check local storage FIRST (works even during signup flow)
        if (user?.phone) {
          const phoneKey = `biometric_enabled_${user.phone.replace(/\D/g, '').slice(-9)}`;
          const localPreference = await SecureStore.getItemAsync(phoneKey);
          
          if (localPreference !== null) {
            const isEnabled = localPreference === 'true';
            console.log('✅ Using biometric status from local storage:', isEnabled);
            setBiometricEnabled(isEnabled);
            setIsLoading(false);
            return;
          }
        }

        // Fallback 1: If user object has biometric status, use it
        if (user?.biometricEnabled !== undefined) {
          console.log('✅ Using biometric status from user object:', user.biometricEnabled);
          setBiometricEnabled(user.biometricEnabled);
          setIsLoading(false);
          return;
        }

        // Fallback 2: Only fetch from backend if fully authenticated
        if (isAuthenticated && user) {
          const response = await authApi.getBiometricStatus();
          const enabled = response.data?.biometricEnabled || response.biometricEnabled || false;
          setBiometricEnabled(enabled);
          console.log('✅ Biometric status fetched from backend:', enabled);
        } else {
          // Not authenticated yet (signup flow) - default to false
          console.log('ℹ️ User not fully authenticated - defaulting biometric to false');
          setBiometricEnabled(false);
        }
      } catch (error) {
        console.error('❌ Error checking biometric status:', error);
        setBiometricEnabled(false);
        setErrorMessage('Failed to check biometric status');
        setShowErrorModal(true);
      } finally {
        setIsLoading(false);
      }
    };

    initBiometricStatus();
  }, [isAuthenticated, user]);

  const handleToggleBiometric = async (value: boolean) => {
    // CRITICAL FIX: Check authentication before API call
    if (!isAuthenticated || !user) {
      setErrorMessage('You must be logged in to change biometric settings');
      setShowErrorModal(true);
      return;
    }

    if (!isBiometricAvailable) {
      Alert.alert(
        'Biometric Not Available',
        'Please enroll Face ID or Fingerprint in your device settings first.',
        [{ text: 'OK' }]
      );
      return;
    }

    if (value) {
      // Enabling - require biometric verification first
      setIsSaving(true);
      try {
        // CRITICAL DEBUG: Check if running in Expo Go
        console.log('🔍 DEBUG INFO:');
        console.log('📱 Platform:', Platform.OS);
        console.log('🏗️ App Ownership:', Constants.appOwnership);
        console.log('🏗️ Is Expo Go?:', Constants.appOwnership === 'expo');
        console.log('📦 Expo Version:', Constants.expoVersion);
        console.log('🔐 Biometric Available:', isBiometricAvailable);
        
        if (Constants.appOwnership === 'expo') {
          Alert.alert(
            'Expo Go Limitation',
            'Face ID/Touch ID requires a development build. Expo Go does not support custom biometric permissions.\n\nTo test biometrics:\n1. Run: npx expo prebuild --clean\n2. Run: npx expo run:ios',
            [{ text: 'OK' }]
          );
          setIsSaving(false);
          return;
        }
        
        console.log('🔐 Starting biometric authentication...');
        
        const result = await LocalAuthentication.authenticateAsync({
          promptMessage: 'Verify your identity to enable biometric login',
          cancelLabel: 'Cancel',
          disableDeviceFallback: true,
        });

        console.log('🔐 Biometric auth result:', { success: result.success, error: result.error });

        if (result.success) {
          console.log('✅ Biometric verification successful, calling backend API...');
          
          const response = await authApi.enableBiometric(true);
          
          console.log('📦 Backend response:', response);
          
          const enabled = response.data?.biometricEnabled || response.biometricEnabled || false;
          
          if (enabled) {
            // CRITICAL FIX: Store biometric preference in SecureStore
            console.log('💾 Storing biometric preference in SecureStore...');
            
            // Store phone-specific preference if user has phone
            if (user.phone) {
              const phoneKey = `biometric_enabled_${user.phone}`;
              await SecureStore.setItemAsync(phoneKey, 'true');
              console.log(`✅ Stored biometric preference for phone: ${user.phone}`);
            }
            
            // Store general preference as backup
            await SecureStore.setItemAsync('biometricEnabled', 'true');
            console.log('✅ Stored general biometric preference');
            
            // CRITICAL FIX: Update user object in auth store
            const updatedUser = { ...user, biometricEnabled: true };
            setUser(updatedUser);
            console.log('✅ Updated user object in auth store');
            
            setBiometricEnabled(true);
            
            Alert.alert('Success', 'Biometric authentication enabled successfully!');
          } else {
            throw new Error('Backend did not confirm biometric was enabled');
          }
        } else if (result.error === 'user_cancel') {
          console.log('ℹ️ User cancelled biometric authentication');
          Alert.alert('Cancelled', 'Biometric setup was cancelled');
        } else if (result.error === 'system_cancel') {
          console.log('ℹ️ System cancelled biometric authentication');
          Alert.alert('Cancelled', 'Biometric authentication was cancelled by the system');
        } else if (result.error === 'not_enrolled') {
          console.log('⚠️ Biometric not enrolled');
          Alert.alert('Not Enrolled', 'Please enroll Face ID or Fingerprint in your device settings first');
        } else if (result.error === 'lockout') {
          console.log('⚠️ Biometric locked out');
          Alert.alert('Too Many Attempts', 'Biometric authentication is temporarily locked. Please try again later');
        } else if (result.error === 'lockout_permanent') {
          console.log('⚠️ Biometric permanently locked out');
          Alert.alert('Locked', 'Biometric authentication is locked. Please use your device passcode to unlock');
        } else {
          console.error('❌ Biometric authentication failed:', result.error);
          Alert.alert('Failed', `Biometric authentication failed: ${result.error || 'Unknown error'}`);
        }
      } catch (error: any) {
        console.error('❌ Failed to enable biometric:', error);
        setErrorMessage(error.message || 'Failed to enable biometric authentication');
        setShowErrorModal(true);
      } finally {
        setIsSaving(false);
      }
    } else {
      // Disabling - confirm with user
      Alert.alert(
        'Disable Biometric Login',
        'You will need to use your PIN to log in. Continue?',
        [
          { text: 'Cancel', style: 'cancel' },
          {
            text: 'Disable',
            style: 'destructive',
            onPress: async () => {
              setIsSaving(true);
              try {
                console.log('🔓 Disabling biometric authentication...');
                
                const response = await authApi.enableBiometric(false);
                
                const enabled = response.data?.biometricEnabled || response.biometricEnabled || false;
                
                if (!enabled) {
                  // CRITICAL FIX: Clear biometric preference from SecureStore
                  console.log('🗑️ Clearing biometric preference from SecureStore...');
                  
                  // Clear phone-specific preference
                  if (user.phone) {
                    const phoneKey = `biometric_enabled_${user.phone}`;
                    await SecureStore.deleteItemAsync(phoneKey);
                    console.log(`✅ Cleared biometric preference for phone: ${user.phone}`);
                  }
                  
                  // Clear general preference
                  await SecureStore.deleteItemAsync('biometricEnabled');
                  console.log('✅ Cleared general biometric preference');
                  
                  // CRITICAL FIX: Update user object in auth store
                  const updatedUser = { ...user, biometricEnabled: false };
                  setUser(updatedUser);
                  console.log('✅ Updated user object in auth store');
                  
                  setBiometricEnabled(false);
                  
                  Alert.alert('Disabled', 'Biometric authentication has been disabled');
                } else {
                  throw new Error('Backend did not confirm biometric was disabled');
                }
              } catch (error: any) {
                console.error('❌ Failed to disable biometric:', error);
                setErrorMessage(error.message || 'Failed to disable biometric authentication');
                setShowErrorModal(true);
              } finally {
                setIsSaving(false);
              }
            },
          },
        ]
      );
    }
  };
  

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Biometric Login</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <View style={styles.heroSection}>
          <View style={styles.heroIcon}>
            <Fingerprint size={64} color={colors.primary.royalBlue} weight="light" />
          </View>
          <Text style={styles.heroTitle}>Secure & Fast Login</Text>
          <Text style={styles.heroSubtitle}>
            Use your device's biometric authentication for quick access
          </Text>
        </View>

        <View style={styles.toggleContainer}>
          <View style={styles.toggleLeft}>
            <View style={styles.toggleIcon}>
              <Shield size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View>
              <Text style={styles.toggleTitle}>Enable Biometric Login</Text>
              <Text style={styles.toggleSubtitle}>Use Face ID / Fingerprint</Text>
            </View>
          </View>
          <Switch
            value={biometricEnabled}
            onValueChange={handleToggleBiometric}
            disabled={!isBiometricAvailable || isSaving || isLoading}
            trackColor={{ false: colors.border.default, true: colors.primary.royalBlue }}
            thumbColor={biometricEnabled ? colors.neutral.white : colors.text.muted}
            ios_backgroundColor={colors.border.default}
          />
        </View>

        <View style={styles.infoCard}>
          <Text style={styles.infoTitle}>Security Note</Text>
          <Text style={styles.infoText}>
            Biometric data is stored securely on your device and never sent to our servers. 
            You can always fall back to your PIN if biometric authentication fails.
          </Text>
        </View>
      </ScrollView>
      {isLoading && (
        <View style={styles.loadingOverlay}>
          <ActivityIndicator size="large" color={colors.primary.royalBlue} />
        </View>
      )}

      <PremiumModal
        visible={showErrorModal}
        onClose={() => setShowErrorModal(false)}
        type="error"
        title="Biometric Settings Error"
        message={errorMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowErrorModal(false)}
      />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.md,
    backgroundColor: colors.neutral.white,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  backButton: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  content: {
    padding: spacing.xl,
  },
  heroSection: {
    alignItems: 'center',
    marginBottom: spacing['2xl'],
  },
  heroIcon: {
    width: 120,
    height: 120,
    borderRadius: borderRadius.full,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.xl,
  },
  heroTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
    textAlign: 'center',
    marginBottom: spacing.md,
  },
  heroSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    lineHeight: 22,
  },
  toggleContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    marginBottom: spacing.xl,
    ...shadows.sm,
  },
  toggleLeft: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
  },
  toggleIcon: {
    width: 48,
    height: 48,
    borderRadius: borderRadius.md,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  toggleTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  toggleSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  infoCard: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing.xl,
    ...shadows.sm,
  },
  infoTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.md,
  },
  infoText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    lineHeight: 22,
  },
  loadingOverlay: {
    position: 'absolute',
    top: 0,
    left: 0,
    right: 0,
    bottom: 0,
    backgroundColor: 'rgba(0, 0, 0, 0.3)',
    justifyContent: 'center',
    alignItems: 'center',
  },
});