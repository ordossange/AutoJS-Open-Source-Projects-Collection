// apps/mobile/src/screens/tabs/ChatsScreen.tsx
import React, { useState, useCallback, useMemo } from 'react';
import {
  View,
  Text,
  FlatList,
  TouchableOpacity,
  RefreshControl,
  ActivityIndicator,
  Alert,
  StyleSheet,
  Dimensions,
  TextInput,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation, useFocusEffect } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { 
  ChatCircleDots,
  Bell,
  MagnifyingGlass,
  XCircle,
  Clock,
  Shield,
  Package,
  CheckCircle,
} from 'phosphor-react-native'; 
import { colors, spacing, typography, borderRadius, shadows } from '../../theme/designSystem';
import { MainStackParamList } from '../../navigation/types';
import { chatApi, Chat } from '../../services/api/chat'; 
import { useAuthStore } from '../../store/authStore';
import { useNotificationStore } from '../../store/notificationStore';
import Avatar from '../../components/atoms/Avatar';

const { width: SCREEN_WIDTH } = Dimensions.get('window');

type NavigationProp = NativeStackNavigationProp<MainStackParamList>;

// Helper function to format amount
const formatCurrency = (value: number): string => {
    return new Intl.NumberFormat('en-GH', {
        style: 'currency',
        currency: 'GHS',
        minimumFractionDigits: 0,
    }).format(value);
};

// --- Chat Card Component ---
interface ChatCardProps {
  chat: Chat;
  onPress: () => void;
}

const getStatusConfig = (status: string) => {
    switch (status) {
        case 'PENDING': return { text: 'Pending', icon: Clock, color: colors.primary.skyBlue };
        case 'FUNDED': return { text: 'Secured', icon: Shield, color: colors.primary.royalBlue };
        case 'COMPLETED': return { text: 'Completed', icon: CheckCircle, color: colors.accent.mintSage };
        default: return { text: 'Active', icon: Package, color: colors.text.muted };
    }
}

const ChatCard: React.FC<ChatCardProps> = ({ chat, onPress }) => {
  const { escrow, unreadCount, lastMessage } = chat;
  
  // CRITICAL FIX: Safely extract counterparty with fallback
  const counterparty = chat.counterparty || 
                       chat.participantsDetails?.counterparty || 
                       { firstName: 'Unknown', lastName: 'User' };
  
  const lastMessageTime = lastMessage ? new Date(lastMessage.createdAt).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }) : '';
  const counterpartyInitials = `${counterparty.firstName?.charAt(0) || 'U'}${counterparty.lastName?.charAt(0) || ''}`.toUpperCase();
  
  const statusConfig = getStatusConfig(escrow.status);
  const StatusIcon = statusConfig.icon;

  return (
    <TouchableOpacity style={styles.chatCard} onPress={onPress} activeOpacity={0.8}>
      <Avatar initials={counterpartyInitials} size="md" />
      
      <View style={styles.chatContent}>
        <View style={styles.chatHeader}>
          <Text style={styles.counterpartyName} numberOfLines={1}>
            {`${counterparty.firstName} ${counterparty.lastName || ''}`}
          </Text>
          <Text style={styles.lastMessageTime}>{lastMessageTime}</Text>
        </View>

        <Text style={styles.escrowDescription} numberOfLines={1}>
          {escrow.itemDescription}
        </Text>
        
        <View style={styles.chatSummary}>
            <View style={[
                styles.statusBadge, 
                { 
                    backgroundColor: colors.background.glass,
                    borderColor: statusConfig.color,
                    borderWidth: 1,
                }
            ]}>
                <StatusIcon size={12} color={statusConfig.color} weight="fill" style={{ marginRight: spacing.xs }}/>
                <Text style={[styles.statusText, { color: statusConfig.color }]}>
                    {statusConfig.text}
                </Text>
            </View>
            <Text style={styles.amountText}>{formatCurrency(escrow.amount)}</Text>

            {unreadCount > 0 && (
                <View style={styles.unreadBadge}>
                    <Text style={styles.unreadText}>{unreadCount > 99 ? '99+' : unreadCount}</Text>
                </View>
            )}
        </View>

      </View>
    </TouchableOpacity>
  );
};

