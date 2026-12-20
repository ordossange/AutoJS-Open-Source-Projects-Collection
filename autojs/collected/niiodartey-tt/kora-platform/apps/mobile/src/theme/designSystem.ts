// apps/mobile/src/theme/designSystem.ts
// This is a new file defining the design system tokens for the redesign.
// All screens will import from here instead of 'enhanced' theme.

export const colors = {
  primary: {
    navy: '#0D1B2A', // Deep Navy for security, authority
    royalBlue: '#1F4E79', // Royal Blue for trust, stability
    skyBlue: '#A7D3F7', // Sky Blue for clarity, transparency
  },
  neutral: {
    grey: '#F3F4F6', // Neutral Grey for honesty, openness
    white: '#FFFFFF', // White for transparency
  },
  accent: {
    mintSage: '#B5E2C3', // Mint/Sage for safety & calm
  },
  success: {
    green: '#10B981', // Success green for completed states
  },
  warning: {
    yellow: '#FFC300', // Clear yellow for warnings/pending states
  },
  error: {
    red: '#E54335', // Error Red for precise danger
  },
  text: {
    primary: '#0D1B2A', // Navy for main text
    secondary: '#1F4E79', // Royal Blue for subtitles
    muted: '#6B7280', // Muted grey (kept for compatibility, but aligned)
    white: '#FFFFFF',
  },
  background: {
    default: '#F3F4F6', // Neutral Grey background
    card: '#FFFFFF', // White cards
    glass: 'rgba(255, 255, 255, 0.8)', // Glass effect
  },
  border: {
    default: '#E5E7EB', // Light grey borders
    focus: '#1F4E79', // Royal Blue focus
    error: '#E54335', // Error borders
  },
};

export const typography = {
  fontFamily: 'Inter', // Chosen typography: Inter
  fontSize: {
    h1: 28, // H1: 28 / 700
    h2: 22, // H2: 22 / 600
    label: 14, // Label: 14 / 500
    body: 15, // Body: 15 / 400
    caption: 12, // Caption: 12 / 400
    xl: 20,
    lg: 18,
    base: 16,
    sm: 14,
    xs: 12,
  },
  weight: {
    bold: '700',
    semibold: '600',
    medium: '500',
    regular: '400',
  },
};

export const spacing = {
  xs: 4,
  sm: 8,
  md: 12,
  lg: 16,
  xl: 24,
  '2xl': 32,
  '3xl': 40,
};

export const borderRadius = {
  sm: 8,
  md: 12,
  lg: 16,
  xl: 20, // Soft radii: 20px–28px
  '2xl': 24,
  full: 9999,
};

export const shadows = {
  sm: {
    shadowColor: '#000000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.08, // Soft shadows: rgba(0,0,0,0.08-0.12)
    shadowRadius: 4,
    elevation: 2,
  },
  md: {
    shadowColor: '#000000',
    shadowOffset: { width: 0, height: 4 },
    shadowOpacity: 0.1,
    shadowRadius: 6,
    elevation: 4,
  },
  lg: {
    shadowColor: '#000000',
    shadowOffset: { width: 0, height: 6 },
    shadowOpacity: 0.12,
    shadowRadius: 8,
    elevation: 6,
  },
};

export const icons = {
  // Phosphor Icons (Light style) - Import from 'phosphor-react-native/src/icons/Name'
  // Usage: <ArrowLeftIcon size={24} weight="light" color={colors.primary.navy} />
  // All icons must be Phosphor equivalents.
};

// Interaction Rules (for developer handoff):
// - OTP auto-advance: On digit entry, focus next input with 150ms delay.
// - Button pressed states: Scale 0.98, opacity 0.9, 100ms transition.
// - Keypad animations: Scale 0.95 on press, spring animation (expo use Reanimated).
// - Error shake: Horizontal shake 10px, 3 cycles, 300ms (Reanimated).
// - Biometric modal transitions: Fade in 200ms, scale from 0.95.
// - Grid system: 8px base unit, all paddings/margins multiples of 8.
// - States:
//   - Default: Normal colors.
//   - Focus: Border color to royalBlue, shadow md.
//   - Error: Border error.red, text error.red, shake on show.
//   - Disabled: Opacity 0.5, no interactions.
//   - Loading: Spinner with muted text.

// Component Library (for handoff):
// Inputs: Border 2px default, focus royalBlue, error red. Padding md horizontal, lg vertical. Font body/regular.
// Cards: Bg white, radius xl, shadow sm, padding lg.
// Buttons: Bg royalBlue, text white, radius lg, padding lg vertical, fullWidth option. Loading: Spinner replace text.
// Modals: Bg white, radius 2xl top, shadow lg, padding 2xl.
// Numeric Keypad: Circular buttons (radius full), size 72x72, shadow sm, press scale.
// OTP Fields: 48x56 boxes, border 2px, radius lg, focus skyBlue shadow.
// Country Selector: Pill bg white, radius lg, shadow sm, padding md.
// Biometric Prompts: Radial bg behind icon (use View with radial gradient or image), icon size 64.