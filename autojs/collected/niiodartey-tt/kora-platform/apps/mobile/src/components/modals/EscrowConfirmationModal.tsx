// apps/mobile/src/components/modals/EscrowConfirmationModal.tsx
// COMPLETE REWRITE with Cancel Button Fix and cleanup
import React, { useEffect, useRef } from 'react';
import {
  Modal,
  View,
  Text,
  TouchableOpacity,
  StyleSheet,
  Animated,
  Dimensions,
  ScrollView,
  TouchableWithoutFeedback,
  ActivityIndicator,
} from 'react-native';
import { BlurView } from 'expo-blur';
import {
  ShieldCheck, 
  Phone, 
  Package, 
  Truck, 
  Info, 
  Lock, 
  CheckCircle,
} from 'phosphor-react-native'; 
import Avatar from '../atoms/Avatar';
import {
  colors, 
  typography, 
  borderRadius, 
  shadows, 
  spacing, 
} from '../../theme/designSystem'; 

const { height: SCREEN_HEIGHT } = Dimensions.get('window');

interface EscrowConfirmationModalProps {
  visible: boolean;
  counterpartyName: string;
  counterpartyPhone: string;
  counterpartyInitials?: string;
  itemDescription: string;
  amount: number;
  fee: number;
  requireDelivery: boolean;
  deliveryMethod?: string;
  onConfirm: () => void;
  onCancel: () => void; // The function to be called to close the modal
  isLoading?: boolean;
}

