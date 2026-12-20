// apps/mobile/src/components/icons/HomeIcon.tsx
// REDESIGN: Replaced SVG with Phosphor House icon

import React from 'react';
import { House } from 'phosphor-react-native';

interface IconProps {
  color: string;
  size: number;
}

export default function HomeIcon({ color, size }: IconProps) {
  return <House size={size} color={color} weight="light" />;
}