// apps/mobile/App.tsx
import React, { useEffect, useRef } from 'react';
import { StatusBar } from 'expo-status-bar';
import { AppState, AppStateStatus } from 'react-native';
import { GestureHandlerRootView } from 'react-native-gesture-handler';

import AppNavigator from './src/navigation/AppNavigator';
import { useAuthStore } from './src/store/authStore';
import { useNotificationStore } from './src/store/notificationStore';
import socketService from './src/services/socketService';
import pushNotificationService from './src/services/pushNotificationService';
import { useNetworkStatus } from './src/hooks/useNetworkStatus';
import OfflineBanner from './src/components/ui/OfflineBanner';
import ErrorBoundary from './src/components/ErrorBoundary';

export default function App() {
  const { isAuthenticated } = useAuthStore();
  const { isOffline } = useNetworkStatus();
  const { loadUnreadCounts, getTotalUnread, incrementUnread } = useNotificationStore();
  const appState = useRef(AppState.currentState);
  const socketRetryTimer = useRef<NodeJS.Timeout | null>(null);

  useEffect(() => {
    if (isAuthenticated && !isOffline) {
      // Initialize push notifications
      initializePushNotifications();

      // Connect to WebSocket with retry
      connectWebSocket();

      // Load initial unread counts
      loadUnreadCounts();
    } else {
      // Disconnect when logged out
      socketService.disconnect();
      if (socketRetryTimer.current) {
        clearInterval(socketRetryTimer.current);
        socketRetryTimer.current = null;
      }
    }

    // Cleanup on unmount
    return () => {
      if (socketRetryTimer.current) {
        clearInterval(socketRetryTimer.current);
      }
    };
  }, [isAuthenticated, isOffline]);

  const initializePushNotifications = async () => {
    try {
      // CRITICAL FIX: Use correct method name - initialize() not registerForPushNotificationsAsync()
      await pushNotificationService.initialize();
      
      // Setup notification listeners
      pushNotificationService.setupNotificationListeners(
        // Notification received while app is in foreground
        (notification) => {
          console.log('📨 Foreground notification received:', notification.request.content.title);
          
          // Update unread count immediately
          incrementUnread();
        },
        // Notification tapped by user
        (response) => {
          console.log('👆 Notification tapped:', response);
          
          // Load unread counts when notification is tapped
          loadUnreadCounts().then(() => {
            const totalUnread = getTotalUnread();
            pushNotificationService.setBadgeCount(totalUnread);
          });
        }
      );

      console.log('✅ Push notifications initialized');
    } catch (error) {
      console.error('Failed to initialize push notifications:', error);
      // Continue without push notifications - app will still work
    }
  };

  const connectWebSocket = async () => {
    try {
      await socketService.connect();
      console.log('✅ WebSocket connected');
      
      // Clear any existing retry timer
      if (socketRetryTimer.current) {
        clearInterval(socketRetryTimer.current);
        socketRetryTimer.current = null;
      }
      
      // Setup retry mechanism
      socketRetryTimer.current = setInterval(() => {
        if (!socketService.isConnected() && isAuthenticated) {
          console.log('Socket disconnected, attempting reconnect...');
          socketService.connect();
        }
      }, 30000); // Check every 30 seconds
      
    } catch (error) {
      console.error('Failed to connect WebSocket:', error);
      
      // Retry after 5 seconds
      setTimeout(() => {
        if (isAuthenticated) {
          console.log('Retrying WebSocket connection...');
          connectWebSocket();
        }
      }, 5000);
    }
  };

  return (
    <ErrorBoundary>
      <GestureHandlerRootView style={{ flex: 1 }}>
        <OfflineBanner isVisible={isOffline} />
        <AppNavigator /> 
        <StatusBar style="auto" />
      </GestureHandlerRootView>
    </ErrorBoundary>
  );
}