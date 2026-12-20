// apps/mobile/src/screens/settings/TwoFactorScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity, Switch } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, DeviceMobile, Key, Copy, Check } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

export default function TwoFactorScreen() {
  const navigation = useNavigation();

  const [twoFactorEnabled, setTwoFactorEnabled] = useState(false);
  const [backupCodes] = useState(['1234-5678', '9012-3456', '7890-1234', '5678-9012']);

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Two-Factor Authentication</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <View style={styles.heroSection}>
          <View style={styles.heroIcon}>
            <Key size={64} color={colors.primary.royalBlue} weight="light" />
          </View>
          <Text style={styles.heroTitle}>Add Extra Security</Text>
          <Text style={styles.heroSubtitle}>
            Protect your account with an authenticator app
          </Text>
        </View>

        <View style={styles.toggleContainer}>
          <View style={styles.toggleLeft}>
            <View style={styles.toggleIcon}>
              <DeviceMobile size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View>
              <Text style={styles.toggleTitle}>Enable 2FA</Text>
              <Text style={styles.toggleSubtitle}>Requires code from authenticator app</Text>
            </View>
          </View>
          <Switch
            value={twoFactorEnabled}
            onValueChange={setTwoFactorEnabled}
            trackColor={{ false: colors.border.default, true: colors.primary.royalBlue }}
            thumbColor={twoFactorEnabled ? colors.neutral.white : colors.text.muted}
            ios_backgroundColor={colors.border.default}
          />
        </View>

        {twoFactorEnabled && (
          <>
            <View style={styles.qrSection}>
              <View style={styles.qrPlaceholder}>
                <Text style={styles.qrText}>QR Code</Text>
              </View>
              <Text style={styles.qrInstruction}>
                Scan this QR code with Google Authenticator, Authy, or similar app
              </Text>
            </View>

            <View style={styles.backupSection}>
              <Text style={styles.sectionTitle}>Backup Codes</Text>
              <Text style={styles.backupInfo}>
                Save these codes in a safe place. Use one to log in if you lose access to your authenticator app.
              </Text>
              <View style={styles.codesList}>
                {backupCodes.map((code, index) => (
                  <View key={index} style={styles.codeItem}>
                    <Text style={styles.codeText}>{code}</Text>
                    <TouchableOpacity style={styles.copyButton}>
                      <Copy size={20} color={colors.primary.royalBlue} weight="light" />
                    </TouchableOpacity>
                  </View>
                ))}
              </View>
            </View>
          </>
        )}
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
  qrSection: {
    alignItems: 'center',
    marginBottom: spacing.xl,
  },
  qrPlaceholder: {
    width: 200,
    height: 200,
    backgroundColor: colors.background.glass,
    borderRadius: borderRadius.lg,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.lg,
  },
  qrText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
  },
  qrInstruction: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    lineHeight: 22,
  },
  backupSection: {
    marginBottom: spacing.xl,
  },
  sectionTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.md,
  },
  backupInfo: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    marginBottom: spacing.lg,
    lineHeight: 22,
  },
  codesList: {
    gap: spacing.md,
  },
  codeItem: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    ...shadows.sm,
  },
  codeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
    fontWeight: typography.weight.medium,
    letterSpacing: 2,
  },
  copyButton: {
    padding: spacing.sm,
  },
});