// apps/mobile/src/screens/settings/ChangePINScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, Lock } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import InputField from '../../components/atoms/InputField';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import { usersApi } from '../../services/api/user';
import {
  colors,
  typography,
  spacing,
  borderRadius,
} from '../../theme/designSystem';

export default function ChangePINScreen() {
  const navigation = useNavigation();

  const [currentPIN, setCurrentPIN] = useState('');
  const [newPIN, setNewPIN] = useState('');
  const [confirmPIN, setConfirmPIN] = useState('');
  const [isChanging, setIsChanging] = useState(false);
  const [showSuccess, setShowSuccess] = useState(false);
  const [showError, setShowError] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const handleSave = async () => {
    if (currentPIN.length !== 4 || newPIN.length !== 4) {
      setErrorMessage('PIN must be 4 digits');
      setShowError(true);
      return;
    }

    if (newPIN !== confirmPIN) {
      setErrorMessage('New PIN and confirmation do not match');
      setShowError(true);
      return;
    }

    setIsChanging(true);
    try {
      await usersApi.updatePIN(currentPIN, newPIN);
      setShowSuccess(true);
      setTimeout(() => {
        navigation.goBack();
      }, 1500);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to change PIN');
      setShowError(true);
    } finally {
      setIsChanging(false);
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Change PIN</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <View style={styles.iconContainer}>
          <Lock size={64} color={colors.primary.royalBlue} weight="light" />
        </View>

        <Text style={styles.description}>
          Enter your current PIN and choose a new 4-digit PIN
        </Text>

        <View style={styles.form}>
          <InputField
            label="Current PIN"
            value={currentPIN}
            onChangeText={setCurrentPIN}
            secureTextEntry
            keyboardType="number-pad"
            maxLength={4}
            placeholder="••••"
          />

          <InputField
            label="New PIN"
            value={newPIN}
            onChangeText={setNewPIN}
            secureTextEntry
            keyboardType="number-pad"
            maxLength={4}
            placeholder="••••"
          />

          <InputField
            label="Confirm New PIN"
            value={confirmPIN}
            onChangeText={setConfirmPIN}
            secureTextEntry
            keyboardType="number-pad"
            maxLength={4}
            placeholder="••••"
          />
        </View>

        <AnimatedButton
          title={isChanging ? 'Changing...' : 'Change PIN'}
          onPress={handleSave}
          variant="primary"
          size="lg"
          fullWidth
          disabled={isChanging || currentPIN.length !== 4 || newPIN.length !== 4 || newPIN !== confirmPIN}
          style={styles.submitButton}
        />
      </ScrollView>

      <PremiumModal
        visible={showSuccess}
        type="success"
        title="PIN Changed"
        message="Your PIN has been successfully updated."
        primaryButtonText="OK"
        onPrimaryPress={() => setShowSuccess(false)}
        onClose={() => setShowSuccess(false)}
        showCloseButton={false}
      />

      <PremiumModal
        visible={showError}
        type="error"
        title="Change Failed"
        message={errorMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowError(false)}
        onClose={() => setShowError(false)}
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
    flexGrow: 1,
    alignItems: 'center',
  },
  iconContainer: {
    width: 120,
    height: 120,
    borderRadius: borderRadius.full,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.xl,
  },
  description: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    marginBottom: spacing.xl,
    lineHeight: 22,
    maxWidth: '80%',
  },
  form: {
    width: '100%',
    gap: spacing.lg,
    marginBottom: spacing.xl,
  },
  submitButton: {
    marginTop: 'auto',
    width: '100%',
  },
});