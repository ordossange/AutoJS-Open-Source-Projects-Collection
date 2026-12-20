import { ItemCategory } from '@prisma/client';

export interface Threshold {
  good: number;
  warning: number;
  critical: number;
}

export const MATCH_THRESHOLDS: Record<ItemCategory, Threshold> = {
  ELECTRONICS: {
    good: 0.9, // High bar (serial/IMEI primary)
    warning: 0.6, // Rescan recommended
    critical: 0.6, // Below = fraud alert
  },
  FASHION: {
    good: 0.8, // Lower bar (lighting variance)
    warning: 0.5,
    critical: 0.5,
  },
  BAGS: {
    good: 0.85, // Medium bar (clear features)
    warning: 0.55,
    critical: 0.55,
  },
  SHOES: {
    good: 0.85,
    warning: 0.55,
    critical: 0.55,
  },
  BEAUTY: {
    good: 0.75, // Lowest bar (small items, poor photos)
    warning: 0.45,
    critical: 0.45,
  },
  HOME: {
    good: 0.8,
    warning: 0.5,
    critical: 0.5,
  },
  FOOD: {
    good: 0.7, // Packaging changes fast
    warning: 0.4,
    critical: 0.4,
  },
  OTHER: {
    good: 0.8,
    warning: 0.5,
    critical: 0.5,
  },
};

// Fingerprint weights by category
export const FINGERPRINT_WEIGHTS: Record<
  ItemCategory,
  Record<string, number>
> = {
  ELECTRONICS: {
    serial: 0.4, // Serial/IMEI is PRIMARY
    clip: 0.2,
    color: 0.15,
    edge: 0.15,
    texture: 0.05,
    shape: 0.05,
  },
  FASHION: {
    serial: 0, // No serial
    clip: 0.25,
    color: 0.2,
    edge: 0.15,
    texture: 0.25, // Fabric texture key
    shape: 0.15,
  },
  BAGS: {
    serial: 0,
    clip: 0.25,
    color: 0.2,
    edge: 0.2, // Stitching patterns
    texture: 0.2,
    shape: 0.15,
  },
  SHOES: {
    serial: 0,
    clip: 0.25,
    color: 0.2,
    edge: 0.2,
    texture: 0.2,
    shape: 0.15,
  },
  BEAUTY: {
    serial: 0,
    clip: 0.3,
    color: 0.25,
    edge: 0.15,
    texture: 0.15,
    shape: 0.15,
  },
  HOME: {
    serial: 0,
    clip: 0.25,
    color: 0.2,
    edge: 0.2,
    texture: 0.2,
    shape: 0.15,
  },
  FOOD: {
    serial: 0,
    clip: 0.35,
    color: 0.25,
    edge: 0.15,
    texture: 0.1,
    shape: 0.15,
  },
  OTHER: {
    serial: 0,
    clip: 0.25,
    color: 0.2,
    edge: 0.2,
    texture: 0.2,
    shape: 0.15,
  },
};

// Budget phone models that need threshold adjustment
export const BUDGET_PHONES = ['Tecno', 'Infinix', 'Itel', 'Xiaomi Redmi'];

// Get adjusted threshold based on environmental factors
export function getAdjustedThreshold(
  category: ItemCategory,
  phoneModel: string,
  timeOfDay: number, // 0-23
  locationType?: string,
): Threshold {
  const base = { ...MATCH_THRESHOLDS[category] };

  // Poor camera quality phones (budget Android)
  if (BUDGET_PHONES.some((p) => phoneModel.includes(p))) {
    base.good -= 0.05;
    base.warning -= 0.05;
  }

  // Night photos (poor lighting)
  if (timeOfDay < 6 || timeOfDay > 19) {
    base.good -= 0.05;
    base.warning -= 0.05;
  }

  // Market vs mall (lighting quality)
  if (locationType?.toLowerCase().includes('market')) {
    base.good -= 0.03;
  }

  // Ensure minimums
  base.good = Math.max(base.good, 0.5);
  base.warning = Math.max(base.warning, 0.3);
  base.critical = Math.max(base.critical, 0.3);

  return base;
}
