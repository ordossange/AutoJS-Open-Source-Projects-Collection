// apps/mobile/src/screens/main/ReleaseEscrowScreen.tsx
import React, { useState, useEffect, useRef } from 'react';
import {
  View,
  Text,
  TouchableOpacity,
  StyleSheet,
  TextInput,
  Keyboard,
  ActivityIndicator,
  ScrollView,
  KeyboardAvoidingView,
  Platform,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { RouteProp } from '@react-navigation/native';
import { Feather } from '@expo/vector-icons';
import { LinearGradient } from 'expo-linear-gradient';
import { MainStackParamList } from '../../navigation/types';
import escrowApiService, { EscrowResponse } from '../../services/api/escrow';
import Avatar from '../../components/atoms/Avatar';
import PremiumModal from '../../components/modals/PremiumModal';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedShadows,
  enhancedSpacing,
} from '../../theme/enhanced';

type ReleaseEscrowScreenNavigationProp = NativeStackNavigationProp<
  MainStackParamList,
  'ReleaseEscrow'
>;
type ReleaseEscrowScreenRouteProp = RouteProp<MainStackParamList, 'ReleaseEscrow'>;

interface Props {
  navigation: ReleaseEscrowScreenNavigationProp;
  route: ReleaseEscrowScreenRouteProp;
}

