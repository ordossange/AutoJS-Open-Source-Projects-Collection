// apps/mobile/src/utils/errorHandler.ts
/**
 * Shared error message extraction utility
 * Used by both API client and auth service to ensure consistent error handling
 */

import { AxiosError } from 'axios';
import { ApiError } from '../types/api';

/**
 * Extract user-friendly error message from API error response
 * Handles all possible error structures from backend (NestJS)
 */
export const extractErrorMessage = (error: any): string => {
  // Handle Axios error response
  if (error.response) {
    const { data, status } = error.response;
    
    // Log for debugging (remove in production or use __DEV__ guard)
    if (__DEV__) {
      console.log('🔍 Error Response:', {
        status,
        data: JSON.stringify(data, null, 2),
      });
    }
    
    // Priority 1: data.message (string)
    if (data?.message && typeof data.message === 'string') {
      return data.message;
    }
    
    // Priority 2: data.message (array - NestJS validation)
    if (data?.message && Array.isArray(data.message)) {
      return data.message.join(', ');
    }
    
    // Priority 3: data.message (object with nested message)
    if (data?.message && typeof data.message === 'object') {
      if (data.message.message && typeof data.message.message === 'string') {
        return data.message.message;
      }
      // Try to extract first meaningful property
      const keys = Object.keys(data.message);
      if (keys.length > 0) {
        return String(data.message[keys[0]]);
      }
    }
    
    // Priority 4: data.error exists (alternative error field)
    if (data?.error && typeof data.error === 'string') {
      return data.error;
    }
    
    // Priority 5: Status-based default messages
    return getStatusMessage(status, data?.message);
  }
  
  // Handle network errors (no response from server)
  if (error.request) {
    if (error.code === 'ECONNABORTED') {
      return 'Request timeout. Please check your internet connection.';
    }
    if (error.code === 'ERR_NETWORK') {
      return 'Network error. Please check your internet connection.';
    }
    if (error.message?.includes('timeout')) {
      return 'Request timeout. Please try again.';
    }
    if (error.message?.includes('Network')) {
      return 'Could not connect to server. Please check your network.';
    }
    return 'Network error. Check your connection and try again.';
  }
  
  // Handle other errors
  if (error.code === 'ERR_BAD_REQUEST') {
    return 'Invalid request format. Please try again.';
  }
  
  // Fallback
  return error.message || 'An unexpected error occurred';
};

/**
 * Get user-friendly message based on HTTP status code
 */
const getStatusMessage = (status: number, fallback?: any): string => {
  switch (status) {
    case 400:
      return fallback || 'Invalid request. Please check your input.';
    case 401:
      return 'Authentication failed. Please log in again.';
    case 403:
      return 'You do not have permission to perform this action.';
    case 404:
      return fallback || 'The requested resource was not found.';
    case 409:
      return fallback || 'This resource already exists.';
    case 429:
      return 'Too many requests. Please try again later.';
    case 500:
      return 'Server error. Please try again later.';
    case 502:
      return 'Our servers are temporarily unavailable. Please try again in a few moments.';
    case 503:
      return 'Service maintenance in progress. Please try again shortly.';
    case 504:
      return 'Request timeout. The server took too long to respond.';
    default:
      return fallback || `Request failed with status ${status}`;
  }
};

/**
 * Convert error to structured ApiError object
 * Used by API client interceptor
 */
export const handleApiError = (error: any): ApiError => {
  if (__DEV__) {
    console.log('🔍 handleApiError:', {
      hasResponse: !!error.response,
      hasRequest: !!error.request,
      message: error.message,
      code: error.code,
    });
  }

  if (error.response) {
    const { data, status } = error.response;
    const errorMessage = extractErrorMessage(error);

    return {
      code: data?.code || `HTTP_${status}`,
      message: errorMessage,
      statusCode: status,
      details: data?.details || data,
    };
  }

  if (error.request) {
    const errorMessage = extractErrorMessage(error);
    
    return {
      code: error.code || 'NETWORK_ERROR',
      message: errorMessage,
      statusCode: 0,
    };
  }

  return {
    code: 'CLIENT_ERROR',
    message: error.message || 'An unexpected error occurred',
    statusCode: 0,
  };
};