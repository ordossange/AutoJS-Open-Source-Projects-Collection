
import React, { useState } from 'react';
import { View, Text, StyleSheet, TouchableOpacity, Alert } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation } from '@react-navigation/native';
import { colors, spacing, typography } from '@theme';
import PINInput from '@components/inputs/PINInput';
import PrimaryButton from '@components/buttons/PrimaryButton';
import { authApi } from '@services/api/auth';

export default function CreatePIN() {
  const navigation = useNavigation();
  const [pin, setPin] = useState('');
  const [confirmPin, setConfirmPin] = useState('');
  const [step, setStep] = useState<'enter' | 'confirm'>('enter');
  const [isLoading, setIsLoading] = useState(false);

  const handlePinComplete = (enteredPin: string) => {
    if (step === 'enter') {
      setPin(enteredPin);
      setStep('confirm');
    } else {
      setConfirmPin(enteredPin);
    }
  };

  const handleSubmit = async () => {
    if (pin !== confirmPin) {
      Alert.alert('Error', 'PINs do not match. Please try again.');
      setStep('enter');
      setPin('');
      setConfirmPin('');
      return;
    }

    setIsLoading(true);
    try {
      const response = await authApi.setPin(pin, confirmPin);
      if (response.success) {
        Alert.alert('Success', 'PIN created successfully!', [
          { text: 'Continue', onPress: () => navigation.navigate('Main') },
        ]);
      }
    } catch (error: any) {
      Alert.alert('Error', error.message || 'Failed to set PIN');
      setStep('enter');
      setPin('');
      setConfirmPin('');
    } finally {
      setIsLoading(false);
    }
  };

  const handleBack = () => {
    if (step === 'confirm') {
      setStep('enter');
      setPin('');
      setConfirmPin('');
    } else {
      navigation.goBack();
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <TouchableOpacity style={styles.backButton} onPress={handleBack}>
        <Text style={styles.backText}>← Back</Text>
      </TouchableOpacity>

      <View style={styles.content}>
        <View style={styles.iconContainer}>
          <Text style={styles.icon}>🔒</Text>
        </View>

        <Text style={styles.title}>
          {step === 'enter' ? 'Create PIN' : 'Confirm PIN'}
        </Text>
        <Text style={styles.subtitle}>
          {step === 'enter'
            ? 'Create a 4-digit PIN for secure transactions'
            : 'Re-enter your PIN to confirm'}
        </Text>

        <PINInput length={4} onComplete={handlePinComplete} masked />

        {step === 'confirm' && confirmPin.length === 4 && (
          <PrimaryButton
            title="Set PIN"
            onPress={handleSubmit}
            isLoading={isLoading}
            style={styles.submitButton}
          />
        )}
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  backButton: {
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.md,
  },
  backText: {
    fontSize: typography.fontSize.base,
    color: colors.primary[500],
    fontWeight: typography.fontWeight.medium,
  },
  content: {
    flex: 1,
    alignItems: 'center',
    paddingTop: spacing['2xl'],
    paddingHorizontal: spacing.xl,
  },
  iconContainer: {
    width: 80,
    height: 80,
    backgroundColor: colors.gray[100],
    borderRadius: 40,
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: spacing.xl,
  },
  icon: {
    fontSize: 40,
  },
  title: {
    fontSize: typography.fontSize['2xl'],
    fontWeight: typography.fontWeight.bold,
    color: colors.text.primary,
    marginBottom: spacing.sm,
  },
  subtitle: {
    fontSize: typography.fontSize.base,
    color: colors.text.secondary,
    textAlign: 'center',
    marginBottom: spacing['3xl'],
  },
  submitButton: {
    marginTop: spacing.xl,
    width: '100%',
  },
});