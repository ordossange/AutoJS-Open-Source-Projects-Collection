import axios from 'axios';
import WebApp from '@twa-dev/sdk';

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL || 'http://localhost:3001';

export const api = axios.create({
  baseURL: BACKEND_URL,
});

api.interceptors.request.use((config) => {
  // Inject Telegram initData for validation
  if (WebApp.initData) {
    config.headers['x-telegram-init-data'] = WebApp.initData;
  }
  return config;
});

// Admin validation uses internal api key for testing, or we just trust the initData logic for real bot users
// For testing locally without Telegram, you can set headers manually if needed.
