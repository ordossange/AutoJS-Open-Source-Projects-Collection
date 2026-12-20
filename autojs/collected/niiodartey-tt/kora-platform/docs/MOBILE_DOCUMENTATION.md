# Kora Platform Mobile App Documentation

## Overview

Kora Mobile is a React Native application built with Expo, providing a comprehensive mobile interface for the Kora escrow platform. The app enables users to conduct secure peer-to-peer transactions, manage escrows, communicate in real-time, and resolve disputes through an intuitive mobile experience.

## Technology Stack

### Core Framework
- **React Native 0.81.5** - Cross-platform mobile development
- **Expo ~54.0.28** - Development platform and build service
- **React 19.1.0** - UI framework

### Navigation & State Management
- **React Navigation v6** - Navigation library
  - Stack Navigator for screen flows
  - Bottom Tab Navigator for main tabs
- **Zustand v4.5.2** - Lightweight state management

### UI & Styling
- **NativeWind v2.0.11** - Tailwind CSS for React Native
- **React Native Reanimated ~4.1.1** - Animations
- **Expo Linear Gradient** - Gradient backgrounds
- **React Native SVG** - Vector graphics
- **Lottie React Native** - Animations

### Networking & Communication
- **Axios v1.6.8** - HTTP client
- **Socket.IO Client v4.8.1** - Real-time communication
- **Expo Notifications** - Push notifications

### Security & Storage
- **Expo Secure Store** - Encrypted local storage
- **Expo Crypto** - Cryptographic operations
- **Expo Local Authentication** - Biometric authentication

### Utilities
- **React Hook Form v7.51.3** - Form management
- **Zod v3.23.6** - Schema validation
- **Date-fns v3.6.0** - Date utilities
- **React Native Device Info** - Device information

## Project Structure

```
apps/mobile/
├── src/
│   ├── components/           # Reusable UI components
│   │   ├── atoms/           # Basic components (Button, Input, etc.)
│   │   ├── buttons/         # Button variants
│   │   ├── cards/           # Card components
│   │   ├── chat/            # Chat-specific components
│   │   ├── feedback/        # Toast, alerts
│   │   ├── icons/           # Icon components
│   │   ├── inputs/          # Form inputs
│   │   ├── loaders/         # Loading indicators
│   │   ├── modals/          # Modal dialogs
│   │   ├── navigation/      # Navigation components
│   │   └── ui/              # General UI components
│   ├── hooks/               # Custom React hooks
│   ├── navigation/          # Navigation configuration
│   ├── screens/             # Screen components
│   │   ├── auth/            # Authentication screens
│   │   ├── chat/            # Chat screens
│   │   ├── delivery/        # Delivery screens
│   │   ├── dispute/         # Dispute resolution screens
│   │   ├── escrow/          # Escrow management screens
│   │   ├── home/            # Home/dashboard screens
│   │   ├── kyc/             # KYC screens
│   │   ├── payment-methods/ # Payment method screens
│   │   ├── settings/        # Settings screens
│   │   ├── tabs/            # Main tab screens
│   │   └── transactions/    # Transaction screens
│   ├── services/            # API and external services
│   │   ├── api/             # API client modules
│   │   ├── storage/         # Storage utilities
│   │   └── websocket/       # WebSocket client
│   ├── store/               # Zustand stores
│   ├── theme/               # Styling and theming
│   ├── types/               # TypeScript type definitions
│   └── utils/               # Utility functions
├── assets/                  # Static assets
├── App.tsx                  # Main app component
├── index.ts                 # Entry point
└── package.json             # Dependencies
```

## Core Architecture

### State Management

The app uses Zustand for state management with multiple stores:

#### Auth Store (`store/authStore.ts`)
```typescript
interface AuthState {
  user: User | null;
  token: string | null;
  refreshToken: string | null;
  isAuthenticated: boolean;
  isLoading: boolean;

  // Actions
  login: (credentials: LoginCredentials) => Promise<void>;
  logout: () => Promise<void>;
  refreshToken: () => Promise<void>;
  updateProfile: (user: Partial<User>) => Promise<void>;
}
```

#### Escrow Store (`store/escrowStore.ts`)
```typescript
interface EscrowState {
  escrows: Escrow[];
  currentEscrow: Escrow | null;
  isLoading: boolean;

  // Actions
  fetchEscrows: () => Promise<void>;
  createEscrow: (data: CreateEscrowData) => Promise<Escrow>;
  fundEscrow: (escrowId: string, pin: string) => Promise<void>;
  releaseEscrow: (escrowId: string, pin: string) => Promise<void>;
}
```

