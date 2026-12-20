// apps/mobile/src/components/atoms/Avatar.tsx
import React from 'react';
import { View, Text, Image, StyleSheet, ViewStyle } from 'react-native';
// CRITICAL FIX: Import new design system tokens
import { colors, typography, spacing } from '../../theme/designSystem'; 

export type AvatarSize = 'xs' | 'sm' | 'md' | 'lg' | 'xl' | '2xl' | '3xl' | '4xl';
export type StatusType = 'online' | 'offline' | 'away' | 'busy';

// Define avatar sizes using the new design system's spacing scale (8px base unit)
const AVATAR_SIZES: Record<AvatarSize, number> = {
  xs: 24, 
  sm: 32, // Equivalent to spacing.xl
  md: 40, 
  lg: 48, // Equivalent to spacing['2xl']
  xl: 64, // Equivalent to spacing['3xl']
  '2xl': 80, 
  '3xl': 96, 
  '4xl': 128,
};

// Map status types to the new color tokens
const STATUS_RING_COLORS: Record<StatusType, string> = {
  online: colors.success.green,
  offline: colors.text.muted,
  away: colors.warning.yellow,
  busy: colors.error.red,
};


interface AvatarProps {
  size?: AvatarSize;
  imageUri?: string;
  initials?: string;
  status?: StatusType;
  showStatusRing?: boolean;
  backgroundColor?: string;
  textColor?: string;
  style?: ViewStyle;
}

export default function Avatar({
  size = 'md',
  imageUri,
  initials,
  status,
  showStatusRing = false,
  // CRITICAL FIX: Use new color tokens as defaults
  backgroundColor = colors.primary.royalBlue, 
  textColor = colors.neutral.white,
  style,
}: AvatarProps) {
  const dimension = AVATAR_SIZES[size] || AVATAR_SIZES.md;
  // Calculate font size relative to the dimension
  const fontSize = dimension * 0.4; 
  // Status indicator size is 25% of the main dimension, min 8px
  const statusSize = Math.max(dimension * 0.25, 8); 
  // Status ring border thickness is 5% of the dimension, min 2px
  const statusBorderWidth = Math.max(dimension * 0.05, 2); 

  const statusColor = status ? STATUS_RING_COLORS[status] : undefined;
  
  // CRITICAL FIX: The ring color must be white from the new design system
  const statusRingColor = colors.neutral.white; 

  return (
    <View style={[styles.container, style]}>
      {/* Avatar circle */}
      <View
        style={[
          styles.avatar,
          {
            width: dimension,
            height: dimension,
            borderRadius: dimension / 2,
            backgroundColor,
            // CRITICAL FIX: Use white from the new design system for the ring
            borderColor: statusColor && showStatusRing ? statusRingColor : 'transparent', 
            borderWidth: statusColor && showStatusRing ? statusBorderWidth : 0,
          },
        ]}
      >
        {imageUri ? (
          <Image
            source={{ uri: imageUri }}
            style={[
              styles.image,
              {
                width: dimension,
                height: dimension,
                borderRadius: dimension / 2,
              },
            ]}
          />
        ) : (
          <Text
            style={[
              styles.initials,
              {
                fontSize,
                color: textColor,
                // CRITICAL FIX: Use new typography token
                fontWeight: typography.weight.semibold, 
              },
            ]}
          >
            {initials ? initials.charAt(0).toUpperCase() : '?'}
          </Text>
        )}
      </View>

      {/* Status indicator */}
      {status && (
        <View
          style={[
            styles.statusIndicator,
            {
              width: statusSize,
              height: statusSize,
              borderRadius: statusSize / 2,
              backgroundColor: statusColor,
              // CRITICAL FIX: Ensure indicator border is white from new system
              borderColor: statusRingColor, 
              borderWidth: statusBorderWidth,
            },
          ]}
        />
      )}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    position: 'relative',
  },
  avatar: {
    justifyContent: 'center',
    alignItems: 'center',
    overflow: 'hidden',
  },
  image: {
    resizeMode: 'cover',
  },
  initials: {
    textAlign: 'center',
    textTransform: 'uppercase',
    // Setting font family from design system ensures consistency
    fontFamily: typography.fontFamily, 
  },
  statusIndicator: {
    position: 'absolute',
    // Use consistent positioning based on the status indicator size
    bottom: 0,
    right: 0, 
    // The background color and size are set dynamically
  },
});
