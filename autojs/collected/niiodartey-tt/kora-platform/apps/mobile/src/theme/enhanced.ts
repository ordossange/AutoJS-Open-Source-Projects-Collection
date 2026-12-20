// apps/mobile/src/theme/enhanced.ts
/**
 * ENHANCED DESIGN TOKENS FOR KORA
 * Premium fintech aesthetic with glassmorphism and modern spacing
 */

export const enhancedColors = {
  // Glass effects
  glass: {
    white: 'rgba(255, 255, 255, 0.9)',
    whiteSoft: 'rgba(255, 255, 255, 0.7)',
    whiteLight: 'rgba(255, 255, 255, 0.5)',
    dark: 'rgba(0, 0, 0, 0.6)',
    darkSoft: 'rgba(0, 0, 0, 0.4)',
    primary: 'rgba(99, 102, 241, 0.15)',
    success: 'rgba(34, 197, 94, 0.15)',
    warning: 'rgba(245, 158, 11, 0.15)',
    error: 'rgba(239, 68, 68, 0.15)',
  },

  // Gradient backgrounds
  gradients: {
    primary: ['#6366F1', '#8B5CF6'],
    success: ['#22C55E', '#16A34A'],
    premium: ['#3B82F6', '#8B5CF6', '#EC4899'],
    dark: ['#111827', '#1F2937'],
  },

  // Status rings (for avatars)
  statusRing: {
    online: '#22C55E',
    offline: '#9CA3AF',
    away: '#F59E0B',
    busy: '#EF4444',
  },

  // Fintech brand colors
  brand: {
    primary: '#6366F1',
    primaryLight: '#818CF8',
    primaryDark: '#4F46E5',
    accent: '#8B5CF6',
    accentLight: '#A78BFA',
  },

  // Transaction states
  transactionStates: {
    pending: {
      bg: '#FEF3C7',
      border: '#FCD34D',
      text: '#92400E',
      icon: '#F59E0B',
    },
    funded: {
      bg: '#DBEAFE',
      border: '#93C5FD',
      text: '#1E40AF',
      icon: '#3B82F6',
    },
    completed: {
      bg: '#D1FAE5',
      border: '#6EE7B7',
      text: '#065F46',
      icon: '#10B981',
    },
    disputed: {
      bg: '#FEE2E2',
      border: '#FCA5A5',
      text: '#991B1B',
      icon: '#EF4444',
    },
    cancelled: {
      bg: '#F3F4F6',
      border: '#D1D5DB',
      text: '#374151',
      icon: '#6B7280',
    },
  },

  // ADDED: Missing base color exports required by components
  background: {
    default: '#F9FAFB',
  },
  text: {
    primary: '#111827',
    secondary: '#6B7280',
    inverse: '#FFFFFF',
  },
  white: '#FFFFFF',
  gray: {
    50: '#F9FAFB',
    100: '#F3F4F6',
    200: '#E5E7EB',
    500: '#6B7280',
    600: '#4B5563',
    900: '#111827',
  },
  primary: {
    50: '#EEF2FF',
    500: '#6366F1',
    600: '#4F46E5',
    900: '#312E81',
  },
  success: {
    50: '#D1FAE5',
    500: '#10B981',
    700: '#047857',
  },
  warning: {
    50: '#FEF3C7',
    500: '#F59E0B',
    700: '#B45309',
  },
  error: {
    500: '#EF4444',
  },
};

export const enhancedShadows = {
  // Elevated cards
  sm: {
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 1 },
    shadowOpacity: 0.05,
    shadowRadius: 2,
    elevation: 2,
  },
  md: {
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 4 },
    shadowOpacity: 0.08,
    shadowRadius: 6,
    elevation: 4,
  },
  lg: {
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 8 },
    shadowOpacity: 0.12,
    shadowRadius: 12,
    elevation: 8,
  },
  xl: {
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 12 },
    shadowOpacity: 0.15,
    shadowRadius: 16,
    elevation: 12,
  },

  // Colored shadows for premium feel
  primary: {
    shadowColor: '#6366F1',
    shadowOffset: { width: 0, height: 4 },
    shadowOpacity: 0.2,
    shadowRadius: 8,
    elevation: 6,
  },
  success: {
    shadowColor: '#22C55E',
    shadowOffset: { width: 0, height: 4 },
    shadowOpacity: 0.2,
    shadowRadius: 8,
    elevation: 6,
  },
};

export const enhancedSpacing = {
  xs: 4,
  sm: 8,
  md: 12,
  lg: 16,
  xl: 24,
  '2xl': 32,
  '3xl': 48,
  '4xl': 64,

  // Component-specific
  cardPadding: 20,
  screenPadding: 20,
  sectionGap: 24,
};

export const enhancedTypography = {
  // Font sizes with clear hierarchy
  fontSize: {
    xs: 10,
    sm: 12,
    base: 14,
    md: 16,
    lg: 18,
    xl: 20,
    '2xl': 24,
    '3xl': 30,
    '4xl': 36,
    '5xl': 48,
  },

  // Font weights
  weight: {
    light: '300' as const,
    regular: '400' as const,
    medium: '500' as const,
    semibold: '600' as const,
    bold: '700' as const,
    extrabold: '800' as const,
  },

  // ADDED: Missing fontWeight export (duplicates weight for compatibility)
  fontWeight: {
    regular: '400' as const,
    medium: '500' as const,
    semibold: '600' as const,
    bold: '700' as const,
  },

  // Line heights
  lineHeight: {
    tight: 1.2,
    normal: 1.5,
    relaxed: 1.75,
    loose: 2,
  },

  // Letter spacing
  letterSpacing: {
    tighter: -0.5,
    tight: -0.25,
    normal: 0,
    wide: 0.5,
    wider: 1,
  },
};

export const enhancedBorderRadius = {
  xs: 4,
  sm: 8,
  md: 12,
  lg: 16,
  xl: 20,
  '2xl': 24,
  '3xl': 32,
  full: 9999,
};

export const avatarSizes = {
  xs: 24,
  sm: 32,
  md: 40,
  lg: 48,
  xl: 64,
  '2xl': 80,
  '3xl': 96,
  '4xl': 128,
};

export const iconSizes = {
  xs: 12,
  sm: 16,
  md: 20,
  lg: 24,
  xl: 32,
  '2xl': 40,
};

// Animation durations
export const animationDurations = {
  fast: 150,
  normal: 250,
  slow: 350,
  verySlow: 500,
};

// Animation easings
export const animationEasings = {
  easeIn: [0.4, 0, 1, 1],
  easeOut: [0, 0, 0.2, 1],
  easeInOut: [0.4, 0, 0.2, 1],
  spring: [0.68, -0.55, 0.265, 1.55],
};

// Z-index layers
export const zIndex = {
  base: 0,
  dropdown: 1000,
  sticky: 1100,
  fixed: 1200,
  modal: 1300,
  popover: 1400,
  toast: 1500,
};

export const enhancedTheme = {
  colors: enhancedColors,
  shadows: enhancedShadows,
  spacing: enhancedSpacing,
  typography: enhancedTypography,
  borderRadius: enhancedBorderRadius,
  avatarSizes,
  iconSizes,
  animationDurations,
  animationEasings,
  zIndex,
};

export type EnhancedTheme = typeof enhancedTheme;