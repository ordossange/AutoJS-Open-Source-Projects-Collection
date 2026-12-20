// apps/mobile/src/screens/main/FundEscrowScreen.tsx
// COMPLETE REDESIGN: Premium Fund Escrow screen with BUYER/SELLER validation
// Fixed gradient header, dynamic status, clean cards, Phosphor icons, design system

import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  ScrollView,
  TouchableOpacity,
  ActivityIndicator,
  StyleSheet,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import {
  ArrowLeft,
  Shield,
  Wallet,
  Bank,
  CreditCard,
  CheckCircle,
  ChatCircle,
  WarningCircle,
} from 'phosphor-react-native';
import { LinearGradient } from 'expo-linear-gradient';
import { MainStackParamList } from '../../navigation/types';
import escrowApiService, { EscrowResponse } from '../../services/api/escrow';
import { useAuthStore } from '../../store/authStore';
import { chatApi } from '../../services/api/chat';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import Avatar from '../../components/atoms/Avatar';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type FundEscrowScreenNavigationProp = NativeStackNavigationProp<
  MainStackParamList,
  'FundEscrow'
>;
type FundEscrowScreenRouteProp = RouteProp<MainStackParamList, 'FundEscrow'>;

const PAYMENT_PROVIDERS = [
  { id: 'momo', name: 'Mobile Money', icon: Wallet },
  { id: 'bank', name: 'Bank Transfer', icon: Bank },
  { id: 'card', name: 'Debit/Credit Card', icon: CreditCard },
];

