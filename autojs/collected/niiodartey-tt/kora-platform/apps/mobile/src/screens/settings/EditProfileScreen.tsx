// apps/mobile/src/screens/settings/EditProfileScreen.tsx
import React, { useState } from 'react';
import {
  View,
  Text,
  ScrollView,
  StyleSheet,
  TouchableOpacity,
  KeyboardAvoidingView,
  Platform,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, Camera } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import { useAuthStore } from '../../store/authStore';
import InputField from '../../components/atoms/InputField';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import Avatar from '../../components/atoms/Avatar';
import PremiumModal from '../../components/modals/PremiumModal';
import { userApi } from '../../services/api/user';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

export default function EditProfileScreen() {
  const navigation = useNavigation();
  const { user } = useAuthStore();

  const [firstName, setFirstName] = useState(user?.firstName || '');
  const [lastName, setLastName] = useState(user?.lastName || '');
  const [email, setEmail] = useState(user?.email || '');
  const [isSaving, setIsSaving] = useState(false);
  const [showSuccess, setShowSuccess] = useState(false);
  const [showError, setShowError] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const initials = `${firstName?.charAt(0) || ''}${lastName?.charAt(0) || ''}`.toUpperCase();

  const handleSave = async () => {
    if (!firstName.trim() || !lastName.trim()) {
      setErrorMessage('First and last name are required');
      setShowError(true);
      return;
    }

    setIsSaving(true);
    try {
      // TODO: Call authApi.updateProfile({ firstName, lastName, email })
      await userApi.updateProfile({ firstName, lastName, email });
      setShowSuccess(true);
      setTimeout(() => {
        setShowSuccess(false);
        navigation.goBack();
      }, 1500);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to update profile');
      setShowError(true);
    } finally {
      setIsSaving(false);
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <KeyboardAvoidingView
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
        style={{ flex: 1 }}
      >
        <View style={styles.header}>
          <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>
          <Text style={styles.title}>Edit Profile</Text>
          <View style={{ width: 40 }} />
        </View>

        <ScrollView contentContainerStyle={styles.content}>
          <View style={styles.avatarSection}>
            <Avatar initials={initials || '??'} size={96} />
            <TouchableOpacity style={styles.cameraButton}>
              <Camera size={20} color={colors.neutral.white} weight="light" />
            </TouchableOpacity>
          </View>

          <View style={styles.form}>
            <InputField
              label="First Name"
              value={firstName}
              onChangeText={setFirstName}
              placeholder="Enter first name"
            />

            <InputField
              label="Last Name"
              value={lastName}
              onChangeText={setLastName}
              placeholder="Enter last name"
            />

            <InputField
              label="Email Address"
              value={email}
              onChangeText={setEmail}
              placeholder="Enter email"
              keyboardType="email-address"
            />

            <InputField
              label="Phone Number"
              value={user?.phone || ''}
              editable={false}
              placeholder="Not editable"
            />
          </View>
        </ScrollView>

        <View style={styles.footer}>
          <AnimatedButton
            title={isSaving ? 'Saving...' : 'Save Changes'}
            onPress={handleSave}
            variant="primary"
            size="lg"
            fullWidth
            disabled={isSaving}
            loading={isSaving}
          />
        </View>
      </KeyboardAvoidingView>

      <PremiumModal
        visible={showSuccess}
        type="success"
        title="Profile Updated"
        message="Your profile has been successfully updated."
        primaryButtonText="Done"
        onPrimaryPress={() => setShowSuccess(false)}
        showCloseButton={false}
      />

      <PremiumModal
        visible={showError}
        type="error"
        title="Update Failed"
        message={errorMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowError(false)}
      />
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
    flexGrow: 1,
  },
  avatarSection: {
    alignItems: 'center',
    marginBottom: spacing.xl,
  },
  cameraButton: {
    position: 'absolute',
    bottom: 0,
    right: '35%',
    width: 36,
    height: 36,
    borderRadius: borderRadius.full,
    backgroundColor: colors.primary.royalBlue,
    justifyContent: 'center',
    alignItems: 'center',
    ...shadows.md,
  },
  form: {
    gap: spacing.lg,
  },
  footer: {
    padding: spacing.xl,
    backgroundColor: colors.background.default,
  },
});