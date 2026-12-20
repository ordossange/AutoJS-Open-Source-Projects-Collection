// apps/mobile/src/screens/settings/TrustedDevicesScreen.tsx
import React, { useState, useEffect } from 'react';
import { View, Text, ScrollView, StyleSheet, TouchableOpacity, ActivityIndicator } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ArrowLeft, DeviceMobile, Laptop, CheckCircle } from 'phosphor-react-native';
import { useNavigation } from '@react-navigation/native';
import { usersApi } from '../../services/api/user';
import PremiumModal from '../../components/modals/PremiumModal';
import {
  colors,
  typography,
  spacing,
  borderRadius,
  shadows,
} from '../../theme/designSystem';

interface Device {
  id: string;
  name: string;
  type: string;
  lastActive: string;
  isCurrent: boolean;
}

export default function TrustedDevicesScreen() {
  const navigation = useNavigation();

  const [devices, setDevices] = useState<Device[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [showConfirm, setShowConfirm] = useState(false);
  const [selectedDevice, setSelectedDevice] = useState<Device | null>(null);
  const [isRemoving, setIsRemoving] = useState(false);

  useEffect(() => {
    loadDevices();
  }, []);

  const loadDevices = async () => {
    try {
      const data = await usersApi.getDevices();
      setDevices(data);
    } catch (error) {
      console.error('Failed to load devices:', error);
    } finally {
      setIsLoading(false);
    }
  };

  const handleRemoveClick = (device: Device) => {
    setSelectedDevice(device);
    setShowConfirm(true);
  };

  const handleRemoveConfirm = async () => {
    if (!selectedDevice) return;

    setIsRemoving(true);
    try {
      await usersApi.removeDevice(selectedDevice.id);
      setDevices(devices.filter(d => d.id !== selectedDevice.id));
      setShowConfirm(false);
      setSelectedDevice(null);
    } catch (error) {
      console.error('Failed to remove device:', error);
    } finally {
      setIsRemoving(false);
    }
  };

  const getDeviceIcon = (type: string) => {
    switch (type) {
      case 'iOS':
      case 'Android':
        return DeviceMobile;
      case 'Web':
        return Laptop;
      default:
        return DeviceMobile;
    }
  };

  if (isLoading) {
    return (
      <SafeAreaView style={styles.container} edges={['top']}>
        <View style={styles.header}>
          <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
            <ArrowLeft size={24} color={colors.text.primary} weight="light" />
          </TouchableOpacity>
          <Text style={styles.title}>Trusted Devices</Text>
          <View style={{ width: 40 }} />
        </View>
        <View style={styles.loadingContainer}>
          <ActivityIndicator size="large" color={colors.primary.royalBlue} />
          <Text style={styles.loadingText}>Loading devices...</Text>
        </View>
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.container} edges={['top']}>
      <View style={styles.header}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backButton}>
          <ArrowLeft size={24} color={colors.text.primary} weight="light" />
        </TouchableOpacity>
        <Text style={styles.title}>Trusted Devices</Text>
        <View style={{ width: 40 }} />
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <Text style={styles.description}>
          These devices have access to your Kora account
        </Text>

        {devices.length === 0 ? (
          <View style={styles.emptyState}>
            <Text style={styles.emptyText}>No devices found</Text>
          </View>
        ) : (
          <View style={styles.devicesList}>
            {devices.map((device, index) => {
              const Icon = getDeviceIcon(device.type);
              return (
                <View key={index} style={styles.deviceItem}>
                  <View style={styles.deviceLeft}>
                    <View style={styles.deviceIcon}>
                      <Icon size={24} color={colors.primary.royalBlue} weight="light" />
                    </View>
                    <View>
                      <View style={styles.deviceNameRow}>
                        <Text style={styles.deviceName}>{device.name}</Text>
                        {device.isCurrent && (
                          <View style={styles.currentBadge}>
                            <CheckCircle size={16} color={colors.accent.mintSage} weight="fill" />
                            <Text style={styles.currentText}>Current</Text>
                          </View>
                        )}
                      </View>
                      <Text style={styles.lastActive}>{device.lastActive}</Text>
                    </View>
                  </View>
                  {!device.isCurrent && (
                    <TouchableOpacity 
                      style={styles.removeButton}
                      onPress={() => handleRemoveClick(device)}
                    >
                      <Text style={styles.removeText}>Remove</Text>
                    </TouchableOpacity>
                  )}
                </View>
              );
            })}
          </View>
        )}
      </ScrollView>

      <PremiumModal
        visible={showConfirm}
        type="warning"
        title="Remove Device"
        message={`Are you sure you want to remove ${selectedDevice?.name}? This device will need to log in again.`}
        primaryButtonText={isRemoving ? 'Removing...' : 'Yes, Remove'}
        secondaryButtonText="Cancel"
        onPrimaryPress={handleRemoveConfirm}
        onSecondaryPress={() => {
          setShowConfirm(false);
          setSelectedDevice(null);
        }}
        onClose={() => {
          setShowConfirm(false);
          setSelectedDevice(null);
        }}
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
  },
  loadingContainer: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    gap: spacing.md,
  },
  loadingText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
  },
  description: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
    marginBottom: spacing.xl,
    lineHeight: 22,
  },
  emptyState: {
    padding: spacing['2xl'],
    alignItems: 'center',
  },
  emptyText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.text.muted,
  },
  devicesList: {
    gap: spacing.md,
  },
  deviceItem: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: colors.background.card,
    borderRadius: borderRadius.lg,
    padding: spacing.lg,
    ...shadows.sm,
  },
  deviceLeft: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
  },
  deviceIcon: {
    width: 48,
    height: 48,
    borderRadius: borderRadius.md,
    backgroundColor: 'rgba(31, 78, 121, 0.1)',
    justifyContent: 'center',
    alignItems: 'center',
    marginRight: spacing.md,
  },
  deviceNameRow: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.sm,
    marginBottom: spacing.xs,
  },
  deviceName: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    fontWeight: typography.weight.semibold,
    color: colors.text.primary,
  },
  currentBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: 'rgba(16, 185, 129, 0.1)',
    paddingHorizontal: spacing.sm,
    paddingVertical: spacing.xs,
    borderRadius: borderRadius.full,
    gap: spacing.xs,
  },
  currentText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.accent.mintSage,
    fontWeight: typography.weight.semibold,
  },
  lastActive: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    color: colors.text.muted,
  },
  removeButton: {
    paddingHorizontal: spacing.md,
    paddingVertical: spacing.sm,
  },
  removeText: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.body,
    color: colors.error.red,
    fontWeight: typography.weight.medium,
  },
});