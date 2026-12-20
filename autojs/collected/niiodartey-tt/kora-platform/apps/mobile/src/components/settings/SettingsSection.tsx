// apps/mobile/src/components/settings/SettingsSection.tsx
import React, { ReactNode } from 'react';
import { View, Text, StyleSheet } from 'react-native';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedShadows,
  enhancedSpacing,
} from '../../theme/enhanced';

interface SettingsSectionProps {
  title?: string;
  children: ReactNode;
  style?: any;
}

export default function SettingsSection({
  title,
  children,
  style,
}: SettingsSectionProps) {
  return (
    <View style={[styles.container, style]}>
      {title && <Text style={styles.title}>{title}</Text>}
      <View style={[styles.card, enhancedShadows.sm]}>{children}</View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    marginBottom: enhancedSpacing.xl,
  },
  title: {
    fontSize: enhancedTypography.fontSize.sm,
    fontWeight: enhancedTypography.weight.semibold,
    color: '#6B7280',
    textTransform: 'uppercase',
    letterSpacing: 0.5,
    marginBottom: enhancedSpacing.sm,
    paddingHorizontal: enhancedSpacing.xs,
  },
  card: {
    backgroundColor: '#FFFFFF',
    borderRadius: enhancedBorderRadius.lg,
    overflow: 'hidden',
    borderWidth: 1,
    borderColor: '#F3F4F6',
  },
});