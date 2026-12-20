// apps/mobile/src/components/atoms/Stepper.tsx
import React from 'react';
import { View, Text, StyleSheet } from 'react-native';
import {
  CheckCircle,
  User,
  Package,
  Coin,
} from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface Step {
  id: number;
  label: string;
  icon?: any; // Phosphor component
}

interface StepperProps {
  steps: Step[];
  currentStep: number;
}

export default function Stepper({ steps, currentStep }: StepperProps) {
  return (
    <View style={styles.container}>
      {steps.map((step, index) => {
        const isCompleted = index < currentStep;
        const isActive = index === currentStep;
        const isUpcoming = index > currentStep;
        const Icon = step.icon;

        return (
          <React.Fragment key={step.id}>
            <View style={styles.stepContainer}>
              <View
                style={[
                  styles.circle,
                  isCompleted && styles.circleCompleted,
                  isActive && styles.circleActive,
                  isUpcoming && styles.circleUpcoming,
                ]}
              >
                {isCompleted ? (
                  <CheckCircle size={24} color={colors.neutral.white} weight="fill" />
                ) : Icon ? (
                  <Icon
                    size={24}
                    color={isActive ? colors.neutral.white : colors.text.muted}
                    weight="light"
                  />
                ) : (
                  <Text style={[styles.stepNumber, isActive && styles.stepNumberActive]}>
                    {index + 1}
                  </Text>
                )}
              </View>
              <Text style={[styles.label, isActive && styles.labelActive]}>
                {step.label}
              </Text>
            </View>

            {index < steps.length - 1 && (
              <View
                style={[
                  styles.connector,
                  isCompleted && styles.connectorCompleted,
                ]}
              />
            )}
          </React.Fragment>
        );
      })}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.xl,
  },
  stepContainer: {
    alignItems: 'center',
    flex: 1,
    position: 'relative',
  },
  circle: {
    width: 56,
    height: 56,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.card,
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.sm,
  },
  circleCompleted: {
    backgroundColor: colors.accent.mintSage,
  },
  circleActive: {
    backgroundColor: colors.primary.royalBlue,
  },
  circleUpcoming: {
    backgroundColor: colors.background.card,
  },
  stepNumber: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.lg,
    fontWeight: typography.weight.bold,
    color: colors.text.muted,
  },
  stepNumberActive: {
    color: colors.neutral.white,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
    marginTop: spacing.sm,
    textAlign: 'center',
  },
  labelActive: {
    color: colors.primary.royalBlue,
    fontWeight: typography.weight.semibold,
  },
  connector: {
    position: 'absolute',
    top: 28,
    left: '50%',
    right: '-50%',
    height: 2,
    backgroundColor: colors.border.default,
    zIndex: -1,
  },
  connectorCompleted: {
    backgroundColor: colors.accent.mintSage,
  },
});s