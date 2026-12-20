// apps/mobile/src/navigation/types.ts
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { RouteProp } from '@react-navigation/native';

export type AuthStackParamList = {
  SignupPhoneEntry: undefined;
  SignupOTPVerify: {
    phone: string;
  };
  SignupConfirmName: {
    phone: string;
    legalName?: string;
  };
  SignupSetPIN: undefined;
  SignupEnableBiometric: undefined;
  Login: undefined;
  LoginPIN: {
    phone: string;
  };
  LoginOTPVerify: {
    phone: string;
  };
};

export type MainStackParamList = {
  HomeTabs: undefined;
  Home: undefined;
  CreateEscrow: undefined;
  EscrowDetail: { escrowId: string };
  FundEscrow: { escrowId: string };
  ReleaseEscrow: { escrowId: string };
  Transactions: { filter?: 'PENDING' | 'FUNDED' | 'COMPLETED' | 'DISPUTED' | 'CANCELLED' };
  ChatDetail: { chatId: string };
  RequestPaymentPhone: undefined;
  CreatePaymentRequest: { counterpartyPhone: string };
  Notifications: undefined;
  
  // Profile & Settings Screens
  EditProfileScreen: undefined;
  SecurityScreen: undefined;
  NotificationSettingsScreen: undefined;  
  HelpCenterScreen: undefined;
  ContactSupportScreen: undefined;
  KYCVerificationScreen: undefined;
  KYCUploadScreen: undefined;
  ChangePINScreen: undefined;
  BiometricSettingsScreen: undefined;
  TrustedDevicesScreen: undefined;
  TwoFactorScreen: undefined;
};

export type RootStackParamList = {
  Auth: undefined;
  Main: undefined;
};

export type AuthNavigationProp = NativeStackNavigationProp<AuthStackParamList>;
export type MainNavigationProp = NativeStackNavigationProp<MainStackParamList>;
export type RootNavigationProp = NativeStackNavigationProp<RootStackParamList>;

export type SignupOTPVerifyRouteProp = RouteProp<AuthStackParamList, 'SignupOTPVerify'>;
export type SignupConfirmNameRouteProp = RouteProp<AuthStackParamList, 'SignupConfirmName'>;
export type LoginPINRouteProp = RouteProp<AuthStackParamList, 'LoginPIN'>;
export type LoginOTPVerifyRouteProp = RouteProp<AuthStackParamList, 'LoginOTPVerify'>;

export type EscrowDetailRouteProp = RouteProp<MainStackParamList, 'EscrowDetail'>;
export type FundEscrowRouteProp = RouteProp<MainStackParamList, 'FundEscrow'>;
export type ReleaseEscrowRouteProp = RouteProp<MainStackParamList, 'ReleaseEscrow'>;
export type CreatePaymentRequestRouteProp = RouteProp<MainStackParamList, 'CreatePaymentRequest'>;