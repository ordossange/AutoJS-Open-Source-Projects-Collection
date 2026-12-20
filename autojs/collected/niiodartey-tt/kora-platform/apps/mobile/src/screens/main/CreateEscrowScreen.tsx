// apps/mobile/src/screens/main/CreateEscrowScreen.tsx
// Updated to use improved chat creation logic

import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  ScrollView,
  KeyboardAvoidingView,
  Platform,
  StyleSheet,
  TouchableOpacity,
  Switch,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import {
  ArrowLeft,
  User,
  Package,
  Coin,
  Truck,
  CheckCircle,
  Info,
  Phone,
} from 'phosphor-react-native'; 
import { MainStackParamList } from '../../navigation/types';
import escrowApiService from '../../services/api/escrow'; 
import { chatApi } from '../../services/api/chat'; 
import InputField from '../../components/atoms/InputField';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import EscrowConfirmationModal from '../../components/modals/EscrowConfirmationModal';
import PremiumModal from '../../components/modals/PremiumModal';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type CreateEscrowScreenNavigationProp = NativeStackNavigationProp<
  MainStackParamList,
  'CreateEscrow'
>;

const PLATFORM_FEE_RATE = 0.02; // 2%

const STEPS = [
  { id: 1, label: 'Partner', icon: User },
  { id: 2, label: 'Details', icon: Package },
  { id: 3, label: 'Amount', icon: Coin },
];

const getCleanAmount = (value: string | undefined): number => {
    const safeValue = typeof value === 'string' ? value : '';
    const cleaned = safeValue.replace(/[^0-9.]/g, '');
    return parseFloat(cleaned) || 0;
};

const formatPhoneNumber = (phone: string): string => {
    const cleaned = phone.replace(/\D/g, '');

    if (cleaned.startsWith('0') && cleaned.length >= 10) {
        return `+233${cleaned.slice(1)}`;
    }

    if (cleaned.startsWith('233') && cleaned.length === 12) {
        return `+${cleaned}`;
    }

    if (phone.startsWith('+233') && cleaned.length === 12) {
        return phone;
    }
    
    return cleaned; 
};

