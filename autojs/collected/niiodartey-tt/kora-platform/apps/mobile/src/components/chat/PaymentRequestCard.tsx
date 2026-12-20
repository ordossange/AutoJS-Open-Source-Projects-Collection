// apps/mobile/src/components/chat/PaymentRequestCard.tsx
import React, { useState } from 'react';
import { View, Text, StyleSheet, TextInput, TouchableOpacity, Modal, TouchableWithoutFeedback } from 'react-native';
import { Feather } from '@expo/vector-icons';
import AnimatedButton from '../atoms/AnimatedButton';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedShadows,
  enhancedSpacing,
} from '../../theme/enhanced';

interface PaymentRequestCardProps {
  amount: string;
  description: string;
  escrowId: string;
  isBuyer: boolean;
  status: 'PENDING' | 'FUNDED' | 'CANCELLED';
  onAccept: (escrowId: string, pin: string) => Promise<void>;
  onDecline: (escrowId: string, reason?: string) => Promise<void>;
}

export default function PaymentRequestCard({
  amount,
  description,
  escrowId,
  isBuyer,
  status,
  onAccept,
  onDecline,
}: PaymentRequestCardProps) {
  const [showPinModal, setShowPinModal] = useState(false);
  const [showDeclineModal, setShowDeclineModal] = useState(false);
  const [pin, setPin] = useState(['', '', '', '']);
  const [declineReason, setDeclineReason] = useState('');
  const [isProcessing, setIsProcessing] = useState(false);
  const pinInputs = React.useRef<Array<TextInput | null>>([]);

  const handlePinChange = (index: number, value: string) => {
    if (value.length > 1) value = value.slice(-1);

    const newPin = [...pin];
    newPin[index] = value;
    setPin(newPin);

    if (value && index < 3) {
      pinInputs.current[index + 1]?.focus();
    }
  };

  const handlePinKeyPress = (index: number, key: string) => {
    if (key === 'Backspace' && !pin[index] && index > 0) {
      pinInputs.current[index - 1]?.focus();
    }
  };

  const handleAcceptPayment = async () => {
    const pinString = pin.join('');
    if (pinString.length !== 4) return;

    setIsProcessing(true);
    try {
      await onAccept(escrowId, pinString);
      setShowPinModal(false);
      setPin(['', '', '', '']);
    } catch (error) {
      // Error handled by parent
    } finally {
      setIsProcessing(false);
    }
  };

  const handleDeclinePayment = async () => {
    setIsProcessing(true);
    try {
      await onDecline(escrowId, declineReason || undefined);
      setShowDeclineModal(false);
      setDeclineReason('');
    } catch (error) {
      // Error handled by parent
    } finally {
      setIsProcessing(false);
    }
  };

  const isPending = status === 'PENDING';
  const isFunded = status === 'FUNDED';
  const isCancelled = status === 'CANCELLED';

  return (
    <>
      <View style={[styles.container, enhancedShadows.sm]}>
        {/* Header */}
        <View style={styles.header}>
          <View style={styles.iconContainer}>
            <Feather name="dollar-sign" size={24} color={enhancedColors.brand.primary} />
          </View>
          <Text style={styles.title}>Payment Request</Text>
        </View>

        {/* Amount */}
        <View style={styles.amountContainer}>
          <Text style={styles.amountLabel}>Amount</Text>
          <Text style={styles.amountValue}>GH₵ {parseFloat(amount).toFixed(2)}</Text>
        </View>

        {/* Description */}
        <View style={styles.descriptionContainer}>
          <Text style={styles.descriptionLabel}>Description</Text>
          <Text style={styles.descriptionText}>{description}</Text>
        </View>

        {/* Status Badge */}
        {isFunded && (
          <View style={[styles.statusBadge, styles.statusFunded]}>
            <Feather name="check-circle" size={16} color="#10B981" />
            <Text style={[styles.statusText, { color: '#10B981' }]}>Paid</Text>
          </View>
        )}
        {isCancelled && (
          <View style={[styles.statusBadge, styles.statusCancelled]}>
            <Feather name="x-circle" size={16} color="#EF4444" />
            <Text style={[styles.statusText, { color: '#EF4444' }]}>Declined</Text>
          </View>
        )}

        {/* Actions (Only for buyer when pending) */}
        {/* COMMENTED OUT: Payment features should not be available in chat */}
        {/* {isBuyer && isPending && (
          <View style={styles.actions}>
            <AnimatedButton
              title={`Pay GH₵ ${parseFloat(amount).toFixed(2)}`}
              icon="arrow-right"
              iconPosition="right"
              onPress={() => setShowPinModal(true)}
              variant="primary"
              size="md"
              fullWidth
              style={styles.payButton}
            />
            <AnimatedButton
              title="Decline"
              icon="x"
              onPress={() => {
                console.log('🚫 Decline button pressed');
                setShowDeclineModal(true);
              }}
              variant="danger"
              size="md"
              fullWidth
              style={styles.declineButton}
            />
          </View>
        )} */}

        {/* Waiting message for seller */}
        {!isBuyer && isPending && (
          <View style={styles.waitingContainer}>
            <Feather name="clock" size={16} color="#6B7280" />
            <Text style={styles.waitingText}>Waiting for buyer to respond</Text>
          </View>
        )}
      </View>

      {/* PIN Entry Modal */}
      <Modal
        visible={showPinModal}
        transparent
        animationType="fade"
        onRequestClose={() => {
          setShowPinModal(false);
          setPin(['', '', '', '']);
        }}
      >
        <TouchableWithoutFeedback onPress={() => {
          setShowPinModal(false);
          setPin(['', '', '', '']);
        }}>
          <View style={styles.modalOverlay}>
            <TouchableWithoutFeedback>
              <View style={[styles.modalContainer, enhancedShadows.xl]}>
                <Text style={styles.modalTitle}>Enter Your PIN</Text>
                <Text style={styles.modalMessage}>
                  Confirm payment of GH₵ {parseFloat(amount).toFixed(2)} with your 4-digit PIN
                </Text>

                <View style={styles.pinContainer}>
                  {[0, 1, 2, 3].map((index) => (
                    <TextInput
                      key={index}
                      ref={(ref) => (pinInputs.current[index] = ref)}
                      style={[styles.pinInput, pin[index] && styles.pinInputFilled]}
                      maxLength={1}
                      keyboardType="number-pad"
                      secureTextEntry
                      value={pin[index]}
                      onChangeText={(value) => handlePinChange(index, value)}
                      onKeyPress={({ nativeEvent }) => handlePinKeyPress(index, nativeEvent.key)}
                      autoFocus={index === 0}
                    />
                  ))}
                </View>

                <AnimatedButton
                  title={isProcessing ? 'Processing...' : 'Confirm Payment'}
                  onPress={handleAcceptPayment}
                  variant="primary"
                  size="lg"
                  fullWidth
                  loading={isProcessing}
                  disabled={pin.join('').length !== 4 || isProcessing}
                  style={styles.confirmButton}
                />
              </View>
            </TouchableWithoutFeedback>
          </View>
        </TouchableWithoutFeedback>
      </Modal>

      {/* Decline Reason Modal */}
      <Modal
        visible={showDeclineModal}
        transparent
        animationType="fade"
        onRequestClose={() => {
          setShowDeclineModal(false);
          setDeclineReason('');
        }}
      >
        <TouchableWithoutFeedback onPress={() => {
          setShowDeclineModal(false);
          setDeclineReason('');
        }}>
          <View style={styles.modalOverlay}>
            <TouchableWithoutFeedback>
              <View style={[styles.modalContainer, enhancedShadows.xl]}>
                <Text style={styles.modalTitle}>Decline Payment Request</Text>
                <Text style={styles.modalMessage}>
                  Are you sure you want to decline this payment request?
                </Text>

                <Text style={styles.inputLabel}>Reason (Optional)</Text>
                <TextInput
                  style={styles.reasonInput}
                  placeholder="Let the seller know why..."
                  placeholderTextColor="#9CA3AF"
                  value={declineReason}
                  onChangeText={setDeclineReason}
                  multiline
                  numberOfLines={3}
                  maxLength={200}
                />

                <View style={styles.modalActions}>
                  <AnimatedButton
                    title="Cancel"
                    onPress={() => {
                      setShowDeclineModal(false);
                      setDeclineReason('');
                    }}
                    variant="ghost"
                    size="md"
                    style={styles.cancelButton}
                  />
                  <AnimatedButton
                    title={isProcessing ? 'Declining...' : 'Decline Request'}
                    onPress={handleDeclinePayment}
                    variant="danger"
                    size="md"
                    loading={isProcessing}
                    disabled={isProcessing}
                  />
                </View>
              </View>
            </TouchableWithoutFeedback>
          </View>
        </TouchableWithoutFeedback>
      </Modal>
    </>
  );
}

