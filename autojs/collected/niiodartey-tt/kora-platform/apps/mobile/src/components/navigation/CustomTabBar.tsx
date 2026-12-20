// apps/mobile/src/components/navigation/CustomTabBar.tsx
import React from 'react';
import { View, TouchableOpacity, StyleSheet, Text } from 'react-native';
import {
  House,
  List,
  ChatTeardrop,
  User,
  Plus
} from 'phosphor-react-native';
import { colors, spacing, borderRadius, shadows, typography } from '../../theme/designSystem';

type IconType = typeof House;

export default function CustomTabBar({ state, descriptors, navigation, onFabPress }) {
  return (
    <View style={styles.outerContainer}>
      <View style={styles.container}>
        {state.routes.map((route, index) => {
          const { options } = descriptors[route.key];
          const label = options.tabBarLabel as string || route.name;
          const isFocused = state.index === index;

          const onPress = () => {
            const event = navigation.emit({
              type: 'tabPress',
              target: route.key,
              canPreventDefault: true,
            });

            if (!isFocused && !event.defaultPrevented) {
              navigation.navigate(route.name);
            }
          };

          // Handle FAB placeholder - render the elevated FAB button
          if (route.name === 'FABPlaceholder') {
            return (
              <View key={route.key} style={styles.tabItem}>
                <View style={styles.fabContainer}>
                  <TouchableOpacity style={styles.fab} onPress={onFabPress}>
                    <Plus size={28} color={colors.neutral.white} weight="bold" />
                  </TouchableOpacity>
                </View>
              </View>
            );
          }

          let IconComponent: IconType | null = null;
          switch (route.name) {
            case 'HomeTab':
              IconComponent = House;
              break;
            case 'TransactionsTab':
              IconComponent = List;
              break;
            case 'ChatsTab':
              IconComponent = ChatTeardrop;
              break;
            case 'ProfileTab':
              IconComponent = User;
              break;
          }

          if (!IconComponent) {
            return <View key={route.key} style={styles.tabItem} />;
          }

          return (
            <TouchableOpacity
              key={route.key}
              accessibilityRole="button"
              accessibilityState={{ selected: isFocused }}
              accessibilityLabel={options.tabBarAccessibilityLabel}
              testID={options.tabBarTestID}
              onPress={onPress}
              style={styles.tabItem}
            >
              <IconComponent
                size={26}
                color={isFocused ? colors.primary.royalBlue : colors.text.muted}
                weight={isFocused ? "fill" : "regular"}
              />
              <Text style={[
                styles.label,
                { color: isFocused ? colors.primary.royalBlue : colors.text.muted }
              ]}>
                {label}
              </Text>
            </TouchableOpacity>
          );
        })}
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  outerContainer: {
    position: 'relative',
  },
  container: {
    flexDirection: 'row',
    backgroundColor: colors.neutral.white,
    height: 65,
    paddingHorizontal: spacing.md,
    paddingBottom: spacing.sm,
    alignItems: 'flex-end',
    borderTopWidth: 0.5,
    borderTopColor: colors.neutral.gray + '20',
    ...shadows.lg,
    elevation: 8,
  },
  tabItem: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'flex-end',
    paddingBottom: spacing.xs,
  },
  label: {
    fontFamily: typography.fontFamily,
    fontSize: typography.fontSize.caption,
    fontWeight: typography.weight.medium,
    marginTop: 4,
  },
  fabContainer: {
    position: 'absolute',
    bottom: 0,
    alignItems: 'center',
    justifyContent: 'center',
  },
  fab: {
    width: 56,
    height: 56,
    borderRadius: borderRadius.full,
    backgroundColor: colors.primary.royalBlue,
    justifyContent: 'center',
    alignItems: 'center',
    marginBottom: 10,
    ...shadows.lg,
    elevation: 12,
  },
});