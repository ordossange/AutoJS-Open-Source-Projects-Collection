// apps/mobile/src/screens/main/EscrowDetailScreen.tsx
// COMPLETE REDESIGN: Premium escrow detail screen using new design system
// Fixed header with status bar, timeline, modern cards, Phosphor icons

import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  ScrollView,
  TouchableOpacity,
  ActivityIndicator,
  StyleSheet,
  Linking,
  Alert,
  Share,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp, useFocusEffect } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import {
  ArrowLeft,
  User,
  Package,
  Calendar,
  Clock,
  Shield,
  Truck,
  CheckCircle,
  AlertCircle,
  XCircle,
  ChatCircleDots,
  PhoneCall,
  Copy,
  ShareNetwork,
  Warning,
} from 'phosphor-react-native';
import { LinearGradient } from 'expo-linear-gradient';
import { MainStackParamList } from '../../navigation/types';
import escrowApiService, { EscrowResponse } from '../../services/api/escrow';
import { useAuthStore } from '../../store/authStore';
import socketService from '../../services/socketService';
import { chatApi } from '../../services/api/chat';
import Avatar from '../../components/atoms/Avatar';
import PINEntryModal from '../../components/modals/PINEntryModal';
import StatusBadge from '../../components/atoms/StatusBadge';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import BottomSheetModal, { BottomSheetAction } from '../../components/modals/BottomSheetModal';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type EscrowDetailScreenNavigationProp = NativeStackNavigationProp<
  MainStackParamList,
  'EscrowDetail'
>;
type EscrowDetailScreenRouteProp = RouteProp<MainStackParamList, 'EscrowDetail'>;

const STATUS_CONFIG: Record<
  string,
  {
    gradient: string[];
    statusColor: string;
    Icon: any;
  }
> = {
  PENDING: { gradient: ['#7DD3FC', '#3B82F6'], statusColor: '#0EA5E9', Icon: Clock },
  FUNDED: { gradient: ['#1F4E79', '#0D1B2A'], statusColor: colors.primary.royalBlue, Icon: Shield },
  GOODS_SHIPPED: { gradient: ['#1F4E79', '#0D1B2A'], statusColor: colors.primary.royalBlue, Icon: Truck },
  GOODS_DELIVERED: { gradient: ['#1F4E79', '#0D1B2A'], statusColor: colors.primary.royalBlue, Icon: Package },
  COMPLETED: { gradient: ['#86EFAC', '#22C55E'], statusColor: colors.success.green, Icon: CheckCircle },
  DISPUTED: { gradient: ['#FCA5A5', '#EF4444'], statusColor: colors.error.red, Icon: AlertCircle },
  CANCELLED: { gradient: ['#D1D5DB', '#9CA3AF'], statusColor: colors.text.muted, Icon: XCircle },
};

