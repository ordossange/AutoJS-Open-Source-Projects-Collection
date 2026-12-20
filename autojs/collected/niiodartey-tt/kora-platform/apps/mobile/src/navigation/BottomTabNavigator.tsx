// apps/mobile/src/navigation/BottomTabNavigator.tsx
import React, { useState } from 'react';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import { useNavigation } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { View } from 'react-native';
import { MainStackParamList } from './types';

import HomeScreen from '../screens/tabs/HomeScreen';
import TransactionsScreen from '../screens/tabs/TransactionsScreen';
import ChatsScreen from '../screens/tabs/ChatsScreen';
import ProfileScreen from '../screens/tabs/ProfileScreen';

import CustomTabBar from '../components/navigation/CustomTabBar';
import FabActionMenu from '../components/modals/FabActionMenu';

import { colors } from '../theme/designSystem';

const Tab = createBottomTabNavigator();

type NavigationProp = NativeStackNavigationProp<MainStackParamList>;

// FIX: Move fabActions outside the component to prevent re-creation and decouple logic
const FAB_ACTIONS = [
  {
    id: 'create-kora',
    label: 'Create Kora',
    subtitle: 'Start a secure escrow transaction',
    icon: 'shield' as const,
    iconColor: colors.primary.royalBlue,
    iconBgColor: colors.background.glass,
    onPress: (navigation: NavigationProp, closeMenu: () => void) => {
      closeMenu();
      navigation.navigate('CreateEscrow');
    },
  },
  {
    id: 'request-payment',
    label: 'Request Payment',
    subtitle: 'Send a payment request to a user',
    icon: 'arrow-down-circle' as const,
    iconColor: colors.accent.mintSage,
    iconBgColor: colors.background.glass,
    onPress: (navigation: NavigationProp, closeMenu: () => void) => {
      closeMenu();
      navigation.navigate('RequestPaymentPhone');
    },
  },
  {
    id: 'scan-qr',
    label: 'Scan QR',
    subtitle: 'Quickly access an escrow link',
    icon: 'maximize' as const,
    iconColor: colors.primary.skyBlue,
    iconBgColor: colors.background.glass,
    onPress: (navigation: NavigationProp, closeMenu: () => void) => {
      closeMenu();
      console.log('Scan QR');
    },
  },
];

export default function BottomTabNavigator() {
  const navigation = useNavigation<NavigationProp>();
  const [showFabMenu, setShowFabMenu] = useState(false);

  // Helper to ensure FAB actions call the press logic correctly
  const handleFabActionPress = (action: typeof FAB_ACTIONS[0]) => {
    action.onPress(navigation, () => setShowFabMenu(false));
  };

  // Map actions to strip the navigation logic for the FabActionMenu component
  const menuActions = FAB_ACTIONS.map(action => ({
    ...action,
    onPress: () => handleFabActionPress(action),
  }));

  return (
    <>
      <Tab.Navigator
        tabBar={(props) => (
          <CustomTabBar
            {...props}
            onFabPress={() => setShowFabMenu(true)}
          />
        )}
        screenOptions={{
          headerShown: false,
          // FIX: Removed redundant tabBarStyle/tabBarItemStyle as they are handled entirely by CustomTabBar
        }}
      >
        <Tab.Screen
          name="HomeTab"
          component={HomeScreen}
          options={{
            tabBarLabel: 'Home',
          }}
        />
        <Tab.Screen
          name="TransactionsTab"
          component={TransactionsScreen}
          options={{
            tabBarLabel: 'Activity',
          }}
        />
        {/* FIX: Add placeholder screen for FAB to ensure 5-slot distribution */}
        <Tab.Screen
          name="FABPlaceholder"
          component={View} // Use an empty View or null component
          options={{
            tabBarLabel: () => null, // Hide label
            tabBarIcon: () => null, // Hide icon
            // Use a custom button component to ensure it still occupies space (flex: 1) 
            // but is completely non-interactive/empty.
            tabBarButton: (props) => <View {...props} style={{ flex: 1 }} />,
          }}
        />
        <Tab.Screen
          name="ChatsTab"
          component={ChatsScreen}
          options={{
            tabBarLabel: 'Chats',
          }}
        />
        <Tab.Screen
          name="ProfileTab"
          component={ProfileScreen}
          options={{
            tabBarLabel: 'Profile',
          }}
        />
      </Tab.Navigator>

      <FabActionMenu
        visible={showFabMenu}
        onClose={() => setShowFabMenu(false)}
        actions={menuActions}
      />
    </>
  );
}