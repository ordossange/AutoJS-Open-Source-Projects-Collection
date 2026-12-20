'use client';
import { create } from 'zustand';

export const useAuthStore = create((set) => ({
  user: null,
  token: null,
  isLoading: false,

  init: () => {
    if (typeof window !== 'undefined') {
      const token = localStorage.getItem('axp_token');
      const user = localStorage.getItem('axp_user');
      if (token && user) {
        set({ token, user: JSON.parse(user) });
      }
    }
  },

  setAuth: (token, user) => {
    if (typeof window !== 'undefined') {
      localStorage.setItem('axp_token', token);
      localStorage.setItem('axp_user', JSON.stringify(user));
    }
    set({ token, user });
  },

  logout: () => {
    if (typeof window !== 'undefined') {
      localStorage.removeItem('axp_token');
      localStorage.removeItem('axp_user');
    }
    set({ user: null, token: null });
  },

  isAuthenticated: () => {
    if (typeof window !== 'undefined') {
      return !!localStorage.getItem('axp_token');
    }
    return false;
  },
}));
