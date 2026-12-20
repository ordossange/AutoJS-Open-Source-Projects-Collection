// apps/mobile/src/components/chat/TypingIndicator.tsx
import React, { useEffect, useRef } from 'react';
import { View, Text, StyleSheet, Animated } from 'react-native';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedSpacing,
} from '../../theme/enhanced';

interface TypingIndicatorProps {
  userName?: string;
}

export default function TypingIndicator({ userName = 'User' }: TypingIndicatorProps) {
  const dot1Anim = useRef(new Animated.Value(0)).current;
  const dot2Anim = useRef(new Animated.Value(0)).current;
  const dot3Anim = useRef(new Animated.Value(0)).current;

  useEffect(() => {
    const animateDot = (anim: Animated.Value, delay: number) => {
      return Animated.loop(
        Animated.sequence([
          Animated.delay(delay),
          Animated.timing(anim, {
            toValue: -8,
            duration: 400,
            useNativeDriver: true,
          }),
          Animated.timing(anim, {
            toValue: 0,
            duration: 400,
            useNativeDriver: true,
          }),
        ])
      );
    };

    const animations = Animated.parallel([
      animateDot(dot1Anim, 0),
      animateDot(dot2Anim, 150),
      animateDot(dot3Anim, 300),
    ]);

    animations.start();

    return () => animations.stop();
  }, []);

  return (
    <View style={styles.container}>
      <View style={styles.avatarSmall}>
        <Text style={styles.avatarText}>{userName.charAt(0)}</Text>
      </View>

      <View style={styles.bubble}>
        <View style={styles.dotsContainer}>
          <Animated.View
            style={[
              styles.dot,
              {
                transform: [{ translateY: dot1Anim }],
              },
            ]}
          />
          <Animated.View
            style={[
              styles.dot,
              {
                transform: [{ translateY: dot2Anim }],
              },
            ]}
          />
          <Animated.View
            style={[
              styles.dot,
              {
                transform: [{ translateY: dot3Anim }],
              },
            ]}
          />
        </View>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    paddingHorizontal: enhancedSpacing.lg,
    marginBottom: enhancedSpacing.md,
    alignItems: 'flex-end',
  },
  avatarSmall: {
    width: 32,
    height: 32,
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: enhancedColors.brand.primary,
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: enhancedSpacing.sm,
  },
  avatarText: {
    fontSize: enhancedTypography.fontSize.xs,
    fontWeight: enhancedTypography.weight.semibold,
    color: '#FFFFFF',
  },
  bubble: {
    backgroundColor: '#F3F4F6',
    paddingHorizontal: enhancedSpacing.md,
    paddingVertical: enhancedSpacing.sm,
    borderRadius: enhancedBorderRadius.lg,
    borderBottomLeftRadius: 4,
  },
  dotsContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 4,
  },
  dot: {
    width: 8,
    height: 8,
    borderRadius: 4,
    backgroundColor: '#9CA3AF',
  },
});