// apps/mobile/src/screens/tabs/TransactionsScreen.tsx
import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  FlatList,
  RefreshControl,
  ActivityIndicator,
  StyleSheet,
  ScrollView,
  TouchableOpacity,
  Dimensions,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp, useFocusEffect } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { FunnelIcon, ReceiptIcon } from 'phosphor-react-native';
import { Gesture, GestureDetector } from 'react-native-gesture-handler';
import Animated, {
  useAnimatedStyle,
  useSharedValue,
  withSpring,
  runOnJS,
  interpolate,
} from 'react-native-reanimated';
import { MainStackParamList } from '../../navigation/types';
import escrowApiService, { EscrowResponse } from '../../services/api/escrow';
import { useAuthStore } from '../../store/authStore';
import PremiumModal from '../../components/modals/PremiumModal';
import TransactionCard from '../../components/transactions/TransactionCard';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';

const { width: SCREEN_WIDTH } = Dimensions.get('window');

type NavigationProp = NativeStackNavigationProp<MainStackParamList>;
type TransactionsRouteProp = RouteProp<MainStackParamList, 'Transactions'>;

const STATUS_FILTERS = [
  'ALL', 
  'PENDING', 
  'FUNDED', 
  'GOODS_SHIPPED', 
  'GOODS_DELIVERED', 
  'COMPLETED', 
  'DISPUTED', 
  'CANCELLED'
] as const;
type StatusFilter = typeof STATUS_FILTERS[number];

interface FilterChipProps {
  label: string;
  count: number;
  selected: boolean;
  onPress: () => void;
}

const FilterChip: React.FC<FilterChipProps> = ({ label, count, selected, onPress }) => (
  <TouchableOpacity
    style={[
      styles.filterChip,
      selected && styles.filterChipSelected,
    ]}
    onPress={onPress}
    activeOpacity={0.7}
  >
    <Text style={[
      styles.filterChipText,
      selected && styles.filterChipTextSelected
    ]}>
      {label}
    </Text>
    {count > 0 && (
      <View style={[
        styles.filterChipBadge,
        selected && styles.filterChipBadgeSelected
      ]}>
        <Text style={[
          styles.filterChipBadgeText,
          selected && styles.filterChipBadgeTextSelected
        ]}>
          {count}
        </Text>
      </View>
    )}
  </TouchableOpacity>
);

const getFilterLabel = (filter: StatusFilter): string => {
  const labels: Record<StatusFilter, string> = {
    ALL: 'All',
    PENDING: 'Pending',
    FUNDED: 'Funded',
    GOODS_SHIPPED: 'Shipped',
    GOODS_DELIVERED: 'Delivered',
    COMPLETED: 'Completed',
    DISPUTED: 'Disputed',
    CANCELLED: 'Cancelled',
  };
  return labels[filter];
};

