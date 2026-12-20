// apps/mobile/src/navigation/MainNavigator.tsx
import React from 'react';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { MainStackParamList } from './types';

import BottomTabNavigator from './BottomTabNavigator';
import CreateEscrowScreen from '../screens/main/CreateEscrowScreen';
import EscrowDetailScreen from '../screens/main/EscrowDetailScreen';
import FundEscrowScreen from '../screens/main/FundEscrowScreen';
import ReleaseEscrowScreen from '../screens/main/ReleaseEscrowScreen';
import ChatDetailScreen from '../screens/main/ChatDetailScreen';
import RequestPaymentPhoneScreen from '../screens/main/RequestPaymentPhoneScreen';
import CreatePaymentRequestScreen from '../screens/main/CreatePaymentRequestScreen';
import NotificationsScreen from '../screens/main/NotificationsScreen';

// Settings/Profile Screens
import EditProfileScreen from '../screens/settings/EditProfileScreen';
import SecurityScreen from '../screens/settings/SecurityScreen';
import HelpCenterScreen from '../screens/settings/HelpCenterScreen';
import KYCVerificationScreen from '../screens/settings/KYCVerificationScreen';
import NotificationSettingsScreen from '../screens/settings/NotificationSettingsScreen';
import ContactSupportScreen from '../screens/settings/ContactSupportScreen';
import KYCUploadScreen from '../screens/settings/KYCUploadScreen';
import ChangePINScreen from '../screens/settings/ChangePINScreen';
import BiometricSettingsScreen from '../screens/settings/BiometricSettingsScreen';
import TrustedDevicesScreen from '../screens/settings/TrustedDevicesScreen';
import TwoFactorScreen from '../screens/settings/TwoFactorScreen';

const Stack = createNativeStackNavigator<MainStackParamList>();

export default function MainNavigator() {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: false,
        animation: 'slide_from_right',
      }}
    >
      {/* Bottom Tab Navigator */}
      <Stack.Screen name="HomeTabs" component={BottomTabNavigator} />
      <Stack.Screen name="Notifications" component={NotificationsScreen} />
      
      {/* Escrow Screens */}
      <Stack.Screen name="CreateEscrow" component={CreateEscrowScreen} />
      <Stack.Screen name="EscrowDetail" component={EscrowDetailScreen} />
      <Stack.Screen name="FundEscrow" component={FundEscrowScreen} />
      <Stack.Screen name="ReleaseEscrow" component={ReleaseEscrowScreen} />
      
      {/* Chat Screens */}
      <Stack.Screen name="ChatDetail" component={ChatDetailScreen} />
      <Stack.Screen name="RequestPaymentPhone" component={RequestPaymentPhoneScreen} />
      <Stack.Screen name="CreatePaymentRequest" component={CreatePaymentRequestScreen} />
      
      {/* Settings/Profile Screens */}
      <Stack.Screen name="EditProfileScreen" component={EditProfileScreen} />
      <Stack.Screen name="SecurityScreen" component={SecurityScreen} />
      <Stack.Screen name="NotificationSettingsScreen" component={NotificationSettingsScreen} />
      <Stack.Screen name="HelpCenterScreen" component={HelpCenterScreen} />
      <Stack.Screen name="ContactSupportScreen" component={ContactSupportScreen} />
      <Stack.Screen name="KYCVerificationScreen" component={KYCVerificationScreen} />
      <Stack.Screen name="KYCUploadScreen" component={KYCUploadScreen} />
      <Stack.Screen name="ChangePINScreen" component={ChangePINScreen} />
      <Stack.Screen name="BiometricSettingsScreen" component={BiometricSettingsScreen} />
      <Stack.Screen name="TrustedDevicesScreen" component={TrustedDevicesScreen} />
      <Stack.Screen name="TwoFactorScreen" component={TwoFactorScreen} />
    </Stack.Navigator>
  );
}