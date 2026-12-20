// Аватар профиля: фото, значок или первая буква имени на цветном кружке.
import React from 'react';
import { View, Image } from 'react-native';
import { colors } from '../ui/theme';
import { T, Icon } from '../ui/kit';
import { ICONS } from '../ui/icons';
import { profAv, avLetter } from '../core/account';

export function Avatar({ size = 44, letter }) {
  const c = colors(), a = profAv(), bg = a.c || c.accent;
  return <View style={{ width: size, height: size, borderRadius: size / 2, backgroundColor: bg, alignItems: 'center', justifyContent: 'center', overflow: 'hidden', borderWidth: 2, borderColor: c.card }}>
    {letter ? <T w="b" size={size * .4} color="#fff">{letter}</T>
      : a.k === 'p' && a.p ? <Image source={{ uri: a.p }} style={{ width: size, height: size }} />
      : a.k === 'i' && ICONS[a.i] ? <Icon n={a.i} size={Math.round(size * .5)} color="#fff" />
      : <T w="b" size={size * .4} color="#fff">{avLetter()}</T>}
  </View>;
}
