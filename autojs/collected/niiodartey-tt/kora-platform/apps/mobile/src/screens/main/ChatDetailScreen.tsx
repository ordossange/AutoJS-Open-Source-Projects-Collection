// apps/mobile/src/screens/main/ChatDetailScreen.tsx
// COMPLETE REDESIGN: Premium chat detail screen with fixed escrow header card
// ALL FIXES APPLIED: Real-time messages, correct ordering, typing indicator

import React, { useState, useEffect, useRef, useCallback } from 'react';
import {
  View,
  Text,
  FlatList,
  TextInput,
  TouchableOpacity,
  KeyboardAvoidingView,
  Platform,
  ActivityIndicator,
  StyleSheet,
  Animated,
  Dimensions,
  Keyboard,
  Alert,
} from 'react-native';
import { SafeAreaView, useSafeAreaInsets } from 'react-native-safe-area-context';
import { useNavigation, useRoute, RouteProp } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import {
  ArrowLeft,
  PaperPlaneTilt,
  ChatCircleDots,
} from 'phosphor-react-native';
import { MainStackParamList } from '../../navigation/types';
import { chatApi, ChatMessage, Chat } from '../../services/api/chat';
import { useAuthStore } from '../../store/authStore';
import { useNotificationStore } from '../../store/notificationStore';
import { useChatStore } from '../../store/chatStore';
import socketService from '../../services/socketService';
import MessageBubble from '../../components/chat/MessageBubble';
import TypingIndicator from '../../components/chat/TypingIndicator';
import PremiumModal from '../../components/modals/PremiumModal';
import Avatar from '../../components/atoms/Avatar';
import EscrowStatusCard from '../../components/cards/EscrowStatusCard';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

const { height: SCREEN_HEIGHT } = Dimensions.get('window');

type ChatDetailRouteProp = RouteProp<MainStackParamList, 'ChatDetail'>;
type ChatDetailNavigationProp = NativeStackNavigationProp<MainStackParamList, 'ChatDetail'>;

