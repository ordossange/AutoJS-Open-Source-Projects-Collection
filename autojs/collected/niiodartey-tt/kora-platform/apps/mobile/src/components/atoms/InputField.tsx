// apps/mobile/src/components/atoms/InputField.tsx
import React, { useState, ReactElement } from 'react';
import {
  View,
  Text,
  TextInput,
  StyleSheet,
  TextInputProps,
  TouchableOpacity,
} from 'react-native';
import { WarningCircle, IconProps } from 'phosphor-react-native'; 
import {
  colors, 
  typography,
  borderRadius,
  spacing,
  shadows,
} from '../../theme/designSystem'; 

// Define a common type for icon components to ensure type safety
type IconComponentType = ReactElement<IconProps>;

interface InputFieldProps extends TextInputProps {
  label: string;
  error?: string;
  hint?: string;
  icon?: IconComponentType; 
  rightIcon?: IconComponentType; 
  onRightIconPress?: () => void;
  required?: boolean;
  prefix?: string;
  // Explicitly include multiline to use it for conditional styling
  multiline?: boolean; 
}

export default function InputField({
  label,
  error,
  hint,
  icon,
  rightIcon,
  onRightIconPress,
  required = false,
  style,
  prefix,
  multiline, // Destructure multiline to use it in styling logic
  ...props
}: InputFieldProps) {
  const [isFocused, setIsFocused] = useState(false);

  const renderIcon = (
    iconElement: IconComponentType | undefined, 
    position: 'left' | 'right'
  ): React.ReactNode => {
    if (!iconElement) return null;

    const defaultColor = colors.text.muted;
    const focusColor = colors.primary.royalBlue;
    const errorColor = colors.error.red;

    const color = error ? errorColor : isFocused ? focusColor : defaultColor;
    const weight = error ? 'bold' : 'light';

    const clonedIcon = React.cloneElement(iconElement, {
        color: color,
        weight: weight,
        size: 20,
    });

    return (
        <View style={position === 'left' ? styles.leftIcon : styles.rightIconContainer}>
            {clonedIcon}
        </View>
    );
  };

  // CRITICAL FIX: Conditionally apply multiline styles
  const isMultiline = !!multiline;

  return (
    <View style={styles.container}>
      {/* Label */}
      <View style={styles.labelContainer}>
        <Text style={styles.label}>
          {label}
          {required && <Text style={styles.required}> *</Text>}
        </Text>
      </View>

      {/* Input Container */}
      <View
        style={[
          styles.inputContainer,
          isMultiline && styles.inputContainerMultiline, // Apply multiline alignment
          isFocused && styles.inputContainerFocused,
          error && styles.inputContainerError,
        ]}
      >
        {renderIcon(icon, 'left')}

        {prefix && (
            <Text style={[styles.prefixText, { color: isFocused ? colors.text.primary : colors.text.muted }]}>
                {prefix}
            </Text>
        )}

        <TextInput
          style={[
            styles.input, 
            isMultiline && styles.inputMultiline, // Apply multiline input specific padding
            style,
          ]}
          placeholderTextColor={colors.text.muted}
          onFocus={() => setIsFocused(true)}
          onBlur={() => setIsFocused(false)}
          multiline={multiline}
          {...props}
        />
        {rightIcon && (
          <TouchableOpacity
            onPress={onRightIconPress}
            style={styles.rightIconContainer}
          >
            {renderIcon(rightIcon, 'right')}
          </TouchableOpacity>
        )}
      </View>

      {/* Error or Hint */}
      {error ? (
        <View style={styles.messageContainer}>
          <WarningCircle size={14} color={colors.error.red} weight="fill" />
          <Text style={styles.errorText}>{error}</Text>
        </View>
      ) : hint ? (
        <Text style={styles.hintText}>{hint}</Text>
      ) : null}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    marginBottom: spacing.lg,
  },
  labelContainer: {
    marginBottom: spacing.xs,
  },
  label: {
    fontSize: typography.fontSize.sm,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  required: {
    color: colors.error.red,
  },
  inputContainer: {
    flexDirection: 'row',
    alignItems: 'center', // Default: vertical center
    backgroundColor: colors.background.card,
    borderWidth: 1.5,
    borderColor: colors.border.default,
    borderRadius: borderRadius.md,
    paddingHorizontal: spacing.md,
    minHeight: 52,
    ...shadows.sm, 
  },
  // CRITICAL FIX STYLE: Align to top for multiline inputs
  inputContainerMultiline: {
    alignItems: 'flex-start', 
    paddingTop: spacing.sm, // Add consistent top padding 
    paddingBottom: spacing.sm, // Add bottom padding for better appearance
  },
  inputContainerFocused: {
    borderColor: colors.primary.royalBlue,
    backgroundColor: colors.background.card,
  },
  inputContainerError: {
    borderColor: colors.error.red,
    backgroundColor: colors.background.card, 
  },
  prefixText: {
    fontSize: typography.fontSize.base,
    fontWeight: typography.weight.medium,
    marginRight: spacing.xs,
  },
  leftIcon: {
    marginRight: spacing.sm,
    // When multiline is active, this icon is aligned to flex-start.
    // No need for extra top margin here, as inputContainerMultiline handles it.
  },
  input: {
    flex: 1,
    fontSize: typography.fontSize.base,
    color: colors.text.primary,
    paddingVertical: spacing.sm, // Consistent vertical padding for single-line
  },
  // CRITICAL FIX STYLE: Remove vertical padding from TextInput when multiline is active
  // The padding is now on the container (inputContainerMultiline) to ensure icon alignment.
  inputMultiline: {
    paddingVertical: 0, 
  },
  rightIconContainer: {
    marginLeft: spacing.sm,
    padding: spacing.xs,
  },
  messageContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginTop: spacing.xs,
  },
  errorText: {
    fontSize: typography.fontSize.sm,
    color: colors.error.red,
    marginLeft: 4,
  },
  hintText: {
    fontSize: typography.fontSize.sm,
    color: colors.text.muted,
    marginTop: spacing.xs,
  },
});