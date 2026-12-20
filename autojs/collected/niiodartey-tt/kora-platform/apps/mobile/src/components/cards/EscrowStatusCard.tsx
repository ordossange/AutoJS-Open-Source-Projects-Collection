// apps/mobile/src/components/cards/EscrowStatusCard.tsx
import React from 'react';
import { View, Text, TouchableOpacity, StyleSheet } from 'react-native';
import {
  Clock,
  Shield,
  CheckCircle,
  AlertCircle,
  XCircle,
  Package,
  Money,
} from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface EscrowStatusCardProps {
  status: string;
  itemDescription: string;
  amount: number;
  onPress?: () => void;
}

const getEscrowStatusConfig = (status: string) => {
  switch (status) {
    case 'PENDING':
      return { text: 'Unfunded', icon: Clock, color: colors.primary.skyBlue };
    case 'FUNDED':
      return { text: 'Secured', icon: Shield, color: colors.primary.royalBlue };
    case 'COMPLETED':
      return { text: 'Released', icon: CheckCircle, color: colors.accent.mintSage };
    case 'DISPUTED':
      return { text: 'Disputed', icon: AlertCircle, color: colors.warning.yellow };
    case 'CANCELLED':
      return { text: 'Cancelled', icon: XCircle, color: colors.error.red };
    default:
      return { text: 'Active', icon: Package, color: colors.text.muted };
  }
};

const formatCurrency = (value: number): string => {
  return new Intl.NumberFormat('en-GH', {
    style: 'currency',
    currency: 'GHS',
    minimumFractionDigits: 0,
  }).format(value);
};

export default function EscrowStatusCard({
  status,
  itemDescription,
  amount,
  onPress,
}: EscrowStatusCardProps) {
  const statusConfig = getEscrowStatusConfig(status);
  const StatusIcon = statusConfig.icon;

  const Wrapper = onPress ? TouchableOpacity : View;

  return (
    <Wrapper
      style={styles.statusBar}
      onPress={onPress}
      activeOpacity={onPress ? 0.8 : 1}
    >
      <View style={[styles.statusIndicator, { backgroundColor: statusConfig.color }]}>
        <StatusIcon size={16} color={colors.neutral.white} weight="fill" />
      </View>
      <View style={styles.statusBarContent}>
        <Text style={styles.statusBarText} numberOfLines={1}>
          {statusConfig.text.toUpperCase()}: {itemDescription.toUpperCase()}
        </Text>
      </View>
      <View style={styles.statusBarAmount}>
        <Money
          size={16}
          color={colors.neutral.white}
          weight="fill"
          style={{ marginRight: spacing.xs }}
        />
        <Text style={styles.statusBarAmountText}>{formatCurrency(amount)}</Text>
      </View>
    </Wrapper>
  );
}

const styles = StyleSheet.create({
  statusBar: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.primary.royalBlue,
    paddingVertical: spacing.sm,
    paddingHorizontal: spacing.xl,
    ...shadows.sm,
  },
  statusIndicator: {
    width: 24,
    height: 24,
    borderRadius: borderRadius.full,
    justifyContent: 'center',
    alignItems: 'center',
  },
  statusBarContent: {
    flex: 1,
    marginLeft: spacing.md,
  },
  statusBarText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.bold,
    color: colors.neutral.white,
    textTransform: 'uppercase',
  },
  statusBarAmount: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: 'rgba(255, 255, 255, 0.2)',
    borderRadius: borderRadius.sm,
    paddingHorizontal: spacing.sm,
    paddingVertical: 2,
    marginLeft: spacing.md,
  },
  statusBarAmountText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.bold,
    color: colors.neutral.white,
  },
});