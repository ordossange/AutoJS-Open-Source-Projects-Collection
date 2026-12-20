import React, { useEffect, useState } from 'react';
import {
  View,
  Text,
  ScrollView,
  StyleSheet,
  RefreshControl,
  TouchableOpacity,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation } from '@react-navigation/native';

import { colors, spacing, typography } from '@theme';
import { useAuth } from '@hooks/useAuth';
import { useEscrow } from '@hooks/useEscrow';

import ActiveEscrowsCard from '@components/cards/ActiveEscrowsCard';
import QuickActions from './components/QuickActions';
import RecentActivity from './components/RecentActivity';
import SkeletonLoader from '@components/loaders/SkeletonLoader';

export default function Dashboard() {
  const navigation = useNavigation();
  const { user } = useAuth();
  const { summary, fetchSummary, fetchEscrows } = useEscrow();

  const [isRefreshing, setIsRefreshing] = useState(false);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      await Promise.all([
        fetchSummary(),
        fetchEscrows(),
      ]);
    } catch (error) {
      console.error('Failed to load dashboard data:', error);
    } finally {
      setIsLoading(false);
    }
  };

  const handleRefresh = async () => {
    setIsRefreshing(true);
    await loadData();
    setIsRefreshing(false);
  };

  const handleNavigateToEscrows = () => {
    navigation.navigate('Escrows');
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <ScrollView
        showsVerticalScrollIndicator={false}
        refreshControl={
          <RefreshControl
            refreshing={isRefreshing}
            onRefresh={handleRefresh}
            tintColor={colors.primary[500]}
          />
        }
      >
        {/* Header */}
        <View style={styles.header}>
          <View>
            <Text style={styles.greeting}>Hello, {user?.firstName} 👋</Text>
          </View>
          <TouchableOpacity onPress={() => navigation.navigate('Notifications')}>
            <View style={styles.notificationIcon}>
              <Text style={styles.notificationText}>🔔</Text>
            </View>
          </TouchableOpacity>
        </View>

        {/* Active Escrows Card - NO WALLET */}
        {isLoading ? (
          <View style={styles.skeletonCard}>
            <SkeletonLoader width="40%" height={16} />
            <SkeletonLoader width="60%" height={32} style={{ marginTop: 8 }} />
            <SkeletonLoader width="30%" height={14} style={{ marginTop: 8 }} />
          </View>
        ) : summary ? (
          <ActiveEscrowsCard
            summary={summary}
            onPress={handleNavigateToEscrows}
          />
        ) : (
          <View style={styles.emptyEscrows}>
            <Text style={styles.emptyTitle}>No Active Deals</Text>
            <Text style={styles.emptyText}>
              Create your first escrow or wait for a seller to send you a payment request
            </Text>
            <TouchableOpacity
              style={styles.createButton}
              onPress={() => navigation.navigate('Escrows', {
                screen: 'CreatePaymentRequest',
              })}
            >
              <Text style={styles.createButtonText}>Create Payment Request</Text>
            </TouchableOpacity>
          </View>
        )}

        {/* Quick Actions - NO WALLET ACTIONS */}
        <QuickActions />

        {/* Recent Activity */}
        <RecentActivity isLoading={isLoading} />

        {/* View All Transactions Link */}
        <TouchableOpacity
          style={styles.viewAllButton}
          onPress={() => navigation.navigate('Transactions')}
        >
          <Text style={styles.viewAllText}>View All Transactions</Text>
        </TouchableOpacity>
      </ScrollView>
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
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.md,
  },
  greeting: {
    fontSize: typography.fontSize['2xl'],
    fontWeight: typography.fontWeight.bold,
    color: colors.text.primary,
  },
  notificationIcon: {
    width: 40,
    height: 40,
    borderRadius: 20,
    backgroundColor: colors.gray[100],
    alignItems: 'center',
    justifyContent: 'center',
  },
  notificationText: {
    fontSize: 20,
  },
  skeletonCard: {
    backgroundColor: colors.background.default,
    borderRadius: 20,
    padding: spacing.xl,
    marginHorizontal: spacing.lg,
    marginVertical: spacing.md,
  },
  emptyEscrows: {
    backgroundColor: colors.gray[50],
    borderRadius: 20,
    padding: spacing.xl,
    marginHorizontal: spacing.lg,
    marginVertical: spacing.md,
    alignItems: 'center',
  },
  emptyTitle: {
    fontSize: typography.fontSize.xl,
    fontWeight: typography.fontWeight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.sm,
  },
  emptyText: {
    fontSize: typography.fontSize.base,
    color: colors.text.secondary,
    textAlign: 'center',
    marginBottom: spacing.lg,
  },
  createButton: {
    backgroundColor: colors.primary[500],
    borderRadius: 12,
    paddingVertical: spacing.md,
    paddingHorizontal: spacing.xl,
  },
  createButtonText: {
    color: colors.text.inverse,
    fontSize: typography.fontSize.base,
    fontWeight: typography.fontWeight.semibold,
  },
  viewAllButton: {
    alignItems: 'center',
    paddingVertical: spacing.lg,
  },
  viewAllText: {
    fontSize: typography.fontSize.base,
    color: colors.primary[500],
    fontWeight: typography.fontWeight.semibold,
  },
});