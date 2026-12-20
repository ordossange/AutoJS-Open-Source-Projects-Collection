// apps/mobile/src/components/chat/MessageBubble.tsx
// COMPLETE REDESIGN: Premium message bubble using the new design system
// Phosphor read receipts, modern grouping radii, trust colors, soft shadows

import React from 'react';
import { View, Text, StyleSheet } from 'react-native';
import { Check, Checks } from 'phosphor-react-native';
import { ChatMessage } from '../../services/api/chat';
import Avatar from '../atoms/Avatar';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface MessageBubbleProps {
  message: ChatMessage;
  isOwnMessage: boolean;
  showAvatar: boolean;
  isFirstInGroup: boolean;
  isLastInGroup: boolean;
  participantInitials?: string;
  isChatRead?: boolean; // Whether the entire chat has been read by counterparty
}

const formatTime = (isoString: string): string => {
  if (!isoString) return '';
  
  const date = new Date(isoString);
  if (isNaN(date.getTime())) return '';
  
  return date.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
};

export default function MessageBubble({
  message,
  isOwnMessage,
  showAvatar,
  isFirstInGroup,
  isLastInGroup,
  participantInitials,
  isChatRead = false,
}: MessageBubbleProps) {
  const isSystem = message.type === 'SYSTEM' || message.type === 'ESCROW_EVENT';

  // Read receipt logic
  // Individual message readAt OR if the entire chat has been read (unreadCount = 0)
  const isRead = Boolean(message.readAt) || isChatRead;
  const isDelivered = true; // Assume delivered if it exists

  if (isSystem) {
    return (
      <View style={styles.systemContainer}>
        <View style={styles.systemBubble}>
          <Text style={styles.systemText}>{message.content.toUpperCase()}</Text>
          <Text style={styles.systemTimestamp}>{formatTime(message.createdAt)}</Text>
        </View>
      </View>
    );
  }

  // Dynamic border radius for message grouping
  const baseRadius = borderRadius.lg;
  const smallRadius = 6;

  const bubbleStyle = [
    styles.bubble,
    isOwnMessage ? styles.myBubble : styles.otherBubble,
    {
      borderTopLeftRadius: isOwnMessage
        ? baseRadius
        : isFirstInGroup
        ? baseRadius
        : smallRadius,
      borderTopRightRadius: isOwnMessage
        ? isFirstInGroup
          ? baseRadius
          : smallRadius
        : baseRadius,
      borderBottomLeftRadius: isOwnMessage
        ? baseRadius
        : isLastInGroup
        ? baseRadius
        : smallRadius,
      borderBottomRightRadius: isOwnMessage
        ? isLastInGroup
          ? baseRadius
          : smallRadius
        : baseRadius,
    },
  ];

  return (
    <View style={[
      styles.messageContainer,
      isOwnMessage ? styles.myMessageContainer : styles.otherMessageContainer,
    ]}>
      {/* Avatar for other user - LEFT SIDE */}
      {!isOwnMessage && showAvatar && (
        <Avatar initials={participantInitials || '??'} size="xs" style={styles.otherAvatar} />
      )}

      {/* Placeholder for alignment when no avatar */}
      {!isOwnMessage && !showAvatar && <View style={styles.avatarSpacer} />}

      <View style={styles.bubbleWrapper}>
        <View style={bubbleStyle}>
          <Text style={[
            styles.messageText,
            isOwnMessage ? styles.myMessageText : styles.otherMessageText,
          ]}>
            {message.content}
          </Text>

          {/* Meta: time + read receipt */}
          <View style={styles.metaRow}>
            <Text style={[
              styles.timestamp,
              isOwnMessage ? styles.myTimestamp : styles.otherTimestamp,
            ]}>
              {formatTime(message.createdAt)}
            </Text>

            {isOwnMessage && (
              <View style={styles.readReceipt}>
                <Checks 
                  size={14} 
                  color={isRead ? colors.success.green : 'rgba(255, 255, 255, 0.8)'} 
                  weight="bold" 
                />
              </View>
            )}
          </View>
        </View>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  messageContainer: {
    flexDirection: 'row',
    marginVertical: spacing.xs,
    alignItems: 'flex-end',
    paddingHorizontal: 0,
  },
  myMessageContainer: {
    justifyContent: 'flex-end',
    alignSelf: 'flex-end',
    paddingLeft: '15%',
  },
  otherMessageContainer: {
    justifyContent: 'flex-start',
    alignSelf: 'flex-start',
    paddingRight: '15%',
  },
  otherAvatar: {
    marginRight: spacing.sm,
    flexShrink: 0,
  },
  avatarSpacer: {
    width: 32 + spacing.sm,
    flexShrink: 0,
  },
  bubbleWrapper: {
    maxWidth: '70%',
    alignSelf: 'flex-start',
  },
  bubble: {
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.md,
    ...shadows.sm,
    alignSelf: 'flex-start',
  },
  myBubble: {
    backgroundColor: colors.primary.royalBlue,
  },
  otherBubble: {
    backgroundColor: colors.background.card,
    borderWidth: 1,
    borderColor: colors.border.default,
  },
  messageText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    lineHeight: 22,
  },
  myMessageText: {
    color: colors.neutral.white,
  },
  otherMessageText: {
    color: colors.text.primary,
  },
  metaRow: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginTop: spacing.xs,
  },
  timestamp: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
  },
  myTimestamp: {
    color: 'rgba(255, 255, 255, 0.7)',
  },
  otherTimestamp: {
    color: colors.text.muted,
  },
  readReceipt: {
    flexShrink: 0,
  },
  systemContainer: {
    alignItems: 'center',
    paddingVertical: spacing.md,
    marginVertical: spacing.xs,
  },
  systemBubble: {
    backgroundColor: colors.background.glass,
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.sm,
    borderRadius: borderRadius.full,
    borderWidth: 1,
    borderColor: colors.border.default,
  },
  systemText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.secondary,
    textAlign: 'center',
    textTransform: 'uppercase',
  },
  systemTimestamp: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    color: colors.text.muted,
    textAlign: 'center',
    marginTop: spacing.xs / 2,
  },
});