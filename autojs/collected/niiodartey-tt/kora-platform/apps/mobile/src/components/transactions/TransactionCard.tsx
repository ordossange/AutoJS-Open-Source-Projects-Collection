// apps/mobile/src/components/transactions/TransactionCard.tsx
// COMPLETE REDESIGN: Premium transaction card using the new design system
// Phosphor icons, modern timeline, soft shadows, trust colors, proper GH₵ formatting

import React from 'react';
import { View, Text, TouchableOpacity, StyleSheet } from 'react-native';
import Avatar from '../atoms/Avatar';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

// Import icons individually with error handling
let Clock, Shield, Truck, Package, CheckCircle, AlertCircle, XCircle, ChevronRight;

try {
  const icons = require('phosphor-react-native');
  Clock = icons.Clock;
  Shield = icons.Shield;
  Truck = icons.Truck;
  Package = icons.Package;
  CheckCircle = icons.CheckCircle;
  AlertCircle = icons.AlertCircle;
  XCircle = icons.XCircle;
  ChevronRight = icons.ChevronRight;
} catch (e) {
  console.error('Error loading Phosphor icons:', e);
}

type BadgeStatus = 'pending' | 'funded' | 'shipped' | 'delivered' | 'completed' | 'disputed' | 'cancelled';

interface TransactionCardProps {
  id: string;
  itemDescription: string;
  amount: number;
  status: string;
  counterpartyName: string;
  counterpartyInitials: string;
  userRole: 'buyer' | 'seller';
  createdAt: string;
  onPress: () => void;
  showConnector?: boolean;
}

const formatCurrency = (value: number): string => {
  return new Intl.NumberFormat('en-GH', {
    style: 'currency',
    currency: 'GHS',
    minimumFractionDigits: 2,
  }).format(value);
};

const formatDate = (dateString: string): string => {
  const date = new Date(dateString);
  const now = new Date();
  const diffInHours = (now.getTime() - date.getTime()) / (1000 * 60 * 60);

  if (diffInHours < 1) {
    const minutes = Math.floor(diffInHours * 60);
    return `${minutes}m ago`;
  } else if (diffInHours < 24) {
    return `${Math.floor(diffInHours)}h ago`;
  } else if (diffInHours < 48) {
    return 'Yesterday';
  } else {
    return date.toLocaleDateString('en-GB', {
      day: 'numeric',
      month: 'short',
    });
  }
};

// Render the appropriate icon based on status
const renderStatusIcon = (status: string, size: number, color: string, weight: any) => {
  const iconProps = { size, color, weight };
  
  switch (status) {
    case 'PENDING':
      return Clock ? <Clock {...iconProps} /> : null;
    case 'FUNDED':
      return Shield ? <Shield {...iconProps} /> : null;
    case 'GOODS_SHIPPED':
      return Truck ? <Truck {...iconProps} /> : null;
    case 'GOODS_DELIVERED':
      return Package ? <Package {...iconProps} /> : null;
    case 'COMPLETED':
      return CheckCircle ? <CheckCircle {...iconProps} /> : null;
    case 'DISPUTED':
      return AlertCircle ? <AlertCircle {...iconProps} /> : null;
    case 'CANCELLED':
    case 'REFUNDED':
      return XCircle ? <XCircle {...iconProps} /> : null;
    default:
      return Clock ? <Clock {...iconProps} /> : null;
  }
};

const getStatusColor = (status: string): string => {
  switch (status) {
    case 'PENDING':
      return colors.primary.skyBlue;
    case 'FUNDED':
    case 'GOODS_SHIPPED':
    case 'GOODS_DELIVERED':
      return colors.primary.royalBlue;
    case 'COMPLETED':
      return colors.accent.mintSage;
    case 'DISPUTED':
      return colors.error.red;
    case 'CANCELLED':
    case 'REFUNDED':
      return colors.text.muted;
    default:
      return colors.primary.skyBlue;
  }
};

export default function TransactionCard({
  itemDescription,
  amount,
  status,
  counterpartyName,
  counterpartyInitials,
  userRole,
  createdAt,
  onPress,
  showConnector = true,
}: TransactionCardProps) {
  const statusColor = getStatusColor(status);

  return (
    <View style={styles.wrapper}>
      <View style={styles.timelineContainer}>
        <View style={[styles.timelineDot, { backgroundColor: statusColor }]}>
          {renderStatusIcon(status, 20, colors.neutral.white, 'light')}
        </View>
        {showConnector && <View style={styles.timelineConnector} />}
      </View>

      <TouchableOpacity style={styles.card} onPress={onPress} activeOpacity={0.85}>
        <View style={styles.header}>
          <Avatar initials={counterpartyInitials} size="md" />
          <View style={styles.headerContent}>
            <Text style={styles.counterpartyName}>{counterpartyName}</Text>
            <View style={styles.roleContainer}>
              <Text style={styles.roleText}>
                {userRole === 'buyer' ? 'Seller' : 'Buyer'}
              </Text>
            </View>
          </View>
          {ChevronRight && <ChevronRight size={20} color={colors.text.muted} weight="light" />}
        </View>

        <Text style={styles.itemDescription} numberOfLines={2}>
          {itemDescription}
        </Text>

        <View style={styles.footer}>
          <View style={styles.amountContainer}>
            <Text style={styles.amountLabel}>Transaction Amount</Text>
            <Text style={styles.amountValue}>{formatCurrency(amount)}</Text>
          </View>
          <View style={styles.dateContainer}>
            <Text style={styles.dateText}>{formatDate(createdAt)}</Text>
          </View>
        </View>
      </TouchableOpacity>
    </View>
  );
}

const styles = StyleSheet.create({
  wrapper: {
    flexDirection: 'row',
    paddingHorizontal: spacing.xl,
    marginBottom: spacing.md,
  },
  timelineContainer: {
    alignItems: 'center',
    marginRight: spacing.md,
  },
  timelineDot: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.sm,
  },
  timelineConnector: {
    width: 2,
    flex: 1,
    backgroundColor: colors.border.default,
    marginTop: spacing.xs,
  },
  card: {
    flex: 1,
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    ...shadows.sm,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: spacing.md,
  },
  headerContent: {
    flex: 1,
    marginLeft: spacing.md,
  },
  counterpartyName: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.xs,
  },
  roleContainer: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  roleText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  itemDescription: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    lineHeight: 22,
    marginBottom: spacing.lg,
  },
  footer: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-end',
    paddingTop: spacing.md,
    borderTopWidth: 1,
    borderTopColor: colors.border.default,
  },
  amountContainer: {
    flex: 1,
  },
  amountLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
    marginBottom: spacing.xs,
  },
  amountValue: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xl,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
  },
  dateContainer: {
    alignItems: 'flex-end',
  },
  dateText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
});