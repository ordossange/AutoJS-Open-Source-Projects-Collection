// apps/mobile/src/components/icons/EscrowIcon.tsx
// REDESIGN: Replaced SVG with Phosphor ShieldCheck icon

import React from 'react';
import { ShieldCheck } from 'phosphor-react-native';

interface IconProps {
  color: string;
  size: number;
}

export default function EscrowIcon({ color, size }: IconProps) {
  return <ShieldCheck size={size} color={color} weight="light" />;
}