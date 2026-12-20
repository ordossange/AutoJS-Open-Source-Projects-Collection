// apps/mobile/src/components/modals/FabActionMenu.tsx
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
import {
  Lightning, 
  X, 
  ArrowCircleDown, 
  FrameCorners, 
  ShieldCheck, 
  ArrowRight,
  Scan, // Added a common icon used for QR/scanning actions
  IconProps,
} from 'phosphor-react-native';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

const { height: SCREEN_HEIGHT } = Dimensions.get('window');

type PhosphorIconComponent = React.FC<IconProps>;

interface FabAction {
  id: string;
  label: string;
  subtitle: string;
  // Keep icon as string since BottomTabNavigator passes strings (e.g., 'shield')
  icon: string; 
  iconColor: string;
  iconBgColor: string;
  onPress: () => void;
}

interface FabActionMenuProps {
  visible: boolean;
  onClose: () => void;
  actions: FabAction[];
}

// Function to reliably map string icon names (from BottomTabNavigator) to Phosphor Components
const getIconComponent = (iconName: string): PhosphorIconComponent => {
  switch (iconName.toLowerCase()) {
    case 'shield':
    case 'shield-check':
      return ShieldCheck;
    case 'arrow-down-circle':
    case 'request-payment': // Used based on the FAB_ACTIONS defined in BottomTabNavigator
      return ArrowCircleDown;
    case 'scan':
    case 'frame-corners':
      return Scan; // Assuming 'scan' or 'FrameCorners' for QR/scanning actions
    default:
      return Lightning;
  }
};

export default function FabActionMenu({
  visible,
  onClose,
  actions,
}: FabActionMenuProps) {
  const fadeAnim = useRef(new Animated.Value(0)).current;
  const slideAnim = useRef(new Animated.Value(SCREEN_HEIGHT)).current;
  const actionAnims = useRef(
    actions.map(() => new Animated.Value(0))
  ).current;

  useEffect(() => {
    if (visible) {
      Animated.parallel([
        Animated.timing(fadeAnim, {
          toValue: 1,
          duration: 200,
          useNativeDriver: true,
        }),
        Animated.spring(slideAnim, {
          toValue: 0,
          tension: 50,
          friction: 8,
          useNativeDriver: true,
        }),
      ]).start(() => {
        Animated.stagger(
          50,
          actionAnims.map((anim) =>
            Animated.spring(anim, {
              toValue: 1,
              tension: 100,
              friction: 7,
              useNativeDriver: true,
            })
          )
        ).start();
      });
    } else {
      // Logic to reverse animation on close
      Animated.stagger(
        50,
        actionAnims.slice().reverse().map((anim) =>
          Animated.timing(anim, {
            toValue: 0,
            duration: 100,
            useNativeDriver: true,
          })
        )
      ).start(() => {
        Animated.parallel([
          Animated.timing(fadeAnim, {
            toValue: 0,
            duration: 200,
            useNativeDriver: true,
          }),
          Animated.timing(slideAnim, {
            toValue: SCREEN_HEIGHT,
            duration: 250,
            useNativeDriver: true,
          }),
        ]).start();
      });
    }
  }, [visible, actions.length]);

  const handleActionPress = (action: FabAction) => {
    onClose();
    setTimeout(() => {
      action.onPress();
    }, 300);
  };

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
            {
              opacity: fadeAnim,
            },
          ]}
        >
          <BlurView intensity={20} tint="dark" style={StyleSheet.absoluteFill} />
        </Animated.View>
      </TouchableWithoutFeedback>

      <View style={styles.bottomContainer}>
        <TouchableWithoutFeedback>
          <Animated.View
            style={[
              styles.menuContainer,
              {
                transform: [{ translateY: slideAnim }],
              },
            ]}
          >
            <View style={styles.handle} />

            <View style={styles.header}>
              <View style={styles.titleContainer}>
                <View style={styles.titleIconContainer}>
                  <Lightning size={24} color={colors.primary.royalBlue} weight="light" />
                </View>
                <View>
                  <Text style={styles.title}>Quick Actions</Text>
                  <Text style={styles.subtitle}>What would you like to do?</Text>
                </View>
              </View>
              <TouchableOpacity style={styles.closeButton} onPress={onClose}>
                <X size={24} color={colors.text.muted} weight="light" />
              </TouchableOpacity>
            </View>

            <View style={styles.actionsContainer}>
              {actions.map((action, index) => {
                const IconComponent = getIconComponent(action.icon); // Use the mapping function
                return (
                  <Animated.View
                    key={action.id}
                    style={[
                      styles.actionWrapper,
                      {
                        opacity: actionAnims[index],
                        transform: [
                          {
                            translateY: actionAnims[index].interpolate({
                              inputRange: [0, 1],
                              outputRange: [50, 0],
                            }),
                          },
                        ],
                      },
                    ]}
                  >
                    <TouchableOpacity
                      style={styles.actionCard}
                      onPress={() => handleActionPress(action)}
                      activeOpacity={0.7}
                    >
                      <View style={[styles.actionIcon, { backgroundColor: action.iconBgColor }]}>
                        {/* Render the Phosphor Component */}
                        <IconComponent size={28} color={action.iconColor} weight="light" />
                      </View>
                      <View style={styles.actionContent}>
                        <Text style={styles.actionLabel}>{action.label}</Text>
                        <Text style={styles.actionSubtitle}>{action.subtitle}</Text>
                      </View>
                      <ArrowRight size={20} color={colors.text.muted} weight="light" />
                    </TouchableOpacity>
                  </Animated.View>
                );
              })}
            </View>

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
  menuContainer: {
    backgroundColor: colors.neutral.white,
    borderTopLeftRadius: borderRadius['2xl'],
    borderTopRightRadius: borderRadius['2xl'],
    paddingBottom: spacing.xl,
    maxHeight: SCREEN_HEIGHT * 0.7,
    ...shadows.lg,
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
    paddingBottom: spacing.lg,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  titleContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
    gap: spacing.md,
  },
  titleIconContainer: {
    width: 48,
    height: 48,
    borderRadius: borderRadius.md,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  subtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  closeButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
  },
  actionsContainer: {
    paddingHorizontal: spacing.xl,
    paddingTop: spacing.lg,
    gap: spacing.md,
  },
  actionWrapper: {
    overflow: 'hidden',
  },
  actionCard: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.default,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default,
    ...shadows.sm,
  },
  actionIcon: {
    width: 56,
    height: 56,
    borderRadius: borderRadius.md,
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  actionContent: {
    flex: 1,
  },
  actionLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.xs / 2,
  },
  actionSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  cancelButton: {
    marginHorizontal: spacing.xl,
    marginTop: spacing.lg,
    paddingVertical: spacing.lg,
    backgroundColor: colors.background.glass,
    borderRadius: borderRadius.md,
    alignItems: 'center',
    ...shadows.sm,
  },
  cancelText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.secondary,
  },
});