export default function CreateEscrowScreen() {
  const navigation = useNavigation<CreateEscrowScreenNavigationProp>();

  const [currentStep, setCurrentStep] = useState(0);
  const [itemDescription, setItemDescription] = useState('');
  const [amount, setAmount] = useState('');
  const [sellerPhone, setSellerPhone] = useState('');
  const [sellerName, setSellerName] = useState(''); 
  const [requireDelivery, setRequireDelivery] = useState(false);
  
  const [isLoading, setIsLoading] = useState(false);
  
  const [showConfirmation, setShowConfirmation] = useState(false);
  const [showSuccessModal, setShowSuccessModal] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [createdEscrowId, setCreatedEscrowId] = useState<string | null>(null);

  const [errors, setErrors] = useState<{
    itemDescription?: string;
    amount?: string;
    sellerPhone?: string;
  }>({});

  
  useEffect(() => {
    const lookupPartnerName = async () => {
      const formattedPhone = formatPhoneNumber(sellerPhone);
      const ghanaPhoneRegex = /^\+233[2-5][0-9]{8}$/;

      if (ghanaPhoneRegex.test(formattedPhone)) {
        try {
          console.log('📞 Looking up partner:', formattedPhone);
          const partner = await escrowApiService.lookupPartner(formattedPhone);
          
          if (partner && partner.firstName) {
            const fullName = `${partner.firstName} ${partner.lastName || ''}`.trim();
            setSellerName(fullName);
            console.log('✅ Partner found:', fullName);
          } else {
            setSellerName('');
          }
        } catch (error) {
          console.log('⚠️ Partner lookup failed:', error);
          setSellerName('');
        }
      } else {
        setSellerName('');
      }
    };

    const timeoutId = setTimeout(lookupPartnerName, 800);
    return () => clearTimeout(timeoutId);
  }, [sellerPhone]);

  const amountNum = getCleanAmount(amount);
  const platformFee = amountNum * PLATFORM_FEE_RATE;
  const totalPayable = amountNum + platformFee;

  const formatCurrency = (value: number): string => {
    const safeValue = isNaN(value) || !isFinite(value) ? 0 : value;
    return new Intl.NumberFormat('en-GH', {
      style: 'currency',
      currency: 'GHS',
      minimumFractionDigits: 2,
    }).format(safeValue);
  };
  
  const getSellerInitials = (name: string): string => {
    const nameToUse = name.trim() || `Partner ${formatPhoneNumber(sellerPhone).slice(-4)}`;
    const nameParts = nameToUse.split(' ');
    let initials = '';
    if (nameParts.length >= 2) {
      initials = nameParts[0].charAt(0) + nameParts[nameParts.length - 1].charAt(0);
    } else if (nameParts.length === 1 && nameParts[0].length > 0) {
      initials = nameParts[0].charAt(0);
    }
    return initials.toUpperCase() || '??';
  };

  const validateCurrentStep = () => {
    const newErrors: typeof errors = {};
    const formattedPhone = formatPhoneNumber(sellerPhone);
    const ghanaPhoneRegex = /^\+233[2-5][0-9]{8}$/;

    if (currentStep === 0) {
      if (!sellerPhone.trim() || !ghanaPhoneRegex.test(formattedPhone)) {
        newErrors.sellerPhone = 'Invalid Ghana phone number (e.g., 0241234567)';
      }
    }
    if (currentStep === 1) {
      if (!itemDescription.trim()) {
        newErrors.itemDescription = 'Please describe the item/service';
      } else if (itemDescription.trim().length < 10) {
        newErrors.itemDescription = 'Description must be at least 10 characters';
      }
    }
    if (currentStep === 2 && amountNum <= 0) {
      newErrors.amount = 'Please enter a valid amount';
    }
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };
  
  const handleNext = () => {
    if (!validateCurrentStep()) return;
    
    if (currentStep < STEPS.length - 1) {
      setCurrentStep(currentStep + 1);
    } else {
      setShowConfirmation(true);
    }
  };

  const handleBack = () => {
    if (currentStep > 0) {
      setCurrentStep(currentStep - 1);
      setErrors({}); 
    } else {
      navigation.goBack();
    }
  };

  const handleCreateEscrow = async () => {
    setIsLoading(true);
    setShowConfirmation(false);

    try {
      const currentAmountNum = getCleanAmount(amount);
      
      if (currentAmountNum <= 0) {
          throw new Error('Transaction amount must be greater than zero.');
      }
      
      const apiAmountString = Number(currentAmountNum).toFixed(2);
      const formattedPhone = formatPhoneNumber(sellerPhone);

      console.log('🔐 Creating escrow...');
      const response = await escrowApiService.createEscrow({
        sellerPhone: formattedPhone,
        itemDescription: itemDescription.trim(),
        amount: apiAmountString, 
        requireDelivery,
        itemCategory: 'General', 
        deliveryMethod: requireDelivery ? 'DELIVERY' : 'PICKUP',
      });

      if (response && response.id) {
        console.log('✅ Escrow created successfully:', response.id);
        setCreatedEscrowId(response.id);
        
        // Update seller name with verified data from API
        let verifiedSellerName = 'Partner';
        if (response.seller) {
            verifiedSellerName = `${response.seller.firstName || ''} ${response.seller.lastName || ''}`.trim();
        }
        setSellerName(verifiedSellerName);
        
        // IMPROVED: Create or get chat for the escrow with comprehensive debugging
        console.log('💬 Setting up chat for escrow...');
        let chatId: string | null = null;
        
        try {
            // TEMPORARY DEBUG: Enable this to see which endpoint works
            // Uncomment the next line to run full diagnostics:
            // const debugResult = await debugChatEndpoints(response.id);
            // if (debugResult) { chatId = debugResult.id; }
            
            // Use the getOrCreateChatForEscrow method which tries multiple endpoints
            const chat = await chatApi.getOrCreateChatForEscrow(response.id);
            
            if (chat && chat.id) {
                chatId = chat.id;
                console.log(`✅ Chat ready for escrow ${response.id}:`, chat.id);
            } else {
                console.warn(`⚠️ Chat creation returned null for escrow ${response.id}`);
                console.warn('💡 Will attempt to find chat after a short delay...');
                
                // Wait a moment and try to fetch chats again (backend might have auto-created)
                await new Promise(resolve => setTimeout(resolve, 1500));
                const chatsResponse = await chatApi.getChats();
                const foundChat = chatsResponse.data.find(c => c.escrowId === response.id);
                
                if (foundChat) {
                    chatId = foundChat.id;
                    console.log(`✅ Found auto-created chat: ${chatId}`);
                } else {
                    console.warn('⚠️ Chat not found after delay - backend may not auto-create chats');
                    console.warn('💡 Chat will need to be created manually or on first message send');
                }
            }
        } catch (chatError: any) {
            // Log detailed error information
            console.error(`❌ Chat setup failed for escrow ${response.id}:`, {
                message: chatError.message,
                status: chatError.response?.status,
                data: chatError.response?.data
            });
            
            // Provide helpful debug info
            if (chatError.message?.includes('all endpoints failed')) {
                console.error('🔍 DIAGNOSIS: None of the chat creation endpoints worked');
                console.error('   Possible causes:');
                console.error('   1. Backend does not have chat creation endpoint');
                console.error('   2. Backend auto-creates chats (check after delay)');
                console.error('   3. Different endpoint path than expected');
                console.error('   4. Authentication or permission issue');
                console.error('');
                console.error('   To debug: Uncomment debugChatEndpoints() above');
            }
            
            // One final attempt: wait and check again
            console.log('🔄 Final attempt: checking for auto-created chat...');
            try {
                await new Promise(resolve => setTimeout(resolve, 2000));
                const chatsResponse = await chatApi.getChats();
                const finalChat = chatsResponse.data.find(c => c.escrowId === response.id);
                
                if (finalChat) {
                    chatId = finalChat.id;
                    console.log(`✅ Found chat on final check: ${chatId}`);
                } else {
                    console.warn('⚠️ No chat found on final check');
                }
            } catch (finalError) {
                console.error('❌ Final check failed:', finalError);
            }
        }
        
        // Store chatId for later use
        if (chatId) {
            console.log(`📝 Chat ID available for navigation: ${chatId}`);
        } else {
            console.warn('⚠️ No chat ID available - user may need to refresh or chat will be created on first message');
        }
        
        // Always show success modal - chat failure is non-critical
        setShowSuccessModal(true);
      } else {
        throw new Error(response?.message || 'Failed to create Kora. Check partner details.');
      }
    } catch (error: any) {
      console.error('❌ Create Escrow Error:', error);
      const displayMessage = (error.message && error.message.includes('Transaction amount must be greater than zero'))
        ? 'Please enter a valid transaction amount.'
        : error.message || 'An error occurred. Please try again.';
        
      setErrorMessage(displayMessage);
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };

  const renderStepContent = () => {
    const formattedPhone = formatPhoneNumber(sellerPhone);
    const displayedSellerName = sellerName.trim() || `Partner ${formattedPhone.slice(-4)}`;

    switch (currentStep) {
      case 0:
        return (
          <View style={styles.stepContent}>
            <Text style={styles.stepTitle}>Who are you transacting with?</Text>
            <Text style={styles.stepSubtitle}>
                Enter the partner's phone number. We'll verify and find their name automatically.
            </Text>

            <InputField
                label="Partner Phone Number"
                placeholder="e.g. 0241234567"
                value={sellerPhone}
                onChangeText={setSellerPhone}
                keyboardType="phone-pad"
                error={errors.sellerPhone}
                icon={<Phone size={20} color={colors.text.muted} weight="light" />}
                required
            />

            <InputField
              label="Partner Name"
              placeholder="Auto-filled from phone number"
              value={sellerName}
              onChangeText={() => {}}
              editable={false}
              icon={<User size={20} color={colors.text.muted} weight="light" />}
              hint={sellerName ? "✓ Verified user" : "Will appear after entering valid phone"}
            />
          </View>
        );

      case 1:
        return (
          <View style={styles.stepContent}>
            <Text style={styles.stepTitle}>What are you buying?</Text>
            <Text style={styles.stepSubtitle}>
                Describe the item or service clearly for both parties
            </Text>

            <InputField
                label="Item / Service Description"
                placeholder="e.g. iPhone 15 Pro Max 256GB"
                value={itemDescription}
                onChangeText={setItemDescription}
                multiline
                numberOfLines={4}
                error={errors.itemDescription}
                icon={<Package size={20} color={colors.text.muted} weight="light" />}
                style={styles.multilineInput}
                required
                hint="Be detailed for better security and dispute resolution."
            />

            <View style={styles.deliveryToggleContainer}>
                <View style={styles.deliveryInfo}>
                    <Truck size={20} color={colors.primary.royalBlue} weight="light" />
                    <View style={styles.deliveryTextContainer}>
                        <Text style={styles.deliveryLabel}>Require Delivery Confirmation</Text>
                        <Text style={styles.deliveryHint}>
                            Funds released only after you confirm item delivery
                        </Text>
                    </View>
                </View>
                <Switch
                    value={requireDelivery}
                    onValueChange={setRequireDelivery}
                    trackColor={{ false: colors.border.default, true: colors.primary.royalBlue }}
                    thumbColor={requireDelivery ? colors.neutral.white : colors.text.muted}
                    ios_backgroundColor={colors.border.default}
                />
            </View>
          </View>
        );

      case 2:
        return (
          <View style={styles.stepContent}>
            <Text style={styles.stepTitle}>What's the amount?</Text>
            <Text style={styles.stepSubtitle}>
                Set the escrow amount for this transaction
            </Text>

            <InputField
                label="Transaction Amount"
                placeholder="0.00"
                value={amount}
                onChangeText={(text) => {
                    const cleaned = text.replace(/[^0-9.]/g, '');
                    setAmount(cleaned);
                }}
                keyboardType="decimal-pad"
                error={errors.amount}
                prefix="GH₵ "
                icon={<Coin size={20} color={colors.text.muted} weight="light" />}
                required
                hint="Amount should be the agreed price of the item/service."
            />

            <View style={styles.breakdownCard}>
                <Text style={styles.breakdownTitle}>Payment Breakdown</Text>

                <View style={styles.breakdownRow}>
                    <Text style={styles.breakdownLabel}>Transaction Amount</Text>
                    <Text style={styles.breakdownValue}>{formatCurrency(amountNum)}</Text>
                </View>

                <View style={styles.breakdownRow}>
                    <View style={styles.feeInfo}>
                        <Text style={styles.breakdownLabel}>Platform Fee (2%)</Text>
                        <Info size={16} color={colors.text.muted} weight="light" />
                    </View>
                    <Text style={styles.breakdownValue}>{formatCurrency(platformFee)}</Text>
                </View>

                <View style={styles.divider} />

                <View style={styles.breakdownRow}>
                    <Text style={styles.totalLabel}>Total Payable</Text>
                    <Text style={styles.totalValue}>{formatCurrency(totalPayable)}</Text>
                </View>
            </View>
          </View>
        );

      default:
        return null;
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <View style={[styles.header, { backgroundColor: colors.neutral.white }]}>
          <TouchableOpacity 
            onPress={handleBack} 
            style={styles.backButton}
            disabled={isLoading}
          >
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>
          <Text style={styles.headerTitle}>Create Escrow</Text>
          <View style={{ width: 40 }} />
        </View>

        <View style={[styles.stepperContainer, { backgroundColor: colors.neutral.white }]}>
            <View style={styles.stepperInnerContainer}>
                {STEPS.map((step, index) => {
                    const IconComponent = step.icon; 
                    const isActive = index === currentStep;
                    const isCompleted = index < currentStep;

                    return (
                        <View key={step.id} style={styles.stepItem}>
                            <View
                                style={[
                                    styles.stepCircle,
                                    isActive && styles.stepCircleActive,
                                    isCompleted && styles.stepCircleCompleted,
                                ]}
                            >
                                {isCompleted ? (
                                    <CheckCircle size={24} color={colors.neutral.white} weight="light" />
                                ) : (
                                    <IconComponent size={24} color={isActive ? colors.neutral.white : colors.text.muted} weight="light" />
                                )}
                            </View>
                            <Text style={[styles.stepLabel, isActive && styles.stepLabelActive]}>
                                {step.label}
                            </Text>
                            {index < STEPS.length - 1 && <View style={styles.stepConnector} />}
                        </View>
                    );
                })}
            </View>
        </View>

        <ScrollView
          style={styles.scrollView}
          contentContainerStyle={styles.scrollContent}
          showsVerticalScrollIndicator={false}
          keyboardShouldPersistTaps="handled"
        >
          {renderStepContent()}
        </ScrollView>

        <View style={[styles.footer, { backgroundColor: colors.neutral.white }]}>
          <AnimatedButton
            title={currentStep === STEPS.length - 1 ? 'Review' : 'Continue'}
            onPress={handleNext}
            variant="primary"
            size="lg"
            fullWidth
            disabled={isLoading} 
            loading={isLoading} 
          />
        </View>
      </KeyboardAvoidingView>

      <EscrowConfirmationModal
        visible={showConfirmation}
        counterpartyName={sellerName.trim() || `Partner ${formatPhoneNumber(sellerPhone).slice(-4)}`} 
        onCancel={() => setShowConfirmation(false)} 
        onConfirm={handleCreateEscrow}
        itemDescription={itemDescription}
        amount={amountNum} 
        fee={platformFee}
        requireDelivery={requireDelivery}
        deliveryMethod={requireDelivery ? 'DELIVERY' : 'PICKUP'}
        counterpartyPhone={formatPhoneNumber(sellerPhone)}
        counterpartyInitials={getSellerInitials(sellerName)} 
        isLoading={isLoading}
      />

      <PremiumModal
        visible={showSuccessModal}
        type="success"
        title="Escrow Created!"
        message={`Your secure escrow transaction has been created successfully with ${sellerName}. You can now chat with them about the transaction.`} 
        primaryButtonText="View Escrow"
        onPrimaryPress={() => {
          setShowSuccessModal(false);
          if (createdEscrowId) {
            navigation.replace('EscrowDetail', { escrowId: createdEscrowId });
          }
        }}
        secondaryButtonText="Done"
        onSecondaryPress={() => {
          setShowSuccessModal(false);
          navigation.navigate('HomeTab'); 
        }}
      />

      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="Creation Failed"
        message={errorMessage}
        primaryButtonText="Try Again"
        onPrimaryPress={() => setShowErrorModal(false)}
        onClose={() => setShowErrorModal(false)}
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
        borderBottomWidth: 1,
        borderBottomColor: colors.border.default,
    },
    backButton: {
        width: 40,
        height: 40,
        borderRadius: borderRadius.full,
        backgroundColor: colors.background.card,
        justifyContent: 'center',
        alignItems: 'center',
        ...shadows.sm,
    },
    headerTitle: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.h1,
        fontWeight: typography.weight.bold,
        color: colors.text.primary,
    },
    stepperContainer: {
        paddingHorizontal: spacing.xl,
        paddingTop: spacing.lg,
        paddingBottom: spacing.md,
        borderBottomWidth: 1,
        borderBottomColor: colors.border.default,
    },
    stepperInnerContainer: {
        flexDirection: 'row',
        justifyContent: 'space-between',
    },
    stepItem: {
        alignItems: 'center',
        flex: 1,
        position: 'relative',
    },
    stepCircle: {
        width: 40,
        height: 40,
        borderRadius: borderRadius.full,
        backgroundColor: colors.background.card,
        justifyContent: 'center',
        alignItems: 'center',
        borderWidth: 2,
        borderColor: colors.border.default,
    },
    stepCircleActive: {
        backgroundColor: colors.primary.royalBlue,
        borderColor: colors.primary.royalBlue,
    },
    stepCircleCompleted: {
        backgroundColor: colors.accent.mintSage,
        borderColor: colors.accent.mintSage,
    },
    stepLabel: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.caption,
        color: colors.text.muted,
        marginTop: spacing.xs,
        textAlign: 'center',
    },
    stepLabelActive: {
        color: colors.primary.royalBlue,
        fontWeight: typography.weight.semibold,
    },
    stepConnector: {
        position: 'absolute',
        top: 20,
        left: '50%',
        right: '-50%',
        height: 2,
        backgroundColor: colors.border.default,
        zIndex: -1,
    },
    scrollView: {
        flex: 1,
    },
    scrollContent: {
        padding: spacing.xl,
        paddingTop: spacing.md,
        flexGrow: 1,
    },
    stepContent: {
        flex: 1,
    },
    stepTitle: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.h2,
        fontWeight: typography.weight.bold,
        color: colors.text.primary,
        marginBottom: spacing.xs,
    },
    stepSubtitle: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.body,
        color: colors.text.muted,
        marginBottom: spacing.xl,
        lineHeight: 22,
    },
    multilineInput: {
        minHeight: 120,
        textAlignVertical: 'top',
    },
    deliveryToggleContainer: {
        flexDirection: 'row',
        alignItems: 'center',
        justifyContent: 'space-between',
        backgroundColor: colors.background.card,
        borderRadius: borderRadius.lg,
        padding: spacing.lg,
        borderWidth: 1,
        borderColor: colors.border.default,
        marginTop: spacing.xl,
        ...shadows.sm,
    },
    deliveryInfo: {
        flexDirection: 'row',
        alignItems: 'center',
        flex: 1,
    },
    deliveryTextContainer: {
        marginLeft: spacing.md,
        flex: 1,
    },
    deliveryLabel: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.body,
        fontWeight: typography.weight.semibold,
        color: colors.text.primary,
    },
    deliveryHint: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.caption,
        color: colors.text.muted,
    },
    breakdownCard: {
        backgroundColor: colors.background.card,
        borderRadius: borderRadius.xl,
        padding: spacing.xl,
        marginTop: spacing.xl,
        ...shadows.sm,
    },
    breakdownTitle: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.body,
        fontWeight: typography.weight.semibold,
        color: colors.text.secondary,
        marginBottom: spacing.md,
    },
    breakdownRow: {
        flexDirection: 'row',
        justifyContent: 'space-between',
        alignItems: 'center',
        marginBottom: spacing.md,
    },
    feeInfo: {
        flexDirection: 'row',
        alignItems: 'center',
        gap: spacing.xs,
    },
    breakdownLabel: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.body,
        color: colors.text.muted,
    },
    breakdownValue: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.body,
        fontWeight: typography.weight.semibold,
        color: colors.text.primary,
    },
    divider: {
        height: 1,
        backgroundColor: colors.border.default,
        marginVertical: spacing.md,
    },
    totalLabel: {
        fontFamily: typography.fontFamily,
        fontSize: typography.fontSize.xl,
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
        borderTopWidth: 1,
        borderTopColor: colors.border.default,
    },
});