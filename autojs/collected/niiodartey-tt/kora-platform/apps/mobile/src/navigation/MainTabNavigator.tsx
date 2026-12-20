import React from 'react';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import { MainTabParamList } from '@types/navigation';
import { colors } from '@theme';

// Icons (using a simple icon library or custom SVGs)
import HomeIcon from '@components/icons/HomeIcon';
import TransactionsIcon from '@components/icons/TransactionsIcon';
import EscrowIcon from '@components/icons/EscrowIcon';
import ProfileIcon from '@components/icons/ProfileIcon';

import Dashboard from '@screens/home/Dashboard';
import TransactionHistory from '@screens/transactions/TransactionHistory';
import EscrowsList from '@screens/escrow/EscrowsList';
import AccountSettings from '@screens/settings/AccountSettings';

const Tab = createBottomTabNavigator<MainTabParamList>();

export default function MainTabNavigator() {
  return (
    <Tab.Navigator
      screenOptions={{
        headerShown: false,
        tabBarActiveTintColor: colors.primary[500],
        tabBarInactiveTintColor: colors.gray[500],
        tabBarStyle: {
          height: 60,
          paddingBottom: 8,
          paddingTop: 8,
          borderTopWidth: 1,
          borderTopColor: colors.gray[200],
        },
        tabBarLabelStyle: {
          fontSize: 12,
          fontWeight: '500',
        },
      }}
    >
      <Tab.Screen
        name="Home"
        component={Dashboard}
        options={{
          tabBarLabel: 'Home',
          tabBarIcon: ({ color, size }) => <HomeIcon color={color} size={size} />,
        }}
      />
      <Tab.Screen
        name="Transactions"
        component={TransactionHistory}
        options={{
          tabBarLabel: 'History',
          tabBarIcon: ({ color, size }) => <TransactionsIcon color={color} size={size} />,
        }}
      />
      <Tab.Screen
        name="Escrows"
        component={EscrowsList}
        options={{
          tabBarLabel: 'Deals',
          tabBarIcon: ({ color, size }) => <EscrowIcon color={color} size={size} />,
        }}
      />
      <Tab.Screen
        name="Profile"
        component={AccountSettings}
        options={{
          tabBarLabel: 'Profile',
          tabBarIcon: ({ color, size }) => <ProfileIcon color={color} size={size} />,
        }}
      />
    </Tab.Navigator>
  );
}
