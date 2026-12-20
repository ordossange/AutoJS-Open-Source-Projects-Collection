// apps/mobile/src/screens/settings/KYCUploadScreen.tsx
import React, { useState } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity, Image } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, Camera, IdentificationCard, Passport, Car } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import AnimatedButton from '../../components/atoms/AnimatedButton';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

const DOC_TYPES = [
  { label: 'National ID', icon: IdentificationCard },
  { label: 'Passport', icon: Passport },
  { label: 'Driver\'s License', icon: Car },
];

export default function KYCUploadScreen() {
  const navigation = useNavigation();

  const [docType, setDocType] = useState(DOC_TYPES[0]);
  const [frontImage, setFrontImage] = useState<string | null>(null);
  const [backImage, setBackImage] = useState<string | null>(null);
  const [selfieImage, setSelfieImage] = useState<string | null>(null);

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Upload Documents</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <Text style={styles.description}>
          Upload clear photos of your document and a selfie for verification
        </Text>

        <View style={styles.docTypeSection}>
          <Text style={styles.label}>Document Type</Text>
          <View style={styles.docTypeButtons}>
            {DOC_TYPES.map((type) => {
              const Icon = type.icon;
              const isSelected = docType.label === type.label;
              return (
                <TouchableOpacity
                  key={type.label}
                  style={[
                    styles.docTypeButton,
                    isSelected && styles.docTypeButtonSelected,
                  ]}
                  onPress={() => setDocType(type)}
                >
                  <Icon size={24} color={isSelected ? colors.neutral.white : colors.primary.royalBlue} weight="light" />
                  <Text style={[
                    styles.docTypeText,
                    isSelected && styles.docTypeTextSelected,
                  ]}>
                    {type.label}
                  </Text>
                </TouchableOpacity>
              );
            })}
          </View>
        </View>

        <View style={styles.uploadSection}>
          <Text style={styles.sectionTitle}>Document Photos</Text>

          <TouchableOpacity style={styles.uploadCard}>
            <Camera size={32} color={colors.primary.royalBlue} weight="light" />
            <Text style={styles.uploadText}>Front Side</Text>
            {frontImage && <Image source={{ uri: frontImage }} style={styles.previewImage} />}
          </TouchableOpacity>

          <TouchableOpacity style={styles.uploadCard}>
            <Camera size={32} color={colors.primary.royalBlue} weight="light" />
            <Text style={styles.uploadText}>Back Side</Text>
            {backImage && <Image source={{ uri: backImage }} style={styles.previewImage} />}
          </TouchableOpacity>

          <TouchableOpacity style={styles.uploadCard}>
            <Camera size={32} color={colors.primary.royalBlue} weight="light" />
            <Text style={styles.uploadText}>Selfie with Document</Text>
            {selfieImage && <Image source={{ uri: selfieImage }} style={styles.previewImage} />}
          </TouchableOpacity>
        </View>

        <AnimatedButton
          title="Submit for Review"
          onPress={() => {}}
          variant="primary"
          size="lg"
          fullWidth
          style={styles.submitButton}
          disabled={!frontImage || !backImage || !selfieImage}
        />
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
    flexGrow: 1,
  },
  description: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    marginBottom: spacing.xl,
    lineHeight: 22,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    color: colors.text.primary,
    marginBottom: spacing.md,
  },
  docTypeSection: {
    marginBottom: spacing.xl,
  },
  docTypeButtons: {
    flexDirection: 'row',
    gap: spacing.md,
  },
  docTypeButton: {
    flex: 1,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    borderWidth: 1,
    borderColor: colors.border.default,
    gap: spacing.sm,
  },
  docTypeButtonSelected: {
    backgroundColor: colors.primary.royalBlue,
    borderColor: colors.primary.royalBlue,
  },
  docTypeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.primary.royalBlue,
  },
  docTypeTextSelected: {
    color: colors.neutral.white,
  },
  uploadSection: {
    marginBottom: spacing.xl,
  },
  sectionTitle: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
    marginBottom: spacing.lg,
  },
  uploadCard: {
    alignItems: 'center',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.xl,
    padding: spacing['2xl'],
    marginBottom: spacing.lg,
    borderWidth: 2,
    borderColor: colors.border.default,
    borderStyle: 'dashed',
    ...shadows.sm,
  },
  uploadText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.primary,
    marginTop: spacing.md,
  },
  previewImage: {
    width: '100%',
    height: 200,
    borderRadius: borderRadius.lg,
    marginTop: spacing.md,
  },
  submitButton: {
    marginTop: 'auto',
  },
});