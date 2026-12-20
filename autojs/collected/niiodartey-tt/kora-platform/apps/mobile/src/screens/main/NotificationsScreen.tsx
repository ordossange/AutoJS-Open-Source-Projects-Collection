// apps/mobile/src/screens/main/NotificationsScreen.tsx
import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  FlatList,
  TouchableOpacity,
  StyleSheet,
  RefreshControl,
  ActivityIndicator,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useFocusEffect } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { Feather } from '@expo/vector-icons';
import { MainStackParamList } from '../../navigation/types';
import { useNotificationStore } from '../../store/notificationStore';
import notificationApiService, { NotificationResponse } from '../../services/api/notifications';
import pushNotificationService from '../../services/pushNotificationService';
import FilterChip from '../../components/atoms/FilterChip';
import {
  enhancedColors,
  enhancedTypography,
  enhancedBorderRadius,
  enhancedShadows,
  enhancedSpacing,
} from '../../theme/enhanced';

type NavigationProp = NativeStackNavigationProp<MainStackParamList>;
type NotificationType = 'ALL' | 'ESCROW' | 'CHAT' | 'SYSTEM';

interface DisplayNotification {
  id: string;
  type: string;
  title: string;
  message: string;
  timestamp: string;
  read: boolean;
  icon: string;
  iconColor: string;
  iconBgColor: string;
  escrowId?: string;
  chatId?: string;
}