// --- Chat Detail Component ---
export default function ChatDetailScreen() {
  const navigation = useNavigation<ChatDetailNavigationProp>();
  const route = useRoute<ChatDetailRouteProp>();
  const { chatId } = route.params;
  const insets = useSafeAreaInsets();
  const flatListRef = useRef<FlatList<ChatMessage>>(null);
  const hasMarkedAsReadRef = useRef(false);
  const typingTimeoutRef = useRef<NodeJS.Timeout | null>(null);
  
  // Disable gestures to prevent accidental swipe-back
  useEffect(() => {
    navigation.setOptions({
      gestureEnabled: false,
      headerShown: false,
    });
  }, [navigation]);
  
  const { user } = useAuthStore();
  
  // Subscribe to chat store for real-time message updates
  const chatStoreMessages = useChatStore((state) => state.chats[chatId]?.messages || []);
  
  // Subscribe to typing state from chatStore
  const otherUserTyping = useChatStore((state) => {
    const chatState = state.chats[chatId];
    if (!chatState?.typingUsers || !user?.id) return false;
    
    // Check if anyone OTHER than current user is typing
    // typingUsers is a Set<string>
    const typingArray = Array.from(chatState.typingUsers);
    return typingArray.some(userId => userId !== user.id);
  });

  const [chat, setChat] = useState<Chat | null>(null);
  const [messages, setMessages] = useState<ChatMessage[]>([]);
  const [inputText, setInputText] = useState('');
  const [isLoading, setIsLoading] = useState(true);
  const [isSending, setIsSending] = useState(false);
  const [isTyping, setIsTyping] = useState(false);
  const [isModalVisible, setIsModalVisible] = useState(false);

  // Update typing state based on store
  useEffect(() => {
    console.log('👀 Typing state changed:', { otherUserTyping, chatId });
    setIsTyping(otherUserTyping);
  }, [otherUserTyping]);

  // --- Data Fetching ---
  const fetchChatDetails = useCallback(async () => {
    setIsLoading(true);
    try {
      const [chatData, messagesData] = await Promise.all([
        chatApi.getChat(chatId),
        chatApi.getChatMessages(chatId, 1, 50),
      ]);

      // CRITICAL FIX: Backend returns counterparty in participantsDetails.counterparty
      if (!chatData.counterparty && chatData.participantsDetails?.counterparty) {
        chatData.counterparty = chatData.participantsDetails.counterparty;
      } else if (!chatData.counterparty && user?.id) {
        // Fallback: derive from buyer/seller if participantsDetails is missing
        if (chatData.buyer && chatData.buyer.id !== user.id) {
          chatData.counterparty = chatData.buyer;
        } else if (chatData.seller && chatData.seller.id !== user.id) {
          chatData.counterparty = chatData.seller;
        } else {
          // Last resort fallback
          chatData.counterparty = {
            id: 'unknown',
            firstName: 'Unknown',
            lastName: 'User',
          };
        }
      }

      setChat(chatData);
      
      // CRITICAL FIX: Handle different possible response structures
      let messagesArray: ChatMessage[] = [];
      if (Array.isArray(messagesData)) {
        messagesArray = messagesData;
      } else if (messagesData?.data && Array.isArray(messagesData.data)) {
        messagesArray = messagesData.data;
      } else if (messagesData?.messages && Array.isArray(messagesData.messages)) {
        messagesArray = messagesData.messages;
      }
      
      // FIX #2: Sort messages by createdAt to ensure correct order (oldest first)
      const sortedMessages = messagesArray.sort((a, b) => 
        new Date(a.createdAt).getTime() - new Date(b.createdAt).getTime()
      );
      
      setMessages(sortedMessages);
      
      // Also update the chat store with initial messages
      useChatStore.getState().setMessages(chatId, sortedMessages);
      
    } catch (error) {
      console.error('❌ Failed to fetch chat details:', error);
      setIsModalVisible(true);
    } finally {
      setIsLoading(false);
    }
  }, [chatId, user?.id]);

  // --- Lifecycle and Side Effects ---
  useEffect(() => {
    console.log('🔍 ChatDetail mounted:', { chatId, socketConnected: socketService.isConnected() });
    fetchChatDetails();

    // Setup message listener for this specific chat
    const handleNewMessage = (data: any) => {
      console.log('📨 NEW MESSAGE EVENT:', { chatId: data.chatId, currentChatId: chatId, content: data.content });
      if (data.chatId === chatId) {
        console.log('✅ Message is for current chat, should appear in UI');
      }
    };

    const handleTypingEvent = (data: any) => {
      console.log('⌨️ TYPING EVENT RECEIVED:', { 
        chatId: data.chatId, 
        userId: data.userId, 
        isTyping: data.isTyping,
        currentChatId: chatId,
        currentUserId: user?.id 
      });
    };

    // Add temporary listeners to debug
    if (socketService.isConnected()) {
      socketService['socket']?.on('newMessage', handleNewMessage);
      socketService['socket']?.on('typing', handleTypingEvent);
    }

    // Mark as read and clear local count when entering the screen
    if (chatId && !hasMarkedAsReadRef.current) {
      hasMarkedAsReadRef.current = true;
      
      // Clear local unread count immediately for better UX
      const store = useNotificationStore.getState();
      if (store.clearUnread) {
        store.clearUnread('chat', chatId);
      }
      
      // Mark as read via socket if connected
      if (socketService.isConnected()) {
        socketService.markAsRead(chatId);
      }
    }
    
    // Join chat room for real-time updates
    if (socketService.isConnected()) {
      console.log('✅ Joining chat room:', chatId);
      socketService.joinChat(chatId);
    } else {
      console.warn('⚠️ Socket not connected, cannot join chat');
    }

    return () => {
      // Remove temporary listeners
      if (socketService.isConnected()) {
        socketService['socket']?.off('newMessage', handleNewMessage);
        socketService['socket']?.off('typing', handleTypingEvent);
      }
      
      // Leave chat room when unmounting
      if (socketService.isConnected()) {
        socketService.leaveChat(chatId);
        socketService.sendTyping(chatId, false);
      }
      
      // Clear typing timeout
      if (typingTimeoutRef.current) {
        clearTimeout(typingTimeoutRef.current);
      }
      
      // Reset the flag when component unmounts
      hasMarkedAsReadRef.current = false;
    };
  }, [chatId, fetchChatDetails]);

  // FIX #1: Sync messages from chat store (real-time updates from socket)
  useEffect(() => {
    console.log('📊 Store messages changed:', { 
      storeCount: chatStoreMessages.length, 
      localCount: messages.length,
      lastStoreMsg: chatStoreMessages[chatStoreMessages.length - 1]?.content 
    });
    
    if (chatStoreMessages.length > 0) {
      // Always update messages from store to ensure real-time sync
      setMessages(chatStoreMessages);
      
      // Auto-scroll to bottom when new messages arrive
      requestAnimationFrame(() => {
        flatListRef.current?.scrollToEnd({ animated: true });
      });
    }
  }, [chatStoreMessages]);

  // FIX #3: Handle input change with typing indicator
  const handleInputChange = (text: string) => {
    setInputText(text);
    
    console.log('⌨️ Input changed:', { textLength: text.length, socketConnected: socketService.isConnected() });
    
    // Send typing indicator
    if (socketService.isConnected() && text.trim().length > 0) {
      socketService.sendTyping(chatId, true);
      
      // Clear previous timeout
      if (typingTimeoutRef.current) {
        clearTimeout(typingTimeoutRef.current);
      }
      
      // Stop typing after 2 seconds of no input
      typingTimeoutRef.current = setTimeout(() => {
        console.log('⏰ Typing timeout - stopping typing indicator');
        socketService.sendTyping(chatId, false);
      }, 2000);
    } else if (text.trim().length === 0) {
      // Stop typing immediately when input is cleared
      if (typingTimeoutRef.current) {
        clearTimeout(typingTimeoutRef.current);
      }
      socketService.sendTyping(chatId, false);
    }
  };

  // --- Message Sending ---
  const handleSendMessage = async () => {
    const trimmedText = inputText.trim();
    if (!trimmedText || isSending) return;

    // Stop typing indicator when sending
    if (typingTimeoutRef.current) {
      clearTimeout(typingTimeoutRef.current);
    }
    socketService.sendTyping(chatId, false);

    setIsSending(true);
    setInputText('');
    Keyboard.dismiss();

    try {
        const tempId = `temp-${Date.now()}`;
        
        const tempMessage: ChatMessage = {
            id: tempId,
            chatId,
            senderId: user?.id || 'unknown',
            content: trimmedText,
            type: 'USER',
            createdAt: new Date().toISOString(),
        };
        
        // Optimistic update: Add the temporary message immediately
        setMessages(prev => [...prev, tempMessage]);
        setTimeout(() => flatListRef.current?.scrollToEnd({ animated: true }), 50);

        const sentMessage = await chatApi.sendMessage({
            chatId,
            content: trimmedText,
        });

        // Replace the temporary message with the server-confirmed message
        setMessages(prev => prev.map(msg => 
            msg.id === tempId ? sentMessage : msg
        ));
        
    } catch (error) {
      console.error('Failed to send message:', error);
      // Revert optimistic update
      setMessages(prev => prev.filter(msg => !msg.id.startsWith('temp-')));
      setInputText(trimmedText);
      Alert.alert('Error', 'Failed to send message. Please try again.');
    } finally {
      setIsSending(false);
    }
  };
  
  // --- Rendering Helpers ---
  const renderMessageItem = ({ item, index }: { item: ChatMessage; index: number }) => {
    const isUser = item.senderId === user?.id;
    
    // CRITICAL: Skip rendering "Escrow created" system messages since we show it fixed at top
    const isEscrowCreated = (item.type === 'SYSTEM' || item.type === 'ESCROW_EVENT') && 
                           item.content.toLowerCase().includes('escrow created');
    
    if (isEscrowCreated) {
      return null; // Don't render duplicate escrow created message
    }
    
    const prevMessage = index > 0 ? messages[index - 1] : null;
    const nextMessage = index < messages.length - 1 ? messages[index + 1] : null;
    
    // Check if messages are grouped (same sender, within 2 minutes)
    const isFirstInGroup = !prevMessage || prevMessage.senderId !== item.senderId;
    const isLastInGroup = !nextMessage || nextMessage.senderId !== item.senderId;
    
    // Show avatar only for last message in group (for other user)
    const showAvatar = !isUser && isLastInGroup;
    
    // Get counterparty initials
    const counterparty = chat?.counterparty || { firstName: 'Unknown', lastName: 'User' };
    const counterpartyInitials = `${counterparty.firstName?.charAt(0) || 'U'}${counterparty.lastName?.charAt(0) || ''}`.toUpperCase();
    const userInitials = user?.firstName && user?.lastName 
      ? `${user.firstName.charAt(0)}${user.lastName.charAt(0)}`.toUpperCase()
      : 'ME';
    
    return (
      <MessageBubble
        message={item}
        isOwnMessage={isUser}
        showAvatar={showAvatar}
        isFirstInGroup={isFirstInGroup}
        isLastInGroup={isLastInGroup}
        participantInitials={isUser ? userInitials : counterpartyInitials}
        isChatRead={chat?.unreadCount === 0}
      />
    );
  };
  
  const renderHeader = () => {
    if (!chat) return null;
    
    // CRITICAL FIX: Safely access counterparty with fallbacks
    const counterparty = chat.counterparty || { firstName: 'Unknown', lastName: 'User' };
    const escrow = chat.escrow || { status: 'PENDING', reference: 'N/A', itemDescription: 'Item', amount: 0 };
    
    const counterpartyInitials = `${counterparty.firstName?.charAt(0) || 'U'}${counterparty.lastName?.charAt(0) || ''}`.toUpperCase();
    
    const escrowDetailsPress = () => {
        navigation.navigate('EscrowDetail', { escrowId: chat.escrowId });
    };

    return (
      <View style={styles.header}>
        <View style={styles.headerTopBar}>
          <TouchableOpacity onPress={navigation.goBack} style={styles.backButton}>
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>
          
          <Avatar initials={counterpartyInitials} size="sm" />
          
          <View style={styles.headerTextContainer}>
            <Text style={styles.counterpartyName} numberOfLines={1}>
              {`${counterparty.firstName} ${counterparty.lastName || ''}`}
            </Text>
            <Text style={styles.escrowRef} numberOfLines={1}>
              Escrow: {escrow.reference}
            </Text>
          </View>
          
          <TouchableOpacity 
            onPress={escrowDetailsPress} 
            style={styles.detailsButton}
          >
            <Text style={styles.detailsButtonText}>Details</Text>
          </TouchableOpacity>
        </View>

        {/* Escrow Status Card */}
        <EscrowStatusCard
          status={escrow.status}
          itemDescription={escrow.itemDescription}
          amount={escrow.amount}
          onPress={escrowDetailsPress}
        />
      </View>
    );
  };

  if (isLoading) {
    return (
      <SafeAreaView style={styles.loadingContainer}>
        <ActivityIndicator size="large" color={colors.primary.royalBlue} />
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      {renderHeader()}
      
      <KeyboardAvoidingView
        style={styles.contentContainer}
        behavior={Platform.OS === 'ios' ? 'padding' : undefined}
        keyboardVerticalOffset={0}
      >
        {messages.length === 0 ? (
            <View style={styles.emptyContainer}>
                <View style={styles.emptyIconContainer}>
                    <ChatCircleDots size={40} color={colors.primary.royalBlue} weight="light" />
                </View>
                <Text style={styles.emptyTitle}>Chat Started</Text>
                <Text style={styles.emptySubtitle}>
                    This chat is now linked to your Kora escrow. Send the first message!
                </Text>
            </View>
        ) : (
            <>
              {/* Fixed "Escrow Created" banner at top */}
              {chat && (
                <View style={styles.fixedBanner}>
                  <Text style={styles.fixedBannerText}>
                    ESCROW CREATED: {chat.escrow.itemDescription.toUpperCase()} (GHS {chat.escrow.amount})
                  </Text>
                  <Text style={styles.fixedBannerTime}>
                    {new Date(chat.createdAt).toLocaleDateString('en-US', { 
                      month: 'short', 
                      day: 'numeric',
                      year: 'numeric'
                    })} at {new Date(chat.createdAt).toLocaleTimeString('en-US', { 
                      hour: '2-digit', 
                      minute: '2-digit' 
                    })}
                  </Text>
                </View>
              )}
              
              <FlatList
                ref={flatListRef}
                data={messages}
                keyExtractor={(item) => item.id}
                renderItem={renderMessageItem}
                contentContainerStyle={styles.messageList}
                showsVerticalScrollIndicator={false}
                onContentSizeChange={() => flatListRef.current?.scrollToEnd({ animated: false })}
                onLayout={() => flatListRef.current?.scrollToEnd({ animated: false })}
              />
            </>
        )}
        
        {/* FIX #3: Show typing indicator with counterparty name */}
        {isTyping && (
          <TypingIndicator 
            userName={chat?.counterparty?.firstName || 'User'} 
          />
        )}

        {/* Message Input - Fixed at bottom */}
        <View style={styles.inputContainer}>
          <View style={styles.inputRow}>
            <View style={styles.inputWrapper}>
              <TextInput
                style={styles.input}
                placeholder="Type a message..."
                placeholderTextColor={colors.text.muted}
                value={inputText}
                onChangeText={handleInputChange}
                multiline
                maxLength={1000}
                onFocus={() => setTimeout(() => flatListRef.current?.scrollToEnd({ animated: true }), 100)}
                editable={!isSending}
              />
            </View>
            <TouchableOpacity 
              style={[styles.sendButton, { opacity: inputText.trim().length > 0 && !isSending ? 1 : 0.5 }]}
              onPress={handleSendMessage}
              disabled={inputText.trim().length === 0 || isSending}
            >
              {isSending ? (
                  <ActivityIndicator size="small" color={colors.neutral.white} />
              ) : (
                  <PaperPlaneTilt size={24} color={colors.neutral.white} weight="fill" />
              )}
            </TouchableOpacity>
          </View>
        </View>

      </KeyboardAvoidingView>

      <PremiumModal
        visible={isModalVisible}
        type="error"
        title="Chat Error"
        message="Could not load chat details. The chat may not exist or an API error occurred."
        primaryButtonText="Go Back"
        onPrimaryPress={() => {
            setIsModalVisible(false);
            navigation.goBack();
        }}
        onClose={() => {
            if (isModalVisible) {
              setIsModalVisible(false);
              navigation.goBack();
            }
        }}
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
    backgroundColor: colors.neutral.white,
  },
  contentContainer: {
    flex: 1,
  },
  // --- Fixed Banner Styles ---
  fixedBanner: {
    backgroundColor: colors.background.glass,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
    paddingVertical: spacing.sm,
    paddingHorizontal: spacing.xl,
    alignItems: 'center',
  },
  fixedBannerText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.secondary,
    textAlign: 'center',
    textTransform: 'uppercase',
  },
  fixedBannerTime: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    color: colors.text.muted,
    textAlign: 'center',
    marginTop: spacing.xs / 2,
  },
  // --- Header Styles ---
  header: {
    backgroundColor: colors.neutral.white,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  headerTopBar: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.md,
  },
  backButton: {
    marginRight: spacing.md,
  },
  headerTextContainer: {
    flex: 1,
    marginLeft: spacing.md,
  },
  counterpartyName: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  escrowRef: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  detailsButton: {
    paddingHorizontal: spacing.sm,
    paddingVertical: spacing.xs,
    borderRadius: borderRadius.md,
    backgroundColor: colors.primary.royalBlue,
  },
  detailsButtonText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
  // --- Message List Styles ---
  messageList: {
    paddingHorizontal: spacing.xl,
    paddingTop: spacing.md,
    paddingBottom: spacing.lg,
    flexGrow: 1,
  },
  // --- Empty State Styles ---
  emptyContainer: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    paddingHorizontal: spacing.xl,
  },
  emptyIconContainer: {
    width: 96,
    height: 96,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: spacing.xl,
  },
  emptyTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    textAlign: 'center',
    marginBottom: spacing.xs,
  },
  emptySubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
  },
  // --- Input Styles ---
  inputContainer: {
    backgroundColor: colors.neutral.white,
    borderTopWidth: 1,
    borderTopColor: colors.border.default,
    paddingHorizontal: spacing.xl,
    paddingTop: spacing.md,
    paddingBottom: Platform.OS === 'ios' ? spacing.md : spacing.lg,
  },
  inputRow: {
    flexDirection: 'row',
    alignItems: 'flex-end',
    gap: spacing.md,
  },
  inputWrapper: {
    flex: 1,
    backgroundColor: colors.background.glass,
    borderRadius: borderRadius.xl,
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.md,
    maxHeight: 120,
    borderWidth: 1,
    borderColor: colors.border.default,
  },
  input: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
    lineHeight: 20,
    padding: 0,
    margin: 0,
  },
  sendButton: {
    width: 48,
    height: 48,
    borderRadius: borderRadius.full,
    backgroundColor: colors.primary.royalBlue,
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.sm,
  },
});