export default function EscrowConfirmationModal({
  visible,
  counterpartyName,
  counterpartyPhone,
  counterpartyInitials,
  itemDescription,
  amount,
  fee,
  requireDelivery,
  deliveryMethod,
  onConfirm,
  onCancel,
  isLoading = false,
}: EscrowConfirmationModalProps) {
  const slideAnim = useRef(new Animated.Value(SCREEN_HEIGHT)).current;
  const fadeAnim = useRef(new Animated.Value(0)).current;

  useEffect(() => {
    if (visible) {
      Animated.parallel([
        Animated.spring(slideAnim, {
          toValue: 0,
          tension: 50,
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
          duration: 200,
          useNativeDriver: true,
        }),
        Animated.timing(fadeAnim, {
          toValue: 0,
          duration: 200,
          useNativeDriver: true,
        }),
      ]).start();
    }
  }, [visible]);

  const safeAmount = isFinite(amount) ? amount : 0;
  const safeFee = isFinite(fee) ? fee : 0;
  const totalAmount = safeAmount + safeFee;

  const formatCurrency = (value: number): string => {
    const safeValue = isNaN(value) || !isFinite(value) ? 0 : value;
    return `GH₵ ${safeValue.toFixed(2)}`;
  };
  
  const nameToDisplay = counterpartyName.trim() || 'Transaction Partner';

  return (
    <Modal
      visible={visible}
      transparent
      animationType="none"
      statusBarTranslucent
      onRequestClose={onCancel}
    >
      {/* Backdrop: Use TouchableWithoutFeedback to dismiss modal when tapping outside */}
      <TouchableWithoutFeedback onPress={onCancel}> 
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

      <View style={styles.centeredView}>
        {/* CRITICAL FIX: Use TouchableOpacity on the modal content itself 
            to block touch events from propagating to the backdrop's TouchableWithoutFeedback.
            Setting activeOpacity={1} prevents any visual effect on press. */}
        <TouchableOpacity 
            activeOpacity={1} 
            style={styles.modalTouchBlocker}
            onPress={() => {}} // Block touches from reaching the backdrop
        >
            <Animated.View
                style={[
                  styles.modalContainer,
                  {
                    transform: [{ translateY: slideAnim }],
                  },
                  shadows.lg, 
                ]}
              >
                {/* Header */}
                <View style={styles.header}>
                  <View style={styles.headerIconContainer}>
                    <ShieldCheck size={32} color={colors.primary.royalBlue} weight="light" /> 
                  </View>
                  <Text style={styles.title}>Confirm Kora Details</Text>
                  <Text style={styles.subtitle}>Review transaction before creating</Text>
                </View>

                <ScrollView
                  style={styles.scrollContent}
                  showsVerticalScrollIndicator={false}
                >
                  {/* Counterparty Section */}
                  <View style={styles.section}>
                    <Text style={styles.sectionTitle}>Transaction Partner</Text>
                    <View style={styles.counterpartyCard}>
                      <Avatar
                        size="lg"
                        initials={counterpartyInitials || nameToDisplay.charAt(0)} 
                        backgroundColor={colors.primary.royalBlue} 
                      />
                      <View style={styles.counterpartyInfo}>
                        <Text style={styles.counterpartyName}>{nameToDisplay}</Text>
                        <View style={styles.phoneContainer}>
                          <Phone size={14} color={colors.text.muted} weight="light" /> 
                          <Text style={styles.counterpartyPhone}>{counterpartyPhone}</Text>
                        </View>
                        <View style={styles.roleBadge}>
                          <Text style={styles.roleText}>Seller</Text>
                        </View>
                      </View>
                    </View>
                  </View>

                  {/* Item Details */}
                  <View style={styles.section}>
                    <Text style={styles.sectionTitle}>Item Description</Text>
                    <View style={styles.detailCard}>
                      <Package
                        size={20}
                        color={colors.primary.royalBlue} 
                        weight="light"
                        style={styles.detailIcon}
                      />
                      <Text style={styles.itemDescription}>{itemDescription}</Text>
                    </View>
                  </View>

                  {/* Delivery Method */}
                  {requireDelivery && (
                    <View style={styles.section}>
                      <Text style={styles.sectionTitle}>Delivery Method</Text>
                      <View style={styles.detailCard}>
                        <Truck
                          size={20}
                          color={colors.primary.royalBlue} 
                          weight="light"
                          style={styles.detailIcon}
                        />
                        <Text style={styles.deliveryText}>{deliveryMethod || 'Standard Delivery'}</Text>
                      </View>
                    </View>
                  )}

                  {/* Amount Breakdown */}
                  <View style={styles.section}>
                    <Text style={styles.sectionTitle}>Payment Breakdown</Text>
                    <View style={styles.breakdownCard}>
                      <View style={styles.breakdownRow}>
                        <Text style={styles.breakdownLabel}>Escrow Amount</Text>
                        <Text style={styles.breakdownValue}>{formatCurrency(safeAmount)}</Text>
                      </View>
                      <View style={styles.breakdownRow}>
                        <View style={styles.feeLabel}>
                          <Text style={styles.breakdownLabel}>Platform Fee (2%)</Text>
                          <Info size={14} color={colors.text.muted} weight="light" /> 
                        </View>
                        <Text style={styles.breakdownValue}>{formatCurrency(safeFee)}</Text>
                      </View>
                      <View style={styles.divider} />
                      <View style={styles.breakdownRow}>
                        <Text style={styles.totalLabel}>Total Due</Text>
                        <Text style={styles.totalValue}>{formatCurrency(totalAmount)}</Text>
                      </View>
                    </View>
                  </View>

                  {/* Security Note */}
                  <View style={styles.securityNote}>
                    <Lock size={16} color={colors.success.green} weight="light" /> 
                    <Text style={styles.securityText}>
                      Your funds will be held securely until you confirm delivery
                    </Text>
                  </View>
                </ScrollView>

                {/* Action Buttons */}
                <View style={styles.buttonContainer}>
                  <TouchableOpacity
                    style={styles.cancelButton}
                    onPress={onCancel} // CRITICAL FIX: This is now correctly wired and should be reachable
                    disabled={isLoading}
                  >
                    <Text style={styles.cancelButtonText}>Cancel</Text>
                  </TouchableOpacity>

                  <TouchableOpacity
                    style={[styles.confirmButton, isLoading && styles.confirmButtonDisabled]}
                    onPress={onConfirm}
                    disabled={isLoading}
                  >
                    {isLoading ? (
                      <ActivityIndicator size="small" color={colors.neutral.white} />
                    ) : (
                      <>
                        <CheckCircle size={20} color={colors.neutral.white} weight="light" /> 
                        <Text style={styles.confirmButtonText}>Confirm & Create</Text>
                      </>
                    )}
                  </TouchableOpacity>
                </View>
              </Animated.View>
        </TouchableOpacity>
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
    padding: spacing.lg,
  },
  // New style to block touches from reaching backdrop when touching modal content
  modalTouchBlocker: {
    width: '100%',
    maxWidth: 420,
    maxHeight: SCREEN_HEIGHT * 0.85,
  },
  modalContainer: {
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius['2xl'],
    width: '100%',
    height: '100%', // Take up the full height of the blocker container
  },
  header: {
    alignItems: 'center',
    paddingTop: spacing['2xl'],
    paddingHorizontal: spacing.xl,
    paddingBottom: spacing.lg,
  },
  headerIconContainer: {
    width: 72,
    height: 72,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass, 
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.md,
  },
  title: {
    fontSize: typography.fontSize.h2, 
    fontWeight: typography.weight.bold,
    color: colors.text.primary, 
    marginBottom: spacing.xs,
  },
  subtitle: {
    fontSize: typography.fontSize.sm,
    color: colors.text.muted, 
    textAlign: 'center',
  },
  scrollContent: {
    paddingHorizontal: spacing.xl,
    flexGrow: 1,
    paddingBottom: spacing.md,
  },
  section: {
    marginBottom: spacing.lg,
  },
  sectionTitle: {
    fontSize: typography.fontSize.sm,
    fontWeight: typography.weight.semibold,
    color: colors.text.muted, 
    textTransform: 'uppercase',
    letterSpacing: 0.5,
    marginBottom: spacing.sm,
  },
  counterpartyCard: {
    flexDirection: 'row',
    backgroundColor: colors.background.default, 
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default, 
  },
  counterpartyInfo: {
    flex: 1,
    marginLeft: spacing.md,
    justifyContent: 'center',
  },
  counterpartyName: {
    fontSize: typography.fontSize.lg,
    fontWeight: typography.weight.bold,
    color: colors.text.primary, 
    marginBottom: 4,
  },
  phoneContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: spacing.xs,
  },
  counterpartyPhone: {
    fontSize: typography.fontSize.sm,
    color: colors.text.muted, 
    marginLeft: 6,
  },
  roleBadge: {
    alignSelf: 'flex-start',
    backgroundColor: colors.accent.mintSage, 
    paddingHorizontal: spacing.sm,
    paddingVertical: 4,
    borderRadius: borderRadius.full,
  },
  roleText: {
    fontSize: typography.fontSize.xs,
    fontWeight: typography.weight.semibold,
    color: colors.primary.navy, 
  },
  detailCard: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    backgroundColor: colors.background.default, 
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default, 
  },
  detailIcon: {
    marginRight: spacing.md,
    marginTop: 2,
  },
  itemDescription: {
    flex: 1,
    fontSize: typography.fontSize.base,
    color: colors.text.primary, 
    lineHeight: 22,
  },
  deliveryText: {
    flex: 1,
    fontSize: typography.fontSize.base,
    fontWeight: typography.weight.medium,
    color: colors.text.primary, 
  },
  breakdownCard: {
    backgroundColor: colors.background.default, 
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default, 
  },
  breakdownRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: spacing.sm,
  },
  breakdownLabel: {
    fontSize: typography.fontSize.sm,
    color: colors.text.muted, 
  },
  breakdownValue: {
    fontSize: typography.fontSize.sm,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary, 
  },
  feeLabel: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 4,
  },
  divider: {
    height: 1,
    backgroundColor: colors.border.default, 
    marginVertical: spacing.sm,
  },
  totalLabel: {
    fontSize: typography.fontSize.base,
    fontWeight: typography.weight.bold,
    color: colors.text.primary, 
  },
  totalValue: {
    fontSize: typography.fontSize.xl,
    fontWeight: typography.weight.bold,
    color: colors.primary.royalBlue, 
  },
  securityNote: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.accent.mintSage, 
    borderRadius: borderRadius.md,
    padding: spacing.md,
    marginTop: spacing.sm,
    marginBottom: spacing.lg,
  },
  securityText: {
    flex: 1,
    fontSize: typography.fontSize.sm,
    color: colors.success.green, 
    marginLeft: spacing.sm,
    lineHeight: 18,
  },
  buttonContainer: {
    flexDirection: 'row',
    padding: spacing.xl,
    gap: spacing.md,
    borderTopWidth: 1,
    borderTopColor: colors.border.default, 
  },
  cancelButton: {
    flex: 1,
    paddingVertical: 16,
    backgroundColor: colors.background.default, 
    borderRadius: borderRadius.md,
    justifyContent: 'center',
    alignItems: 'center',
  },
  cancelButtonText: {
    fontSize: typography.fontSize.base,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary, 
  },
  confirmButton: {
    flex: 1,
    flexDirection: 'row',
    paddingVertical: 16,
    backgroundColor: colors.primary.royalBlue, 
    borderRadius: borderRadius.md,
    justifyContent: 'center',
    alignItems: 'center',
    gap: spacing.xs,
    ...shadows.md, 
  },
  confirmButtonDisabled: {
    opacity: 0.6,
  },
  confirmButtonText: {
    fontSize: typography.fontSize.base,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
});