export default function NotificationsScreen() {
  const navigation = useNavigation<NavigationProp>();
  const { loadUnreadCounts, getTotalUnread, setUnreadCounts } = useNotificationStore();
  
  const [filter, setFilter] = useState<NotificationType>('ALL');
  const [isRefreshing, setIsRefreshing] = useState(false);
  const [isLoading, setIsLoading] = useState(true);
  const [notifications, setNotifications] = useState<DisplayNotification[]>([]);

  // Auto-refresh on screen focus
  useFocusEffect(
    React.useCallback(() => {
      console.log('🔔 NotificationsScreen focused - refreshing');
      fetchNotifications();
    }, [])
  );

  useEffect(() => {
    fetchNotifications();
  }, []);

  const fetchNotifications = async () => {
    try {
      setIsLoading(true);
      const response = await notificationApiService.getNotifications({
        limit: 100,
        page: 1,
      });

      console.log('📥 Notifications response:', response);

      // Backend returns array directly, not wrapped in { data: [] }
      const notificationsArray = Array.isArray(response) ? response : response?.data || [];

      if (!Array.isArray(notificationsArray) || notificationsArray.length === 0) {
        console.warn('No notifications found');
        setNotifications([]);
        return;
      }

      const displayNotifs: DisplayNotification[] = notificationsArray.map((notif) => {
        const notifType = notif.data?.type || notif.type || 'system';
        return {
          id: notif.id,
          type: notifType.toUpperCase(),
          title: notif.title,
          message: notif.body,
          timestamp: notif.createdAt,
          read: notif.read,
          escrowId: notif.data?.escrowId,
          chatId: notif.data?.chatId,
          ...getNotificationStyle(notifType),
        };
      });

      console.log('✅ Loaded notifications:', displayNotifs.length);
      setNotifications(displayNotifs);
    } catch (error: any) {
      console.error('Failed to load notifications:', error);
      setNotifications([]); // Set empty array on error
    } finally {
      setIsLoading(false);
    }
  };

  const getNotificationStyle = (type: string) => {
    switch (type) {
      case 'escrow':
        return {
          icon: 'shield',
          iconColor: enhancedColors.brand.primary,
          iconBgColor: enhancedColors.glass.primary,
        };
      case 'chat':
        return {
          icon: 'message-circle',
          iconColor: '#3B82F6',
          iconBgColor: 'rgba(59, 130, 246, 0.1)',
        };
      default:
        return {
          icon: 'bell',
          iconColor: '#10B981',
          iconBgColor: 'rgba(16, 185, 129, 0.1)',
        };
    }
  };

  const onRefresh = async () => {
    setIsRefreshing(true);
    await fetchNotifications();
    await loadUnreadCounts();
    setIsRefreshing(false);
  };

  const handleMarkAllAsRead = async () => {
    try {
      await notificationApiService.markAllAsRead();
      
      // Update local state
      setNotifications((prev) =>
        prev.map((n) => ({ ...n, read: true }))
      );

      // Update store
      setUnreadCounts({ chat: {}, escrow: 0, total: 0 });
      
      // Update badge
      pushNotificationService.setBadgeCount(0);
    } catch (error) {
      console.error('Failed to mark all as read:', error);
    }
  };

  const handleNotificationPress = async (notif: DisplayNotification) => {
    // Mark as read if unread
    if (!notif.read) {
      try {
        await notificationApiService.markAsRead(notif.id);
        
        // Update local state
        setNotifications((prev) =>
          prev.map((n) => (n.id === notif.id ? { ...n, read: true } : n))
        );

        // Reload counts
        await loadUnreadCounts();
        
        // Update badge
        const totalUnread = getTotalUnread();
        pushNotificationService.setBadgeCount(Math.max(0, totalUnread - 1));
      } catch (error) {
        console.error('Failed to mark as read:', error);
      }
    }

    // Navigate based on type
    if (notif.type === 'ESCROW' && notif.escrowId) {
      navigation.navigate('EscrowDetail', { escrowId: notif.escrowId });
    } else if (notif.type === 'CHAT' && notif.chatId) {
      navigation.navigate('ChatDetail', { chatId: notif.chatId });
    }
  };

  const filteredNotifs = notifications.filter((n) => {
    if (filter === 'ALL') return true;
    return n.type === filter;
  });

  const unreadCount = notifications.filter((n) => !n.read).length;

  const getFilterCounts = () => {
    return {
      ALL: notifications.length,
      ESCROW: notifications.filter((n) => n.type === 'ESCROW').length,
      CHAT: notifications.filter((n) => n.type === 'CHAT').length,
      SYSTEM: notifications.filter((n) => n.type === 'SYSTEM').length,
    };
  };

  const formatTime = (timestamp: string) => {
    const date = new Date(timestamp);
    const now = new Date();
    const diffMs = now.getTime() - date.getTime();
    const diffMins = Math.floor(diffMs / 60000);
    const diffHours = Math.floor(diffMs / 3600000);
    const diffDays = Math.floor(diffMs / 86400000);

    if (diffMins < 1) return 'Just now';
    if (diffMins < 60) return `${diffMins}m ago`;
    if (diffHours < 24) return `${diffHours}h ago`;
    if (diffDays === 1) return 'Yesterday';
    if (diffDays < 7) return `${diffDays}d ago`;
    return date.toLocaleDateString();
  };

  const renderItem = ({ item }: { item: DisplayNotification }) => (
    <TouchableOpacity
      style={[
        styles.notificationCard,
        !item.read && styles.notificationUnread,
        enhancedShadows.sm,
      ]}
      onPress={() => handleNotificationPress(item)}
      activeOpacity={0.7}
    >
      <View style={[styles.iconContainer, { backgroundColor: item.iconBgColor }]}>
        <Feather name={item.icon as any} size={24} color={item.iconColor} />
      </View>

      <View style={styles.notificationContent}>
        <View style={styles.notificationHeader}>
          <Text
            style={[
              styles.notificationTitle,
              !item.read && styles.notificationTitleUnread,
            ]}
          >
            {item.title}
          </Text>
          <Text style={styles.notificationTime}>{formatTime(item.timestamp)}</Text>
        </View>
        <Text style={styles.notificationMessage} numberOfLines={2}>
          {item.message}
        </Text>
      </View>

      {!item.read && <View style={styles.unreadDot} />}
    </TouchableOpacity>
  );

  if (isLoading) {
    return (
      <SafeAreaView style={styles.loadingContainer}>
        <ActivityIndicator size="large" color={enhancedColors.brand.primary} />
      </SafeAreaView>
    );
  }

  const filterCounts = getFilterCounts();

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      {/* Header */}
      <View style={[styles.header, enhancedShadows.sm]}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <Feather name="arrow-left" size={24} color="#111827" />
        </TouchableOpacity>
        <View style={styles.headerCenter}>
          <Text style={styles.headerTitle}>Notifications</Text>
          {unreadCount > 0 && (
            <View style={styles.badge}>
              <Text style={styles.badgeText}>{unreadCount}</Text>
            </View>
          )}
        </View>
        <TouchableOpacity
          onPress={handleMarkAllAsRead}
          style={styles.markAllButton}
          disabled={unreadCount === 0}
        >
          <Feather 
            name="check-circle" 
            size={20} 
            color={unreadCount === 0 ? '#D1D5DB' : enhancedColors.brand.primary} 
          />
        </TouchableOpacity>
      </View>

      {/* Filters */}
      <View style={styles.filterContainer}>
        <FilterChip
          label="All"
          isActive={filter === 'ALL'}
          count={filterCounts.ALL}
          onPress={() => setFilter('ALL')}
        />
        <FilterChip
          label="Escrow"
          isActive={filter === 'ESCROW'}
          count={filterCounts.ESCROW}
          onPress={() => setFilter('ESCROW')}
        />
        <FilterChip
          label="Chat"
          isActive={filter === 'CHAT'}
          count={filterCounts.CHAT}
          onPress={() => setFilter('CHAT')}
        />
        <FilterChip
          label="System"
          isActive={filter === 'SYSTEM'}
          count={filterCounts.SYSTEM}
          onPress={() => setFilter('SYSTEM')}
        />
      </View>

      {/* Notifications List */}
      <FlatList
        data={filteredNotifs}
        renderItem={renderItem}
        keyExtractor={(item) => item.id}
        contentContainerStyle={styles.listContent}
        refreshControl={
          <RefreshControl 
            refreshing={isRefreshing} 
            onRefresh={onRefresh}
            tintColor={enhancedColors.brand.primary}
          />
        }
        ListEmptyComponent={
          <View style={styles.emptyContainer}>
            <View style={styles.emptyIconContainer}>
              <Feather name="bell-off" size={64} color="#D1D5DB" />
            </View>
            <Text style={styles.emptyTitle}>No Notifications</Text>
            <Text style={styles.emptySubtitle}>
              You're all caught up! We'll notify you when something happens.
            </Text>
          </View>
        }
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
  headerCenter: {
    flex: 1,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    gap: enhancedSpacing.xs,
  },
  headerTitle: {
    fontSize: enhancedTypography.fontSize.lg,
    fontWeight: enhancedTypography.weight.bold,
    color: '#111827',
  },
  badge: {
    backgroundColor: '#EF4444',
    borderRadius: enhancedBorderRadius.full,
    minWidth: 20,
    height: 20,
    justifyContent: 'center',
    alignItems: 'center',
    paddingHorizontal: 6,
  },
  badgeText: {
    fontSize: enhancedTypography.fontSize.xs,
    fontWeight: enhancedTypography.weight.bold,
    color: '#FFFFFF',
  },
  markAllButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: enhancedColors.glass.primary,
  },
  filterContainer: {
    flexDirection: 'row',
    paddingHorizontal: enhancedSpacing.lg,
    paddingVertical: enhancedSpacing.md,
    backgroundColor: '#FFFFFF',
    borderBottomWidth: 1,
    borderBottomColor: '#F3F4F6',
    gap: enhancedSpacing.sm,
  },
  listContent: {
    padding: enhancedSpacing.lg,
  },
  notificationCard: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    backgroundColor: '#FFFFFF',
    borderRadius: enhancedBorderRadius.lg,
    padding: enhancedSpacing.lg,
    marginBottom: enhancedSpacing.md,
    borderWidth: 1,
    borderColor: '#F3F4F6',
  },
  notificationUnread: {
    backgroundColor: enhancedColors.glass.primary,
    borderColor: enhancedColors.brand.primary,
    borderWidth: 1.5,
  },
  iconContainer: {
    width: 48,
    height: 48,
    borderRadius: enhancedBorderRadius.md,
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: enhancedSpacing.md,
  },
  notificationContent: {
    flex: 1,
  },
  notificationHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-start',
    marginBottom: 4,
  },
  notificationTitle: {
    flex: 1,
    fontSize: enhancedTypography.fontSize.base,
    fontWeight: enhancedTypography.weight.medium,
    color: '#111827',
    marginRight: enhancedSpacing.sm,
  },
  notificationTitleUnread: {
    fontWeight: enhancedTypography.weight.semibold,
  },
  notificationTime: {
    fontSize: enhancedTypography.fontSize.xs,
    color: '#9CA3AF',
  },
  notificationMessage: {
    fontSize: enhancedTypography.fontSize.sm,
    color: '#6B7280',
    lineHeight: 20,
  },
  unreadDot: {
    width: 8,
    height: 8,
    borderRadius: 4,
    backgroundColor: enhancedColors.brand.primary,
    marginLeft: enhancedSpacing.sm,
    marginTop: 4,
  },
  emptyContainer: {
    alignItems: 'center',
    paddingTop: 80,
    paddingHorizontal: enhancedSpacing.xl,
  },
  emptyIconContainer: {
    width: 120,
    height: 120,
    borderRadius: enhancedBorderRadius.full,
    backgroundColor: '#F3F4F6',
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: enhancedSpacing.xl,
  },
  emptyTitle: {
    fontSize: enhancedTypography.fontSize.xl,
    fontWeight: enhancedTypography.weight.bold,
    color: '#111827',
    marginBottom: enhancedSpacing.xs,
  },
  emptySubtitle: {
    fontSize: enhancedTypography.fontSize.base,
    color: '#6B7280',
    textAlign: 'center',
    lineHeight: 22,
  },
});