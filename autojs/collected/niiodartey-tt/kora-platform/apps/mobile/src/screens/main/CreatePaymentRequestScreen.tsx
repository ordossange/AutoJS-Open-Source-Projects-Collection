import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  KeyboardAvoidingView,
  Platform,
  TouchableOpacity,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { ArrowLeft, Package, Tag, Hash, Truck } from 'phosphor-react-native';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import InputField from '../../components/atoms/InputField';
import PremiumModal from '../../components/modals/PremiumModal';
import escrowApiService from '../../services/api/escrow';
import { chatApi } from '../../services/api/chat';
import { MainStackParamList } from '../../navigation/types';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type CreatePaymentRequestRouteProp = RouteProp<MainStackParamList, 'CreatePaymentRequest'>;
type CreatePaymentRequestNavigationProp = NativeStackNavigationProp<MainStackParamList, 'CreatePaymentRequest'>;

const PLATFORM_FEE_RATE = 0.015; // 1.5%

export default function CreatePaymentRequestScreen() {
  const navigation = useNavigation<CreatePaymentRequestNavigationProp>();
  const route = useRoute<CreatePaymentRequestRouteProp>();
  
  // Get phone and name from previous screen
  const phone = route.params?.phone || '';
  const recipientName = route.params?.recipientName || '';

  const [description, setDescription] = useState('');
  const [amount, setAmount] = useState('');
  const [reference, setReference] = useState('');
  const [requireDelivery, setRequireDelivery] = useState(false);
  const [isCreating, setIsCreating] = useState(false);
  const [showSuccess, setShowSuccess] = useState(false);
  const [showError, setShowError] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [createdEscrowId, setCreatedEscrowId] = useState<string | null>(null);

  const amountNum = parseFloat(amount) || 0;
  const platformFee = amountNum * PLATFORM_FEE_RATE;
  const total = amountNum + platformFee;

  const formatCurrency = (value: number) => {
    return new Intl.NumberFormat('en-GH', {
      style: 'currency',
      currency: 'GHS',
    }).format(value);
  };

  const handleCreate = async () => {
    if (!description.trim() || amountNum <= 0) {
      setErrorMessage('Please fill in all required fields');
      setShowError(true);
      return;
    }

    setIsCreating(true);
    try {
      console.log('🔄 Creating payment request (recipient will be buyer who funds)...');
      
      // IMPORTANT: For payment requests, the API structure is inverted
      // - We pass recipient's phone as sellerPhone (API requirement)
      // - The current user (creator) is automatically set as buyer by the API
      // - But in practice, the recipient (sellerPhone) will fund the escrow as the payer
      const response = await escrowApiService.createEscrow({
        sellerPhone: phone, // Recipient's phone (they will fund as buyer)
        itemDescription: description.trim(),
        amount: amountNum.toFixed(2),
        requireDelivery: requireDelivery,
        itemCategory: 'Payment Request',
        deliveryMethod: requireDelivery ? 'COURIER' : 'PICKUP',
      });

      if (response && response.id) {
        console.log('✅ Payment request escrow created:', response.id);
        setCreatedEscrowId(response.id);
        
        // Create chat
        console.log('💬 Setting up chat for payment request...');
        try {
          const chat = await chatApi.getOrCreateChatForEscrow(response.id);
          
          if (chat && chat.id) {
            console.log(`✅ Chat ready: ${chat.id}`);
          } else {
            // Wait and try again
            await new Promise(resolve => setTimeout(resolve, 1500));
            const chatsResponse = await chatApi.getChats();
            const foundChat = chatsResponse.data.find(c => c.escrowId === response.id);
            if (foundChat) {
              console.log(`✅ Found auto-created chat: ${foundChat.id}`);
            }
          }
        } catch (chatError) {
          console.error('Chat setup failed:', chatError);
        }
        
        setShowSuccess(true);
      } else {
        throw new Error('Failed to create payment request');
      }
    } catch (error: any) {
      console.error('❌ Create Payment Request Error:', error);
      
      // Handle error message properly
      let message = 'Failed to create payment request. Please try again.';
      
      if (error.message && typeof error.message === 'object') {
        // Handle nested error object
        if (error.message.message) {
          if (Array.isArray(error.message.message)) {
            message = error.message.message.join(', ');
          } else {
            message = error.message.message;
          }
        } else if (error.message.error) {
          message = error.message.error;
        }
      } else if (typeof error.message === 'string') {
        message = error.message;
      }
      
      setErrorMessage(message);
      setShowError(true);
    } finally {
      setIsCreating(false);
    }
  };

  const displayRecipientName = recipientName.trim() || `Recipient ${phone.slice(-4)}`;

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <View style={styles.header}>
          <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>
          <Text style={styles.title}>Request Details</Text>
          <View style={{ width: 40 }} />
        </View>

        <ScrollView contentContainerStyle={styles.content}>
          <Text style={styles.subtitle}>
            Request payment from {displayRecipientName}
          </Text>

          <View style={styles.form}>
            <InputField
              label="Description"
              value={description}
              onChangeText={setDescription}
              placeholder="e.g. Payment for iPhone 15 Pro"
              multiline
              icon={<Package size={20} color={colors.text.muted} weight="light" />}
              style={styles.descriptionInput}
              required
            />

            <InputField
              label="Amount"
              value={amount}
              onChangeText={setAmount}
              placeholder="0.00"
              keyboardType="decimal-pad"
              prefix="GH₵ "
              icon={<Tag size={20} color={colors.text.muted} weight="light" />}
              required
            />

            <InputField
              label="Reference (Optional)"
              value={reference}
              onChangeText={setReference}
              placeholder="e.g. Invoice #1234"
              icon={<Hash size={20} color={colors.text.muted} weight="light" />}
            />

            <View style={styles.deliveryToggleContainer}>
              <View style={styles.deliveryToggleInfo}>
                <Truck size={24} color={colors.text.primary} weight="light" />
                <View style={styles.deliveryToggleText}>
                  <Text style={styles.deliveryToggleTitle}>Require Delivery</Text>
                  <Text style={styles.deliveryToggleSubtitle}>
                    Item will be shipped after payment
                  </Text>
                </View>
              </View>
              <TouchableOpacity
                style={[
                  styles.deliveryToggle,
                  requireDelivery && styles.deliveryToggleActive,
                ]}
                onPress={() => setRequireDelivery(!requireDelivery)}
                activeOpacity={0.7}
              >
                <View
                  style={[
                    styles.deliveryToggleThumb,
                    requireDelivery && styles.deliveryToggleThumbActive,
                  ]}
                />
              </TouchableOpacity>
            </View>

            <View style={styles.breakdownCard}>
              <Text style={styles.breakdownTitle}>Payment Breakdown</Text>

              <View style={styles.breakdownRow}>
                <Text style={styles.breakdownLabel}>Request Amount</Text>
                <Text style={styles.breakdownValue}>{formatCurrency(amountNum)}</Text>
              </View>

              <View style={styles.breakdownRow}>
                <Text style={styles.breakdownLabel}>Platform Fee (1.5%)</Text>
                <Text style={styles.breakdownValue}>{formatCurrency(platformFee)}</Text>
              </View>

              <View style={styles.divider} />

              <View style={styles.breakdownRow}>
                <Text style={styles.totalLabel}>Recipient Pays</Text>
                <Text style={styles.totalValue}>{formatCurrency(total)}</Text>
              </View>
            </View>
          </View>
        </ScrollView>

        <View style={styles.footer}>
          <AnimatedButton
            title={isCreating ? 'Creating...' : 'Send Request'}
            onPress={handleCreate}
            variant="primary"
            size="lg"
            fullWidth
            disabled={!description.trim() || amountNum <= 0 || isCreating}
            loading={isCreating}
          />
        </View>
      </KeyboardAvoidingView>

      <PremiumModal
        visible={showSuccess}
        type="success"
        title="Request Sent!"
        message={`Your payment request has been sent to ${displayRecipientName}. ${requireDelivery ? 'They will receive the item after payment and delivery confirmation.' : 'You can now chat with them about the payment.'}`}
        primaryButtonText="View Request"
        onPrimaryPress={() => {
          setShowSuccess(false);
          if (createdEscrowId) {
            navigation.replace('EscrowDetail', { escrowId: createdEscrowId });
          }
        }}
        secondaryButtonText="Done"
        onSecondaryPress={() => {
          setShowSuccess(false);
          navigation.navigate('HomeTab');
        }}
      />

      <PremiumModal
        visible={showError}
        type="error"
        title="Request Failed"
        message={errorMessage}
        primaryButtonText="Try Again"
        onPrimaryPress={() => setShowError(false)}
      />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.md,
    backgroundColor: colors.neutral.white,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  backButton: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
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
  content: {
    padding: spacing.xl,
    flexGrow: 1,
  },
  subtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    marginBottom: spacing.xl,
    lineHeight: 24,
  },
  form: {
    gap: spacing.xl,
  },
  descriptionInput: {
    minHeight: 120,
    textAlignVertical: 'top',
  },
  deliveryToggleContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing.lg,
    ...shadows.sm,
  },
  deliveryToggleInfo: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
    gap: spacing.md,
  },
  deliveryToggleText: {
    flex: 1,
  },
  deliveryToggleTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: 2,
  },
  deliveryToggleSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.sm,
    color: colors.text.muted,
  },
  deliveryToggle: {
    width: 52,
    height: 32,
    borderRadius: 16,
    backgroundColor: colors.neutral.gray200,
    padding: 2,
    justifyContent: 'center',
  },
  deliveryToggleActive: {
    backgroundColor: colors.primary.royalBlue,
  },
  deliveryToggleThumb: {
    width: 28,
    height: 28,
    borderRadius: 14,
    backgroundColor: colors.neutral.white,
    ...shadows.sm,
  },
  deliveryToggleThumbActive: {
    transform: [{ translateX: 20 }],
  },
  breakdownCard: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing.xl,
    ...shadows.sm,
  },
  breakdownTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.lg,
  },
  breakdownRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    marginBottom: spacing.sm,
  },
  breakdownLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
  },
  breakdownValue: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
  },
  divider: {
    height: 1,
    backgroundColor: colors.border.default,
    marginVertical: spacing.md,
  },
  totalLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.lg,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
  },
  totalValue: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.primary.royalBlue,
  },
  footer: {
    padding: spacing.xl,
    backgroundColor: colors.background.default,
  },
});