const styles = StyleSheet.create({
  container: {
    backgroundColor: '#FFFFFF',
    borderRadius: enhancedBorderRadius.lg,
    padding: enhancedSpacing.lg,
    marginVertical: enhancedSpacing.sm,
    borderWidth: 1,
    borderColor: enhancedColors.brand.primary + '20',
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: enhancedSpacing.md,
  },
  iconContainer: {
    width: 40,
    height: 40,
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: enhancedColors.brand.primary + '10',
    alignItems: 'center',
    justifyContent: 'center',
    marginRight: enhancedSpacing.sm,
  },
  title: {
    fontSize: enhancedTypography.fontSize.lg,
    fontWeight: enhancedTypography.weight.semibold,
    color: '#111827',
  },
  amountContainer: {
    marginBottom: enhancedSpacing.md,
  },
  amountLabel: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    marginBottom: enhancedSpacing.xs,
  },
  amountValue: {
    fontSize: enhancedTypography.fontSize['3xl'],
    fontWeight: enhancedTypography.weight.bold,
    color: enhancedColors.brand.primary,
  },
  descriptionContainer: {
    marginBottom: enhancedSpacing.md,
  },
  descriptionLabel: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    marginBottom: enhancedSpacing.xs,
  },
  descriptionText: {
    fontSize: enhancedTypography.fontSize.base,
    color: '#111827',
    lineHeight: 22,
  },
  statusBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    alignSelf: 'flex-start',
    paddingHorizontal: enhancedSpacing.sm,
    paddingVertical: enhancedSpacing.xs,
    borderRadius: enhancedBorderRadius.full,
    marginBottom: enhancedSpacing.md,
  },
  statusFunded: {
    backgroundColor: '#10B98110',
  },
  statusCancelled: {
    backgroundColor: '#EF444410',
  },
  statusText: {
    fontSize: enhancedTypography.fontSize.sm,
    fontWeight: enhancedTypography.weight.medium,
    marginLeft: enhancedSpacing.xs,
  },
  actions: {
    gap: enhancedSpacing.sm,
  },
  payButton: {
    marginBottom: 0,
  },
  declineButton: {
    marginTop: enhancedSpacing.xs,
  },
  waitingContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: enhancedSpacing.sm,
  },
  waitingText: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    marginLeft: enhancedSpacing.xs,
  },
  modalContent: {
    padding: enhancedSpacing.lg,
  },
  modalText: {
    fontSize: enhancedTypography.fontSize.base,
    color: '#6B7280',
    textAlign: 'center',
    marginBottom: enhancedSpacing.xl,
  },
  pinContainer: {
    flexDirection: 'row',
    justifyContent: 'center',
    gap: enhancedSpacing.md,
    marginBottom: enhancedSpacing.xl,
  },
  pinInput: {
    width: 56,
    height: 56,
    borderWidth: 2,
    borderColor: '#E5E7EB',
    borderRadius: enhancedBorderRadius.md,
    backgroundColor: '#F9FAFB',
    fontSize: enhancedTypography.fontSize['2xl'],
    fontWeight: enhancedTypography.weight.bold,
    textAlign: 'center',
    color: '#111827',
  },
  pinInputFilled: {
    borderColor: enhancedColors.brand.primary,
    backgroundColor: enhancedColors.brand.primary + '05',
  },
  confirmButton: {
    marginTop: 0,
  },
  inputLabel: {
    fontSize: enhancedTypography.fontSize.sm,
    fontWeight: enhancedTypography.weight.medium,
    color: '#111827',
    marginBottom: enhancedSpacing.xs,
  },
  reasonInput: {
    borderWidth: 1,
    borderColor: '#E5E7EB',
    borderRadius: enhancedBorderRadius.md,
    padding: enhancedSpacing.md,
    fontSize: enhancedTypography.fontSize.base,
    color: '#111827',
    backgroundColor: '#F9FAFB',
    minHeight: 80,
    textAlignVertical: 'top',
    marginBottom: enhancedSpacing.lg,
  },
  modalActions: {
    flexDirection: 'row',
    gap: enhancedSpacing.sm,
  },
  cancelButton: {
    flex: 1,
  },
  declineConfirmButton: {
    flex: 1,
  },
  modalOverlay: {
    flex: 1,
    backgroundColor: 'rgba(0, 0, 0, 0.5)',
    justifyContent: 'center',
    alignItems: 'center',
    padding: enhancedSpacing.lg,
  },
  modalContainer: {
    backgroundColor: '#FFFFFF',
    borderRadius: enhancedBorderRadius.xl,
    padding: enhancedSpacing.xl,
    width: '100%',
    maxWidth: 400,
  },
  modalTitle: {
    fontSize: enhancedTypography.fontSize.xl,
    fontWeight: enhancedTypography.weight.bold,
    color: '#111827',
    marginBottom: enhancedSpacing.sm,
    textAlign: 'center',
  },
  modalMessage: {
    fontSize: enhancedTypography.fontSize.base,
    color: '#6B7280',
    marginBottom: enhancedSpacing.lg,
    textAlign: 'center',
    lineHeight: 22,
  },
});