export default function EscrowDetailScreen() {
  const navigation = useNavigation<EscrowDetailScreenNavigationProp>();
  const route = useRoute<EscrowDetailScreenRouteProp>();
  const { escrowId } = route.params;

  const { user } = useAuthStore();

  const [escrow, setEscrow] = useState<EscrowResponse | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [isActionLoading, setIsActionLoading] = useState(false);
  const [showActions, setShowActions] = useState(false);
  const [showSuccessModal, setShowSuccessModal] = useState(false);
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');
  const [successMessage, setSuccessMessage] = useState('');
  // CRITICAL FIX: Timer state
  const [timeRemaining, setTimeRemaining] = useState<string>('');
  const [isExpiringSoon, setIsExpiringSoon] = useState(false);
  const [hasExpired, setHasExpired] = useState(false);

  // CRITICAL FIX: Optimistic update helper (MOVED UP)
  const updateEscrowOptimistically = (newStatus: string, updates?: Partial<EscrowResponse>) => {
    if (!escrow) return;
    
    setEscrow({
      ...escrow,
      status: newStatus as any,
      ...updates,
    });
  };

  // CRITICAL FIX: Background refresh (MOVED UP)
  const refreshEscrowInBackground = async () => {
    try {
      const data = await escrowApiService.getEscrow(escrowId);
      setEscrow(data);
    } catch (error) {
      console.error('Background refresh failed:', error);
    }
  };

  // CRITICAL FIX: Load escrow function
  const loadEscrow = async () => {
    try {
      const data = await escrowApiService.getEscrow(escrowId);
      setEscrow(data);
      setIsLoading(false);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to load escrow');
      setIsLoading(false);
    }
  };

  useEffect(() => {
    loadEscrow();

    const handler = (updatedEscrow: EscrowResponse) => {
      if (updatedEscrow.id === escrowId) {
        setEscrow(updatedEscrow);
      }
    };

    socketService.onEscrowUpdate(handler);

    return () => {
      socketService.offEscrowUpdate(handler);
    };
  }, [escrowId]);

  useFocusEffect(
    React.useCallback(() => {
      loadEscrow();
    }, [escrowId])
  );

  // CRITICAL FIX: Timer countdown effect
  useEffect(() => {
    if (!escrow) return;
    
    const deadline = escrow.status === 'PENDING' 
      ? escrow.expiresAt 
      : escrow.status === 'FUNDED'
      ? escrow.shipmentDeadline
      : null;
    
    if (!deadline) {
      setTimeRemaining('');
      setIsExpiringSoon(false);
      setHasExpired(false);
      return;
    }
    
    const updateTimer = () => {
      const now = new Date();
      const deadlineDate = new Date(deadline);
      const diff = deadlineDate.getTime() - now.getTime();
      
      if (diff <= 0) {
        setTimeRemaining('Expired');
        setHasExpired(true);
        setIsExpiringSoon(false);
        // Don't return - let polling happen below
      }
      
      const totalSeconds = Math.floor(diff / 1000);
      const hours = Math.floor(totalSeconds / 3600);
      const minutes = Math.floor((totalSeconds % 3600) / 60);
      const seconds = totalSeconds % 60;
      
      // Warning thresholds (in minutes)
      const totalMinutes = Math.floor(totalSeconds / 60);
      const warningThreshold = escrow.status === 'PENDING' ? 2 : 5;
      setIsExpiringSoon(totalMinutes <= warningThreshold);
      setHasExpired(false);
      
      // Format time display
      if (hours > 0) {
        setTimeRemaining(`${hours}h ${minutes}m ${seconds}s`);
      } else if (minutes > 0) {
        setTimeRemaining(`${minutes}m ${seconds}s`);
      } else {
        setTimeRemaining(`${seconds}s`);
      }
    };
    
    updateTimer(); // Initial update
    const timer = setInterval(updateTimer, 1000); // Update every second
    
    return () => clearInterval(timer);
  }, [escrow?.expiresAt, escrow?.shipmentDeadline, escrow?.status]);

  // CRITICAL FIX: Poll for status changes when expired
  useEffect(() => {
    if (!hasExpired) return;
    if (!escrow) return;
    if (escrow.status === 'CANCELLED') return; // Stop polling when cancelled
    
    // Poll every 2 seconds until status changes
    const pollInterval = setInterval(async () => {
      try {
        const data = await escrowApiService.getEscrow(escrowId);
        setEscrow(data);
        
        // Stop polling if status changed
        if (data.status === 'CANCELLED') {
          clearInterval(pollInterval);
          
          // Show notification
          setSuccessMessage('Escrow has been automatically cancelled');
          setShowSuccessModal(true);
        }
      } catch (error) {
        if (__DEV__) {
          console.error('Poll failed:', error);
        }
      }
    }, 2000); // Poll every 2 seconds
    
    // Stop polling after 30 seconds (failsafe)
    const timeout = setTimeout(() => {
      clearInterval(pollInterval);
    }, 30000);
    
    return () => {
      clearInterval(pollInterval);
      clearTimeout(timeout);
    };
  }, [hasExpired, escrow?.status, escrowId]);

  const forceRefreshEscrow = async () => {
    console.log('Force refreshing escrow data...');
    try {
      // Add timestamp to force cache bypass
      const data = await escrowApiService.getEscrow(escrowId);
      setEscrow(data);
      console.log('Escrow refreshed:', {
        id: data.id,
        status: data.status,
        fundedAt: data.fundedAt,
      });
    } catch (error: any) {
      console.error('Failed to refresh escrow:', error);
    }
  };

  const handleOpenChat = async () => {
    if (!escrow) return;

    try {
      setShowActions(false);
      
      // If chatId exists, navigate directly
      if (escrow.chatId) {
        console.log('Navigating to existing chat:', escrow.chatId);
        navigation.navigate('ChatDetail', { chatId: escrow.chatId });
        return;
      }

      // If no chatId, try to get or create chat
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
      setShowErrorModal(true);
    }
  };

  const handleShareReceipt = async () => {
    if (!escrow) return;

    try {
      const shareMessage = `
🧾 Escrow Transaction Receipt

Transaction ID: ${escrow.reference}
Status: ${escrow.status.replace(/_/g, ' ')}
Amount: ${formatCurrency(parseFloat(escrow.amount))}

Partner: ${counterparty?.firstName} ${counterparty?.lastName}
Role: ${isBuyer ? 'Buyer' : 'Seller'}

Item: ${escrow.itemDescription}
${escrow.requireDelivery ? 'Delivery: Required' : 'Delivery: Not Required'}

Created: ${formatDate(escrow.createdAt)}
${escrow.completedAt ? `Completed: ${formatDate(escrow.completedAt)}` : ''}

---
Secured by Kora Escrow
      `.trim();

      const result = await Share.share({
        message: shareMessage,
        title: 'Escrow Receipt',
      });

      if (result.action === Share.sharedAction) {
        if (result.activityType) {
          console.log('Shared with activity type:', result.activityType);
        } else {
          console.log('Receipt shared successfully');
        }
      } else if (result.action === Share.dismissedAction) {
        console.log('Share dismissed');
      }
    } catch (error: any) {
      console.error('Error sharing receipt:', error);
      Alert.alert('Error', 'Failed to share receipt. Please try again.');
    }
  };

  
  const handleFundEscrow = async () => {
    if (!escrow) return;

    // ✅ CRITICAL FIX: Validate user is the buyer
    if (escrow.sellerId === user?.id) {
      setErrorMessage('Only the buyer can fund this escrow');
      setShowErrorModal(true);
      return;
    }

    // ✅ CRITICAL FIX: Validate escrow status
    if (escrow.status !== 'PENDING') {
      setErrorMessage('This escrow has already been funded or is no longer pending');
      setShowErrorModal(true);
      return;
    }

    Alert.alert(
      'Fund Escrow',
      'You will be redirected to fund this escrow',
      [
        { text: 'Cancel', style: 'cancel' },
        {
          text: 'Continue',
          onPress: () => {
            navigation.navigate('FundEscrow', { escrowId: escrow.id });
          },
        },
      ]
    );
  };

  // 1. ADD VALIDATION TO handleMarkAsShipped
  const handleMarkAsShipped = async () => {
    if (!escrow) return;

    // ✅ CRITICAL FIX: Validate user is the seller
    if (escrow.buyerId === user?.id) {
      setErrorMessage('Only the seller can mark items as shipped');
      setShowErrorModal(true);
      return;
    }

    // ✅ CRITICAL FIX: Validate escrow status
    if (escrow.status !== 'FUNDED') {
      setErrorMessage('Escrow must be funded before marking as shipped');
      setShowErrorModal(true);
      return;
    }

    Alert.alert(
      'Confirm Shipment',
      'Have you shipped the goods to the buyer?',
      [
        { text: 'Cancel', style: 'cancel' },
        {
          text: 'Yes, Shipped',
          onPress: async () => {
            setIsActionLoading(true);
            
            // CRITICAL FIX: Optimistic update - instant UI response
            updateEscrowOptimistically('GOODS_SHIPPED');
            
            try {
              await escrowApiService.markAsShipped(escrow.id);
              setSuccessMessage('Goods marked as shipped successfully!');
              setShowSuccessModal(true);
              
              // CRITICAL FIX: Background refresh (no loading spinner)
              refreshEscrowInBackground();
            } catch (error: any) {
              // Revert optimistic update on error
              setEscrow(escrow);
              setErrorMessage(error.message || 'Failed to mark as shipped');
              setShowErrorModal(true);
            } finally {
              setIsActionLoading(false);
            }
          },
        },
      ]
    );
  };

  // 2. ADD VALIDATION TO handleMarkAsDelivered
  const handleMarkAsDelivered = async () => {
    if (!escrow) return;

    // ✅ CRITICAL FIX: Validate user is the buyer
    if (escrow.sellerId === user?.id) {
      setErrorMessage('Only the buyer can confirm delivery');
      setShowErrorModal(true);
      return;
    }

    // ✅ CRITICAL FIX: Validate escrow status
    if (escrow.status !== 'GOODS_SHIPPED') {
      setErrorMessage('Goods must be shipped before confirming delivery');
      setShowErrorModal(true);
      return;
    }

    Alert.alert(
      'Confirm Delivery',
      'Have you received the goods from the seller?',
      [
        { text: 'Cancel', style: 'cancel' },
        {
          text: 'Yes, Received',
          onPress: async () => {
            setIsActionLoading(true);
            
            // CRITICAL FIX: Optimistic update - instant UI response
            updateEscrowOptimistically('GOODS_DELIVERED');
            
            try {
              await escrowApiService.markAsDelivered(escrow.id);
              setSuccessMessage('Goods marked as delivered successfully!');
              setShowSuccessModal(true);
              
              // CRITICAL FIX: Background refresh (no loading spinner)
              refreshEscrowInBackground();
            } catch (error: any) {
              // Revert optimistic update on error
              setEscrow(escrow);
              setErrorMessage(error.message || 'Failed to mark as delivered');
              setShowErrorModal(true);
            } finally {
              setIsActionLoading(false);
            }
          },
        },
      ]
    );
  };


  // 1. Add new state at the top of component (AFTER)
  const [showPinModal, setShowPinModal] = useState(false);

  // 2. Update handleReleaseEscrow function (AFTER)
  const handleReleaseEscrow = async () => {
    if (!escrow) return;

    // Validation checks...
    if (escrow.sellerId === user?.id) {
      setErrorMessage('Only the buyer can release funds');
      setShowErrorModal(true);
      return;
    }

    if (escrow.status !== 'GOODS_DELIVERED') {
      setErrorMessage('Goods must be delivered before releasing funds');
      setShowErrorModal(true);
      return;
    }

    // ✅ SOLUTION: Show custom PIN modal instead of Alert.prompt
    setShowPinModal(true);
  };

  // 3. Add handler for PIN submission (AFTER)
  const handlePinSubmit = async (pin: string) => {
    if (!escrow) return;

    setIsActionLoading(true);
    
    // CRITICAL FIX: Optimistic update - instant UI response
    updateEscrowOptimistically('COMPLETED');
    setShowPinModal(false);
    
    try {
      await escrowApiService.releaseEscrow({ escrowId: escrow.id, pin });
      setSuccessMessage('Funds released successfully!');
      setShowSuccessModal(true);
      
      // CRITICAL FIX: Background refresh (no loading spinner)
      refreshEscrowInBackground();
    } catch (error: any) {
      // Revert optimistic update on error
      setEscrow(escrow);
      setErrorMessage(error.message || 'Failed to release funds');
      setShowErrorModal(true);
    } finally {
      setIsActionLoading(false);
    }
  };

  const formatCurrency = (amount: number) => {
    return new Intl.NumberFormat('en-GH', {
      style: 'currency',
      currency: 'GHS',
    }).format(amount);
  };

  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleDateString('en-GB', {
      day: 'numeric',
      month: 'long',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    });
  };

  // CRITICAL FIX: Render timer banner
  const renderTimerBanner = () => {
    if (!escrow || !timeRemaining) return null;
    
    const isPending = escrow.status === 'PENDING';
    const isFunded = escrow.status === 'FUNDED';
    
    if (!isPending && !isFunded) return null;
    
    const getTimerColor = () => {
      if (hasExpired) return colors.error.red;
      if (isExpiringSoon) return colors.warning.yellow;
      return colors.primary.royalBlue;
    };
    
    const TimerIcon = hasExpired 
      ? XCircle 
      : isExpiringSoon 
      ? Warning 
      : isPending 
      ? Clock 
      : Truck;
    
    const getTimerText = () => {
      if (hasExpired) {
        return isPending 
          ? 'Escrow expired - will be auto-cancelled'
          : 'Shipment deadline passed - auto-refund in progress';
      }
      
      if (isPending) {
        return isExpiringSoon 
          ? `Fund within: ${timeRemaining} or escrow will be cancelled`
          : `Fund within: ${timeRemaining}`;
      }
      
      return isExpiringSoon
        ? `Seller must ship within: ${timeRemaining} or auto-refund`
        : `Seller must ship within: ${timeRemaining}`;
    };
    
    return (
      <View style={[styles.timerBanner, { 
        backgroundColor: hasExpired ? '#FEE2E2' : isExpiringSoon ? '#FEF3C7' : '#DBEAFE',
        borderLeftWidth: 4,
        borderLeftColor: getTimerColor(),
      }]}>
        <TimerIcon size={20} color={getTimerColor()} weight="bold" />
        <Text style={[styles.timerText, { color: getTimerColor() }]}>
          {getTimerText()}
        </Text>
      </View>
    );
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

  const config = STATUS_CONFIG[escrow.status] || STATUS_CONFIG.PENDING;
  const Icon = config.Icon;

  // ✅ CRITICAL FIX: Handle payment request role logic
  // For payment requests, the API structure is inverted:
  // - Creator (who made the request) is stored as buyerId but is conceptually the seller
  // - Recipient (who needs to pay) is stored as sellerId but is conceptually the buyer
  const isPaymentRequest = escrow.itemCategory === 'Payment Request';

  let isBuyer: boolean;
  let counterparty: any;

  if (isPaymentRequest) {
    // For payment requests: invert the logic
    // If current user is the sellerId in API, they're actually the buyer (payer)
    // If current user is the buyerId in API, they're actually the seller (requester)
    isBuyer = escrow.sellerId === user?.id;
    counterparty = isBuyer ? escrow.buyer : escrow.seller;
    
    console.log('Payment Request - Role Logic:', {
      currentUserId: user?.id,
      apiBuyerId: escrow.buyerId,
      apiSellerId: escrow.sellerId,
      actualRole: isBuyer ? 'Buyer (Payer)' : 'Seller (Requester)',
      counterpartyRole: isBuyer ? 'Seller (Requester)' : 'Buyer (Payer)'
    });
  } else {
    // For normal escrows: use standard logic
    isBuyer = escrow.buyerId === user?.id;
    counterparty = isBuyer ? escrow.seller : escrow.buyer;
    
    console.log('Normal Escrow - Role Logic:', {
      currentUserId: user?.id,
      buyerId: escrow.buyerId,
      sellerId: escrow.sellerId,
      role: isBuyer ? 'Buyer' : 'Seller'
    });
  }

  // 5. IMPROVED WAITING MESSAGES WITH MORE CONTEXT
  const getActionButton = (): {
    show?: boolean;
    isCompleted?: boolean;
    showHomeButton?: boolean;
    waitingMessage?: string;
    title?: string;
    onPress?: () => void;
  } => {
    if (!escrow) {
      return { show: false, showHomeButton: true };
    }

    // Completed state
    if (escrow.status === 'COMPLETED') {
      return {
        show: true,
        isCompleted: true,
        showHomeButton: false,
      };
    }

    // Disputed or Cancelled states
    if (escrow.status === 'DISPUTED' || escrow.status === 'CANCELLED') {
      return {
        show: false,
        showHomeButton: true,
        waitingMessage: escrow.status === 'DISPUTED' 
          ? 'This transaction is under dispute review' 
          : 'This transaction has been cancelled',
      };
    }

    // Buyer - PENDING state
    if (isBuyer && escrow.status === 'PENDING') {
      return {
        title: 'Fund Escrow',
        onPress: handleFundEscrow,
        show: true,
        showHomeButton: false,
      };
    }

    // Seller - PENDING state
    if (!isBuyer && escrow.status === 'PENDING') {
      return {
        show: false,
        showHomeButton: true,
        waitingMessage: `Waiting for ${counterparty?.firstName || 'buyer'} to fund escrow`,
      };
    }

    // Seller - FUNDED state
    if (!isBuyer && escrow.status === 'FUNDED') {
      return {
        title: 'Mark as Shipped',
        onPress: handleMarkAsShipped,
        show: true,
        showHomeButton: false,
      };
    }

    // Buyer - FUNDED state
    if (isBuyer && escrow.status === 'FUNDED') {
      return {
        show: false,
        showHomeButton: true,
        waitingMessage: `Waiting for ${counterparty?.firstName || 'seller'} to ship goods`,
      };
    }

    // Buyer - GOODS_SHIPPED state
    if (isBuyer && escrow.status === 'GOODS_SHIPPED') {
      return {
        title: 'Confirm Delivery',
        onPress: handleMarkAsDelivered,
        show: true,
        showHomeButton: false,
      };
    }

    // Seller - GOODS_SHIPPED state
    if (!isBuyer && escrow.status === 'GOODS_SHIPPED') {
      return {
        show: false,
        showHomeButton: true,
        waitingMessage: `Waiting for ${counterparty?.firstName || 'buyer'} to confirm delivery`,
      };
    }

    // Buyer - GOODS_DELIVERED state
    if (isBuyer && escrow.status === 'GOODS_DELIVERED') {
      return {
        title: 'Release Funds',
        onPress: handleReleaseEscrow,
        show: true,
        showHomeButton: false,
      };
    }

    // Seller - GOODS_DELIVERED state
    if (!isBuyer && escrow.status === 'GOODS_DELIVERED') {
      return {
        show: false,
        showHomeButton: true,
        waitingMessage: `Waiting for ${counterparty?.firstName || 'buyer'} to release funds`,
      };
    }

    return { 
      show: false,
      showHomeButton: true,
    };
  };

  const actionButton = getActionButton();
  
  console.log('Action button state:', {
    show: actionButton.show,
    isCompleted: actionButton.isCompleted,
    showHomeButton: actionButton.showHomeButton,
    hasTitle: !!actionButton.title,
    hasOnPress: !!actionButton.onPress,
    waitingMessage: actionButton.waitingMessage,
  });

  const actions: BottomSheetAction[] = [
    {
      id: 'chat',
      label: 'Message Partner',
      icon: ChatCircleDots,
      onPress: handleOpenChat,
    },
    {
      id: 'call',
      label: 'Call Partner',
      icon: PhoneCall,
      onPress: () => {
        setShowActions(false);
        if (counterparty?.phone) {
          Linking.openURL(`tel:${counterparty.phone}`);
        } else {
          setErrorMessage('Partner phone number not available');
          setShowErrorModal(true);
        }
      },
    },
    {
      id: 'share',
      label: 'Share Escrow Link',
      icon: ShareNetwork,
      onPress: () => {
        setShowActions(false);
        console.log('Share');
      },
    },
    ...(escrow.status === 'DISPUTED'
      ? [
          {
            id: 'dispute',
            label: 'View Dispute Details',
            icon: AlertCircle,
            destructive: true,
            onPress: () => {
              setShowActions(false);
              console.log('Dispute');
            },
          },
        ]
      : []),
  ];<View style={styles.header}></View>

  return (
    <SafeAreaView style={styles.container} edges={['top', 'bottom']}>
      {/* Fixed Status Header */}
      <LinearGradient colors={config.gradient} style={styles.headerGradient}>
        <View style={styles.header}>
          <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
            <ArrowLeft size={24} color={colors.neutral.white} weight="light" />
          </TouchableOpacity>
          <Text style={styles.headerTitle}>Escrow Details</Text>
          <TouchableOpacity onPress={() => setShowActions(true)} style={styles.moreButton}>
            <Copy size={24} color={colors.neutral.white} weight="light" />
          </TouchableOpacity>
        </View>

        <View style={styles.statusSection}>
          <Icon size={48} color={colors.neutral.white} weight="regular" />
          <Text style={styles.statusLabel}>{escrow.status.replace(/_/g, ' ')}</Text>
          <Text style={styles.amount}>{formatCurrency(parseFloat(escrow.amount))}</Text>
          <View style={[styles.statusBadgeContainer, { backgroundColor: 'rgba(255, 255, 255, 0.25)' }]}>
            <Text style={styles.statusBadgeText}>{escrow.status.replace(/_/g, ' ')}</Text>
          </View>
        </View>
      </LinearGradient>

      <ScrollView 
        style={styles.content} 
        contentContainerStyle={styles.contentContainer}
        showsVerticalScrollIndicator={false}
      >

        {/* CRITICAL FIX: Timer banner */}
        {renderTimerBanner()}
        {/* Partner Card */}
        <View style={styles.sectionCard}>
          <Text style={styles.sectionTitle}>Transaction Partner</Text>
          <View style={styles.partnerRow}>
            <Avatar initials={`${counterparty?.firstName?.[0] || ''}${counterparty?.lastName?.[0] || ''}`} size={48} />
            <View style={styles.partnerInfo}>
              <Text style={styles.partnerName}>
                {counterparty?.firstName} {counterparty?.lastName}
              </Text>
              <Text style={styles.partnerRole}>{isBuyer ? 'Seller' : 'Buyer'}</Text>
            </View>
            <TouchableOpacity style={styles.chatButton} onPress={handleOpenChat}>
              <ChatCircleDots size={24} color={colors.primary.royalBlue} weight="regular" />
            </TouchableOpacity>
          </View>
        </View>

        {/* Item Details */}
        <View style={styles.sectionCard}>
          <Text style={styles.sectionTitle}>Item Description</Text>
          <Text style={styles.itemDescription}>{escrow.itemDescription}</Text>
          {escrow.requireDelivery && (
            <View style={styles.deliveryTag}>
              <Truck size={16} color={colors.primary.royalBlue} weight="light" />
              <Text style={styles.deliveryText}>Delivery Required</Text>
            </View>
          )}
        </View>

        {/* Timeline */}
        <View style={styles.sectionCard}>
          <Text style={styles.sectionTitle}>Transaction Timeline</Text>
          <View style={styles.timeline}>
            {[
              { label: 'Escrow Created', date: escrow.createdAt, completed: true },
              { label: 'Funds Deposited', date: escrow.fundedAt, completed: ['FUNDED', 'GOODS_SHIPPED', 'GOODS_DELIVERED', 'COMPLETED'].includes(escrow.status) },
              { label: 'Goods Shipped', date: escrow.shippedAt, completed: ['GOODS_SHIPPED', 'GOODS_DELIVERED', 'COMPLETED'].includes(escrow.status) },
              { label: 'Goods Delivered', date: escrow.deliveredAt, completed: ['GOODS_DELIVERED', 'COMPLETED'].includes(escrow.status) },
              { label: 'Funds Released', date: escrow.completedAt, completed: escrow.status === 'COMPLETED' },
            ].map((step, index) => (
              <View key={index} style={styles.timelineStep}>
                <View style={styles.timelineLeft}>
                  <View style={[styles.timelineDot, step.completed && styles.timelineDotCompleted]}>
                    {step.completed && <CheckCircle size={16} color={colors.neutral.white} weight="fill" />}
                  </View>
                  {index < 4 && <View style={[styles.timelineLine, step.completed && styles.timelineLineCompleted]} />}
                </View>
                <View style={styles.timelineContent}>
                  <Text style={[styles.timelineLabel, step.completed && styles.timelineLabelCompleted]}>
                    {step.label}
                  </Text>
                  {step.date && <Text style={styles.timelineDate}>{formatDate(step.date)}</Text>}
                </View>
              </View>
            ))}
          </View>
        </View>
      </ScrollView>

      {/* Action Buttons - ALWAYS RENDER */}
      <View style={styles.actionBar}>
        {actionButton.isCompleted ? (
          // Completed state - Share + Home
          <>
            <AnimatedButton
              title="Share Receipt"
              onPress={handleShareReceipt}
              variant="primary"
              size="lg"
              fullWidth
            />
            <AnimatedButton
              title="Go to Home"
              onPress={() => navigation.navigate('HomeTab')}
              variant="secondary"
              size="lg"
              fullWidth
              style={{ marginTop: spacing.md }}
            />
          </>
        ) : actionButton.show && actionButton.title && actionButton.onPress ? (
          // Action button state - Single action button
          <AnimatedButton
            title={actionButton.title}
            onPress={actionButton.onPress}
            variant="primary"
            size="lg"
            fullWidth
            loading={isActionLoading}
            disabled={isActionLoading}
          />
        ) : actionButton.showHomeButton ? (
          // Waiting state - Message + Home button
          <>
            {actionButton.waitingMessage && (
              <View style={styles.waitingContainer}>
                <Text style={styles.waitingText}>{actionButton.waitingMessage}</Text>
              </View>
            )}
            <AnimatedButton
              title="Go to Home"
              onPress={() => navigation.navigate('HomeTab')}
              variant="secondary"
              size="lg"
              fullWidth
            />
          </>
        ) : (
          // Fallback - Just home button
          <AnimatedButton
            title="Go to Home"
            onPress={() => navigation.navigate('HomeTab')}
            variant="secondary"
            size="lg"
            fullWidth
          />
        )}
      </View>

      <BottomSheetModal
        visible={showActions}
        title="Escrow Actions"
        actions={actions}
        onClose={() => setShowActions(false)}
      />

      <PremiumModal
        visible={showSuccessModal}
        type="success"
        title="Success"
        message={successMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowSuccessModal(false)}
      />

      <PremiumModal
        visible={showErrorModal}
        type="error"
        title="Error"
        message={errorMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowErrorModal(false)}
      />

      <PINEntryModal
        visible={showPinModal}
        title="Release Funds"
        message="Enter your 4-digit PIN to release funds to the seller"
        onClose={() => setShowPinModal(false)}
        onSubmit={handlePinSubmit}
        loading={isActionLoading}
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
    backgroundColor: 'rgba(255,255,255,0.2)',
    justifyContent: 'center',
    alignItems: 'center',
  },
  headerTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
  moreButton: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
    backgroundColor: 'rgba(255,255,255,0.2)',
    justifyContent: 'center',
    alignItems: 'center',
  },
  statusSection: {
    alignItems: 'center',
    paddingBottom: spacing.xl,
  },
  statusLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.neutral.white,
    opacity: 0.9,
    marginVertical: spacing.md,
  },
  amount: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.neutral.white,
    marginBottom: spacing.md,
  },
  statusBadgeContainer: {
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.sm,
    borderRadius: borderRadius.full,
    borderWidth: 1,
    borderColor: 'rgba(255, 255, 255, 0.4)',
  },
  statusBadgeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
    textTransform: 'uppercase',
  },
  content: {
    flex: 1,
    backgroundColor: colors.background.default,
    borderTopLeftRadius: borderRadius['2xl'],
    borderTopRightRadius: borderRadius['2xl'],
    marginTop: -borderRadius['2xl'],
  },
  contentContainer: {
    paddingTop: spacing.xl,
    paddingHorizontal: spacing.xl,
    paddingBottom: 140,
  },
  sectionCard: {
    backgroundColor: colors.neutral.grey,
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
  deliveryTag: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    paddingHorizontal: spacing.md,
    paddingVertical: spacing.sm,
    borderRadius: borderRadius.full,
    alignSelf: 'flex-start',
    marginTop: spacing.md,
    gap: spacing.xs,
  },
  deliveryText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.primary.royalBlue,
    fontWeight: typography.weight.medium,
  },
  timeline: {
    paddingLeft: spacing.md,
  },
  timelineStep: {
    flexDirection: 'row',
    marginBottom: spacing.lg,
  },
  timelineLeft: {
    alignItems: 'center',
    marginRight: spacing.lg,
  },
  timelineDot: {
    width: 36,
    height: 36,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.sm,
  },
  timelineDotCompleted: {
    backgroundColor: colors.accent.mintSage,
  },
  timelineLine: {
    width: 2,
    flex: 1,
    backgroundColor: colors.border.default,
    marginTop: spacing.sm,
  },
  timelineLineCompleted: {
    backgroundColor: colors.accent.mintSage,
  },
  timelineContent: {
    flex: 1,
  },
  timelineLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
  },
  timelineLabelCompleted: {
    color: colors.text.primary,
    fontWeight: typography.weight.semibold,
  },
  timelineDate: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
    marginTop: spacing.xs,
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

  timerBanner: {
    flexDirection: 'row',
    alignItems: 'center',
    padding: spacing.lg,
    marginHorizontal: spacing.xl,
    marginBottom: spacing.md,
    gap: spacing.md,
    borderRadius: borderRadius.lg,
    ...shadows.sm,
  },
  timerText: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    lineHeight: 20,
  },
});