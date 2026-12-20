import { clsx, type ClassValue } from "clsx";
import { twMerge } from "tailwind-merge";

export function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

export interface OnboardingForm {
  vehicleType?: 'car' | 'motorcycle' | 'pickup';
  make?: string;
  model?: string;
  year?: number;
  color?: string;
  licensePlate?: string;
  isAuthenticPhoto?: boolean;
  fakeDetectionReason?: string;
  conditionScore?: number;
  conditionSummary?: string;
  estimatedValueThb?: number;
  maxLoanLimitThb?: number;
  requestedAmount?: number;
  tenureMonths?: number;
  fullName?: string;
  nationalId?: string;
  phoneNumber?: string;
  occupation?: string;
  imageUrl?: string;
}

export interface Message {
  role: 'user' | 'model';
  content: string;
  isInitial?: boolean;
}
