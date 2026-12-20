// apps/mobile/src/components/atoms/StatusBadge.tsx
import React from 'react';
import { View, Text, StyleSheet } from 'react-native';
import {
  Clock,
  Shield,
  CheckCircle,
  AlertCircle,
  XCircle,
} from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
} from '../../theme/designSystem';

export type BadgeStatus = 'pending' | 'funded' | 'completed' | 'disputed' | 'cancelled';

interface StatusBadgeProps {
  status: BadgeStatus;
  size?: 'sm' | 'md' | 'lg';
  showIcon?: boolean;
}

const STATUS_CONFIG: Record<
  BadgeStatus,
  {
    label: string;
    Icon: any;
    bgColor: string;
    borderColor: string;
    textColor: string;
    iconColor: string;
  }
> = {
  pending: {
    label: 'Pending',
    Icon: Clock,
    bgColor: 'rgba(167, 211, 247, 0.2)',
    borderColor: colors.primary.skyBlue,
    textColor: colors.primary.skyBlue,
    iconColor: colors.primary.skyBlue,
  },
  funded: {
    label: 'Funded',
    Icon: Shield,
    bgColor: 'rgba(31, 78, 121, 0.1)',
    borderColor: colors.primary.royalBlue,
    textColor: colors.primary.royalBlue,
    iconColor: colors.primary.royalBlue,
  },
  completed: {
    label: 'Completed',
    Icon: CheckCircle,
    bgColor: 'rgba(181, 226, 195, 0.2)',
    borderColor: colors.accent.mintSage,
    textColor: colors.accent.mintSage,
    iconColor: colors.accent.mintSage,
  },
  disputed: {
    label: 'Disputed',
    Icon: AlertCircle,
    bgColor: 'rgba(239, 68, 68, 0.1)',
    borderColor: colors.error.red,
    textColor: colors.error.red,
    iconColor: colors.error.red,
  },
  cancelled: {
    label: 'Cancelled',
    Icon: XCircle,
    bgColor: 'rgba(107, 114, 128, 0.1)',
    borderColor: colors.text.muted,
    textColor: colors.text.muted,
    iconColor: colors.text.muted,
  },
};

const SIZE_CONFIG = {
  sm: { paddingVertical: 6, paddingHorizontal: 10, fontSize: typography.fontSize.xs, iconSize: 14 },
  md: { paddingVertical: 8, paddingHorizontal: 14, fontSize: typography.fontSize.caption, iconSize: 16 },
  lg: { paddingVertical: 10, paddingHorizontal: 18, fontSize: typography.fontSize.body, iconSize: 18 },
};

export default function StatusBadge({
  status,
  size = 'md',
  showIcon = true,
}: StatusBadgeProps) {
  const config = STATUS_CONFIG[status];
  const sizeConfig = SIZE_CONFIG[size];

  return (
    <View
      style={[
        styles.container,
        {
          backgroundColor: config.bgColor,
          borderColor: config.borderColor,
          paddingVertical: sizeConfig.paddingVertical,
          paddingHorizontal: sizeConfig.paddingHorizontal,
        },
      ]}
    >
      {showIcon && (
        <config.Icon
          size={sizeConfig.iconSize}
          color={config.iconColor}
          weight="light"
          style={styles.icon}
        />
      )}
      <Text
        style={[
          styles.label,
          {
            color: config.textColor,
            fontSize: sizeConfig.fontSize,
          },
        ]}
      >
        {config.label}
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    alignItems: 'center',
    alignSelf: 'flex-start',
    borderRadius: borderRadius.full,
    borderWidth: 1,
  },
  icon: {
    marginRight: spacing.xs,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontWeight: typography.weight.semibold,
    letterSpacing: 0.5,
  },
});