#### Chat Store (`store/chatStore.ts`)
```typescript
interface ChatState {
  chats: Chat[];
  currentChat: Chat | null;
  messages: Message[];
  isConnected: boolean;

  // Actions
  fetchChats: () => Promise<void>;
  selectChat: (chatId: string) => void;
  sendMessage: (content: string) => Promise<void>;
  joinChat: (chatId: string) => void;
}
```

### Navigation Structure

#### Authentication Flow
```
SplashScreen → OnboardingCarousel → SignupPhoneEntry → OTPVerification → PersonalDetails → EnableBiometric → SetPIN → Home
                        ↓
                  LoginPhoneEntry → OTPVerification → PINEntry → Home
```

#### Main App Navigation
```
BottomTabNavigator
├── HomeTab (Dashboard)
├── ChatsTab (ChatList)
├── TransactionsTab (TransactionHistory)
└── ProfileTab (Profile/Settings)
```

#### Stack Navigators
- **AuthNavigator**: Handles authentication screens
- **MainNavigator**: Main app navigation with tabs
- **EscrowNavigator**: Escrow-related screens
- **SettingsNavigator**: Settings and profile screens

### API Integration

#### API Client Structure
```
services/api/
├── client.ts          # Axios instance with interceptors
├── auth.ts            # Authentication endpoints
├── escrow.ts          # Escrow operations
├── chat.ts            # Chat operations
├── transaction.ts     # Transaction history
├── user.ts            # User profile
├── disputes.ts        # Dispute management
├── delivery.ts        # Delivery services
└── paymentMethods.ts  # Payment method management
```

#### HTTP Client Configuration
```typescript
// services/api/client.ts
const apiClient = axios.create({
  baseURL: process.env.EXPO_PUBLIC_API_URL,
  timeout: 10000,
});

apiClient.interceptors.request.use((config) => {
  const token = getToken();
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

apiClient.interceptors.response.use(
  (response) => response,
  async (error) => {
    if (error.response?.status === 401) {
      // Handle token refresh
      await refreshToken();
      return apiClient(error.config);
    }
    return Promise.reject(error);
  }
);
```

### Real-time Communication

#### WebSocket Integration
```typescript
// services/websocket/socket.ts
class SocketService {
  private socket: Socket | null = null;

  connect(token: string) {
    this.socket = io(process.env.EXPO_PUBLIC_WS_URL, {
      auth: { token },
      transports: ['websocket'],
    });

    this.socket.on('connect', () => {
      console.log('Connected to chat server');
    });

    this.socket.on('message', (message: Message) => {
      // Handle incoming message
      chatStore.addMessage(message);
    });

    this.socket.on('escrowEvent', (event: EscrowEvent) => {
      // Handle escrow updates
      escrowStore.updateEscrow(event.escrowId, event.data);
    });
  }

  joinChat(chatId: string) {
    this.socket?.emit('joinChat', { chatId });
  }

  sendMessage(chatId: string, content: string) {
    this.socket?.emit('sendMessage', {
      chatId,
      content,
      type: 'USER',
    });
  }
}
```

## Key Features

### Authentication & Security

#### Multi-step Signup Flow
1. **Phone Entry**: Phone number input with validation
2. **OTP Verification**: SMS OTP for phone verification
3. **Name Confirmation**: Legal name verification via MTN API
4. **Biometric Setup**: Optional biometric authentication
5. **PIN Setup**: 4-digit PIN for transaction security

#### Login Methods
- **Phone + Password**: Traditional login
- **Phone + OTP**: Passwordless login
- **Biometric**: Quick unlock with fingerprint/face
- **PIN**: Secure PIN entry

#### Security Features
- **Device Fingerprinting**: Unique device identification
- **PIN Rate Limiting**: Lockout after failed attempts
- **Biometric Authentication**: Hardware-backed security
- **Secure Storage**: Encrypted local storage for sensitive data
- **Token Management**: Automatic token refresh

### Escrow Management

#### Escrow Creation Flow
1. **Payment Request**: Create request in chat
2. **Escrow Setup**: Amount, description, category
3. **Funding**: MoMo payment with PIN verification
4. **Tracking**: Real-time status updates
5. **Release**: PIN-verified fund release

#### Key Screens
- **CreatePaymentRequest**: Initiate escrow in chat
- **FundEscrow**: MoMo payment flow
- **EscrowDetail**: Full escrow information
- **ReleaseFunds**: Secure fund release
- **EscrowTimeline**: Status tracking

### Chat System

