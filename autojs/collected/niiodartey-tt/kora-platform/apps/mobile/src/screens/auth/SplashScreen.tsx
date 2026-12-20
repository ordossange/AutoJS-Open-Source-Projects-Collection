// apps/mobile/src/screens/auth/SplashScreen.tsx
import React, { useEffect, useRef } from 'react';
import { View, Text, StyleSheet, Animated } from 'react-native';
import { LinearGradient } from 'expo-linear-gradient';
import { Feather } from '@expo/vector-icons';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedSpacing,
} from '../../theme/enhanced';

export default function SplashScreen() {
  const fadeAnim = useRef(new Animated.Value(0)).current;
  const scaleAnim = useRef(new Animated.Value(0.8)).current;

  useEffect(() => {
    Animated.parallel([
      Animated.timing(fadeAnim, {
        toValue: 1,
        duration: 800,
        useNativeDriver: true,
      }),
      Animated.spring(scaleAnim, {
        toValue: 1,
        tension: 50,
        friction: 7,
        useNativeDriver: true,
      }),
    ]).start();
  }, []);

  return (
    <LinearGradient
      colors={enhancedColors.gradients.premium}
      start={{ x: 0, y: 0 }}
      end={{ x: 1, y: 1 }}
      style={styles.container}
    >
      <Animated.View
        style={[
          styles.content,
          {
            opacity: fadeAnim,
            transform: [{ scale: scaleAnim }],
          },
        ]}
      >
        {/* Logo Container */}
        <View style={styles.logoContainer}>
          <Feather name="shield" size={72} color="#FFFFFF" />
        </View>

        {/* App Name */}
        <Text style={styles.appName}>KORA</Text>
        <Text style={styles.tagline}>Secure Escrow Platform</Text>

        {/* Loading Indicator */}
        <View style={styles.loadingContainer}>
          <View style={styles.loadingBar}>
            <Animated.View
              style={[
                styles.loadingProgress,
                {
                  width: fadeAnim.interpolate({
                    inputRange: [0, 1],
                    outputRange: ['0%', '100%'],
                  }),
                },
              ]}
            />
          </View>
        </View>

        {/* Version */}
        <Text style={styles.version}>v1.0.0</Text>
      </Animated.View>

      {/* Bottom Branding */}
      <View style={styles.footer}>
        <Text style={styles.footerText}>Powered by Kora</Text>
        <Text style={styles.copyright}>© 2024 All rights reserved</Text>
      </View>
    </LinearGradient>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
  },
  content: {
    alignItems: 'center',
  },
  logoContainer: {
    width: 120,
    height: 120,
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: 'rgba(255, 255, 255, 0.2)',
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: enhancedSpacing.xl,
    borderWidth: 3,
    borderColor: 'rgba(255, 255, 255, 0.3)',
  },
  appName: {
    fontSize: 48,
    fontWeight: enhancedTypography.weight.extrabold,
    color: '#FFFFFF',
    letterSpacing: 8,
    marginBottom: enhancedSpacing.xs,
  },
  tagline: {
    fontSize: enhancedTypography.fontSize.base,
    color: 'rgba(255, 255, 255, 0.9)',
    marginBottom: enhancedSpacing['3xl'],
  },
  loadingContainer: {
    width: 200,
    marginBottom: enhancedSpacing.xl,
  },
  loadingBar: {
    height: 4,
    backgroundColor: 'rgba(255, 255, 255, 0.3)',
    borderRadius: enhancedBorderRadius.full,
    overflow: 'hidden',
  },
  loadingProgress: {
    height: '100%',
    backgroundColor: '#FFFFFF',
    borderRadius: enhancedBorderRadius.full,
  },
  version: {
    fontSize: enhancedTypography.fontSize.sm,
    color: 'rgba(255, 255, 255, 0.7)',
  },
  footer: {
    position: 'absolute',
    bottom: enhancedSpacing['2xl'],
    alignItems: 'center',
  },
  footerText: {
    fontSize: enhancedTypography.fontSize.sm,
    color: 'rgba(255, 255, 255, 0.8)',
    marginBottom: 4,
  },
  copyright: {
    fontSize: enhancedTypography.fontSize.xs,
    color: 'rgba(255, 255, 255, 0.6)',
  },
});