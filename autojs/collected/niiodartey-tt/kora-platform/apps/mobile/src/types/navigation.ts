import { NavigatorScreenParams } from '@react-navigation/native';

export type RootStackParamList = {
  Auth: NavigatorScreenParams<AuthStackParamList>;
  Main: NavigatorScreenParams<MainTabParamList>;
};

export type AuthStackParamList = {
  Splash: undefined;
  Onboarding: undefined;
  SignupPhoneEntry: undefined;
  OTPVerification: { phone: string };
  CreatePIN: undefined;
  PersonalDetails: undefined;
  Login: undefined;
};

export type MainTabParamList = {
  Home: undefined;
  Transactions: undefined;
  Escrows: undefined;
  Profile: undefined;
};

export type EscrowStackParamList = {
  EscrowsList: undefined;
  EscrowDetail: { escrowId: string };
  CreatePaymentRequest: undefined;
  FundEscrowDirect: { escrowId: string };
  MoMoConfirmation: { 
    escrowId: string; 
    transactionId: string;
    amount: string;
  };
  ReleaseFunds: { escrowId: string };
};