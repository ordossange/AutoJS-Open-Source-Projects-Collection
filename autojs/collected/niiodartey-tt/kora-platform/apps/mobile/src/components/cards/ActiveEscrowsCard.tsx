// apps/mobile/src/components/cards/ActiveEscrowsCard.tsx
// COMPLETE REDESIGN: Premium, trust-focused Active Escrows Card using the new design system
// Soft shadows, modern typography, subtle gradient, Phosphor icons, accurate GH₵ formatting

import React from 'react';
import { View, Text, StyleSheet, TouchableOpacity } from 'react-native';
import { LinearGradient } from 'expo-linear-gradient';
import { ShieldIcon, EyeIcon } from 'phosphor-react-native';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface EscrowSummary {
  totalInEscrows: string | number;
  activeCount: number;
  breakdown: {
    PENDING: string | number;
    FUNDED: string | number;
    COMPLETED?: string | number;
    DISPUTED?: string | number;
    CANCELLED?: string | number;
  };
}

interface ActiveEscrowsCardProps {
  summary: EscrowSummary;
  onPress: () => void;
}

const formatCurrency = (value: string | number): string => {
  const num = typeof value === 'string' ? parseFloat(value) : value;
  if (isNaN(num)) return 'GH₵ 0.00';
  return new Intl.NumberFormat('en-GH', {
    style: 'currency',
    currency: 'GHS',
    minimumFractionDigits: 2,
  }).format(num);
};

export default function ActiveEscrowsCard({ summary, onPress }: ActiveEscrowsCardProps) {
  const total = typeof summary.totalInEscrows === 'string' 
    ? parseFloat(summary.totalInEscrows) 
    : summary.totalInEscrows;

  const hasPending = parseFloat(summary.breakdown.PENDING as string) > 0;
  const hasFunded = parseFloat(summary.breakdown.FUNDED as string) > 0;

  return (
    <TouchableOpacity onPress={onPress} activeOpacity={0.95}>
      <LinearGradient
        colors={[colors.primary.royalBlue, colors.primary.navy]}
        style={[styles.card, shadows.lg]}
        start={{ x: 0, y: 0 }}
        end={{ x: 1, y: 1 }}
      >
        <View style={styles.header}>
          <View style={styles.iconContainer}>
            <ShieldIcon size={24} color={colors.neutral.white} weight="light" />
          </View>
          <Text style={styles.label}>ACTIVE ESCROWS</Text>
        </View>

        <Text style={styles.amount}>{formatCurrency(total)}</Text>
        <Text style={styles.dealsText}>
          Locked in {summary.activeCount} {summary.activeCount === 1 ? 'deal' : 'deals'}
        </Text>

        {(hasPending || hasFunded) && (
          <View style={styles.breakdownRow}>
            {hasPending && (
              <View style={styles.breakdownItem}>
                <Text style={styles.breakdownLabel}>Pending</Text>
                <Text style={styles.breakdownValue}>
                  {formatCurrency(summary.breakdown.PENDING)}
                </Text>
              </View>
            )}
            {hasFunded && (
              <View style={styles.breakdownItem}>
                <Text style={styles.breakdownLabel}>Funded</Text>
                <Text style={styles.breakdownValue}>
                  {formatCurrency(summary.breakdown.FUNDED)}
                </Text>
              </View>
            )}
          </View>
        )}

        <TouchableOpacity style={styles.actionButton} onPress={onPress}>
          <EyeIcon size={20} color={colors.neutral.white} weight="light" />
          <Text style={styles.actionText}>View All Deals</Text>
        </TouchableOpacity>
      </LinearGradient>
    </TouchableOpacity>
  );
}

const styles = StyleSheet.create({
  card: {
    borderRadius: borderRadius.xl,
    padding: spacing.xl,
    marginHorizontal: spacing.xl,
    marginVertical: spacing.md,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: spacing.md,
  },
  iconContainer: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.md,
    backgroundColor: 'rgba(255, 255, 255, 0.15)',
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
    opacity: 0.9,
    textTransform: 'uppercase',
    letterSpacing: 0.5,
  },
  amount: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h1,
    fontWeight: typography.weight.bold,
    color: colors.neutral.white,
    marginBottom: spacing.xs,
  },
  dealsText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.neutral.white,
    opacity: 0.85,
    marginBottom: spacing.lg,
  },
  breakdownRow: {
    flexDirection: 'row',
    gap: spacing.xl,
    marginBottom: spacing.lg,
  },
  breakdownItem: {
    flex: 1,
  },
  breakdownLabel: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.neutral.white,
    opacity: 0.8,
    marginBottom: spacing.xs,
  },
  breakdownValue: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.lg,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
  actionButton: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: 'rgba(255, 255, 255, 0.15)',
    paddingHorizontal: spacing.lg,
    paddingVertical: spacing.md,
    borderRadius: borderRadius.lg,
    alignSelf: 'flex-start',
    gap: spacing.sm,
    ...shadows.sm,
  },
  actionText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.neutral.white,
  },
});