// apps/mobile/src/components/ui/OfflineBanner.tsx
import React from 'react';
import { View, Text, StyleSheet } from 'react-native';
import { WifiSlash } from 'phosphor-react-native';
import { colors, typography, spacing } from '../../theme/designSystem';

interface OfflineBannerProps {
  isVisible: boolean;
}

export default function OfflineBanner({ isVisible }: OfflineBannerProps) {
  if (!isVisible) return null;

  return (
    <View style={styles.container}>
      <WifiSlash size={16} color={colors.neutral.white} weight="bold" />
      <Text style={styles.text}>No internet connection</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    backgroundColor: colors.error.red,
    paddingVertical: spacing.sm,
    paddingHorizontal: spacing.md,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    gap: spacing.xs,
  },
  text: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
});