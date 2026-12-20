// apps/mobile/src/navigation/AuthNavigator.tsx
import React from 'react';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { AuthStackParamList } from './types';

// Import screens
import SignupPhoneEntry from '../screens/auth/SignupPhoneEntry';
import SignupOTPVerify from '../screens/auth/SignupOTPVerify';
import SignupConfirmName from '../screens/auth/SignupConfirmName';
import SignupSetPIN from '../screens/auth/SignupSetPIN';
import SignupEnableBiometric from '../screens/auth/SignupEnableBiometric';
import Login from '../screens/auth/Login';
import LoginPIN from '../screens/auth/LoginPIN';
import LoginOTPVerify from '../screens/auth/LoginOTPVerify';

const Stack = createNativeStackNavigator<AuthStackParamList>();

export default function AuthNavigator() {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: false,
        animation: 'slide_from_right',
      }}
    >
      <Stack.Screen name="Login" component={Login} />
      <Stack.Screen name="SignupPhoneEntry" component={SignupPhoneEntry} />
      <Stack.Screen name="SignupOTPVerify" component={SignupOTPVerify} />
      <Stack.Screen name="SignupConfirmName" component={SignupConfirmName} />
      <Stack.Screen name="SignupSetPIN" component={SignupSetPIN} />
      <Stack.Screen name="SignupEnableBiometric" component={SignupEnableBiometric} />
      <Stack.Screen name="LoginPIN" component={LoginPIN} />
      <Stack.Screen name="LoginOTPVerify" component={LoginOTPVerify} />
    </Stack.Navigator>
  );
}