export default function FundEscrowScreen() {
  const navigation = useNavigation<FundEscrowScreenNavigationProp>();
  const route = useRoute<FundEscrowScreenRouteProp>();
  const { escrowId } = route.params;

  const { user } = useAuthStore();

  const [escrow, setEscrow] = useState<EscrowResponse | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [selectedProvider, setSelectedProvider] = useState<string | null>(null);
  const [isFunding, setIsFunding] = useState(false);
  const [showSuccess, setShowSuccess] = useState(false);
  const [showError, setShowError] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [showUnauthorized, setShowUnauthorized] = useState(false);

  useEffect(() => {
    loadEscrow();
  }, [escrowId]);

  const loadEscrow = async () => {
    try {
      console.log('Fetching escrow with ID:', escrowId);
      const data = await escrowApiService.getEscrow(escrowId);
      console.log('Escrow data received:', data);
      setEscrow(data);

      // ✅ CRITICAL FIX: Validate user is the buyer
      if (data.buyerId !== user?.id) {
        console.warn('User is not the buyer for this escrow');
        setShowUnauthorized(true);
      }
    } catch (error: any) {
      console.error('Load escrow error:', error);
      setErrorMessage(error.message || 'Failed to load escrow');
      setShowError(true);
    } finally {
      setIsLoading(false);
    }
  };

  const handleFund = async () => {
    if (!selectedProvider) return;

    // ✅ CRITICAL FIX: Double-check buyer validation before funding
    if (!escrow || escrow.buyerId !== user?.id) {
      setErrorMessage('Only the buyer can fund this escrow');
      setShowError(true);
      return;
    }

    // ✅ CRITICAL FIX: Check if escrow is in correct status
    if (escrow.status !== 'PENDING') {
      setErrorMessage('This escrow has already been funded or is no longer pending');
      setShowError(true);
      return;
    }

    setIsFunding(true);
    try {
      const providerMap: Record<string, 'MTN_MOMO' | 'VODAFONE_CASH' | 'AIRTEL_MONEY'> = {
        momo: 'MTN_MOMO',
        bank: 'MTN_MOMO',
        card: 'MTN_MOMO',
      };

      await escrowApiService.fundEscrow({
        escrowId,
        provider: providerMap[selectedProvider],
        phoneNumber: user?.phone || '',
      });

      setShowSuccess(true);
    } catch (error: any) {
      setErrorMessage(error.message || 'Funding failed');
      setShowError(true);
    } finally {
      setIsFunding(false);
    }
  };

  const handleOpenChat = async () => {
    if (!escrow) return;

    try {
      if (escrow.chatId) {
        console.log('Navigating to existing chat:', escrow.chatId);
        navigation.navigate('ChatDetail', { chatId: escrow.chatId });
        return;
      }

      console.log('No chatId found, attempting to get or create chat for escrow:', escrow.id);
      const chat = await chatApi.getOrCreateChatForEscrow(escrow.id);
      
      if (chat) {
        console.log('Chat found/created:', chat.id);
        navigation.navigate('ChatDetail', { chatId: chat.id });
      } else {
        throw new Error('Failed to create chat');
      }
    } catch (error: any) {
      console.error('Failed to open chat:', error);
      setErrorMessage('Failed to open chat. Please try again.');
      setShowError(true);
    }
  };

  const formatCurrency = (amount: string | number) => {
    const numAmount = typeof amount === 'string' ? parseFloat(amount) : amount;
    return new Intl.NumberFormat('en-GH', {
      style: 'currency',
      currency: 'GHS',
    }).format(numAmount);
  };

  if (isLoading) {
    return (
      <SafeAreaView style={styles.container}>
        <View style={styles.loadingContainer}>
          <ActivityIndicator size="large" color={colors.primary.royalBlue} />
        </View>
      </SafeAreaView>
    );
  }

  if (!escrow) {
    return (
      <SafeAreaView style={styles.container}>
        <View style={styles.loadingContainer}>
          <Text style={styles.errorText}>Failed to load escrow details</Text>
          <Text style={styles.errorSubtext}>{errorMessage}</Text>
          <AnimatedButton
            title="Go Back"
            onPress={() => navigation.goBack()}
            variant="primary"
            size="md"
          />
        </View>
      </SafeAreaView>
    );
  }

  // ✅ CRITICAL FIX: Determine if user is buyer or seller
  const isBuyer = escrow.buyerId === user?.id;
  const isSeller = escrow.sellerId === user?.id;
  const counterparty = isBuyer ? escrow.seller : escrow.buyer;

  return (
    <SafeAreaView style={styles.container} edges={['top', 'bottom']}>
      <LinearGradient colors={['#0D1B2A', '#1F4E79']} style={styles.headerGradient}>
        <View style={styles.header}>
          <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
            <ArrowLeft size={24} color={colors.neutral.white} weight="bold" />
          </TouchableOpacity>
          <Text style={styles.headerTitle}>
            {isBuyer ? 'Fund Escrow' : 'Awaiting Funding'}
          </Text>
          <View style={styles.spacer} />
        </View>

        <View style={styles.statusSection}>
          <View style={styles.iconContainer}>
            <Shield size={56} color={colors.neutral.white} weight="fill" />
          </View>
          <Text style={styles.statusLabel}>
            {isBuyer ? 'Awaiting Your Funding' : 'Awaiting Buyer Funding'}
          </Text>
          <Text style={styles.amount}>{formatCurrency(escrow.amount)}</Text>
          <Text style={styles.subtitle}>
            {isBuyer 
              ? 'Securely deposit funds to start transaction' 
              : 'Waiting for buyer to deposit funds'}
          </Text>
        </View>
      </LinearGradient>

      <ScrollView 
        style={styles.content} 
        contentContainerStyle={styles.contentContainer}
        showsVerticalScrollIndicator={false}
      >
        <View style={styles.sectionCard}>
          <Text style={styles.sectionTitle}>
            {isBuyer ? 'Paying To' : 'Receiving From'}
          </Text>
          <View style={styles.partnerRow}>
            <Avatar initials={`${counterparty?.firstName?.[0] || ''}${counterparty?.lastName?.[0] || ''}`} size={48} />
            <View style={styles.partnerInfo}>
              <Text style={styles.partnerName}>
                {counterparty?.firstName} {counterparty?.lastName}
              </Text>
              <Text style={styles.partnerRole}>
                {isBuyer ? 'Seller' : 'Buyer'}
              </Text>
            </View>
            <TouchableOpacity style={styles.chatButton} onPress={handleOpenChat}>
              <ChatCircle size={24} color={colors.primary.royalBlue} weight="regular" />
            </TouchableOpacity>
          </View>
        </View>

        <View style={styles.sectionCard}>
          <Text style={styles.sectionTitle}>Item</Text>
          <Text style={styles.itemDescription}>{escrow.itemDescription}</Text>
        </View>

        {isBuyer ? (
          <>
            <View style={styles.sectionCard}>
              <Text style={styles.sectionTitle}>Choose Payment Method</Text>
              {PAYMENT_PROVIDERS.map((provider) => {
                const Icon = provider.icon;
                const isSelected = selectedProvider === provider.id;
                return (
                  <TouchableOpacity
                    key={provider.id}
                    style={[
                      styles.providerCard,
                      isSelected && styles.providerCardSelected,
                    ]}
                    onPress={() => setSelectedProvider(provider.id)}
                  >
                    <View style={[
                      styles.providerIcon,
                      isSelected && styles.providerIconSelected,
                    ]}>
                      <Icon size={28} color={isSelected ? colors.neutral.white : colors.primary.royalBlue} weight="light" />
                    </View>
                    <Text style={[
                      styles.providerName,
                      isSelected && styles.providerNameSelected,
                    ]}>
                      {provider.name}
                    </Text>
                    {isSelected && <CheckCircle size={24} color={colors.neutral.white} weight="fill" />}
                  </TouchableOpacity>
                );
              })}
            </View>

            <View style={styles.securityNote}>
              <Shield size={24} color={colors.primary.royalBlue} weight="light" />
              <Text style={styles.securityText}>
                Your funds are held securely in escrow until you confirm receipt of the item. 
                Only release when satisfied.
              </Text>
            </View>
          </>
        ) : (
          <View style={styles.sellerWaitingCard}>
            <WarningCircle size={48} color={colors.warning.yellow} weight="light" />
            <Text style={styles.sellerWaitingTitle}>Waiting for Buyer</Text>
            <Text style={styles.sellerWaitingText}>
              The buyer needs to deposit funds before this transaction can proceed. 
              You'll be notified once the funds are secured.
            </Text>
          </View>
        )}
      </ScrollView>

      <View style={styles.actionBar}>
        {isBuyer ? (
          <>
            {!selectedProvider && (
              <View style={styles.waitingContainer}>
                <Text style={styles.waitingText}>Please select a payment method to continue</Text>
              </View>
            )}
            <AnimatedButton
              title={isFunding ? 'Processing...' : 'Fund Escrow'}
              onPress={handleFund}
              variant="primary"
              size="lg"
              fullWidth
              disabled={!selectedProvider || isFunding}
              loading={isFunding}
            />
          </>
        ) : (
          <AnimatedButton
            title="Contact Buyer"
            onPress={handleOpenChat}
            variant="secondary"
            size="lg"
            fullWidth
          />
        )}
        <AnimatedButton
          title="Go to Home"
          onPress={() => navigation.navigate('HomeTab')}
          variant="secondary"
          size="lg"
          fullWidth
          style={{ marginTop: spacing.md }}
        />
      </View>

      <PremiumModal
        visible={showUnauthorized}
        type="error"
        title="Access Denied"
        message="Only the buyer can fund this escrow. You are listed as the seller."
        primaryButtonText="Go to Escrow Details"
        onPrimaryPress={() => {
          setShowUnauthorized(false);
          navigation.replace('EscrowDetail', { escrowId });
        }}
        secondaryButtonText="Go Home"
        onSecondaryPress={() => {
          setShowUnauthorized(false);
          navigation.navigate('HomeTab');
        }}
      />

      <PremiumModal
        visible={showSuccess}
        type="success"
        title="Escrow Funded!"
        message="Funds have been securely deposited. The seller has been notified."
        primaryButtonText="View Escrow"
        onPrimaryPress={() => {
          setShowSuccess(false);
          
          // ✅ Replace current screen with EscrowDetail
          // This removes FundEscrow from stack and shows the funded escrow
          navigation.replace('EscrowDetail', { 
            escrowId,
            refresh: Date.now()
          });
        }}
        secondaryButtonText="Go Home"
        onSecondaryPress={() => {
          setShowSuccess(false);
          
          // ✅ Navigate to HomeTab (main screen)
          navigation.navigate('HomeTab');
        }}
      />

      <PremiumModal
        visible={showError}
        type="error"
        title="Funding Failed"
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
  loadingContainer: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    gap: spacing.lg,
    paddingHorizontal: spacing.xl,
  },
  errorText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h3,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.sm,
    textAlign: 'center',
  },
  errorSubtext: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    marginBottom: spacing.xl,
    textAlign: 'center',
  },
  headerGradient: {
    paddingBottom: spacing.xl,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.md,
  },
  backButton: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
    backgroundColor: 'rgba(255,255,255,0.25)',
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.sm,
  },
  headerTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.bold,
    color: colors.neutral.white,
  },
  spacer: {
    width: 40,
  },
  statusSection: {
    alignItems: 'center',
    paddingBottom: spacing.xl,
    paddingTop: spacing.md,
  },
  iconContainer: {
    width: 80,
    height: 80,
    borderRadius: borderRadius.full,
    backgroundColor: 'rgba(255,255,255,0.2)',
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.md,
    ...shadows.md,
  },
  statusLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h3,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
    marginBottom: spacing.sm,
  },
  amount: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.neutral.white,
    marginBottom: spacing.md,
  },
  subtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.neutral.white,
    opacity: 0.85,
    textAlign: 'center',
    paddingHorizontal: spacing.xl,
  },
  content: {
    flex: 1,
  },
  contentContainer: {
    paddingTop: spacing.xl,
    paddingHorizontal: spacing.xl,
    paddingBottom: 140,
  },
  sectionCard: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing.xl,
    marginBottom: spacing.xl,
    ...shadows.sm,
  },
  sectionTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.lg,
  },
  partnerRow: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  partnerInfo: {
    marginLeft: spacing.md,
    flex: 1,
  },
  partnerName: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  partnerRole: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  chatButton: {
    width: 44,
    height: 44,
    borderRadius: borderRadius.full,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginLeft: spacing.md,
  },
  itemDescription: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    lineHeight: 24,
  },
  providerCard: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.default,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    marginBottom: spacing.md,
    borderWidth: 2,
    borderColor: colors.border.default,
    ...shadows.sm,
  },
  providerCardSelected: {
    backgroundColor: colors.primary.royalBlue,
    borderColor: colors.primary.royalBlue,
  },
  providerIcon: {
    width: 56,
    height: 56,
    borderRadius: borderRadius.md,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  providerIconSelected: {
    backgroundColor: 'rgba(255, 255, 255, 0.2)',
  },
  providerName: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
  },
  providerNameSelected: {
    color: colors.neutral.white,
  },
  securityNote: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    backgroundColor: 'rgba(31, 78, 121, 0.05)',
    borderRadius: borderRadius.xl,
    padding: spacing.lg,
    gap: spacing.md,
    borderWidth: 1,
    borderColor: 'rgba(31, 78, 121, 0.1)',
    marginBottom: spacing.xl,
  },
  securityText: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    lineHeight: 22,
  },
  sellerWaitingCard: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing['2xl'],
    alignItems: 'center',
    marginBottom: spacing.xl,
    ...shadows.sm,
  },
  sellerWaitingTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h3,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginTop: spacing.lg,
    marginBottom: spacing.md,
  },
  sellerWaitingText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    textAlign: 'center',
    lineHeight: 22,
  },
  actionBar: {
    position: 'absolute',
    bottom: 0,
    left: 0,
    right: 0,
    padding: spacing.xl,
    paddingBottom: spacing['2xl'],
    backgroundColor: colors.background.card,
    borderTopWidth: 1,
    borderTopColor: colors.border.default,
    ...shadows.lg,
    zIndex: 1000,
    elevation: 10,
  },
  waitingContainer: {
    marginBottom: spacing.md,
    paddingVertical: spacing.md,
    paddingHorizontal: spacing.lg,
    backgroundColor: 'rgba(31, 78, 121, 0.05)',
    borderRadius: borderRadius.lg,
    borderWidth: 1,
    borderColor: 'rgba(31, 78, 121, 0.1)',
  },
  waitingText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    textAlign: 'center',
    lineHeight: 22,
  },
});