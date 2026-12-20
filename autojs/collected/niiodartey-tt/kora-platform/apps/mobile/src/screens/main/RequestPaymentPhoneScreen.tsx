import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  StyleSheet,
  KeyboardAvoidingView,
  Platform,
  ScrollView,
  TouchableOpacity,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { useNavigation } from '@react-navigation/native';
import { NativeStackNavigationProp } from '@react-navigation/native-stack';
import { ArrowLeft, UserPlus, Info, User, Phone } from 'phosphor-react-native';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import InputField from '../../components/atoms/InputField';
import escrowApiService from '../../services/api/escrow';
import { MainStackParamList } from '../../navigation/types';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

type RequestPaymentPhoneNavigationProp = NativeStackNavigationProp<MainStackParamList, 'RequestPaymentPhone'>;

const formatPhoneNumber = (phone: string): string => {
  const cleaned = phone.replace(/\D/g, '');

  if (cleaned.startsWith('0') && cleaned.length >= 10) {
    return `+233${cleaned.slice(1)}`;
  }

  if (cleaned.startsWith('233') && cleaned.length === 12) {
    return `+${cleaned}`;
  }

  if (phone.startsWith('+233') && cleaned.length === 12) {
    return phone;
  }
  
  return cleaned; 
};

export default function RequestPaymentPhoneScreen() {
  const navigation = useNavigation<RequestPaymentPhoneNavigationProp>();
  const [phone, setPhone] = useState('');
  const [recipientName, setRecipientName] = useState('');
  const [error, setError] = useState('');

  // Automatic partner name lookup
  useEffect(() => {
    const lookupRecipientName = async () => {
      const formattedPhone = formatPhoneNumber(phone);
      const ghanaPhoneRegex = /^\+233[2-5][0-9]{8}$/;

      if (ghanaPhoneRegex.test(formattedPhone)) {
        try {
          console.log('📞 Looking up recipient:', formattedPhone);
          const partner = await escrowApiService.lookupPartner(formattedPhone);
          
          if (partner && partner.firstName) {
            const fullName = `${partner.firstName} ${partner.lastName || ''}`.trim();
            setRecipientName(fullName);
            setError(''); // Clear any previous errors
            console.log('✅ Recipient found:', fullName);
          } else {
            setRecipientName('');
          }
        } catch (error) {
          console.log('⚠️ Recipient lookup failed:', error);
          setRecipientName('');
        }
      } else {
        setRecipientName('');
      }
    };

    const timeoutId = setTimeout(lookupRecipientName, 800);
    return () => clearTimeout(timeoutId);
  }, [phone]);

  const handleContinue = () => {
    const formattedPhone = formatPhoneNumber(phone);
    const ghanaPhoneRegex = /^\+233[2-5][0-9]{8}$/;

    if (!ghanaPhoneRegex.test(formattedPhone)) {
      setError('Please enter a valid Ghana phone number (e.g., 0241234567)');
      return;
    }

    // Navigate to CreatePaymentRequest with phone and name
    navigation.navigate('CreatePaymentRequest', { 
      phone: formattedPhone,
      recipientName: recipientName 
    });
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
          <Text style={styles.title}>Request Payment</Text>
          <View style={{ width: 40 }} />
        </View>

        <ScrollView contentContainerStyle={styles.content}>
          <Text style={styles.subtitle}>
            Enter the phone number of the person you want to request payment from
          </Text>

          <InputField
            label="Recipient Phone Number"
            value={phone}
            onChangeText={setPhone}
            placeholder="e.g. 0241234567"
            keyboardType="phone-pad"
            error={error}
            icon={<Phone size={20} color={colors.text.muted} weight="light" />}
            required
          />

          <InputField
            label="Recipient Name"
            value={recipientName}
            onChangeText={() => {}}
            placeholder="Auto-filled from phone number"
            editable={false}
            icon={<User size={20} color={colors.text.muted} weight="light" />}
            hint={recipientName ? "✓ Verified user" : "Will appear after entering valid phone"}
          />

          <View style={styles.infoBox}>
            <Info size={24} color={colors.primary.royalBlue} weight="light" />
            <Text style={styles.infoText}>
              The recipient will receive a secure payment request. They can pay using Mobile Money to fund the escrow.
            </Text>
          </View>
        </ScrollView>

        <View style={styles.footer}>
          <AnimatedButton
            title="Continue"
            onPress={handleContinue}
            variant="primary"
            size="lg"
            fullWidth
            disabled={!formatPhoneNumber(phone).match(/^\+233[2-5][0-9]{8}$/)}
          />
        </View>
      </KeyboardAvoidingView>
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
  subtitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    textAlign: 'center',
    marginBottom: spacing.xl,
    lineHeight: 24,
  },
  infoBox: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    backgroundColor: 'rgba(31, 78, 121, 0.05)',
    borderRadius: borderRadius.xl,
    padding: spacing.lg,
    marginTop: spacing.xl,
    borderWidth: 1,
    borderColor: 'rgba(31, 78, 121, 0.1)',
    gap: spacing.md,
  },
  infoText: {
    flex: 1,
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.secondary,
    lineHeight: 22,
  },
  footer: {
    padding: spacing.xl,
    backgroundColor: colors.background.default,
  },
});
