// apps/mobile/src/components/icons/TransactionsIcon.tsx
// REDESIGN: Replaced SVG with Phosphor List icon

import React from 'react';
import { List } from 'phosphor-react-native';

interface IconProps {
  color: string;
  size: number;
}

export default function TransactionsIcon({ color, size }: IconProps) {
  return <List size={size} color={color} weight="light" />;
}