// --- Main Screen Component ---
export default function ChatsScreen() {
  const navigation = useNavigation<NavigationProp>();
  const { user } = useAuthStore(); 
  const { unreadCount: notificationCount } = useNotificationStore();

  const [allChats, setAllChats] = useState<Chat[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isRefreshing, setIsRefreshing] = useState(false);
  const [searchText, setSearchText] = useState('');

  // CRITICAL FIX: Robust fetch function
  const fetchChats = useCallback(async (isManualRefresh = false) => {
    if (!isManualRefresh) setIsLoading(true);
    setIsRefreshing(isManualRefresh);

    try {
      const response = await chatApi.getChats();
      // Use the response data as the new source of truth
      setAllChats(response.data);
    } catch (error: any) {
      console.error('Failed to fetch chats:', error);
      Alert.alert('Error', error.message || 'Could not load your chats.');
      setAllChats([]); 
    } finally {
      setIsLoading(false);
      setIsRefreshing(false);
    }
  }, []);

  // CRITICAL FIX: Ensure fetching happens on screen focus
  useFocusEffect(
    useCallback(() => {
      // 1. Clear search text when re-focusing to prevent hidden chats
      setSearchText(''); 
      // 2. Fetch fresh data
      fetchChats(false);
      
      return () => {};
    }, [fetchChats])
  );
  
  // CRITICAL FIX: Local filtering based on allChats (source of truth) and searchText
  const filteredChats = useMemo(() => {
    if (!searchText) {
      return allChats;
    }

    const searchLower = searchText.toLowerCase();

    return allChats.filter(chat => {
      const counterparty = chat.counterparty || 
                          chat.participantsDetails?.counterparty || 
                          { firstName: 'Unknown', lastName: 'User' };
      
      const counterpartyNameLower = `${counterparty.firstName} ${counterparty.lastName || ''}`.toLowerCase();
      const itemDescLower = chat.escrow.itemDescription.toLowerCase();
      
      // Convert amount to searchable string (both raw number and formatted currency)
      const amountString = chat.escrow.amount.toString();
      const formattedAmount = formatCurrency(chat.escrow.amount).toLowerCase();

      return (
        counterpartyNameLower.includes(searchLower) ||
        itemDescLower.includes(searchLower) ||
        chat.escrow.reference.toLowerCase().includes(searchLower) ||
        amountString.includes(searchText) ||
        formattedAmount.includes(searchLower)
      );
    });
  }, [allChats, searchText]);

  const handleClearSearch = () => {
    setSearchText('');
  };

  const renderEmptyState = () => (
    <View style={styles.emptyContainer}>
      <View style={styles.emptyIconContainer}>
        <ChatCircleDots size={40} color={colors.primary.royalBlue} weight="light" />
      </View>
      <Text style={styles.emptyTitle}>No Active Chats</Text>
      <Text style={styles.emptySubtitle}>
        Your chats will appear here after you create a new Kora escrow transaction.
      </Text>
    </View>
  );

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <Text style={styles.headerTitle}>Chats</Text>
        <TouchableOpacity 
          style={styles.notificationButton}
          onPress={() => navigation.navigate('Notifications')}
        >
          <Bell size={24} color={colors.text.primary} weight="light" />
          {notificationCount > 0 && (
            <View style={styles.notificationBadge}>
              <Text style={styles.notificationText}>
                {notificationCount > 9 ? '9+' : notificationCount}
              </Text>
            </View>
          )}
        </TouchableOpacity>
      </View>

      <View style={styles.searchContainer}>
        <MagnifyingGlass size={20} color={colors.text.muted} weight="light" style={styles.searchIcon} />
        <TextInput
          style={styles.searchInput}
          placeholder="Search chats by name or item..."
          placeholderTextColor={colors.text.muted}
          value={searchText}
          onChangeText={setSearchText}
          autoCorrect={false}
        />
        {searchText.length > 0 && (
          <TouchableOpacity style={styles.clearButton} onPress={handleClearSearch}>
            <XCircle size={20} color={colors.text.muted} weight="light" />
          </TouchableOpacity>
        )}
      </View>

      {isLoading && !isRefreshing ? (
        <View style={styles.loadingContainer}>
          <ActivityIndicator size="large" color={colors.primary.royalBlue} />
        </View>
      ) : (
        <FlatList
          data={filteredChats}
          keyExtractor={(item) => item.id}
          renderItem={({ item }) => (
            <ChatCard
              chat={item}
              onPress={() => navigation.navigate('ChatDetail', { chatId: item.id })}
            />
          )}
          contentContainerStyle={styles.listContent}
          refreshControl={
            <RefreshControl
              refreshing={isRefreshing}
              onRefresh={() => fetchChats(true)}
              tintColor={colors.primary.royalBlue}
            />
          }
          ListEmptyComponent={renderEmptyState}
          showsVerticalScrollIndicator={false}
        />
      )}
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
    backgroundColor: colors.neutral.white,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  headerTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
  },
  notificationButton: {
    width: 40,
    height: 40,
    justifyContent: 'center',
    alignItems: 'center',
    position: 'relative',
  },
  notificationBadge: {
    position: 'absolute',
    top: 5,
    right: 5,
    backgroundColor: colors.error.red,
    borderRadius: borderRadius.full,
    minWidth: 16,
    height: 16,
    justifyContent: 'center',
    alignItems: 'center',
    paddingHorizontal: 3,
    borderWidth: 1,
    borderColor: colors.neutral.white,
  },
  notificationText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    color: colors.neutral.white,
    fontWeight: typography.weight.bold,
  },
  searchContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.card,
    marginHorizontal: spacing.xl,
    marginTop: spacing.lg,
    marginBottom: spacing.md,
    borderRadius: borderRadius.lg,
    paddingHorizontal: spacing.md,
    borderWidth: 1,
    borderColor: colors.border.default,
    ...shadows.xs,
  },
  searchIcon: {
    marginRight: spacing.sm,
  },
  searchInput: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
    paddingVertical: spacing.md,
  },
  clearButton: {
    paddingLeft: spacing.sm,
  },
  loadingContainer: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
  },
  listContent: {
    paddingHorizontal: spacing.xl,
    paddingBottom: spacing['2xl'],
    paddingTop: spacing.xs,
  },
  chatCard: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.neutral.white,
    borderRadius: borderRadius.lg,
    padding: spacing.md,
    marginBottom: spacing.md,
    borderWidth: 1,
    borderColor: colors.border.default,
    ...shadows.sm,
  },
  chatContent: {
    flex: 1,
    marginLeft: spacing.md,
  },
  chatHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: spacing.xs,
  },
  counterpartyName: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    flex: 1,
    marginRight: spacing.sm,
  },
  lastMessageTime: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  escrowDescription: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.secondary,
    marginBottom: spacing.sm,
  },
  chatSummary: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'flex-start',
    gap: spacing.md,
  },
  statusBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingHorizontal: spacing.sm,
    paddingVertical: spacing.xs,
    borderRadius: borderRadius.md,
  },
  statusText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
  },
  amountText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.primary.royalBlue,
  },
  unreadBadge: {
    backgroundColor: colors.error.red,
    borderRadius: borderRadius.full,
    minWidth: 20,
    height: 20,
    justifyContent: 'center',
    alignItems: 'center',
    paddingHorizontal: 4,
    marginLeft: 'auto',
  },
  unreadText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.neutral.white,
    fontWeight: typography.weight.bold,
  },
  // --- Empty State Styles ---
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
    marginBottom: spacing.sm,
  },
  emptySubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    paddingHorizontal: spacing['2xl'],
    lineHeight: 22,
  },
});