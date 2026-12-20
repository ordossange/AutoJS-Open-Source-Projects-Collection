import React, { useEffect, useState } from 'react';
import { View, Text, TouchableOpacity, StyleSheet } from 'react-native';
import { useNavigation } from '@react-navigation/native';
import { colors, spacing, typography } from '@theme';
import { escrowApi } from '@services/api/escrow';
import { Transaction } from '@types/transaction';
import SkeletonLoader from '@components/loaders/SkeletonLoader';

interface RecentActivityProps {
  isLoading: boolean;
}

export default function RecentActivity({ isLoading }: RecentActivityProps) {
  const navigation = useNavigation();
  const [activities, setActivities] = useState<Transaction[]>([]);

  useEffect(() => {
    loadRecentActivity();
  }, []);

  const loadRecentActivity = async () => {
    try {
      const response = await escrowApi.getRecentActivity(3);
      if (response.success && response.data) {
        setActivities(response.data);
      }
    } catch (error) {
      console.error('Failed to load recent activity:', error);
    }
  };

  const getActivityIcon = (type: string) => {
    switch (type) {
      case 'ESCROW_FUNDED':
        return '🤝';
      case 'ESCROW_RELEASED':
        return '✅';
      case 'ESCROW_REFUNDED':
        return '↩️';
      case 'PAYMENT_REQUEST':
        return '💸';
      default:
        return '📋';
    }
  };

  const getActivityLabel = (type: string) => {
    switch (type) {
      case 'ESCROW_FUNDED':
        return 'Escrow Funded';
      case 'ESCROW_RELEASED':
        return 'Funds Released';
      case 'ESCROW_REFUNDED':
        return 'Refund Received';
      case 'PAYMENT_REQUEST':
        return 'Payment Request';
      default:
        return 'Transaction';
    }
  };

  const getAmountColor = (direction: string) => {
    switch (direction) {
      case 'DEBIT':
        return colors.error[500];
      case 'CREDIT':
        return colors.success[500];
      default:
        return colors.text.secondary;
    }
  };

  if (isLoading) {
    return (
      <View style={styles.container}>
        <Text style={styles.title}>Recent Activity</Text>
        <View style={styles.skeletonContainer}>
          {[1, 2, 3].map((i) => (
            <View key={i} style={styles.skeletonRow}>
              <SkeletonLoader width={40} height={40} borderRadius={20} />
              <View style={{ flex: 1, marginLeft: spacing.md }}>
                <SkeletonLoader width="60%" height={16} />
                <SkeletonLoader width="40%" height={14} style={{ marginTop: 4 }} />
              </View>
              <SkeletonLoader width={60} height={16} />
            </View>
          ))}
        </View>
      </View>
    );
  }

  if (activities.length === 0) {
    return null;
  }

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Recent Activity</Text>
      <View style={styles.activityList}>
        {activities.map((activity) => (
          <TouchableOpacity
            key={activity.id}
            style={styles.activityRow}
            onPress={() =>
              navigation.navigate('Transactions', {
                screen: 'TransactionDetail',
                params: { transactionId: activity.id },
              })
            }
          >
            <View style={styles.activityIcon}>
              <Text style={styles.iconEmoji}>{getActivityIcon(activity.type)}</Text>
            </View>
            <View style={styles.activityInfo}>
              <Text style={styles.activityLabel}>{getActivityLabel(activity.type)}</Text>
              <Text style={styles.activityDescription} numberOfLines={1}>
                {activity.escrowReference} - {activity.itemDescription}
              </Text>
            </View>
            <View style={styles.activityAmount}>
              <Text style={[styles.amount, { color: getAmountColor(activity.direction) }]}>
                {activity.direction === 'DEBIT' && '-'}
                {activity.direction === 'CREDIT' && '+'}
                GH₵ {activity.amount}
              </Text>
              <Text style={styles.time}>{formatTime(activity.createdAt)}</Text>
            </View>
          </TouchableOpacity>
        ))}
      </View>
    </View>
  );
}

function formatTime(timestamp: string): string {
  const now = new Date();
  const time = new Date(timestamp);
  const diff = Math.floor((now.getTime() - time.getTime()) / 1000);

  if (diff < 60) return 'Just now';
  if (diff < 3600) return `${Math.floor(diff / 60)}m ago`;
  if (diff < 86400) return `${Math.floor(diff / 3600)}h ago`;
  return `${Math.floor(diff / 86400)}d ago`;
}

const styles = StyleSheet.create({
  container: {
    paddingHorizontal: spacing.lg,
    marginTop: spacing.xl,
  },
  title: {
    fontSize: typography.fontSize.lg,
    fontWeight: typography.fontWeight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.md,
  },
  activityList: {
    backgroundColor: colors.background.default,
  },
  activityRow: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: spacing.md,
    borderBottomWidth: 1,
    borderBottomColor: colors.gray[200],
  },
  activityIcon: {
    width: 40,
    height: 40,
    borderRadius: 20,
    backgroundColor: colors.gray[100],
    alignItems: 'center',
    justifyContent: 'center',
  },
  iconEmoji: {
    fontSize: 20,
  },
  activityInfo: {
    flex: 1,
    marginLeft: spacing.md,
  },
  activityLabel: {
    fontSize: typography.fontSize.base,
    fontWeight: typography.fontWeight.medium,
    color: colors.text.primary,
  },
  activityDescription: {
    fontSize: typography.fontSize.sm,
    color: colors.text.secondary,
    marginTop: 2,
  },
  activityAmount: {
    alignItems: 'flex-end',
  },
  amount: {
    fontSize: typography.fontSize.base,
    fontWeight: typography.fontWeight.semibold,
  },
  time: {
    fontSize: typography.fontSize.sm,
    color: colors.text.secondary,
    marginTop: 2,
  },
  skeletonContainer: {
    gap: spacing.md,
  },
  skeletonRow: {
    flexDirection: 'row',
    alignItems: 'center',
  },
});
