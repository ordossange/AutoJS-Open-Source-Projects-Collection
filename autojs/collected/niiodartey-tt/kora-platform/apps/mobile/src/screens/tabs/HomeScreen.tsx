// apps/mobile/src/screens/tabs/HomeScreen.tsx
import React, { useState, useEffect, useRef } from 'react';
import {
  Animated,
  PanResponder,
} from 'react-native';
import {
  View,
  Text,
  ScrollView,
  TouchableOpacity,
  RefreshControl,
  ActivityIndicator,
  StyleSheet,
  Dimensions,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import {
  Bell,
  TrendUp,
  Wallet,
  WarningCircle,
  CheckCircle,
  XCircle,
  HourglassMedium,
  Handshake,
  ArrowRight,
  List,
} from 'phosphor-react-native';
import { useNavigation, useFocusEffect } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { MainStackParamList } from '../../navigation/types';
import dashboardApiService, { DashboardStats } from '../../services/api/dashboard';
import { useNotificationStore } from '../../store/notificationStore';
import { useAuthStore } from '../../store/authStore';
import Avatar from '../../components/atoms/Avatar';
import PremiumModal from '../../components/modals/PremiumModal';
import socketService from '../../services/socketService';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

const { width } = Dimensions.get('window');

type NavigationProp = NativeStackNavigationProp<MainStackParamList>;

// --- Utility Functions ---

const formatCurrency = (amount: number | null | undefined): string => {
  if (amount === null || amount === undefined) {
    amount = 0;
  }
  try {
    return new Intl.NumberFormat('en-GH', {
      style: 'currency',
      currency: 'GHS',
      minimumFractionDigits: 2,
    }).format(amount);
  } catch (e) {
    return `GH₵ ${amount.toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',')}`;
  }
};

// --- Component Implementations (V2 Architecture) ---

// 1. ATTENTION BAR (TOP – NON-NEGOTIABLE)
const AttentionBar = React.memo(({ stats, navigation }: { stats: DashboardStats | null, navigation: NativeStackNavigationProp<any> }) => {
  if (!stats) return null;

  const { pendingFunding, pendingRelease, disputedEscrows } = stats;

  let title = 'All escrows progressing normally';
  let color = colors.success.green;
  let icon: typeof CheckCircle = CheckCircle;
  let deeplink = 'TransactionsTab';

  if (disputedEscrows > 0) {
    title = `${disputedEscrows} dispute${disputedEscrows > 1 ? 's' : ''} requires review`;
    color = colors.error.red;
    icon = WarningCircle;
    deeplink = 'TransactionsTab'; 
  } else if (pendingFunding > 0 || pendingRelease > 0) {
    const actionsNeeded = pendingFunding + pendingRelease;
    title = `${actionsNeeded} escrow${actionsNeeded > 1 ? 's' : ''} awaiting your action`;
    color = colors.warning.yellow;
    icon = HourglassMedium;
    deeplink = 'TransactionsTab';
  }

  const handlePress = () => {
    if (color !== colors.success.green) {
      navigation.navigate(deeplink as any);
    }
  };

  return (
    <TouchableOpacity 
      style={[styles.attentionBar, { backgroundColor: color }]} 
      onPress={handlePress}
      activeOpacity={color === colors.success.green ? 1 : 0.7}
      disabled={color === colors.success.green}
    >
      <View style={styles.attentionContent}>
        <View style={styles.attentionIcon}>
          {/* FIX: Changed weight from 'bold' to 'fill' for 10% bolder appearance */}
          {React.createElement(icon, { size: 16, color: colors.neutral.white, weight: 'fill' })} 
        </View>
        <Text style={styles.attentionText}>{title}</Text>
        {/* FIX: Changed weight from 'bold' to 'fill' for 10% bolder appearance */}
        {color !== colors.success.green && <ArrowRight size={16} color={colors.neutral.white} weight="fill" />}
      </View>
    </TouchableOpacity>
  );
});

// 2. PRIMARY CONTROL CARD
const ControlCard = React.memo(({ stats }: { stats: DashboardStats | null }) => {
  // ✅ CORRECT: Use fundsUnderProtection for the amount
  const fundsUnderProtection = stats?.fundsUnderProtection || 0;
  
  // ✅ FIXED: Calculate active deals correctly
  // Active deals = FUNDED + GOODS_SHIPPED + GOODS_DELIVERED
  const activeDeals = (stats?.fundedEscrows || 0) + 
                      (stats?.goodsShippedEscrows || 0) + 
                      (stats?.goodsDeliveredEscrows || 0);
  
  const subtitleText = activeDeals > 0 
    ? `${activeDeals} active deal${activeDeals !== 1 ? 's' : ''}`
    : `0 active deals`;

  return (
    <View style={styles.controlCard}>
      <Text style={styles.controlCardTitle}>FUNDS UNDER PROTECTION</Text>
      <Text style={styles.controlCardValue}>{formatCurrency(fundsUnderProtection)}</Text>
      <Text style={styles.controlCardSubtitle}>
        {subtitleText}
      </Text>
    </View>
  );
});

// 3. DEAL FLOW STRIP (HORIZONTAL, SWIPEABLE)
const DealFlowStrip = React.memo(({ stats, navigation }: { stats: DashboardStats | null, navigation: NativeStackNavigationProp<any> }) => {
  const flowData = [
    // FIX: Changed weight from 'light' to 'regular' for 10% bolder appearance
    { label: 'Pending Confirmation', count: stats?.pendingFunding || 0, color: colors.warning.yellow, icon: HourglassMedium, filter: 'Pending' },
    { label: 'Awaiting Approval', count: stats?.pendingRelease || 0, color: colors.primary.skyBlue, icon: Handshake, filter: 'Release' },
    { label: 'Disputed', count: stats?.disputedEscrows || 0, color: colors.error.red, icon: XCircle, filter: 'Disputed' },
    { label: 'Completed', count: stats?.completedEscrows || 0, color: colors.success.green, icon: CheckCircle, filter: 'Completed' },
  ];

  return (
    <ScrollView 
      horizontal 
      showsHorizontalScrollIndicator={false}
      style={styles.dealStripContainer}
      contentContainerStyle={styles.dealStripContent}
    >
      {flowData.map((item, index) => (
        <TouchableOpacity 
          key={index}
          style={styles.dealStripCard}
          onPress={() => navigation.navigate('TransactionsTab', { screen: 'ActivityFeed', params: { statusFilter: item.filter } } as any)}
        >
          <View style={styles.dealIconBadge}>
            <View 
              style={[
                StyleSheet.absoluteFill, 
                { backgroundColor: item.color, opacity: 0.1, borderRadius: borderRadius.md }
              ]} 
            />
            {/* FIX: Set weight to 'regular' for all icons in the Deal Flow Strip */}
            {React.createElement(item.icon, { size: 24, color: item.color, weight: 'regular' })}
          </View>
          <Text style={styles.dealCount}>{item.count}</Text>
          <Text style={styles.dealLabel}>{item.label}</Text>
        </TouchableOpacity>
      ))}
    </ScrollView>
  );
});

// 4. ROLE SNAPSHOT (RISK-FIRST DESIGN)
const RoleSnapshot = React.memo(({ stats }: { stats: DashboardStats | null }) => {
  const sellerValue = formatCurrency(stats?.totalSaleValue);
  const buyerValue = formatCurrency(stats?.totalPurchaseValue);

  return (
    <View style={styles.roleSnapshotContainer}>
      <Text style={styles.roleSnapshotTitle}>YOUR ROLES TODAY</Text>
      <View style={styles.roleRow}>
        {/* FIX: Changed weight from 'light' to 'regular' for 10% bolder appearance */}
        <TrendUp size={24} color={colors.accent.mintSage} weight="regular" />
        <View style={styles.roleTextContent}>
          <Text style={styles.roleExposureLabel}>Seller exposure</Text>
          <Text style={styles.roleExposureValue}>{sellerValue}</Text>
        </View>
      </View>
      <View style={styles.roleSeparator} />
      <View style={styles.roleRow}>
        {/* FIX: Changed weight from 'light' to 'regular' for 10% bolder appearance */}
        <Wallet size={24} color={colors.primary.skyBlue} weight="regular" />
        <View style={styles.roleTextContent}>
          <Text style={styles.roleExposureLabel}>Buyer commitment</Text>
          <Text style={styles.roleExposureValue}>{buyerValue}</Text>
        </View>
      </View>
    </View>
  );
});

// 6. ACTIVITY FEED (MINIMAL)
const ActivityFeed = React.memo(({ recentActivity, navigation }: { 
  recentActivity: DashboardStats['recentActivity'] | undefined, 
  navigation: NativeStackNavigationProp<any> 
}) => {
  const { user } = useAuthStore();
  
  const activeTransactions = recentActivity?.filter(item => 
    item.status === 'PENDING' || 
    item.status === 'FUNDED' || 
    item.status === 'GOODS_SHIPPED' || 
    item.status === 'GOODS_DELIVERED'
  ).slice(0, 5);

  const getStatusInfo = (status: string) => {
    switch (status) {
      case 'PENDING':
        return { label: 'AWAITING FUNDING', color: colors.warning.yellow };
      case 'FUNDED':
        return { label: 'FUNDS LOCKED', color: colors.primary.royalBlue };
      case 'GOODS_SHIPPED':
        return { label: 'IN TRANSIT', color: colors.primary.skyBlue };
      case 'GOODS_DELIVERED':
        return { label: 'AWAITING RELEASE', color: colors.accent.mintSage };
      default:
        return { label: status, color: colors.text.muted };
    }
  };

  // ✅ CRITICAL FIX: Check if buyerId exists in item, fallback to generic messages
  const getNextAction = (item: any) => {
    // If we have buyerId, determine role-specific action
    if (item.buyerId && user?.id) {
      const isBuyer = item.buyerId === user.id;
      const status = item.status;

      switch (status) {
        case 'PENDING':
          return isBuyer ? 'Deposit funds' : 'Awaiting buyer deposit';
        case 'FUNDED':
          return isBuyer ? 'Waiting for shipment' : 'Mark as shipped';
        case 'GOODS_SHIPPED':
          return isBuyer ? 'Confirm delivery' : 'Awaiting delivery confirmation';
        case 'GOODS_DELIVERED':
          return isBuyer ? 'Release funds' : 'Awaiting funds release';
        default:
          return 'View details';
      }
    }

    // ✅ FALLBACK: Generic actions when buyerId is not available
    switch (item.status) {
      case 'PENDING':
        return 'Action required';
      case 'FUNDED':
        return 'In progress';
      case 'GOODS_SHIPPED':
        return 'In transit';
      case 'GOODS_DELIVERED':
        return 'Ready for completion';
      default:
        return 'View details';
    }
  };

  if (!activeTransactions || activeTransactions.length === 0) {
    return (
      <View style={styles.activityCard}>
        <Text style={styles.activityTitle}>ACTIVE TRANSACTIONS</Text>
        <Text style={styles.noActivityText}>No active transactions</Text>
      </View>
    );
  }

  return (
    <View style={styles.activityCard}>
      <Text style={styles.activityTitle}>ACTIVE TRANSACTIONS</Text>
      <ScrollView 
        style={styles.activityScrollView}
        showsVerticalScrollIndicator={false}
        nestedScrollEnabled={true}
      >
        {activeTransactions.map((item, index) => {
          const statusInfo = getStatusInfo(item.status);
          const nextAction = getNextAction(item);
          
          return (
            <TouchableOpacity 
              key={item.id} 
              style={[
                styles.activityItem, 
                index < activeTransactions.length - 1 && styles.activitySeparator
              ]} 
              onPress={() => navigation.navigate('EscrowDetail', { escrowId: item.id })}
            >
              <View style={styles.activityLeft}>
                <Text style={styles.activityDescription} numberOfLines={1}>
                  {item.description.toUpperCase()}
                </Text>
                <View style={styles.activityStatusRow}>
                  <View style={[styles.activityStatusDot, { backgroundColor: statusInfo.color }]} />
                  <Text style={[styles.activityStatusText, { color: statusInfo.color }]}>
                    {statusInfo.label}
                  </Text>
                </View>
                <Text style={styles.activityNextAction}>
                  {nextAction}
                </Text>
              </View>

              <View style={styles.activityRight}>
                <Text style={styles.activityAmount}>
                  GH₵ {parseFloat(item.amount).toFixed(2)}
                </Text>
              </View>
            </TouchableOpacity>
          );
        })}
      </ScrollView>
      
      {activeTransactions.length > 0 && (
        <TouchableOpacity 
          style={styles.viewMoreActivity} 
          onPress={() => navigation.navigate('TransactionsTab' as any)}
        >
          <Text style={styles.viewMoreText}>View all transactions</Text>
          <ArrowRight size={16} color={colors.primary.royalBlue} weight="regular" />
        </TouchableOpacity>
      )}
    </View>
  );
});


// --- Main Screen Component ---

export default function HomeScreen() {
  const navigation = useNavigation<NativeStackNavigationProp<any>>();
  const { user } = useAuthStore();
  const { getTotalUnread } = useNotificationStore();
  const [stats, setStats] = useState<DashboardStats | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [isRefreshing, setIsRefreshing] = useState(false);
  const [showWelcomeModal, setShowWelcomeModal] = useState(false);

  const totalUnread = getTotalUnread();
  const pollingInterval = useRef<NodeJS.Timeout | null>(null);

  useFocusEffect(
    React.useCallback(() => {
      fetchDashboardStats();

      // Start auto-refresh polling
      pollingInterval.current = setInterval(() => {
        fetchDashboardStats();
      }, 30000);

      return () => {
        // Clear polling on blur
        if (pollingInterval.current) {
          clearInterval(pollingInterval.current);
          pollingInterval.current = null;
        }
      };
    }, [])
  );

  useEffect(() => {
    // Socket listener for immediate refresh on escrow update
    const handleEscrowUpdate = (data: any) => {
      fetchDashboardStats();
    };

    socketService.onEscrowUpdate(handleEscrowUpdate);

    return () => {
      socketService.offEscrowUpdate(handleEscrowUpdate);
    };
  }, []);

  const fetchDashboardStats = async () => {
    try {
      const data = await dashboardApiService.getDashboardStats();
      setStats(data);
    } catch (error: any) {
      if (isLoading) {
        // setShowWelcomeModal(true);
      }
    } finally {
      setIsLoading(false);
      setIsRefreshing(false);
    }
  };

  const onRefresh = async () => {
    setIsRefreshing(true);
    await fetchDashboardStats();
  };

  // Determine user initials for avatar fallback. 
  const firstInitial = user?.firstName?.trim().toUpperCase().charAt(0) || '';
  const lastInitial = user?.lastName?.trim().toUpperCase().charAt(0) || '';
  
  const userInitials = (firstInitial + lastInitial) || 'U';


  return (
    <SafeAreaView style={styles.container} edges={['top']}>
        {/* 1. ATTENTION BAR (TOP – NON-NEGOTIABLE) */}
        <AttentionBar stats={stats} navigation={navigation} />

        {/* User/Notification area */}
        <View style={styles.userHeader}>
            <Avatar 
              source={{ uri: user?.avatar }} 
              size={56} 
              text={userInitials} 
            /> 
            <Text style={styles.userGreeting}>Welcome, {user?.firstName || 'User'}</Text>
            <TouchableOpacity 
              style={styles.notificationButton} 
              onPress={() => navigation.navigate('Notifications' as any)}
            >
              {/* FIX: Changed weight from 'light' to 'regular' for 10% bolder appearance */}
              <Bell size={24} color={colors.text.primary} weight="regular" />
              {totalUnread > 0 && (
                <View style={styles.notificationBadge}>
                  <Text style={styles.notificationCount}>{totalUnread}</Text>
                </View>
              )}
            </TouchableOpacity>
        </View>

        {isLoading && !isRefreshing ? (
            <View style={styles.loadingContainer}>
            <ActivityIndicator size="large" color={colors.primary.royalBlue} />
            </View>
        ) : (
            <ScrollView
            style={styles.scrollView}
            contentContainerStyle={styles.scrollContent}
            refreshControl={
                <RefreshControl refreshing={isRefreshing} onRefresh={onRefresh} tintColor={colors.primary.royalBlue} />
            }
            showsVerticalScrollIndicator={false}
            >
                {/* 2. PRIMARY CONTROL CARD */}
                <ControlCard stats={stats} />

                {/* 3. DEAL FLOW STRIP (HORIZONTAL, SWIPEABLE) */}
                <DealFlowStrip stats={stats} navigation={navigation} />

                {/* 4. ROLE SNAPSHOT (RADICALLY SIMPLIFIED) */}
                <RoleSnapshot stats={stats} />

                {/* 6. ACTIVITY FEED (MINIMAL, NOT A LIST) */}
                <ActivityFeed recentActivity={stats?.recentActivity} navigation={navigation} /> 

            </ScrollView>
        )}

      <PremiumModal
        visible={showWelcomeModal}
        type="success"
        title="Welcome to Kora"
        message="Your secure escrow journey begins here."
        primaryButtonText="Get Started"
        onPrimaryPress={() => setShowWelcomeModal(false)}
        onClose={() => setShowWelcomeModal(false)}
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
  },
  scrollView: {
    flex: 1,
  },
  scrollContent: {
    paddingHorizontal: spacing.xl,
    paddingBottom: spacing['4xl'],
    gap: spacing.xl, // Use gap for uniform spacing between sections
  },
  // --- 1. ATTENTION BAR STYLES ---
  attentionBar: {
    width: '100%',
    paddingVertical: spacing.sm,
    paddingHorizontal: spacing.xl,
    justifyContent: 'center',
  },
  attentionContent: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.sm,
  },
  attentionIcon: {
    padding: spacing.xs,
    borderRadius: borderRadius.sm,
  },
  attentionText: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.label,
    fontWeight: typography.weight.medium,
    color: colors.neutral.white,
  },
  // --- USER HEADER (MINIMAL) ---
  userHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.lg,
    backgroundColor: colors.background.default,
  },
  userGreeting: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2, 
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
    marginLeft: spacing.md,
  },
  notificationButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.md,
  },
  notificationBadge: {
    position: 'absolute',
    top: 0,
    right: 0,
    backgroundColor: colors.error.red,
    borderRadius: borderRadius.full,
    minWidth: 16,
    height: 16,
    justifyContent: 'center',
    alignItems: 'center',
  },
  notificationCount: {
    fontSize: typography.fontSize.xs,
    color: colors.neutral.white,
    fontWeight: typography.weight.bold,
  },
  // --- 2. PRIMARY CONTROL CARD STYLES ---
  controlCard: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    paddingVertical: spacing['3xl'], 
    paddingHorizontal: spacing.xl,
    ...shadows.md,
  },
  controlCardTitle: {
    fontFamily: typography.fontFamily,
    fontSize: 14,
    fontWeight: typography.weight.bold, 
    color: colors.text.muted,
    marginBottom: spacing.xs,
  },
  controlCardValue: {
    fontFamily: typography.fontFamily,
    fontSize: 25, 
    fontWeight: typography.weight.bold,
    color: colors.primary.royalBlue,
    marginBottom: spacing.sm,
  },
  controlCardSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  // --- 3. DEAL FLOW STRIP STYLES ---
  dealStripContainer: {
    marginHorizontal: -spacing.xl, 
    paddingHorizontal: spacing.xl, 
  },
  dealStripContent: {
    gap: spacing.md,
  },
  dealStripCard: {
    width: width * 0.35, 
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.md,
    alignItems: 'flex-start',
    ...shadows.sm,
  },
  dealIconBadge: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.md,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.sm,
    position: 'relative', 
  },
  dealCount: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
  },
  dealLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.muted,
    marginTop: spacing.xs,
  },
  // --- 4. ROLE SNAPSHOT STYLES ---
  roleSnapshotContainer: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing.xl,
    ...shadows.sm,
  },
  roleSnapshotTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.bold, 
    color: colors.text.primary,
    marginBottom: spacing.lg,
  },
  roleRow: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: spacing.sm,
  },
  roleTextContent: {
    marginLeft: spacing.md,
    flex: 1,
  },
  roleExposureLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  roleExposureValue: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginTop: spacing.xs / 2,
  },
  roleSeparator: {
    height: 1,
    backgroundColor: colors.border.default,
    marginVertical: spacing.sm,
    marginHorizontal: -spacing.xl,
  },
  // --- 6. ACTIVITY FEED STYLES (Minimal) ---
  activityCard: {
  backgroundColor: colors.background.card,
  borderRadius: borderRadius.xl,
  padding: spacing.xl,
  ...shadows.sm,
},
activityTitle: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.body,
  fontWeight: typography.weight.bold, 
  color: colors.text.primary,
  marginBottom: spacing.lg,
},
noActivityText: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.body,
  color: colors.text.muted,
  textAlign: 'center',
  paddingVertical: spacing.lg,
},
activityItem: {
  flexDirection: 'row',
  alignItems: 'center',
  justifyContent: 'space-between', // ✅ Spread across full width
  paddingVertical: spacing.lg,
},
activitySeparator: {
  borderBottomWidth: 1,
  borderBottomColor: colors.border.default,
},
// ✅ NEW: Left side container
activityLeft: {
  flex: 1,
  marginRight: spacing.md,
},
activityDescription: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.label,
  fontWeight: typography.weight.bold, // ✅ Bold for emphasis
  color: colors.text.primary,
  marginBottom: spacing.xs,
  letterSpacing: 0.5, // ✅ Better readability for uppercase
},
// ✅ NEW: Status row with dot and label
activityStatusRow: {
  flexDirection: 'row',
  alignItems: 'center',
  gap: spacing.xs,
},
activityStatusDot: {
  width: 6,
  height: 6,
  borderRadius: borderRadius.full,
},
activityStatusText: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.xs,
  fontWeight: typography.weight.semibold,
  letterSpacing: 0.5,
},
// ✅ NEW: Right side container
activityRight: {
  alignItems: 'flex-end',
},
activityScrollView: {
  maxHeight: 300, // Limit height to make it scrollable
},
activityAmount: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.h3,
  fontWeight: typography.weight.bold,
  color: colors.primary.royalBlue,
},
activityNextAction: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.xs,
  fontWeight: typography.weight.medium,
  color: colors.text.secondary,
  marginTop: spacing.xs,
  fontStyle: 'italic',
},
viewMoreActivity: {
  marginTop: spacing.lg,
  flexDirection: 'row', // ✅ Add arrow icon
  alignItems: 'center',
  alignSelf: 'center', // ✅ Center instead of left
  gap: spacing.xs,
},
viewMoreText: {
  fontFamily: typography.fontFamily,
  fontSize: typography.fontSize.label,
  fontWeight: typography.weight.semibold,
  color: colors.primary.royalBlue,
},
});