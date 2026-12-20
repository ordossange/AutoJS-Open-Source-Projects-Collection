// apps/mobile/src/components/buttons/PrimaryButton.tsx
// COMPLETE REDESIGN: Unified premium button using new design system
// Supports primary/secondary/destructive, loading state, sizes, icons

import React from 'react';
import {
  TouchableOpacity,
  Text,
  ActivityIndicator,
  StyleSheet,
  TouchableOpacityProps,
} from 'react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type ButtonVariant = 'primary' | 'secondary' | 'destructive' | 'outline';

interface PrimaryButtonProps extends TouchableOpacityProps {
  title: string;
  variant?: ButtonVariant;
  size?: 'sm' | 'md' | 'lg';
  isLoading?: boolean;
  iconLeft?: React.ReactNode;
  iconRight?: React.ReactNode;
}

export default function PrimaryButton({
  title,
  variant = 'primary',
  size = 'lg',
  isLoading = false,
  iconLeft,
  iconRight,
  disabled,
  style,
  ...props
}: PrimaryButtonProps) {
  const variantStyles = {
    primary: {
      backgroundColor: colors.primary.royalBlue,
      textColor: colors.neutral.white,
    },
    secondary: {
      backgroundColor: colors.background.glass,
      textColor: colors.primary.royalBlue,
    },
    destructive: {
      backgroundColor: colors.error.red,
      textColor: colors.neutral.white,
    },
    outline: {
      backgroundColor: 'transparent',
      textColor: colors.primary.royalBlue,
      borderColor: colors.primary.royalBlue,
    },
  };

  const current = variantStyles[variant];

  return (
    <TouchableOpacity
      style={[
        styles.button,
        styles[size],
        {
          backgroundColor: current.backgroundColor,
          borderColor: current.borderColor || 'transparent',
          borderWidth: variant === 'outline' ? 2 : 0,
        },
        disabled && styles.disabled,
        style,
      ]}
      disabled={disabled || isLoading}
      activeOpacity={0.8}
      {...props}
    >
      {isLoading ? (
        <ActivityIndicator color={current.textColor} />
      ) : (
        <>
          {iconLeft && <View style={styles.iconLeft}>{iconLeft}</View>}
          <Text style={[
            styles.text,
            styles[`${size}Text`],
            { color: current.textColor },
            disabled && styles.textDisabled,
          ]}>
            {title}
          </Text>
          {iconRight && <View style={styles.iconRight}>{iconRight}</View>}
        </>
      )}
    </TouchableOpacity>
  );
}

const styles = StyleSheet.create({
  button: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    borderRadius: borderRadius.lg,
    ...shadows.sm,
  },
  sm: {
    height: 40,
    paddingHorizontal: spacing.lg,
  },
  md: {
    height: 48,
    paddingHorizontal: spacing.xl,
  },
  lg: {
    height: 56,
    paddingHorizontal: spacing.xl,
  },
  text: {
    fontFamily: typography.fontFamily,
    fontWeight: typography.weight.semibold,
  },
  smText: {
    fontSize: typography.fontSize.sm,
  },
  mdText: {
    fontSize: typography.fontSize.body,
  },
  lgText: {
    fontSize: typography.fontSize.lg,
  },
  iconLeft: {
    marginRight: spacing.sm,
  },
  iconRight: {
    marginLeft: spacing.sm,
  },
  disabled: {
    opacity: 0.5,
  },
  textDisabled: {
    opacity: 0.7,
  },
});