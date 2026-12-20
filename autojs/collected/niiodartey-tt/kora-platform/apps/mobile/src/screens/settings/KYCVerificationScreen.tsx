// apps/mobile/src/screens/settings/KYCVerificationScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import {
  ArrowLeft,
  IdentificationCard,
  CheckCircle,
  Clock,
  XCircle,
} from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type KYCStatus = 'not_started' | 'pending' | 'verified' | 'rejected';

export default function KYCVerificationScreen() {
  const navigation = useNavigation();
  const [kycStatus] = useState<KYCStatus>('not_started'); // TODO: Fetch from API

  const statusConfig = {
    not_started: {
      title: 'Verify Your Identity',
      subtitle: 'Complete KYC to unlock higher limits and full features',
      icon: IdentificationCard,
      color: colors.primary.royalBlue,
      bgColor: 'rgba(31, 78, 121, 0.1)',
      buttonText: 'Start Verification',
      statusIcon: null,
    },
    pending: {
      title: 'Verification in Progress',
      subtitle: 'We are reviewing your documents. This usually takes 1-3 business days.',
      icon: Clock,
      color: '#F59E0B',
      bgColor: 'rgba(245, 158, 11, 0.1)',
      buttonText: 'View Status',
      statusIcon: Clock,
    },
    verified: {
      title: 'Identity Verified',
      subtitle: 'Your account is fully verified. Enjoy unlimited transactions.',
      icon: CheckCircle,
      color: colors.accent.mintSage,
      bgColor: 'rgba(16, 185, 129, 0.1)',
      buttonText: 'View Certificate',
      statusIcon: CheckCircle,
    },
    rejected: {
      title: 'Verification Failed',
      subtitle: 'Your submission was rejected. Please review and resubmit.',
      icon: XCircle,
      color: colors.error.red,
      bgColor: 'rgba(239, 68, 68, 0.1)',
      buttonText: 'Resubmit Documents',
      statusIcon: XCircle,
    },
  };

  const config = statusConfig[kycStatus];

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>KYC Verification</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <View style={[styles.statusCard, { backgroundColor: config.bgColor }]}>
          <config.icon size={64} color={config.color} weight="light" />
          <Text style={[styles.statusTitle, { color: config.color }]}>{config.title}</Text>
          <Text style={styles.statusSubtitle}>{config.subtitle}</Text>
          {config.statusIcon && (
            <View style={styles.statusBadge}>
              <config.statusIcon size={20} color={config.color} weight="light" />
              <Text style={[styles.statusBadgeText, { color: config.color }]}>
                {kycStatus === 'pending' ? 'Pending Review' : kycStatus === 'verified' ? 'Verified' : 'Rejected'}
              </Text>
            </View>
          )}
        </View>

        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Why Verify?</Text>
          <View style={styles.benefitItem}>
            <CheckCircle size={20} color={colors.accent.mintSage} weight="light" />
            <Text style={styles.benefitText}>Higher transaction limits</Text>
          </View>
          <View style={styles.benefitItem}>
            <CheckCircle size={20} color={colors.accent.mintSage} weight="light" />
            <Text style={styles.benefitText}>Access to premium features</Text>
          </View>
          <View style={styles.benefitItem}>
            <CheckCircle size={20} color={colors.accent.mintSage} weight="light" />
            <Text style={styles.benefitText}>Enhanced account security</Text>
          </View>
        </View>

        <AnimatedButton
          title={config.buttonText}
          onPress={() => {
            if (kycStatus === 'not_started') {
              navigation.navigate('KYCUploadScreen');
            }
          }}
          variant="primary"
          size="lg"
          fullWidth
          style={styles.actionButton}
        />
      </ScrollView>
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
  },
  statusCard: {
    alignItems: 'center',
    padding: spacing['2xl'],
    borderRadius: borderRadius.xl,
    marginBottom: spacing.xl,
    ...shadows.md,
  },
  statusTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    textAlign: 'center',
    marginTop: spacing.lg,
    marginBottom: spacing.md,
  },
  statusSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    lineHeight: 22,
    marginBottom: spacing.xl,
  },
  statusBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.neutral.white,
    paddingHorizontal: spacing.md,
    paddingVertical: spacing.sm,
    borderRadius: borderRadius.full,
    gap: spacing.xs,
    ...shadows.sm,
  },
  statusBadgeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
  },
  infoSection: {
    marginBottom: spacing.xl,
  },
  sectionTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.lg,
  },
  benefitItem: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.md,
    marginBottom: spacing.md,
  },
  benefitText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
    flex: 1,
  },
  actionButton: {
    marginTop: 'auto',
  },
});