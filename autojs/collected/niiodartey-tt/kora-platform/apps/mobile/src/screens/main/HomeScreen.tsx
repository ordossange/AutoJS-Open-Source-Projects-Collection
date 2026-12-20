// apps/mobile/src/screens/tabs/HomeScreen.tsx (UPDATED)
import React, { useEffect, useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  TouchableOpacity,
  RefreshControl,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation } from '@react-navigation/native';
import { Feather } from '@expo/vector-icons';
import { useAuthStore } from '../../store/authStore';
import { useNotificationStore } from '../../store/notificationStore';
import dashboardApi from '../../services/api/dashboard';

export default function HomeScreen() {
  const navigation = useNavigation();
  const { user } = useAuthStore();
  const { getTotalUnread } = useNotificationStore();
  
  const [stats, setStats] = useState<any>(null);
  const [refreshing, setRefreshing] = useState(false);

  const totalUnread = getTotalUnread();

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {
      const data = await dashboardApi.getStats();
      setStats(data);
    } catch (error) {
      console.error('Failed to load dashboard:', error);
    }
  };

  const handleRefresh = async () => {
    setRefreshing(true);
    await loadDashboard();
    setRefreshing(false);
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      {/* Header with Notification Bell */}
      <View style={styles.header}>
        <View>
          <Text style={styles.greeting}>Hello, {user?.firstName || 'User'}!</Text>
          <Text style={styles.subtitle}>Welcome back to Kora</Text>
        </View>
        
        <TouchableOpacity
          style={styles.notificationButton}
          onPress={() => navigation.navigate('Notifications')}
        >
          <Feather name="bell" size={24} color="#1F2937" />
          {totalUnread > 0 && (
            <View style={styles.badge}>
              <Text style={styles.badgeText}>
                {totalUnread > 99 ? '99+' : totalUnread}
              </Text>
            </View>
          )}
        </TouchableOpacity>
      </View>

      <ScrollView
        style={styles.content}
        refreshControl={
          <RefreshControl refreshing={refreshing} onRefresh={handleRefresh} />
        }
      >
        {/* Overview Stats */}
        <View style={styles.statsContainer}>
          <View style={styles.statCard}>
            <Text style={styles.statValue}>
              {stats?.totalEscrows || 0}
            </Text>
            <Text style={styles.statLabel}>Total Escrows</Text>
          </View>
          <View style={styles.statCard}>
            <Text style={styles.statValue}>
              GH₵{stats?.totalVolume || '0.00'}
            </Text>
            <Text style={styles.statLabel}>Total Volume</Text>
          </View>
        </View>

        {/* Actionable Cards */}
        <View style={styles.section}>
          <Text style={styles.sectionTitle}>Action Required</Text>
          
          {stats?.pendingFunding > 0 && (
            <TouchableOpacity
              style={styles.actionCard}
              onPress={() => navigation.navigate('TransactionsTab', {
                screen: 'Transactions',
                params: { filter: 'PENDING' }
              })}
            >
              <View style={styles.actionIcon}>
                <Feather name="alert-circle" size={24} color="#F59E0B" />
              </View>
              <View style={styles.actionContent}>
                <Text style={styles.actionTitle}>Pending Funding</Text>
                <Text style={styles.actionSubtitle}>
                  {stats.pendingFunding} escrow{stats.pendingFunding > 1 ? 's' : ''} awaiting payment
                </Text>
              </View>
              <Feather name="chevron-right" size={20} color="#9CA3AF" />
            </TouchableOpacity>
          )}

          {stats?.pendingRelease > 0 && (
            <TouchableOpacity
              style={styles.actionCard}
              onPress={() => navigation.navigate('TransactionsTab', {
                screen: 'Transactions',
                params: { filter: 'FUNDED' }
              })}
            >
              <View style={styles.actionIcon}>
                <Feather name="check-circle" size={24} color="#10B981" />
              </View>
              <View style={styles.actionContent}>
                <Text style={styles.actionTitle}>Pending Release</Text>
                <Text style={styles.actionSubtitle}>
                  {stats.pendingRelease} escrow{stats.pendingRelease > 1 ? 's' : ''} ready to release
                </Text>
              </View>
              <Feather name="chevron-right" size={20} color="#9CA3AF" />
            </TouchableOpacity>
          )}

          {stats?.inDispute > 0 && (
            <TouchableOpacity
              style={styles.actionCard}
              onPress={() => navigation.navigate('TransactionsTab', {
                screen: 'Transactions',
                params: { filter: 'DISPUTED' }
              })}
            >
              <View style={styles.actionIcon}>
                <Feather name="alert-triangle" size={24} color="#EF4444" />
              </View>
              <View style={styles.actionContent}>
                <Text style={styles.actionTitle}>In Dispute</Text>
                <Text style={styles.actionSubtitle}>
                  {stats.inDispute} dispute{stats.inDispute > 1 ? 's' : ''} need attention
                </Text>
              </View>
              <Feather name="chevron-right" size={20} color="#9CA3AF" />
            </TouchableOpacity>
          )}

          {!stats?.pendingFunding && !stats?.pendingRelease && !stats?.inDispute && (
            <View style={styles.emptyCard}>
              <Feather name="check" size={32} color="#10B981" />
              <Text style={styles.emptyText}>All caught up! 🎉</Text>
            </View>
          )}
        </View>

        {/* Role Breakdown */}
        <View style={styles.section}>
          <Text style={styles.sectionTitle}>Your Activity</Text>
          
          <View style={styles.roleCard}>
            <Text style={styles.roleTitle}>As Buyer</Text>
            <View style={styles.roleStats}>
              <View style={styles.roleStat}>
                <Text style={styles.roleStatValue}>
                  {stats?.stats?.asBuyer?.total || 0}
                </Text>
                <Text style={styles.roleStatLabel}>Total</Text>
              </View>
              <View style={styles.roleStat}>
                <Text style={styles.roleStatValue}>
                  {stats?.stats?.asBuyer?.active || 0}
                </Text>
                <Text style={styles.roleStatLabel}>Active</Text>
              </View>
              <View style={styles.roleStat}>
                <Text style={styles.roleStatValue}>
                  GH₵{stats?.stats?.asBuyer?.volume || '0.00'}
                </Text>
                <Text style={styles.roleStatLabel}>Volume</Text>
              </View>
            </View>
          </View>

          <View style={styles.roleCard}>
            <Text style={styles.roleTitle}>As Seller</Text>
            <View style={styles.roleStats}>
              <View style={styles.roleStat}>
                <Text style={styles.roleStatValue}>
                  {stats?.stats?.asSeller?.total || 0}
                </Text>
                <Text style={styles.roleStatLabel}>Total</Text>
              </View>
              <View style={styles.roleStat}>
                <Text style={styles.roleStatValue}>
                  {stats?.stats?.asSeller?.active || 0}
                </Text>
                <Text style={styles.roleStatLabel}>Active</Text>
              </View>
              <View style={styles.roleStat}>
                <Text style={styles.roleStatValue}>
                  GH₵{stats?.stats?.asSeller?.volume || '0.00'}
                </Text>
                <Text style={styles.roleStatLabel}>Volume</Text>
              </View>
            </View>
          </View>
        </View>

        {/* Recent Activity */}
        <View style={styles.section}>
          <Text style={styles.sectionTitle}>Recent Activity</Text>
          {stats?.recentActivity?.map((item: any) => (
            <TouchableOpacity
              key={item.id}
              style={styles.activityCard}
              onPress={() => navigation.navigate('EscrowDetail', { escrowId: item.id })}
            >
              <View style={styles.activityContent}>
                <Text style={styles.activityTitle}>{item.description}</Text>
                <Text style={styles.activitySubtitle}>
                  {new Date(item.createdAt).toLocaleDateString()}
                </Text>
              </View>
              <Text style={styles.activityAmount}>GH₵{item.amount}</Text>
            </TouchableOpacity>
          ))}
        </View>
      </ScrollView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#F9FAFB',
  },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: 20,
    paddingVertical: 16,
    backgroundColor: '#FFFFFF',
    borderBottomWidth: 1,
    borderBottomColor: '#E5E7EB',
  },
  greeting: {
    fontSize: 24,
    fontWeight: '700',
    color: '#111827',
  },
  subtitle: {
    fontSize: 14,
    color: '#6B7280',
    marginTop: 2,
  },
  notificationButton: {
    position: 'relative',
    width: 44,
    height: 44,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: 22,
    backgroundColor: '#F3F4F6',
  },
  badge: {
    position: 'absolute',
    top: 6,
    right: 6,
    backgroundColor: '#EF4444',
    borderRadius: 10,
    minWidth: 20,
    height: 20,
    justifyContent: 'center',
    alignItems: 'center',
    paddingHorizontal: 6,
  },
  badgeText: {
    color: '#FFFFFF',
    fontSize: 11,
    fontWeight: '700',
  },
  content: {
    flex: 1,
  },
  statsContainer: {
    flexDirection: 'row',
    padding: 20,
    gap: 12,
  },
  statCard: {
    flex: 1,
    backgroundColor: '#FFFFFF',
    padding: 20,
    borderRadius: 12,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  statValue: {
    fontSize: 28,
    fontWeight: '700',
    color: '#111827',
  },
  statLabel: {
    fontSize: 14,
    color: '#6B7280',
    marginTop: 4,
  },
  section: {
    paddingHorizontal: 20,
    marginBottom: 24,
  },
  sectionTitle: {
    fontSize: 18,
    fontWeight: '600',
    color: '#111827',
    marginBottom: 12,
  },
  actionCard: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: '#FFFFFF',
    padding: 16,
    borderRadius: 12,
    marginBottom: 12,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  actionIcon: {
    width: 48,
    height: 48,
    borderRadius: 24,
    backgroundColor: '#F3F4F6',
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: 12,
  },
  actionContent: {
    flex: 1,
  },
  actionTitle: {
    fontSize: 16,
    fontWeight: '600',
    color: '#111827',
  },
  actionSubtitle: {
    fontSize: 14,
    color: '#6B7280',
    marginTop: 2,
  },
  emptyCard: {
    backgroundColor: '#FFFFFF',
    padding: 32,
    borderRadius: 12,
    alignItems: 'center',
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  emptyText: {
    fontSize: 16,
    color: '#6B7280',
    marginTop: 12,
  },
  roleCard: {
    backgroundColor: '#FFFFFF',
    padding: 16,
    borderRadius: 12,
    marginBottom: 12,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  roleTitle: {
    fontSize: 16,
    fontWeight: '600',
    color: '#111827',
    marginBottom: 12,
  },
  roleStats: {
    flexDirection: 'row',
    justifyContent: 'space-around',
  },
  roleStat: {
    alignItems: 'center',
  },
  roleStatValue: {
    fontSize: 20,
    fontWeight: '700',
    color: '#111827',
  },
  roleStatLabel: {
    fontSize: 12,
    color: '#6B7280',
    marginTop: 4,
  },
  activityCard: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    backgroundColor: '#FFFFFF',
    padding: 16,
    borderRadius: 12,
    marginBottom: 8,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  activityContent: {
    flex: 1,
  },
  activityTitle: {
    fontSize: 14,
    fontWeight: '500',
    color: '#111827',
  },
  activitySubtitle: {
    fontSize: 12,
    color: '#6B7280',
    marginTop: 2,
  },
  activityAmount: {
    fontSize: 16,
    fontWeight: '600',
    color: '#111827',
  },
});