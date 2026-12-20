// apps/mobile/src/components/icons/ProfileIcon.tsx
// REDESIGN: Replaced SVG with Phosphor User icon

import React from 'react';
import { User } from 'phosphor-react-native';

interface IconProps {
  color: string;
  size: number;
}

export default function ProfileIcon({ color, size }: IconProps) {
  return <User size={size} color={color} weight="light" />;
}