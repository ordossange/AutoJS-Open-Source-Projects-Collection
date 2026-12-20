import React, { useRef, useState } from 'react';
import { View, TextInput, StyleSheet } from 'react-native';
import { colors, spacing } from '@theme';

interface PINInputProps {
  length?: number;
  onComplete: (pin: string) => void;
  masked?: boolean;
}

export default function PINInput({ 
  length = 4, 
  onComplete,
  masked = true 
}: PINInputProps) {
  const [pin, setPin] = useState<string[]>(Array(length).fill(''));
  const inputRefs = useRef<Array<TextInput | null>>([]);

  const handleChange = (text: string, index: number) => {
    if (text.length > 1) {
      // Pasted text
      const digits = text.slice(0, length).split('');
      setPin(digits);
      if (digits.length === length) {
        onComplete(digits.join(''));
      }
      return;
    }

    const newPin = [...pin];
    newPin[index] = text;
    setPin(newPin);

    // Auto-focus next input
    if (text && index < length - 1) {
      inputRefs.current[index + 1]?.focus();
    }

    // Call onComplete when all digits entered
    if (newPin.every((digit) => digit !== '') && newPin.length === length) {
      onComplete(newPin.join(''));
    }
  };

  const handleKeyPress = (key: string, index: number) => {
    if (key === 'Backspace' && !pin[index] && index > 0) {
      inputRefs.current[index - 1]?.focus();
    }
  };

  return (
    <View style={styles.container}>
      {pin.map((digit, index) => (
        <TextInput
          key={index}
          ref={(ref) => (inputRefs.current[index] = ref)}
          style={[styles.input, digit && styles.inputFilled]}
          value={masked && digit ? '●' : digit}
          onChangeText={(text) => handleChange(text, index)}
          onKeyPress={({ nativeEvent }) => handleKeyPress(nativeEvent.key, index)}
          keyboardType="numeric"
          maxLength={1}
          selectTextOnFocus
          autoFocus={index === 0}
        />
      ))}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    marginVertical: spacing.lg,
  },
  input: {
    width: 56,
    height: 56,
    borderWidth: 2,
    borderColor: colors.gray[300],
    borderRadius: 12,
    fontSize: 24,
    textAlign: 'center',
    color: colors.text.primary,
  },
  inputFilled: {
    borderColor: colors.primary[500],
  },
});
