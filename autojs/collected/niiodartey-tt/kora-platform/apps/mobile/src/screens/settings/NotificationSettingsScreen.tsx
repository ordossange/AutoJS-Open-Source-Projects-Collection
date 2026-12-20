// apps/mobile/src/screens/settings/NotificationSettingsScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity, Switch } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, Bell, Envelope, Shield, Chat, Megaphone, BellRinging } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import { usersApi } from '../../services/api/user';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

export default function NotificationSettingsScreen() {
  const navigation = useNavigation();

  const [pushEnabled, setPushEnabled] = useState(true);
  const [emailEnabled, setEmailEnabled] = useState(true);
  const [transactionAlerts, setTransactionAlerts] = useState(true);
  const [chatMessages, setChatMessages] = useState(true);
  const [marketing, setMarketing] = useState(false);
  const [securityAlerts, setSecurityAlerts] = useState(true);

  const handleToggle = async (key: string, value: boolean, setter: (val: boolean) => void) => {
    setter(value);
    try {
      await usersApi.updateNotificationSettings({ [key]: value });
    } catch (error) {
      console.error('Failed to update notification settings:', error);
      setter(!value); // Revert on error
    }
  };

  const notifications = [
    { 
      icon: BellRinging, 
      title: 'Push Notifications', 
      value: pushEnabled, 
      onToggle: (val: boolean) => handleToggle('pushNotifications', val, setPushEnabled) 
    },
    { 
      icon: Envelope, 
      title: 'Email Notifications', 
      value: emailEnabled, 
      onToggle: (val: boolean) => handleToggle('emailNotifications', val, setEmailEnabled) 
    },
    { 
      icon: Shield, 
      title: 'Transaction Alerts', 
      value: transactionAlerts, 
      onToggle: (val: boolean) => handleToggle('transactionAlerts', val, setTransactionAlerts) 
    },
    { 
      icon: Chat, 
      title: 'Chat Messages', 
      value: chatMessages, 
      onToggle: (val: boolean) => handleToggle('chatMessages', val, setChatMessages) 
    },
    { 
      icon: Megaphone, 
      title: 'Marketing & Updates', 
      value: marketing, 
      onToggle: (val: boolean) => handleToggle('marketing', val, setMarketing) 
    },
    { 
      icon: Bell, 
      title: 'Security Alerts', 
      value: securityAlerts, 
      onToggle: (val: boolean) => handleToggle('securityAlerts', val, setSecurityAlerts) 
    },
  ];

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Notifications</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <Text style={styles.description}>
          Manage how you receive updates from Kora
        </Text>

        <View style={styles.settingsList}>
          {notifications.map((item, index) => (
            <View key={index} style={styles.settingsItem}>
              <View style={styles.itemLeft}>
                <View style={styles.iconContainer}>
                  <item.icon size={24} color={colors.primary.royalBlue} weight="light" />
                </View>
                <Text style={styles.itemTitle}>{item.title}</Text>
              </View>
              <Switch
                value={item.value}
                onValueChange={item.onToggle}
                trackColor={{ false: colors.border.default, true: colors.primary.royalBlue }}
                thumbColor={item.value ? colors.neutral.white : colors.text.muted}
                ios_backgroundColor={colors.border.default}
              />
            </View>
          ))}
        </View>
      </ScrollView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.md,
    backgroundColor: colors.neutral.white,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
  },
  backButton: {
    width: 40,
    height: 40,
    borderRadius: borderRadius.full,
    backgroundColor: colors.background.glass,
    justifyContent: 'center',
    alignItems: 'center',
  },
  title: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  content: {
    padding: spacing.xl,
  },
  description: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    marginBottom: spacing.xl,
    lineHeight: 22,
  },
  settingsList: {
    gap: spacing.md,
  },
  settingsItem: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    ...shadows.sm,
  },
  itemLeft: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
  },
  iconContainer: {
    width: 48,
    height: 48,
    borderRadius: borderRadius.md,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  itemTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
});