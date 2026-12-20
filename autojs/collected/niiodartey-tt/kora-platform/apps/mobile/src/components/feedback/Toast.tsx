// apps/mobile/src/components/atoms/Toast.tsx
// COMPLETE REDESIGN: Premium toast using new design system + Phosphor icons

import React, { useEffect } from 'react';
import { View, Text, StyleSheet, Animated } from 'react-native';
import {
  CheckCircle,
  XCircle,
  Info,
} from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface ToastProps {
  message: string;
  type: 'success' | 'error' | 'info';
  onHide: () => void;
}

const ICON_CONFIG = {
  success: { Icon: CheckCircle, color: colors.accent.mintSage },
  error: { Icon: XCircle, color: colors.error.red },
  info: { Icon: Info, color: colors.primary.skyBlue },
};

export default function Toast({ message, type, onHide }: ToastProps) {
  const opacity = new Animated.Value(0);
  const { Icon, color } = ICON_CONFIG[type];

  useEffect(() => {
    Animated.sequence([
      Animated.timing(opacity, {
        toValue: 1,
        duration: 300,
        useNativeDriver: true,
      }),
      Animated.delay(3000),
      Animated.timing(opacity, {
        toValue: 0,
        duration: 300,
        useNativeDriver: true,
      }),
    ]).start(() => onHide());
  }, [onHide]);

  return (
    <Animated.View style={[styles.container, shadows.lg, { opacity }]}>
      <View style={styles.content}>
        <Icon size={24} color={color} weight="fill" />
        <Text style={styles.message}>{message}</Text>
      </View>
    </Animated.View>
  );
}

const styles = StyleSheet.create({
  container: {
    position: 'absolute',
    top: 80,
    left: spacing.xl,
    right: spacing.xl,
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.xl,
    zIndex: 9999,
  },
  content: {
    flexDirection: 'row',
    alignItems: 'center',
    padding: spacing.lg,
    gap: spacing.md,
  },
  message: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
  },
});