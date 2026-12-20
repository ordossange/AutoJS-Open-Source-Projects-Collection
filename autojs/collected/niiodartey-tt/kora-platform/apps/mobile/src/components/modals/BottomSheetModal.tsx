// apps/mobile/src/components/modals/BottomSheetModal.tsx
// COMPLETE REDESIGN: Premium bottom sheet modal fully aligned with new design system
// Phosphor icons, soft shadows, modern spacing, trust-focused aesthetic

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
  ScrollView,
} from 'react-native';
import {
  XIcon,
} from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

const { height: SCREEN_HEIGHT } = Dimensions.get('window');

export interface BottomSheetAction {
  id: string;
  label: string;
  icon?: any; // Phosphor Icon component
  iconColor?: string;
  onPress: () => void;
  destructive?: boolean;
}

interface BottomSheetModalProps {
  visible: boolean;
  title?: string;
  actions: BottomSheetAction[];
  onClose: () => void;
}

export default function BottomSheetModal({
  visible,
  title,
  actions,
  onClose,
}: BottomSheetModalProps) {
  const slideAnim = useRef(new Animated.Value(SCREEN_HEIGHT)).current;
  const fadeAnim = useRef(new Animated.Value(0)).current;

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
        Animated.timing(slideAnim, {
          toValue: SCREEN_HEIGHT,
          duration: 250,
          useNativeDriver: true,
        }),
        Animated.timing(fadeAnim, {
          toValue: 0,
          duration: 150,
          useNativeDriver: true,
        }),
      ]).start();
    }
  }, [visible]);

  return (
    <Modal
      visible={visible}
      transparent
      animationType="none"
      statusBarTranslucent
      onRequestClose={onClose}
    >
      <TouchableWithoutFeedback onPress={onClose}>
        <Animated.View
          style={[
            styles.backdrop,
            { opacity: fadeAnim },
          ]}
        />
      </TouchableWithoutFeedback>

      <View style={styles.bottomContainer}>
        <TouchableWithoutFeedback>
          <Animated.View
            style={[
              styles.sheetContainer,
              shadows.lg,
              {
                transform: [{ translateY: slideAnim }],
              },
            ]}
          >
            {/* Handle */}
            <View style={styles.handle} />

            {/* Header */}
            {title && (
              <View style={styles.header}>
                <Text style={styles.title}>{title}</Text>
                <TouchableOpacity style={styles.closeButton} onPress={onClose}>
                  <XIcon size={20} color={colors.text.muted} weight="light" />
                </TouchableOpacity>
              </View>
            )}

            {/* Actions */}
            <ScrollView style={styles.actionsContainer}>
              {actions.map((action, index) => {
                const Icon = action.icon;
                const isLast = index === actions.length - 1;

                return (
                  <TouchableOpacity
                    key={action.id}
                    style={[
                      styles.actionButton,
                      isLast && styles.lastActionButton,
                    ]}
                    onPress={() => {
                      onClose();
                      setTimeout(() => action.onPress(), 300);
                    }}
                    activeOpacity={0.7}
                  >
                    {Icon && (
                      <View style={[
                        styles.iconContainer,
                        action.destructive && { backgroundColor: 'rgba(239, 68, 68, 0.1)' }
                      ]}>
                        <Icon
                          size={24}
                          color={action.iconColor || (action.destructive ? colors.error.red : colors.primary.royalBlue)}
                          weight="light"
                        />
                      </View>
                    )}
                    <Text style={[
                      styles.actionLabel,
                      action.destructive && styles.destructiveLabel
                    ]}>
                      {action.label}
                    </Text>
                  </TouchableOpacity>
                );
              })}
            </ScrollView>

            {/* Cancel Button */}
            <TouchableOpacity style={styles.cancelButton} onPress={onClose}>
              <Text style={styles.cancelText}>Cancel</Text>
            </TouchableOpacity>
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
  bottomContainer: {
    flex: 1,
    justifyContent: 'flex-end',
  },
  sheetContainer: {
    backgroundColor: colors.neutral.white,
    borderTopLeftRadius: borderRadius['2xl'],
    borderTopRightRadius: borderRadius['2xl'],
    paddingBottom: spacing.xl,
    maxHeight: SCREEN_HEIGHT * 0.8,
  },
  handle: {
    width: 40,
    height: 5,
    backgroundColor: colors.border.default,
    borderRadius: borderRadius.full,
    alignSelf: 'center',
    marginTop: spacing.md,
    marginBottom: spacing.lg,
  },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: spacing.xl,
    paddingBottom: spacing.md,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  closeButton: {
    width: 36,
    height: 36,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
  },
  actionsContainer: {
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.md,
    maxHeight: SCREEN_HEIGHT * 0.5,
  },
  actionButton: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: spacing.lg,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  lastActionButton: {
    borderBottomWidth: 0,
  },
  iconContainer: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.md,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  actionLabel: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
  },
  destructiveLabel: {
    color: colors.error.red,
  },
  cancelButton: {
    marginHorizontal: spacing.xl,
    marginTop: spacing.md,
    paddingVertical: spacing.lg,
    backgroundColor: colors.background.glass,
    borderRadius: borderRadius.lg,
    alignItems: 'center',
  },
  cancelText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.secondary,
  },
});