export default function TransactionsScreen() {
  const navigation = useNavigation<NativeStackNavigationProp<MainStackParamList>>();
  const route = useRoute<TransactionsRouteProp>();
  const { user } = useAuthStore();

  const [escrows, setEscrows] = useState<EscrowResponse[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isRefreshing, setIsRefreshing] = useState(false);
  const [selectedFilter, setSelectedFilter] = useState<StatusFilter>(
    (route.params?.filter as StatusFilter) || 'ALL'
  );
  const [showErrorModal, setShowErrorModal] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const translateX = useSharedValue(0);

  const navigateToHome = () => {
    translateX.value = 0;
    navigation.navigate('HomeTab');
  };

  const panGesture = Gesture.Pan()
    .activeOffsetX([10, Number.MAX_SAFE_INTEGER])
    .onUpdate((event) => {
      if (event.translationX > 0) {
        translateX.value = event.translationX;
      }
    })
    .onEnd((event) => {
      if (event.translationX > SCREEN_WIDTH * 0.3 || event.velocityX > 500) {
        runOnJS(navigateToHome)();
      } else {
        translateX.value = withSpring(0, {
          damping: 20,
          stiffness: 100,
        });
      }
    });

  const animatedStyle = useAnimatedStyle(() => {
    const shadowOpacity = interpolate(
      translateX.value,
      [0, SCREEN_WIDTH],
      [0.2, 0]
    );

    return {
      transform: [{ translateX: translateX.value }],
      shadowOpacity,
    };
  });

  useFocusEffect(
    React.useCallback(() => {
      translateX.value = 0;
      fetchEscrows();
    }, [selectedFilter])
  );

  useEffect(() => {
    fetchEscrows();
  }, [selectedFilter]);

  const fetchEscrows = async () => {
    try {
      const response = await escrowApiService.getEscrows(1, 100); 
      setEscrows(response.data);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to load transactions');
      setShowErrorModal(true);
    } finally {
      setIsLoading(false);
      setIsRefreshing(false);
    }
  };

  const onRefresh = async () => {
    setIsRefreshing(true);
    await fetchEscrows();
  };

  const filteredEscrows = escrows.filter((escrow) => {
    if (selectedFilter === 'ALL') return true;
    return escrow.status === selectedFilter;
  });

  const getFilterCounts = () => {
    const counts: Record<StatusFilter, number> = {
      ALL: escrows.length,
      PENDING: 0,
      FUNDED: 0,
      GOODS_SHIPPED: 0,
      GOODS_DELIVERED: 0,
      COMPLETED: 0,
      DISPUTED: 0,
      CANCELLED: 0,
    };
    
    escrows.forEach((escrow) => {
      const status = escrow.status as StatusFilter;
      if (counts[status] !== undefined) {
        counts[status]++;
      }
    });
    
    return counts;
  };

  const getCounterpartyInfo = (escrow: EscrowResponse) => {
    if (!user) return { name: 'Unknown', initials: '??' };

    const isBuyer = escrow.buyerId === user.id;
    const counterparty = isBuyer ? escrow.seller : escrow.buyer;

    if (!counterparty) return { name: 'Unknown', initials: '??' };

    const fullName = `${counterparty.firstName || ''} ${counterparty.lastName || ''}`.trim();
    const initials = `${counterparty.firstName?.[0] || ''}${counterparty.lastName?.[0] || ''}`.toUpperCase();

    return { name: fullName || 'User', initials: initials || '??' };
  };

  const renderEmptyState = () => (
    <View style={styles.emptyContainer}>
      <View style={styles.emptyIconContainer}>
        <ReceiptIcon size={48} color={colors.text.muted} weight="light" />
      </View>
      <Text style={styles.emptyTitle}>NO TRANSACTIONS YET</Text>
      <Text style={styles.emptySubtitle}>
        Start by creating an escrow or requesting a payment.
      </Text>
    </View>
  );

  return (
    <GestureDetector gesture={panGesture}>
      <Animated.View style={[styles.container, animatedStyle]}>
        <SafeAreaView style={styles.safeArea} edges={['top']}>
          {isLoading ? (
            <View style={styles.loadingContainer}>
              <ActivityIndicator size="large" color={colors.primary.royalBlue} />
            </View>
          ) : (
            <>
              <View style={styles.headerContainer}>
                <View style={styles.header}>
                  <Text style={styles.headerTitle}>Activity</Text>
                  <TouchableOpacity style={styles.headerButton}>
                    <FunnelIcon size={24} color={colors.text.muted} weight="light" />
                  </TouchableOpacity>
                </View>
              </View>

              <View style={styles.filterContainer}>
                <ScrollView
                  horizontal
                  showsHorizontalScrollIndicator={false}
                  contentContainerStyle={styles.filterScrollContent}
                >
                  {STATUS_FILTERS.map((filter) => (
                    <FilterChip
                      key={filter}
                      label={getFilterLabel(filter)}
                      count={getFilterCounts()[filter]}
                      selected={selectedFilter === filter}
                      onPress={() => setSelectedFilter(filter)}
                    />
                  ))}
                </ScrollView>
              </View>

              <FlatList
                data={filteredEscrows}
                renderItem={({ item, index }) => {
                  const counterparty = getCounterpartyInfo(item);
                  const isBuyer = item.buyerId === user?.id;

                  return (
                    <TransactionCard
                      id={item.id}
                      itemDescription={item.itemDescription}
                      amount={parseFloat(item.amount)} 
                      status={item.status}
                      counterpartyName={counterparty.name}
                      counterpartyInitials={counterparty.initials}
                      userRole={isBuyer ? 'buyer' : 'seller'}
                      createdAt={item.createdAt}
                      onPress={() => navigation.navigate('EscrowDetail', { escrowId: item.id })}
                      showConnector={index < filteredEscrows.length - 1}
                    />
                  );
                }}
                keyExtractor={(item) => item.id}
                contentContainerStyle={styles.listContent}
                refreshControl={
                  <RefreshControl
                    refreshing={isRefreshing}
                    onRefresh={onRefresh}
                    tintColor={colors.primary.royalBlue}
                  />
                }
                ListEmptyComponent={renderEmptyState}
                showsVerticalScrollIndicator={false}
              />
            </>
          )}

          <PremiumModal
            visible={showErrorModal}
            type="error"
            title="Error Loading Transactions"
            message={errorMessage}
            primaryButtonText="Try Again"
            onPrimaryPress={() => {
              setShowErrorModal(false);
              fetchEscrows();
            }}
            onClose={() => setShowErrorModal(false)}
          />
        </SafeAreaView>
      </Animated.View>
    </GestureDetector>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.card,
    shadowColor: '#000',
    shadowOffset: { width: -2, height: 0 },
    shadowOpacity: 0.2,
    shadowRadius: 8,
    elevation: 5,
  },
  safeArea: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  loadingContainer: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
  },
  headerContainer: {
    backgroundColor: colors.background.card,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.lg,
  },
  headerTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
  },
  headerButton: {
    width: 30,
    height: 30,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.md,
    backgroundColor: colors.background.default,
  },
  filterContainer: {
    height: 52,
  },
  filterScrollContent: {
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.xs,
    alignItems: 'center',
  },
  filterChip: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.card,
    paddingHorizontal: spacing.lg,
    paddingVertical: 8,
    borderRadius: 20,
    borderWidth: 1,
    borderColor: colors.border.default,
    height: 36,
    marginRight: spacing.sm,
  },
  filterChipSelected: {
    backgroundColor: colors.primary.royalBlue,
    borderColor: colors.primary.royalBlue,
  },
  filterChipText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
  },
  filterChipTextSelected: {
    color: colors.neutral.white,
  },
  filterChipBadge: {
    backgroundColor: colors.background.default,
    minWidth: 18,
    height: 18,
    borderRadius: borderRadius.full,
    justifyContent: 'center',
    alignItems: 'center',
    marginLeft: spacing.xs,
  },
  filterChipBadgeSelected: {
    backgroundColor: colors.neutral.white,
  },
  filterChipBadgeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    fontWeight: typography.weight.bold,
    color: colors.primary.royalBlue,
  },
  filterChipBadgeTextSelected: {
    color: colors.primary.royalBlue,
  },
  listContent: {
    padding: spacing.xl,
    paddingTop: spacing.md,
  },
  emptyContainer: {
    alignItems: 'center',
    paddingTop: spacing['3xl'],
  },
  emptyIconContainer: {
    width: 80,
    height: 80,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.lg,
  },
  emptyTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
    marginBottom: spacing.xs,
  },
  emptySubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
  },
});