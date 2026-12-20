import { colors } from './colors';
import { typography } from './typography';
import { spacing } from './spacing';
import { shadows } from './shadows';

export const theme = {
  colors,
  typography,
  spacing,
  shadows,
  
  // Border Radius
  borderRadius: {
    sm: 8,
    md: 12,
    lg: 16,
    xl: 20,
    full: 9999,
  },
  
  // Dimensions
  buttonHeight: {
    sm: 40,
    md: 48,
    lg: 56,
  },
  
  inputHeight: {
    default: 56,
  },
  
  iconSize: {
    xs: 16,
    sm: 20,
    md: 24,
    lg: 40,
    xl: 64,
  },
};

export type Theme = typeof theme;

// Export individual modules
export * from './colors';
export * from './typography';
export * from './spacing';
export * from './shadows';