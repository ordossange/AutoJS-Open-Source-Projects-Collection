// apps/mobile/src/components/atoms/GlassCard.tsx
import React, { ReactNode } from 'react';
import { View, StyleSheet, ViewStyle } from 'react-native';
import { BlurView } from 'expo-blur';
import {
  colors,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface GlassCardProps {
  children: ReactNode;
  intensity?: number;
  tint?: 'light' | 'dark' | 'default';
  borderRadius?: keyof typeof borderRadius;
  padding?: number;
  style?: ViewStyle;
  elevation?: 'sm' | 'md' | 'lg' | 'xl';
}

export default function GlassCard({
  children,
  intensity = 30,
  tint = 'light',
  borderRadius: br = 'xl',
  padding = spacing.xl,
  style,
  elevation = 'md',
}: GlassCardProps) {
  const radius = borderRadius[br];
  const shadow = shadows[elevation];

  return (
    <View
      style={[
        styles.container,
        { borderRadius: radius },
        shadow,
        style,
      ]}
    >
      <BlurView intensity={intensity} tint={tint} style={StyleSheet.absoluteFill} />
      <View style={[styles.content, { borderRadius: radius, padding }]}>
        {children}
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    overflow: 'hidden',
    borderWidth: 1,
    borderColor: 'rgba(255, 255, 255, 0.2)',
    backgroundColor: 'rgba(255, 255, 255, 0.05)',
  },
  content: {
    backgroundColor: 'transparent',
  },
});