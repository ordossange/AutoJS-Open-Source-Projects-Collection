// apps/mobile/src/components/modals/PremiumModal.tsx
// COMPLETE REDESIGN: Premium modal fully aligned with the new design system
// Phosphor icons, soft shadows, trust-focused colors, modern animation, perfect spacing

import React, { useEffect, useRef } from 'react';
import {
  Modal,
  View,
  Text,
  TouchableOpacity,
  StyleSheet,
  Animated,
  Dimensions,
  TouchableWithoutFeedback,
} from 'react-native';
import { BlurView } from 'expo-blur';
// CRITICAL FIX: Change import path from internal 'phosphor-react-native/src/icons' 
// to the external, standard import path for reliability.
import {
  CheckCircle as CheckCircleIcon,
  XCircle as XCircleIcon,
  Warning as WarningIcon,
  Info as InfoIcon,
  Question as QuestionIcon,
  X as XIcon,
} from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

const { height: SCREEN_HEIGHT } = Dimensions.get('window');

export type ModalType = 'success' | 'error' | 'warning' | 'info' | 'confirmation';

interface PremiumModalProps {
  visible: boolean;
  type: ModalType;
  title: string;
  message: string;
  primaryButtonText?: string;
  secondaryButtonText?: string;
  onPrimaryPress?: () => void;
  onSecondaryPress?: () => void;
  onClose: () => void;
  showCloseButton?: boolean;
}

const MODAL_CONFIG: Record<
  ModalType,
  {
    Icon: any;
    iconColor: string;
    iconBg: string;
    primaryButtonColor: string;
  }
> = {
  success: {
    Icon: CheckCircleIcon,
    iconColor: '#10B981',
    iconBg: 'rgba(16, 185, 129, 0.1)',
    primaryButtonColor: '#10B981',
  },
  error: {
    Icon: XCircleIcon,
    iconColor: '#EF4444',
    iconBg: 'rgba(239, 68, 68, 0.1)',
    primaryButtonColor: '#EF4444',
  },
  warning: {
    Icon: WarningIcon,
    iconColor: '#F59E0B',
    iconBg: 'rgba(245, 158, 11, 0.1)',
    primaryButtonColor: '#F59E0B',
  },
  info: {
    Icon: InfoIcon,
    iconColor: '#3B82F6',
    iconBg: 'rgba(59, 130, 246, 0.1)',
    primaryButtonColor: '#3B82F6',
  },
  confirmation: {
    Icon: QuestionIcon,
    iconColor: '#6366F1',
    iconBg: 'rgba(99, 102, 241, 0.1)',
    primaryButtonColor: '#6366F1',
  },
};

export default function PremiumModal({
  visible,
  type,
  title,
  message,
  primaryButtonText = 'OK',
  secondaryButtonText,
  onPrimaryPress,
  onSecondaryPress,
  onClose,
  showCloseButton = true,
}: PremiumModalProps) {
  const slideAnim = useRef(new Animated.Value(SCREEN_HEIGHT)).current;
  const fadeAnim = useRef(new Animated.Value(0)).current;

  const config = MODAL_CONFIG[type];
  // CRITICAL FIX: The icons were renamed on import using 'as' syntax, 
  // so we must use the aliased name (e.g., CheckCircleIcon) here.
  const Icon = config.Icon; 

  useEffect(() => {
    if (visible) {
      Animated.parallel([
        Animated.spring(slideAnim, {
          toValue: 0,
          tension: 60,
          friction: 8,
          useNativeDriver: true,
        }),
        Animated.timing(fadeAnim, {
          toValue: 1,
          duration: 200,
          useNativeDriver: true,
        }),
      ]).start();
    } else {
      Animated.parallel([
        Animated.timing(fadeAnim, {
          toValue: 0,
          duration: 150,
          useNativeDriver: true,
        }),
        Animated.timing(slideAnim, {
          toValue: SCREEN_HEIGHT,
          duration: 250,
          useNativeDriver: true,
        }),
      ]).start();
      // Animation only - onClose is NOT called here
      // onClose should only be triggered by user actions (X button, backdrop, buttons)
    }
  }, [visible]);

  return (
    <Modal visible={visible} transparent animationType="none" onRequestClose={onClose}>
      {/* Backdrop with Blur and Fade Animation */}
      <TouchableWithoutFeedback onPress={onClose}>
        <Animated.View style={[styles.backdrop, { opacity: fadeAnim }]}>
          <BlurView intensity={30} tint="dark" style={StyleSheet.absoluteFill} />
        </Animated.View>
      </TouchableWithoutFeedback>

      {/* Centered Modal Content with Slide Animation */}
      <View style={styles.centeredView} pointerEvents="box-none">
        <TouchableWithoutFeedback>
          <Animated.View
            style={[
              styles.modalContainer,
              shadows.lg,
              {
                transform: [{ translateY: slideAnim }],
              },
            ]}
          >
            {showCloseButton && (
              <TouchableOpacity style={styles.closeButton} onPress={onClose}>
                <XIcon size={20} color={colors.text.muted} weight="regular" /> 
              </TouchableOpacity>
            )}

            <View style={[styles.iconContainer, { backgroundColor: config.iconBg }]}>
              <Icon size={48} color={config.iconColor} weight="light" />
            </View>

            <Text style={styles.title}>{title}</Text>
            <Text style={styles.message}>{message}</Text>

            <View style={styles.buttonContainer}>
              {secondaryButtonText && (
                <TouchableOpacity
                  style={[styles.button, styles.secondaryButton]}
                  onPress={onSecondaryPress || onClose}
                  activeOpacity={0.8}
                >
                  <Text style={styles.secondaryButtonText}>{secondaryButtonText}</Text>
                </TouchableOpacity>
              )}

              <TouchableOpacity
                style={[
                  styles.button,
                  styles.primaryButton,
                  { backgroundColor: config.primaryButtonColor },
                ]}
                onPress={onPrimaryPress || onClose}
                activeOpacity={0.8}
              >
                <Text style={styles.primaryButtonText}>{primaryButtonText}</Text>
              </TouchableOpacity>
            </View>
          </Animated.View>
        </TouchableWithoutFeedback>
      </View>
    </Modal>
  );
}

const styles = StyleSheet.create({
  backdrop: {
    ...StyleSheet.absoluteFillObject,
    backgroundColor: 'rgba(0, 0, 0, 0.5)',
  },
  centeredView: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    padding: spacing.xl,
  },
  modalContainer: {
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.xl,
    padding: spacing['2xl'],
    width: '100%',
    maxWidth: 380,
    alignItems: 'center',
    position: 'relative',
  },
  closeButton: {
    position: 'absolute',
    top: spacing.lg,
    right: spacing.lg,
    width: 36,
    height: 36,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
    zIndex: 10,
  },
  iconContainer: {
    width: 96,
    height: 96,
    borderRadius: borderRadius.full,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.xl,
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
    textAlign: 'center',
    marginBottom: spacing.sm,
  },
  message: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    lineHeight: 24,
    marginBottom: spacing.xl,
  },
  buttonContainer: {
    flexDirection: 'row',
    width: '100%',
    gap: spacing.md,
  },
  button: {
    flex: 1,
    paddingVertical: spacing.lg,
    borderRadius: borderRadius.lg,
    justifyContent: 'center',
    alignItems: 'center',
  },
  primaryButton: {
    backgroundColor: colors.primary.royalBlue,
  },
  secondaryButton: {
    backgroundColor: colors.background.glass,
    borderWidth: 1,
    borderColor: colors.border.default,
  },
  primaryButtonText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
  secondaryButtonText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
});