export default function ReleaseEscrowScreen({ navigation, route }: Props) {
  const { escrowId } = route.params;
  const [escrow, setEscrow] = useState<EscrowResponse | null>(null);
  const [pin, setPin] = useState('');
  const [isLoading, setIsLoading] = useState(true);
  const [isReleasing, setIsReleasing] = useState(false);
  const [showConfirmation, setShowConfirmation] = useState(false);
  const [showSuccessModal, setShowSuccessModal] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const pinInputs = useRef<(TextInput | null)[]>([]);

  useEffect(() => {
    fetchEscrow();
  }, []);

  const fetchEscrow = async () => {
    try {
      const data = await escrowApiService.getEscrow(escrowId);
      setEscrow(data);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to load escrow');
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
    }
  };

  const handlePinChange = (index: number, value: string) => {
    if (value.length > 1) {
      value = value.slice(-1);
    }

    const newPin = pin.split('');
    newPin[index] = value;
    const updatedPin = newPin.join('');
    setPin(updatedPin);

    if (value && index < 3) {
      pinInputs.current[index + 1]?.focus();
    }
  };

  const handleKeyPress = (index: number, key: string) => {
    if (key === 'Backspace' && !pin[index] && index > 0) {
      pinInputs.current[index - 1]?.focus();
    }
  };

  const handleConfirm = () => {
    if (pin.length !== 4) {
      setErrorMessage('Please enter your 4-digit PIN');
      setShowErrorModal(true);
      return;
    }
    setShowConfirmation(true);
  };

  const handleReleaseEscrow = async () => {
    setShowConfirmation(false);
    Keyboard.dismiss();
    setIsReleasing(true);

    try {
      await escrowApiService.releaseEscrow({
        escrowId,
        pin,
      });

      setShowSuccessModal(true);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to release funds');
      setShowErrorModal(true);
      setPin('');
      pinInputs.current[0]?.focus();
    } finally {
      setIsReleasing(false);
    }
  };

  const handleGoHome = () => {
    setShowSuccessModal(false);
    // Use navigate to go back to Home (which is already in the stack)
    navigation.navigate('Home');
  };

  const handleViewDetails = () => {
    setShowSuccessModal(false);
    // Use replace to prevent going back to release screen, then navigate to detail
    navigation.replace('EscrowDetail', { escrowId });
  };

  if (isLoading) {
    return (
      <SafeAreaView style={styles.loadingContainer}>
        <ActivityIndicator size="large" color={enhancedColors.brand.primary} />
      </SafeAreaView>
    );
  }

  if (!escrow) return null;

  const amount = parseFloat(escrow.amount) || 0;
  const seller = escrow.seller;
  const sellerName = seller ? `${seller.firstName} ${seller.lastName}` : 'Seller';
  const sellerInitials = seller
    ? `${seller.firstName?.charAt(0)}${seller.lastName?.charAt(0)}`
    : 'S';

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      {/* Header */}
      <View style={[styles.header, enhancedShadows.sm]}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <Feather name="arrow-left" size={24} color="#111827" />
        </TouchableOpacity>
        <Text style={styles.headerTitle}>Release Funds</Text>
        <View style={{ width: 40 }} />
      </View>

      <KeyboardAvoidingView
        style={{ flex: 1 }}
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        keyboardVerticalOffset={Platform.OS === 'ios' ? 0 : 20}
      >
        <ScrollView 
          showsVerticalScrollIndicator={false}
          contentContainerStyle={styles.scrollContent}
          keyboardShouldPersistTaps="handled"
        >
        {/* Hero Section */}
        <LinearGradient
          colors={['#10B981', '#059669']}
          start={{ x: 0, y: 0 }}
          end={{ x: 1, y: 1 }}
          style={[styles.hero, enhancedShadows.lg]}
        >
          <View style={styles.heroIconContainer}>
            <Feather name="unlock" size={48} color="#FFFFFF" />
          </View>
          <Text style={styles.heroTitle}>Release Payment</Text>
          <Text style={styles.heroSubtitle}>
            Confirm that you've received the item
          </Text>
        </LinearGradient>

        {/* Seller Info */}
        <View style={[styles.card, enhancedShadows.sm]}>
          <Text style={styles.cardTitle}>Payment Recipient</Text>
          <View style={styles.sellerInfo}>
            <Avatar
              size="lg"
              initials={sellerInitials}
              backgroundColor={enhancedColors.brand.primary}
            />
            <View style={styles.sellerText}>
              <Text style={styles.sellerName}>{sellerName}</Text>
              <Text style={styles.sellerLabel}>Seller</Text>
            </View>
          </View>
        </View>

        {/* Amount Card */}
        <View style={[styles.card, enhancedShadows.sm]}>
          <Text style={styles.cardTitle}>Amount to Release</Text>
          <Text style={styles.amountValue}>GH₵ {amount.toFixed(2)}</Text>
          <Text style={styles.amountHint}>
            This amount will be transferred to the seller's mobile money account
          </Text>
        </View>

        {/* PIN Entry */}
        <View style={[styles.card, enhancedShadows.sm]}>
          <Text style={styles.cardTitle}>Enter Your PIN</Text>
          <Text style={styles.pinHint}>
            Confirm this action with your 4-digit PIN
          </Text>

          <View style={styles.pinContainer}>
            {[0, 1, 2, 3].map((index) => (
              <TextInput
                key={index}
                ref={(ref) => (pinInputs.current[index] = ref)}
                style={[
                  styles.pinInput,
                  pin[index] && styles.pinInputFilled,
                ]}
                maxLength={1}
                keyboardType="number-pad"
                secureTextEntry
                value={pin[index] || ''}
                onChangeText={(value) => handlePinChange(index, value)}
                onKeyPress={({ nativeEvent }) => handleKeyPress(index, nativeEvent.key)}
                autoFocus={index === 0}
              />
            ))}
          </View>
        </View>

        {/* Warning Note */}
        <View style={styles.warningNote}>
          <Feather name="alert-circle" size={16} color="#F59E0B" />
          <Text style={styles.warningText}>
            Only release funds if you've received the item and are satisfied with the
            condition. This action cannot be undone.
          </Text>
        </View>

        {/* Bottom Spacing */}
        <View style={{ height: 100 }} />
      </ScrollView>

      {/* Action Button */}
      <View style={[styles.actionBar, enhancedShadows.lg]}>
        <AnimatedButton
          title={isReleasing ? 'Releasing...' : 'Release Funds'}
          icon="check-circle"
          onPress={handleConfirm}
          variant="primary"
          size="lg"
          fullWidth
          loading={isReleasing}
          disabled={pin.length !== 4 || isReleasing}
        />
      </View>
      </KeyboardAvoidingView>

      {/* Confirmation Modal */}
      <PremiumModal
        visible={showConfirmation}
        type="confirmation"
        title="Release Funds?"
        message={`You're about to release GH₵ ${amount.toFixed(
          2
        )} to ${sellerName}. This action cannot be undone.`}
        primaryButtonText="Yes, Release"
        secondaryButtonText="Cancel"
        onPrimaryPress={handleReleaseEscrow}
        onSecondaryPress={() => setShowConfirmation(false)}
        onClose={() => setShowConfirmation(false)}
      />

      {/* Success Modal - FIXED: View Details as primary, Go Home as secondary */}
      <PremiumModal
        visible={showSuccessModal}
        type="success"
        title="Funds Released!"
        message={`Payment of GH₵ ${amount.toFixed(2)} has been sent to ${sellerName} successfully. Transaction completed!`}
        primaryButtonText="View Details"
        secondaryButtonText="Go to Home"
        onPrimaryPress={handleViewDetails}
        onSecondaryPress={handleGoHome}
        onClose={handleGoHome}
        showCloseButton={false}
      />

      {/* Error Modal */}
      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="Release Failed"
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
    backgroundColor: '#F9FAFB',
  },
  loadingContainer: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: '#F9FAFB',
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: enhancedSpacing.lg,
    paddingVertical: enhancedSpacing.md,
    backgroundColor: '#FFFFFF',
    borderBottomWidth: 1,
    borderBottomColor: '#F3F4F6',
  },
  backButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: '#F3F4F6',
  },
  headerTitle: {
    fontSize: enhancedTypography.fontSize.lg,
    fontWeight: enhancedTypography.weight.bold,
    color: '#111827',
  },
  scrollContent: {
    flexGrow: 1,
    paddingBottom: enhancedSpacing.xl,
  },
  hero: {
    marginHorizontal: enhancedSpacing.xl,
    marginTop: enhancedSpacing.xl,
    marginBottom: enhancedSpacing.lg,
    borderRadius: enhancedBorderRadius['2xl'],
    padding: enhancedSpacing['2xl'],
    alignItems: 'center',
  },
  heroIconContainer: {
    width: 96,
    height: 96,
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: 'rgba(255, 255, 255, 0.2)',
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: enhancedSpacing.md,
  },
  heroTitle: {
    fontSize: enhancedTypography.fontSize['2xl'],
    fontWeight: enhancedTypography.weight.bold,
    color: '#FFFFFF',
    marginBottom: enhancedSpacing.xs,
  },
  heroSubtitle: {
    fontSize: enhancedTypography.fontSize.base,
    color: 'rgba(255, 255, 255, 0.9)',
    textAlign: 'center',
  },
  card: {
    backgroundColor: '#FFFFFF',
    marginHorizontal: enhancedSpacing.xl,
    marginBottom: enhancedSpacing.lg,
    borderRadius: enhancedBorderRadius.lg,
    padding: enhancedSpacing.xl,
    borderWidth: 1,
    borderColor: '#F3F4F6',
  },
  cardTitle: {
    fontSize: enhancedTypography.fontSize.sm,
    fontWeight: enhancedTypography.weight.semibold,
    color: '#6B7280',
    textTransform: 'uppercase',
    letterSpacing: 0.5,
    marginBottom: enhancedSpacing.md,
  },
  sellerInfo: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  sellerText: {
    marginLeft: enhancedSpacing.md,
  },
  sellerName: {
    fontSize: enhancedTypography.fontSize.lg,
    fontWeight: enhancedTypography.weight.semibold,
    color: '#111827',
    marginBottom: 2,
  },
  sellerLabel: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
  },
  amountValue: {
    fontSize: enhancedTypography.fontSize['4xl'],
    fontWeight: enhancedTypography.weight.bold,
    color: '#10B981',
    marginBottom: enhancedSpacing.sm,
  },
  amountHint: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    lineHeight: 20,
  },
  pinHint: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    marginBottom: enhancedSpacing.lg,
  },
  pinContainer: {
    flexDirection: 'row',
    justifyContent: 'center',
    gap: enhancedSpacing.md,
  },
  pinInput: {
    width: 56,
    height: 64,
    borderWidth: 2,
    borderColor: '#E5E7EB',
    borderRadius: enhancedBorderRadius.md,
    fontSize: enhancedTypography.fontSize['2xl'],
    fontWeight: enhancedTypography.weight.bold,
    textAlign: 'center',
    backgroundColor: '#F9FAFB',
  },
  pinInputFilled: {
    borderColor: enhancedColors.brand.primary,
    backgroundColor: '#FFFFFF',
  },
  warningNote: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    backgroundColor: '#FEF3C7',
    marginHorizontal: enhancedSpacing.xl,
    borderRadius: enhancedBorderRadius.md,
    padding: enhancedSpacing.md,
    marginBottom: enhancedSpacing.xl,
  },
  warningText: {
    flex: 1,
    fontSize: enhancedTypography.fontSize.sm,
    color: '#92400E',
    marginLeft: enhancedSpacing.sm,
    lineHeight: 18,
  },
  actionBar: {
    position: 'absolute',
    bottom: 0,
    left: 0,
    right: 0,
    backgroundColor: '#FFFFFF',
    padding: enhancedSpacing.xl,
    borderTopWidth: 1,
    borderTopColor: '#F3F4F6',
  },
});