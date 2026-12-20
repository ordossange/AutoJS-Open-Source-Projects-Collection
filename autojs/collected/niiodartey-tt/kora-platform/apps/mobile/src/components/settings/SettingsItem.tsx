// apps/mobile/src/components/settings/SettingsItem.tsx
import React from 'react';
import { TouchableOpacity, Text, View, StyleSheet } from 'react-native';
import { Feather } from '@expo/vector-icons';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedSpacing,
} from '../../theme/enhanced';

interface SettingsItemProps {
  icon: keyof typeof Feather.glyphMap;
  iconColor?: string;
  iconBgColor?: string;
  label: string;
  subtitle?: string;
  value?: string;
  showChevron?: boolean;
  showBorder?: boolean;
  onPress?: () => void;
  disabled?: boolean;
  destructive?: boolean;
}

export default function SettingsItem({
  icon,
  iconColor = enhancedColors.brand.primary,
  iconBgColor = enhancedColors.glass.primary,
  label,
  subtitle,
  value,
  showChevron = true,
  showBorder = true,
  onPress,
  disabled = false,
  destructive = false,
}: SettingsItemProps) {
  return (
    <TouchableOpacity
      style={[
        styles.container,
        showBorder && styles.containerBorder,
        disabled && styles.containerDisabled,
      ]}
      onPress={onPress}
      disabled={disabled || !onPress}
      activeOpacity={0.7}
    >
      <View style={[styles.iconContainer, { backgroundColor: iconBgColor }]}>
        <Feather name={icon} size={20} color={iconColor} />
      </View>

      <View style={styles.content}>
        <Text
          style={[
            styles.label,
            destructive && styles.labelDestructive,
            disabled && styles.labelDisabled,
          ]}
        >
          {label}
        </Text>
        {subtitle && <Text style={styles.subtitle}>{subtitle}</Text>}
      </View>

      {value && <Text style={styles.value}>{value}</Text>}

      {showChevron && onPress && (
        <Feather name="chevron-right" size={20} color="#D1D5DB" />
      )}
    </TouchableOpacity>
  );
}

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: enhancedSpacing.lg,
    paddingHorizontal: enhancedSpacing.lg,
  },
  containerBorder: {
    borderBottomWidth: 1,
    borderBottomColor: '#F3F4F6',
  },
  containerDisabled: {
    opacity: 0.5,
  },
  iconContainer: {
    width: 40,
    height: 40,
    borderRadius: enhancedBorderRadius.md,
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: enhancedSpacing.md,
  },
  content: {
    flex: 1,
  },
  label: {
    fontSize: enhancedTypography.fontSize.base,
    fontWeight: enhancedTypography.weight.medium,
    color: '#111827',
  },
  labelDestructive: {
    color: '#EF4444',
  },
  labelDisabled: {
    color: '#9CA3AF',
  },
  subtitle: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    marginTop: 2,
  },
  value: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    marginRight: enhancedSpacing.sm,
  },
});