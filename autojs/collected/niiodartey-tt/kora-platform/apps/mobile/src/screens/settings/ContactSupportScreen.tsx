// apps/mobile/src/screens/settings/ContactSupportScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, Paperclip, CaretDown } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import InputField from '../../components/atoms/InputField';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import PremiumModal from '../../components/modals/PremiumModal';
import { usersApi } from '../../services/api/user';
import {
  colors,
  typography,
  spacing,
  borderRadius,
} from '../../theme/designSystem';

const SUBJECT_OPTIONS = ['Technical Issue', 'Account Help', 'Transaction Dispute', 'Other'];

export default function ContactSupportScreen() {
  const navigation = useNavigation();

  const [subject, setSubject] = useState(SUBJECT_OPTIONS[0]);
  const [message, setMessage] = useState('');
  const [attachment, setAttachment] = useState<string | null>(null);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [showSuccess, setShowSuccess] = useState(false);
  const [showError, setShowError] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const handleSubmit = async () => {
    if (!message.trim()) {
      setErrorMessage('Please enter a message');
      setShowError(true);
      return;
    }

    setIsSubmitting(true);
    try {
      await usersApi.createSupportTicket(subject, message);
      setShowSuccess(true);
      setMessage('');
      setTimeout(() => {
        setShowSuccess(false);
        navigation.goBack();
      }, 2000);
    } catch (error: any) {
      setErrorMessage(error.message || 'Failed to send message');
      setShowError(true);
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Contact Support</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <Text style={styles.description}>
          We're here to help. Describe your issue and we'll get back to you quickly.
        </Text>

        <View style={styles.form}>
          <View style={styles.dropdownContainer}>
            <Text style={styles.label}>Subject</Text>
            <TouchableOpacity style={styles.dropdown}>
              <Text style={styles.dropdownText}>{subject}</Text>
              <CaretDown size={20} color={colors.text.muted} weight="light" />
            </TouchableOpacity>
          </View>

          <InputField
            label="Message"
            value={message}
            onChangeText={setMessage}
            placeholder="Describe your issue..."
            multiline
            numberOfLines={6}
            style={styles.messageInput}
          />

          <TouchableOpacity style={styles.attachmentButton}>
            <Paperclip size={20} color={colors.primary.royalBlue} weight="light" />
            <Text style={styles.attachmentText}>
              {attachment ? '1 file attached' : 'Attach screenshot (optional)'}
            </Text>
          </TouchableOpacity>
        </View>

        <AnimatedButton
          title={isSubmitting ? 'Sending...' : 'Send Message'}
          onPress={handleSubmit}
          variant="primary"
          size="lg"
          fullWidth
          disabled={isSubmitting || !message.trim()}
          loading={isSubmitting}
          style={styles.submitButton}
        />
      </ScrollView>

      <PremiumModal
        visible={showSuccess}
        type="success"
        title="Ticket Created"
        message="We'll respond within 24 hours. Check your email for updates."
        primaryButtonText="OK"
        onPrimaryPress={() => setShowSuccess(false)}
        onClose={() => setShowSuccess(false)}
        showCloseButton={false}
      />

      <PremiumModal
        visible={showError}
        type="error"
        title="Send Failed"
        message={errorMessage}
        primaryButtonText="OK"
        onPrimaryPress={() => setShowError(false)}
        onClose={() => setShowError(false)}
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
  description: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    marginBottom: spacing.xl,
    lineHeight: 22,
  },
  form: {
    gap: spacing.lg,
    marginBottom: spacing.xl,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
    marginBottom: spacing.sm,
  },
  dropdownContainer: {
    marginBottom: spacing.md,
  },
  dropdown: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default,
  },
  dropdownText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
  },
  messageInput: {
    minHeight: 140,
    textAlignVertical: 'top',
  },
  attachmentButton: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default,
    gap: spacing.md,
  },
  attachmentText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.primary.royalBlue,
  },
  submitButton: {
    marginTop: 'auto',
  },
});