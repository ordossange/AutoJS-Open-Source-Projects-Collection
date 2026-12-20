// apps/mobile/src/components/atoms/AnimatedButton.tsx
import React, { useRef } from 'react';
import {
  TouchableOpacity,
  Text,
  StyleSheet,
  Animated,
  ViewStyle,
  TextStyle,
  ActivityIndicator,
} from 'react-native';
// CRITICAL FIX: Replace Feather with Phosphor icons
import {
  IconProps,
  CheckCircle,
  XCircle,
  ArrowRight,
  Lightning,
} from 'phosphor-react-native';
import {
  // CRITICAL FIX: Import new design system tokens
  colors, 
  typography,
  borderRadius,
  shadows,
  spacing,
} from '../../theme/designSystem';

type ButtonVariant = 'primary' | 'secondary' | 'outline' | 'ghost' | 'danger';
type ButtonSize = 'sm' | 'md' | 'lg';
type IconComponentType = React.FC<IconProps>;

interface AnimatedButtonProps {
  title: string;
  onPress: () => void;
  variant?: ButtonVariant;
  size?: ButtonSize;
  disabled?: boolean;
  loading?: boolean;
  // Icon is still a string for simple usage, we will map it to Phosphor
  icon?: string; 
  iconPosition?: 'left' | 'right';
  style?: ViewStyle;
  textStyle?: TextStyle;
  fullWidth?: boolean;
}

// Function to map common string icons to Phosphor components
const getIconComponent = (iconName: string): IconComponentType | null => {
  switch (iconName.toLowerCase()) {
    case 'check-circle':
    case 'check':
      return CheckCircle;
    case 'x-circle':
    case 'x':
      return XCircle;
    case 'arrow-right':
    case 'continue':
      return ArrowRight;
    case 'lightning':
    case 'flash':
      return Lightning;
    default:
      return null;
  }
};

// CRITICAL FIX: Update all variant styles to use the new designSystem colors, shadows, and tokens
const VARIANT_STYLES: Record<ButtonVariant, any> = {
  primary: {
    backgroundColor: colors.primary.royalBlue,
    textColor: colors.neutral.white,
    shadow: shadows.primary, // Assuming a dedicated primary shadow in designSystem
  },
  secondary: {
    backgroundColor: colors.background.default,
    textColor: colors.text.primary,
    shadow: shadows.sm,
  },
  outline: {
    backgroundColor: 'transparent',
    textColor: colors.primary.royalBlue,
    borderWidth: 2,
    borderColor: colors.primary.royalBlue,
    shadow: null,
  },
  ghost: {
    backgroundColor: 'transparent',
    textColor: colors.text.secondary,
    shadow: null,
  },
  danger: {
    backgroundColor: colors.error.red,
    textColor: colors.neutral.white,
    shadow: shadows.lg, // Use a stronger shadow for danger
  },
};

const SIZE_CONFIG: Record<ButtonSize, { padding: number; fontSize: number; iconSize: number }> = {
  sm: {
    padding: spacing.sm,
    fontSize: typography.fontSize.sm,
    iconSize: 16,
  },
  md: {
    padding: spacing.md,
    fontSize: typography.fontSize.base,
    iconSize: 18,
  },
  lg: {
    padding: spacing.lg, // Padding lg for vertical height
    fontSize: typography.fontSize.base,
    iconSize: 20,
  },
};

export default function AnimatedButton({
  title,
  onPress,
  variant = 'primary',
  size = 'md',
  disabled = false,
  loading = false,
  icon,
  iconPosition = 'left',
  style,
  textStyle,
  fullWidth = false,
}: AnimatedButtonProps) {
  const scaleAnim = useRef(new Animated.Value(1)).current;
  const variantStyle = VARIANT_STYLES[variant];
  const sizeConfig = SIZE_CONFIG[size];
  const IconComponent = icon ? getIconComponent(icon) : null;

  const handlePressIn = () => {
    Animated.spring(scaleAnim, {
      toValue: 0.98,
      useNativeDriver: true,
      speed: 100,
      bounciness: 0,
    }).start();
  };

  const handlePressOut = () => {
    Animated.spring(scaleAnim, {
      toValue: 1,
      useNativeDriver: true,
      speed: 100,
      bounciness: 0,
    }).start();
  };

  const handlePress = () => {
    if (!disabled && !loading) {
      onPress();
    }
  };

  const buttonStyle = {
    backgroundColor: variantStyle.backgroundColor,
    borderWidth: variantStyle.borderWidth || 0,
    borderColor: variantStyle.borderColor || 'transparent',
    paddingVertical: sizeConfig.padding,
    paddingHorizontal: sizeConfig.padding * 1.5,
    borderRadius: borderRadius.md, // Use md border radius consistently
    // CRITICAL FIX: Apply relevant shadow from design system
    ...variantStyle.shadow, 
  };

  return (
    <TouchableOpacity
      onPress={handlePress}
      onPressIn={handlePressIn}
      onPressOut={handlePressOut}
      activeOpacity={1}
      disabled={disabled || loading}
      style={[
        styles.fullWidthWrapper,
        !fullWidth && styles.notFullWidth, // Ensure max width if not full width
        { opacity: disabled || loading ? 0.6 : 1 }, // Apply consistent disabled opacity
        style,
      ]}
    >
      <Animated.View
        style={[
          styles.button,
          buttonStyle,
          {
            transform: [{ scale: scaleAnim }],
            width: fullWidth ? '100%' : undefined,
          },
        ]}
      >
        {loading ? (
          <ActivityIndicator size="small" color={variantStyle.textColor} />
        ) : (
          <>
            {IconComponent && iconPosition === 'left' && (
              <IconComponent
                size={sizeConfig.iconSize}
                color={variantStyle.textColor}
                weight="light" // Use consistent light weight
                style={styles.iconLeft}
              />
            )}
            <Text
              style={[
                styles.text,
                {
                  color: variantStyle.textColor,
                  fontSize: sizeConfig.fontSize,
                  fontWeight: typography.weight.semibold,
                },
                textStyle,
              ]}
            >
              {title}
            </Text>
            {IconComponent && iconPosition === 'right' && (
              <IconComponent
                size={sizeConfig.iconSize}
                color={variantStyle.textColor}
                weight="light" // Use consistent light weight
                style={styles.iconRight}
              />
            )}
          </>
        )}
      </Animated.View>
    </TouchableOpacity>
  );
}

const styles = StyleSheet.create({
  fullWidthWrapper: {
    alignSelf: 'stretch',
  },
  notFullWidth: {
    alignSelf: 'center',
    maxWidth: 320, // Optional: A sensible max width for non-full-width buttons
  },
  button: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
  },
  text: {
    textAlign: 'center',
    fontFamily: typography.fontFamily,
  },
  iconLeft: {
    marginRight: spacing.sm, // Use spacing token
  },
  iconRight: {
    marginLeft: spacing.sm, // Use spacing token
  },
  // Disabled state is now handled by opacity on the wrapper TouchableOpacity
});