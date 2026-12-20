// apps/mobile/src/screens/auth/SignupConfirmName.tsx
import React, { useState } from 'react';
import {
  View,
  Text,
  TextInput,
  StyleSheet,
  TouchableOpacity,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { ArrowLeftIcon } from 'phosphor-react-native/src/icons/ArrowLeft';
import { UserCircleIcon } from 'phosphor-react-native/src/icons/UserCircle';
import { ShieldCheckIcon } from 'phosphor-react-native/src/icons/ShieldCheck';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import { authApi } from '../../services/api/auth';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

type SignupConfirmNameRouteProp = RouteProp<any, 'SignupConfirmName'>;

/**
 * Utility to split a full name into first and last/other names.
 * Assumes the first word is the first name, and the rest is the last name(s).
 */
const splitName = (fullName: string): { firstName: string, lastName: string } => {
  const parts = fullName.trim().split(/\s+/).filter(p => p.length > 0);
  if (parts.length === 0) {
    return { firstName: '', lastName: '' };
  }
  const firstName = parts[0];
  const lastName = parts.length > 1 ? parts.slice(1).join(' ') : '';
  return { firstName, lastName };
};

export default function SignupConfirmName() {
  const navigation = useNavigation();
  const route = useRoute<SignupConfirmNameRouteProp>();
  const { phone, legalName: initialLegalName } = route.params || { phone: '', legalName: '' };

  const [legalName, setLegalName] = useState(initialLegalName || '');
  const [isEditing, setIsEditing] = useState(false);
  const [isApiLoading, setIsApiLoading] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const handleConfirm = async () => {
    if (!legalName.trim()) {
      setErrorMessage('Please enter your legal name.');
      setShowErrorModal(true);
      return;
    }
    
    setIsApiLoading(true);
    const { firstName, lastName } = splitName(legalName);

    try {
      // CRITICAL FIX: Changed from authApi.confirmLegalName to the correct function name authApi.confirmNameAndSignup
      // and provided the required firstName, lastName parameters.
      const response = await authApi.confirmNameAndSignup(
        phone, 
        firstName, 
        lastName, 
        legalName
      );
      
      if (response.success && response.user) {
        navigation.navigate('SignupSetPIN' as never, { user: response.user } as never);
      } else {
        setErrorMessage(response.message || 'Failed to confirm name. Please try again.');
        setShowErrorModal(true);
      }
    } catch (error: any) {
      setErrorMessage(error.message || 'An error occurred. Please try again.');
      setShowErrorModal(true);
    } finally {
      setIsApiLoading(false);
    }
  };

  const handleEdit = () => {
    setIsEditing(true);
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeftIcon size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
      </View>

      <View style={styles.content}>
        <UserCircleIcon size={64} color={colors.primary.royalBlue} weight="light" style={styles.icon} />

        <Text style={styles.title}>Confirm Your Name</Text>
        <Text style={styles.subtitle}>
          We retrieved this from your provider. Is this correct?
        </Text>

        <View style={styles.nameInputContainer}>
          <TextInput
            style={[styles.nameInput, !isEditing && styles.nameInputDisabled]}
            value={legalName}
            onChangeText={setLegalName}
            editable={isEditing && !isApiLoading}
            placeholder="Your Legal Name"
            placeholderTextColor={colors.text.muted}
          />
          {!isEditing && (
            <TouchableOpacity onPress={handleEdit} style={styles.editButton} disabled={isApiLoading}>
              <Text style={styles.editText}>Edit</Text>
            </TouchableOpacity>
          )}
        </View>

        <View style={styles.kycCard}>
          <ShieldCheckIcon size={20} color={colors.primary.royalBlue} weight="light" />
          <Text style={styles.kycText}>
            This name will be used for KYC verification and cannot be changed later.
          </Text>
        </View>

        <AnimatedButton
          title={isApiLoading ? 'Confirming...' : 'Confirm & Continue'}
          onPress={handleConfirm}
          variant="primary"
          size="lg"
          fullWidth
          disabled={!legalName.trim() || isApiLoading}
          style={styles.confirmButton}
        />
      </View>

      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="Error"
        message={errorMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowErrorModal(false)}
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
  header: {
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
  },
  content: {
    flex: 1,
    alignItems: 'center',
    paddingHorizontal: spacing.xl,
  },
  icon: {
    marginBottom: spacing.lg,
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
  nameInputContainer: {
    width: '100%',
    position: 'relative',
    marginBottom: spacing.xl,
  },
  nameInput: {
    width: '100%',
    backgroundColor: colors.neutral.white,
    borderWidth: 2,
    borderColor: colors.border.default,
    borderRadius: borderRadius.lg,
    paddingVertical: spacing.md,
    paddingHorizontal: spacing.lg,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
  },
  nameInputDisabled: {
    backgroundColor: colors.background.default,
  },
  editButton: {
    position: 'absolute',
    right: spacing.md,
    top: '50%',
    marginTop: -10,
  },
  editText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.label,
    color: colors.primary.royalBlue,
    fontWeight: typography.weight.medium,
  },
  kycCard: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.glass,
    padding: spacing.md,
    borderRadius: borderRadius.md,
    marginBottom: spacing['2xl'],
    gap: spacing.sm,
    width: '100%',
  },
  kycText: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  confirmButton: {
    marginTop: 'auto',
    marginBottom: spacing['2xl'],
  },
});