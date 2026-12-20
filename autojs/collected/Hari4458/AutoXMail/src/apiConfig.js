// Base API URL utility: uses VITE_API_URL environment variable if deployed separately,
// or defaults to empty string for relative proxy during local dev.
export const API_BASE = (import.meta.env.VITE_API_URL || '').replace(/\/+$/, '');
