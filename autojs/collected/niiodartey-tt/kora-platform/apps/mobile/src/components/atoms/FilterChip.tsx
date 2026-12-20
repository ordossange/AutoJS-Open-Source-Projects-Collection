// apps/mobile/src/components/atoms/FilterChip.tsx
import React from 'react';
import { TouchableOpacity, Text, View, StyleSheet } from 'react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
} from '../../theme/designSystem';

interface FilterChipProps {
  label: string;
  isActive: boolean;
  count?: number;
  onPress: () => void;
}

export default function FilterChip({
  label,
  isActive,
  count,
  onPress,
}: FilterChipProps) {
  return (
    <TouchableOpacity
      style={[styles.chip, isActive && styles.chipActive]}
      onPress={onPress}
      activeOpacity={0.7}
    >
      <Text style={[styles.label, isActive && styles.labelActive]}>
        {label}
      </Text>
      {count !== undefined && count > 0 && (
        <View style={[styles.countBadge, isActive && styles.countBadgeActive]}>
          <Text style={[styles.countText, isActive && styles.countTextActive]}>
            {count}
          </Text>
        </View>
      )}
    </TouchableOpacity>
  );
}

const styles = StyleSheet.create({
  chip: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.card,
    paddingHorizontal: spacing.lg,
    paddingVertical: 8,
    borderRadius: borderRadius.full,
    borderWidth: 1,
    borderColor: colors.border.default,
    gap: spacing.xs,
  },
  chipActive: {
    backgroundColor: colors.primary.royalBlue,
    borderColor: colors.primary.royalBlue,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.muted,
  },
  labelActive: {
    color: colors.neutral.white,
    fontWeight: typography.weight.semibold,
  },
  countBadge: {
    backgroundColor: colors.background.glass,
    minWidth: 20,
    height: 20,
    borderRadius: borderRadius.full,
    justifyContent: 'center',
    alignItems: 'center',
  },
  countBadgeActive: {
    backgroundColor: colors.neutral.white,
  },
  countText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    fontWeight: typography.weight.bold,
    color: colors.text.muted,
  },
  countTextActive: {
    color: colors.primary.royalBlue,
  },
});