#### Real-time Messaging
- **Encrypted Messages**: AES-256-GCM encryption
- **System Messages**: Escrow event notifications
- **File Sharing**: Image/document sharing
- **Typing Indicators**: Real-time typing status
- **Read Receipts**: Message delivery confirmation

#### Chat Features
- **Chat List**: Recent conversations
- **Message Bubbles**: Differentiated sender/receiver
- **Payment Requests**: Inline escrow creation
- **Escrow Events**: Automatic status updates

### Payment Integration

#### Mobile Money Integration
- **MTN MoMo**: Primary payment method
- **Payment Methods**: Link and manage payment options
- **Transaction History**: Complete payment tracking
- **Receipts**: Digital payment confirmations

#### Payment Flow
1. **Method Selection**: Choose payment method
2. **Amount Entry**: Transaction amount
3. **PIN Verification**: Secure confirmation
4. **MoMo Prompt**: External payment app
5. **Confirmation**: Payment completion

### Dispute Resolution

#### Dispute Flow
1. **Raise Dispute**: Select reason and evidence
2. **Evidence Upload**: Photos, documents, descriptions
3. **AI Review**: Automated analysis
4. **Resolution**: Accept or appeal decision

#### Features
- **Item Verification**: Photo comparison
- **Evidence Management**: Upload and track evidence
- **Resolution Tracking**: Status updates
- **Appeal Process**: Dispute outcomes

### Delivery & Rider System

#### Delivery Tracking
- **Rider Assignment**: Automatic rider matching
- **GPS Tracking**: Real-time location updates
- **Proof of Delivery**: Photo verification
- **Delivery Status**: Complete tracking

#### Rider Features
- **Rider Profile**: Rating and history
- **Location Sharing**: GPS coordination
- **Delivery Proof**: Photo evidence
- **Rating System**: Post-delivery feedback

## UI Components

### Design System

#### Colors (`theme/colors.ts`)
```typescript
export const colors = {
  primary: '#2563EB',
  secondary: '#64748B',
  success: '#10B981',
  warning: '#F59E0B',
  error: '#EF4444',
  background: '#FFFFFF',
  surface: '#F8FAFC',
  text: '#1E293B',
  textSecondary: '#64748B',
};
```

#### Typography (`theme/typography.ts`)
```typescript
export const typography = {
  h1: { fontSize: 32, fontWeight: 'bold', lineHeight: 40 },
  h2: { fontSize: 24, fontWeight: 'bold', lineHeight: 32 },
  body: { fontSize: 16, lineHeight: 24 },
  caption: { fontSize: 14, lineHeight: 20 },
  button: { fontSize: 16, fontWeight: '600', lineHeight: 24 },
};
```

#### Spacing (`theme/spacing.ts`)
```typescript
export const spacing = {
  xs: 4,
  sm: 8,
  md: 16,
  lg: 24,
  xl: 32,
  xxl: 48,
};
```

### Component Library

#### Atoms
- **AnimatedButton**: Animated press feedback
- **Avatar**: User profile images
- **FilterChip**: Filter selection
- **GlassCard**: Translucent card design
- **InputField**: Text input with validation
- **StatusBadge**: Status indicators
- **Stepper**: Progress indicators

#### Molecules
- **MessageBubble**: Chat message display
- **PaymentRequestCard**: Escrow request in chat
- **TransactionCard**: Transaction list item
- **EscrowStatusCard**: Escrow status display

#### Organisms
- **BottomSheetModal**: Full-screen modals
- **EscrowConfirmationModal**: Transaction confirmation
- **PINEntryModal**: Secure PIN input
- **FabActionMenu**: Floating action button menu

### Custom Hooks

#### useAuth
```typescript
const { user, login, logout, isAuthenticated } = useAuth();
```

#### useEscrow
```typescript
const { escrows, createEscrow, fundEscrow } = useEscrow();
```

#### useWebSocket
```typescript
const { isConnected, sendMessage, joinChat } = useWebSocket();
```

#### useNetworkStatus
```typescript
const { isConnected, isInternetReachable } = useNetworkStatus();
```

#### usePolling
```typescript
const { data, isLoading } = usePolling(fetchData, 5000);
```

## Data Management

### Local Storage
- **Secure Store**: Sensitive data (tokens, PINs)
- **AsyncStorage**: Non-sensitive data (preferences, cache)

### Caching Strategy
- **API Response Caching**: Reduce network requests
- **Image Caching**: Optimize image loading
- **Offline Support**: Basic offline functionality

### Data Synchronization
- **Real-time Updates**: WebSocket for live data
- **Background Refresh**: Periodic data updates
- **Conflict Resolution**: Handle concurrent modifications

