export const ESCROW_TIMER_CONFIG = {
  development: {
    UNFUNDED_EXPIRY_MINUTES: 5,      // 5 min in dev
    UNSHIPPED_EXPIRY_MINUTES: 10,    // 10 min in dev
  },
  production: {
    UNFUNDED_EXPIRY_MINUTES: 1440,   // 24 hours
    UNSHIPPED_EXPIRY_MINUTES: 4320,  // 72 hours (3 days)
  },
};

export const getTimerConfig = () => {
  const env = process.env.NODE_ENV || 'development';
  return ESCROW_TIMER_CONFIG[env === 'production' ? 'production' : 'development'];
};