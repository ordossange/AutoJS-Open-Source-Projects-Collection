// apps/mobile/src/services/pushNotificationService.ts
import * as Notifications from 'expo-notifications';
import * as Device from 'expo-device';
import { Platform } from 'react-native';
import { apiClient } from './api/client';

// Configure notification handling
Notifications.setNotificationHandler({
  handleNotification: async () => ({
    shouldShowAlert: true,
    shouldPlaySound: true,
    shouldSetBadge: true,
  }),
});

class PushNotificationService {
  private expoPushToken: string | null = null;

  async initialize() {
    if (!Device.isDevice) {
      console.warn('Push notifications only work on physical devices');
      return;
    }

    try {
      // Request permissions
      const { status: existingStatus } = await Notifications.getPermissionsAsync();
      let finalStatus = existingStatus;

      if (existingStatus !== 'granted') {
        const { status } = await Notifications.requestPermissionsAsync();
        finalStatus = status;
      }

      if (finalStatus !== 'granted') {
        console.warn('Failed to get push notification permissions');
        return;
      }

      // CRITICAL FIX: Check if the projectId is set to prevent the 400 "Invalid uuid" error
      const projectId = process.env.EXPO_PUBLIC_PROJECT_ID;
      
      if (!projectId || projectId === '<YOUR_EXPO_PROJECT_ID_UUID>') {
        console.error('❌ CRITICAL ERROR: Expo Project ID is not set or is still the placeholder. Cannot fetch push token. Please set EXPO_PUBLIC_PROJECT_ID to your actual Expo project UUID in your .env or app.json.');
        return;
      }
      
      try {
        const tokenData = await Notifications.getExpoPushTokenAsync({
          // Use the validated projectId
          projectId: projectId, 
        });
        
        this.expoPushToken = tokenData.data;
        console.log('✅ Expo push token:', this.expoPushToken);
        
        if (Platform.OS === 'android') {
          Notifications.setNotificationChannelAsync('default', {
            name: 'default',
            importance: Notifications.AndroidImportance.MAX,
            vibrationPattern: [0, 250, 250, 250],
            lightColor: '#FF231F7C',
          });
        }

        // Register the token with your backend (assuming /notifications/register-device)
        await this.registerDeviceToken();

      } catch (tokenError) {
        // This catches token errors that are not 400 (like network issues)
        console.error('Error encountered while fetching Expo token:', tokenError);
      }

    } catch (error) {
      console.error('Notification initialization error:', error);
    }
  }

  async registerDeviceToken() {
    if (!this.expoPushToken) {
      console.warn('Cannot register device token: Token is null.');
      return;
    }
    
    // Check if the token is already registered (optional optimization, not critical)
    // For simplicity, we just attempt to register/update it every time.
    
    try {
      // Send the token to your API to be associated with the user/device
      await apiClient.post('/notifications/register-device', {
        token: this.expoPushToken,
        platform: Platform.OS,
      });
      console.log('✅ Device token registered with backend');
    } catch (error) {
      console.error('Failed to register device token with backend:', error);
    }
  }
  
  async unregisterDeviceToken() {
    if (!this.expoPushToken) {
      console.warn('Cannot unregister device token: Token is null.');
      return;
    }
    try {
      // Remove the token from your API's device list
      await apiClient.delete('/notifications/remove-device', {
        data: { token: this.expoPushToken },
      });
      console.log('✅ Device unregistered from notifications');
    } catch (error) {
      console.error('Failed to unregister device token:', error);
    }
  }

  setupNotificationListeners(
    onNotificationReceived: (notification: Notifications.Notification) => void,
    onNotificationTapped: (response: Notifications.NotificationResponse) => void
  ) {
    // Notification received while app is in foreground
    const receivedSubscription = Notifications.addNotificationReceivedListener(
      (notification) => {
        console.log('📨 Notification received:', notification);
        onNotificationReceived(notification);
      }
    );

    // Notification tapped by user
    const responseSubscription = Notifications.addNotificationResponseReceivedListener(
      (response) => {
        console.log('👆 Notification tapped:', response);
        onNotificationTapped(response);
      }
    );

    return () => {
      receivedSubscription.remove();
      responseSubscription.remove();
    };
  }

  async setBadgeCount(count: number) {
    try {
      await Notifications.setBadgeCountAsync(count);
    } catch (error) {
      console.error('Failed to set badge count:', error);
    }
  }

  async clearBadge() {
    await this.setBadgeCount(0);
  }

  getExpoPushToken(): string | null {
    return this.expoPushToken;
  }
}

export default new PushNotificationService();