## Performance Optimization

### Code Splitting
- **Screen-based Splitting**: Lazy load screens
- **Component Splitting**: Heavy components on demand

### Image Optimization
- **Responsive Images**: Different sizes for devices
- **Caching**: Persistent image caching
- **Compression**: Optimize image sizes

### List Optimization
- **Virtualization**: Render only visible items
- **Memoization**: Prevent unnecessary re-renders
- **Pagination**: Load data in chunks

### Bundle Optimization
- **Tree Shaking**: Remove unused code
- **Asset Optimization**: Compress and optimize assets
- **Code Minification**: Reduce bundle size

## Testing Strategy

### Unit Tests
- **Component Testing**: Individual component behavior
- **Hook Testing**: Custom hook logic
- **Utility Testing**: Helper function validation

### Integration Tests
- **Screen Flow Testing**: Navigation and user flows
- **API Integration**: Mock API responses
- **State Management**: Store action testing

### E2E Testing
- **Critical Flows**: Complete user journeys
- **Device Testing**: Various device configurations
- **Network Conditions**: Offline and slow network testing

## Build & Deployment

### Development
```bash
# Start development server
npm start

# Run on iOS simulator
npm run ios

# Run on Android emulator
npm run android

# Run on web
npm run web
```

### Build Process
```bash
# Build for production
expo build:android
expo build:ios

# Submit to stores
expo submit --platform android
expo submit --platform ios
```

### Environment Configuration
```typescript
// .env files
EXPO_PUBLIC_API_URL=https://api.kora.com
EXPO_PUBLIC_WS_URL=https://ws.kora.com
EXPO_PUBLIC_SENTRY_DSN=your-sentry-dsn
```

## Security Considerations

### Data Protection
- **Encryption**: Sensitive data encryption at rest
- **Secure Communication**: HTTPS for all API calls
- **Token Security**: Secure token storage and refresh

### Authentication Security
- **Biometric Authentication**: Hardware-backed security
- **PIN Complexity**: Enforced PIN requirements
- **Session Management**: Automatic logout on inactivity

### Payment Security
- **PIN Verification**: All transactions require PIN
- **Transaction Limits**: Daily and per-transaction limits
- **Fraud Detection**: Suspicious activity monitoring

## Accessibility

### Screen Reader Support
- **Semantic Components**: Proper accessibility labels
- **Focus Management**: Keyboard navigation support
- **Screen Reader Announcements**: Status updates

### Visual Accessibility
- **Color Contrast**: WCAG compliant colors
- **Font Scaling**: Support for system font sizes
- **High Contrast**: Support for high contrast mode

### Motor Accessibility
- **Touch Targets**: Minimum 44px touch targets
- **Gesture Alternatives**: Button alternatives for gestures
- **Time Limits**: Sufficient time for interactions

## Internationalization

### Language Support
- **English**: Primary language
- **French**: West African French support
- **Local Languages**: Future expansion

### Localization
- **Date Formats**: Locale-specific date formatting
- **Currency**: Local currency display
- **Number Formatting**: Locale-specific number display

## Monitoring & Analytics

### Error Tracking
- **Sentry Integration**: Error reporting and tracking
- **Crash Reporting**: Automatic crash detection
- **Performance Monitoring**: App performance metrics

### Analytics
- **User Behavior**: Screen views and interactions
- **Conversion Tracking**: Key user flows
- **Performance Metrics**: Load times and responsiveness

### Logging
- **Structured Logging**: Consistent log format
- **Log Levels**: Debug, info, warn, error
- **Remote Logging**: Server-side log aggregation

## Future Enhancements

### Planned Features
- **Offline Mode**: Full offline functionality
- **Push Notifications**: Advanced notification system
- **Biometric Payments**: Face/Touch ID for payments
- **Multi-language Support**: Additional African languages
- **Dark Mode**: System theme support
- **Advanced Security**: Hardware security modules
- **PWA Support**: Progressive Web App features

### Performance Improvements
- **Faster Startup**: Optimize app launch time
- **Smaller Bundle**: Code splitting and optimization
- **Better Caching**: Advanced caching strategies
- **Reduced Memory Usage**: Memory optimization

### User Experience
- **Gesture Navigation**: Advanced gesture support
- **Haptic Feedback**: Enhanced tactile feedback
- **Voice Commands**: Voice-activated features
- **Accessibility Improvements**: Better accessibility support

---

**Last Updated:** December 18, 2025
**Version:** 2.0.0
**Platform:** iOS 13+, Android 8+