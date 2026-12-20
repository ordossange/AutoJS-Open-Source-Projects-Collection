// apps/mobile/src/screens/auth/OnboardingCarousel.tsx
import React from 'react';
import { View, Text, StyleSheet } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation } from '@react-navigation/native';
import { colors, spacing, typography } from '@theme';
import PrimaryButton from '@components/buttons/PrimaryButton';

export default function OnboardingCarousel() {
  const navigation = useNavigation();

  return (
    <SafeAreaView style={styles.container} edges={['top', 'bottom']}>
      <View style={styles.content}>
        {/* Logo */}
        <View style={styles.logoContainer}>
          <Text style={styles.logo}>🛡️</Text>
        </View>

        {/* Main Content */}
        <View style={styles.textContent}>
          <Text style={styles.appName}>Kora Financial</Text>
          <Text style={styles.tagline}>
            Secure, bank-grade financial management for everyone.
          </Text>
          <Text style={styles.description}>
            • Safe escrow transactions{'\n'}
            • Instant mobile money payments{'\n'}
            • Dispute resolution{'\n'}
            • Delivery tracking
          </Text>
        </View>

        {/* Decorative blob */}
        <View style={styles.blob} />
      </View>

      {/* Action Buttons */}
      <View style={styles.footer}>
        <PrimaryButton
          title="Create Account"
          onPress={() => navigation.navigate('SignupPhoneEntry')}
        />
        <PrimaryButton
          title="Log In"
          variant="secondary"
          onPress={() => navigation.navigate('Login')}
          style={styles.secondaryButton}
        />
      </View>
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
    alignItems: 'center',
    justifyContent: 'center',
    position: 'relative',
    padding: spacing.xl,
  },
  blob: {
    position: 'absolute',
    top: -100,
    right: -100,
    width: 300,
    height: 300,
    backgroundColor: colors.primary[50],
    borderRadius: 150,
    opacity: 0.5,
  },
  logoContainer: {
    width: 96,
    height: 96,
    backgroundColor: colors.primary[900],
    borderRadius: 24,
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: spacing['2xl'],
    transform: [{ rotate: '3deg' }],
  },
  logo: {
    fontSize: 48,
  },
  textContent: {
    alignItems: 'center',
    zIndex: 1,
  },
  appName: {
    fontSize: typography.fontSize['3xl'],
    fontWeight: typography.fontWeight.bold,
    color: colors.text.primary,
    marginBottom: spacing.md,
  },
  tagline: {
    fontSize: typography.fontSize.base,
    color: colors.text.secondary,
    textAlign: 'center',
    marginBottom: spacing.xl,
    maxWidth: 280,
  },
  description: {
    fontSize: typography.fontSize.base,
    color: colors.text.secondary,
    textAlign: 'left',
    lineHeight: 24,
  },
  footer: {
    padding: spacing.xl,
    gap: spacing.md,
  },
  secondaryButton: {
    marginTop: spacing.sm,
  },
});