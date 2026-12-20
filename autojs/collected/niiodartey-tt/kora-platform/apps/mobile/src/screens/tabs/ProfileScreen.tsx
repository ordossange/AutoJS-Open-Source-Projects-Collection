// apps/mobile/src/screens/tabs/ProfileScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import {
  Bell,
  Pencil,
  CheckCircle,
  ShieldCheck,
  SignOut,
  Phone,
  Envelope,
  Question,
  ChatCircleDots,
  BellSimple,
  CaretRight,
} from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { useAuthStore } from '../../store/authStore';
import { authApi } from '../../services/api/auth';
import Avatar from '../../components/atoms/Avatar';
import PremiumModal from '../../components/modals/PremiumModal';
import { colors, typography, spacing, borderRadius, shadows } from '../../theme/designSystem';
import { MainStackParamList } from '../../navigation/types';

type NavigationProp = NativeStackNavigationProp<MainStackParamList>;

export default function ProfileScreen() {
  const navigation = useNavigation<NavigationProp>();
  const { user, logout } = useAuthStore();
  const [showLogoutConfirm, setShowLogoutConfirm] = useState(false);
  const [showLogoutSuccess, setShowLogoutSuccess] = useState(false);
  const [isLoggingOut, setIsLoggingOut] = useState(false);

  const handleLogout = async () => {
    setShowLogoutConfirm(false);
    setIsLoggingOut(true);

    try {
      await logout(authApi.logout);
      setShowLogoutSuccess(true);

      setTimeout(() => {
        setShowLogoutSuccess(false);
      }, 1500);
    } catch (error) {
      console.error('Logout failed:', error);
      setShowLogoutSuccess(true);
    } finally {
      setIsLoggingOut(false);
    }
  };

  const userInitials = user
    ? `${user.firstName?.charAt(0) || ''}${user.lastName?.charAt(0) || ''}`
    : '??';

  const formatPhoneNumber = (phone: string | undefined) => {
    if (!phone) return 'Not provided';
    if (phone.startsWith('+233') || phone.startsWith('233')) {
      return phone;
    }
    const cleanPhone = phone.replace(/^0+/, '');
    return `+233 ${cleanPhone}`;
  };

  return (
    <SafeAreaView style={styles.container} edges={['top', 'bottom']}>
      {/* Header */}
      <View style={styles.headerContainer}>
        <View style={styles.header}>
          <Text style={styles.headerTitle}>Profile</Text>
          <TouchableOpacity style={styles.notificationButton}>
            <Bell size={24} color={colors.text.muted} weight="light" />
          </TouchableOpacity>
        </View>
      </View>

      <ScrollView
        showsVerticalScrollIndicator={false}
        contentContainerStyle={styles.scrollContent}
      >
        {/* Profile Card */}
        <View style={styles.profileCard}>
          <Avatar initials={userInitials} size={80} />
          <Text style={styles.userName}>
            {user?.firstName} {user?.lastName}
          </Text>
          <View style={styles.contactInfo}>
            <View style={styles.contactItem}>
              <Phone size={16} color={colors.text.muted} weight="light" />
              <Text style={styles.contactText}>{formatPhoneNumber(user?.phone)}</Text>
            </View>
            {user?.email && (
              <View style={styles.contactItem}>
                <Envelope size={16} color={colors.text.muted} weight="light" />
                <Text style={styles.contactText}>{user.email}</Text>
              </View>
            )}
          </View>
          <View style={styles.statusBadge}>
            <CheckCircle size={16} color={colors.accent.mintSage} weight="bold" />
            <Text style={styles.statusText}>Verified</Text>
          </View>
        </View>

        {/* Account Section */}
        <View style={styles.section}>
          <Text style={styles.sectionTitle}>ACCOUNT</Text>
          
          <TouchableOpacity
            style={styles.settingsItem}
            onPress={() => navigation.navigate('EditProfileScreen')}
          >
            <View style={styles.iconContainer}>
              <Pencil size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View style={styles.settingsContent}>
              <Text style={styles.settingsTitle}>Edit Profile</Text>
              <Text style={styles.settingsSubtitle}>Update your personal information</Text>
            </View>
            <CaretRight size={20} color={colors.text.muted} weight="light" />
          </TouchableOpacity>

          <TouchableOpacity
            style={styles.settingsItem}
            onPress={() => navigation.navigate('SecurityScreen')}
          >
            <View style={styles.iconContainer}>
              <ShieldCheck size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View style={styles.settingsContent}>
              <Text style={styles.settingsTitle}>Security</Text>
              <Text style={styles.settingsSubtitle}>Manage PIN, biometrics, and devices</Text>
            </View>
            <CaretRight size={20} color={colors.text.muted} weight="light" />
          </TouchableOpacity>

          <TouchableOpacity
            style={styles.settingsItem}
            onPress={() => navigation.navigate('NotificationSettingsScreen')}
          >
            <View style={styles.iconContainer}>
              <BellSimple size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View style={styles.settingsContent}>
              <Text style={styles.settingsTitle}>Notifications</Text>
              <Text style={styles.settingsSubtitle}>Manage notification preferences</Text>
            </View>
            <CaretRight size={20} color={colors.text.muted} weight="light" />
          </TouchableOpacity>
        </View>

        {/* Support Section */}
        <View style={styles.section}>
          <Text style={styles.sectionTitle}>SUPPORT</Text>
          
          <TouchableOpacity
            style={styles.settingsItem}
            onPress={() => navigation.navigate('HelpCenterScreen')}
          >
            <View style={styles.iconContainer}>
              <Question size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View style={styles.settingsContent}>
              <Text style={styles.settingsTitle}>Help Center</Text>
              <Text style={styles.settingsSubtitle}>Get help and support</Text>
            </View>
            <CaretRight size={20} color={colors.text.muted} weight="light" />
          </TouchableOpacity>

          <TouchableOpacity
            style={styles.settingsItem}
            onPress={() => navigation.navigate('ContactSupportScreen')}
          >
            <View style={styles.iconContainer}>
              <ChatCircleDots size={24} color={colors.primary.royalBlue} weight="light" />
            </View>
            <View style={styles.settingsContent}>
              <Text style={styles.settingsTitle}>Contact Support</Text>
              <Text style={styles.settingsSubtitle}>Chat with our team</Text>
            </View>
            <CaretRight size={20} color={colors.text.muted} weight="light" />
          </TouchableOpacity>
        </View>

        {/* Logout Button */}
        <TouchableOpacity
          style={styles.logoutButton}
          onPress={() => setShowLogoutConfirm(true)}
        >
          <SignOut size={24} color={colors.error.red} weight="light" />
          <Text style={styles.logoutText}>Log Out</Text>
        </TouchableOpacity>

        {/* Footer */}
        <Text style={styles.versionText}>Version 1.0.0</Text>
        <Text style={styles.copyrightText}>© 2025 Kora. All rights reserved.</Text>
      </ScrollView>

      {/* Modals */}
      <PremiumModal
        visible={showLogoutConfirm}
        type="warning"
        title="Confirm Logout"
        message="Are you sure you want to log out?"
        primaryButtonText="Yes, Logout"
        secondaryButtonText="Cancel"
        onPrimaryPress={handleLogout}
        onSecondaryPress={() => setShowLogoutConfirm(false)}
        onClose={() => setShowLogoutConfirm(false)}
      />

      <PremiumModal
        visible={showLogoutSuccess}
        type="success"
        title="Logged Out"
        message="You have been successfully logged out."
        primaryButtonText="OK"
        onPrimaryPress={() => setShowLogoutSuccess(false)}
        onClose={() => setShowLogoutSuccess(false)}
        showCloseButton={false}
      />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background.default,
  },
  headerContainer: {
    backgroundColor: colors.background.card,
    borderBottomWidth: 1,
    borderBottomColor: colors.border.default,
    ...shadows.sm,
  },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: spacing.xl,
    paddingVertical: spacing.lg,
  },
  headerTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.bold,
    color: colors.text.primary,
  },
  notificationButton: {
    width: 30,
    height: 30,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: borderRadius.md,
    backgroundColor: colors.background.default,
  },
  scrollContent: {
    paddingHorizontal: spacing.xl,
    paddingTop: spacing.xl,
    paddingBottom: spacing['3xl'],
  },
  profileCard: {
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing.xl,
    alignItems: 'center',
    marginBottom: spacing.xl,
    ...shadows.sm,
  },
  userName: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.h2,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginTop: spacing.md,
    marginBottom: spacing.sm,
  },
  contactInfo: {
    alignItems: 'center',
    marginBottom: spacing.md,
  },
  contactItem: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: spacing.xs,
  },
  contactText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    marginLeft: spacing.sm,
  },
  statusBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: 'rgba(181, 226, 195, 0.1)',
    paddingHorizontal: spacing.md,
    paddingVertical: spacing.sm,
    borderRadius: borderRadius.full,
  },
  statusText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.accent.mintSage,
    marginLeft: spacing.xs,
  },
  section: {
    marginBottom: spacing.xl,
  },
  sectionTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    fontWeight: typography.weight.semibold,
    color: colors.text.muted,
    letterSpacing: 1,
    marginBottom: spacing.md,
    marginLeft: spacing.xs,
  },
  settingsItem: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    marginBottom: spacing.sm,
    ...shadows.sm,
  },
  iconContainer: {
    width: 48,
    height: 48,
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: 'rgba(66, 99, 235, 0.1)',
    borderRadius: borderRadius.md,
    marginRight: spacing.md,
  },
  settingsContent: {
    flex: 1,
  },
  settingsTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.xs,
  },
  settingsSubtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  logoutButton: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    marginTop: spacing['2xl'],
    marginBottom: spacing.xl,
    ...shadows.sm,
  },
  logoutText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.error.red,
    marginLeft: spacing.md,
  },
  versionText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
    textAlign: 'center',
    marginTop: spacing.lg,
  },
  copyrightText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.xs,
    color: colors.text.muted,
    textAlign: 'center',
    marginTop: spacing.xs,
  },
});