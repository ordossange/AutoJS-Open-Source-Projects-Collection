export type UserRole = 'USER' | 'ADMIN' | 'SUPER_ADMIN';
export type UserStatus = 'PENDING_VERIFICATION' | 'ACTIVE' | 'SUSPENDED' | 'BANNED';
export type KYCStatus = 'PENDING' | 'VERIFIED' | 'REJECTED';
export type KYCLevel = 'BASIC' | 'PREMIUM';

export interface User {
  id: string;
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  role: UserRole;
  status: UserStatus;
  emailVerified: boolean;
  phoneVerified: boolean;
  kycStatus: KYCStatus;
  country: string;
  currency: string;
  createdAt: string;
  lastLoginAt?: string;
  // Account info (from /auth/me endpoint)
  accounts?: Account[];
}

export interface Account {
  id: string;
  code: string;
  type: 'ASSET' | 'LIABILITY';
  balance: string;
  availableBalance: string;
}

export interface AuthTokens {
  accessToken: string;
  refreshToken: string;
  expiresIn: number;
}

export interface PayoutAccount {
  id: string;
  provider: 'MTN_MOMO' | 'VODAFONE_CASH' | 'AIRTEL_MONEY';
  phoneNumber: string;
  accountName: string;
  isDefault: boolean;
}