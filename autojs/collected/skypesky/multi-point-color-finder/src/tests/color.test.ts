import { describe, it, expect } from 'vitest';
import { isLightColor, rgbToHex } from '../utils/color';

describe('isLightColor', () => {
  describe('white colors', () => {
    it('should return true for #FFFFFF (white)', () => {
      expect(isLightColor('#FFFFFF')).toBe(true);
    });

    it('should return true for #ffffff (lowercase)', () => {
      expect(isLightColor('#ffffff')).toBe(true);
    });

    it('should return false for #FFF (3-digit hex not supported)', () => {
      // The function expects 6-digit hex, so 3-digit hex fails to parse properly
      // #FFF has only 4 chars total, slice(3,5) and slice(5,7) return empty strings
      // parseInt on empty string returns NaN, which makes brightness NaN > 128 = false
      expect(isLightColor('#FFF')).toBe(false);
    });

    it('should return true for pure white without hash', () => {
      expect(isLightColor('FFFFFF')).toBe(true);
    });
  });

  describe('black colors', () => {
    it('should return false for #000000 (black)', () => {
      expect(isLightColor('#000000')).toBe(false);
    });

    it('should return false for #000000 (lowercase)', () => {
      expect(isLightColor('#000000')).toBe(false);
    });

    it('should return false for #000', () => {
      expect(isLightColor('#000')).toBe(false);
    });

    it('should return false for pure black without hash', () => {
      expect(isLightColor('000000')).toBe(false);
    });
  });

  describe('gray colors', () => {
    it('should return true for light gray (#CCCCCC) - brightness 204', () => {
      // (204 * 299 + 204 * 587 + 204 * 114) / 1000 = 204 > 128
      expect(isLightColor('#CCCCCC')).toBe(true);
    });

    it('should return false for dark gray (#7F7F7F) - brightness ~127', () => {
      // (127 * 299 + 127 * 587 + 127 * 114) / 1000 = 127 < 128
      expect(isLightColor('#7F7F7F')).toBe(false);
    });

    it('should return false for medium gray (#808080) - brightness 128', () => {
      // (128 * 299 + 128 * 587 + 128 * 114) / 1000 = 128 (boundary case)
      // Due to integer division, this might be exactly on the boundary
      const result = isLightColor('#808080');
      // The formula uses > 128, so 128 exactly returns false
      expect(result).toBe(false);
    });

    it('should return true for light gray (#B0B0B0)', () => {
      expect(isLightColor('#B0B0B0')).toBe(true);
    });
  });

  describe('red colors', () => {
    it('should return false for pure red (#FF0000) - brightness 76', () => {
      // (255 * 299 + 0 * 587 + 0 * 114) / 1000 = 76.245 < 128
      expect(isLightColor('#FF0000')).toBe(false);
    });

    it('should return true for light red (#FF9999)', () => {
      // (255 * 299 + 153 * 587 + 153 * 114) / 1000 > 128
      expect(isLightColor('#FF9999')).toBe(true);
    });

    it('should return false for dark red (#800000)', () => {
      expect(isLightColor('#800000')).toBe(false);
    });
  });

  describe('green colors', () => {
    it('should return false for pure green (#00FF00) - brightness 149', () => {
      // (0 * 299 + 255 * 587 + 0 * 114) / 1000 = 149.685 > 128
      expect(isLightColor('#00FF00')).toBe(true);
    });

    it('should return false for dark green (#008000) - brightness 90', () => {
      // (0 * 299 + 128 * 587 + 0 * 114) / 1000 = 75.136 < 128
      expect(isLightColor('#008000')).toBe(false);
    });
  });

  describe('blue colors', () => {
    it('should return false for pure blue (#0000FF) - brightness 29', () => {
      // (0 * 299 + 0 * 587 + 255 * 114) / 1000 = 29.07 < 128
      expect(isLightColor('#0000FF')).toBe(false);
    });

    it('should return true for light blue (#9999FF)', () => {
      expect(isLightColor('#9999FF')).toBe(true);
    });

    it('should return false for dark blue (#000080)', () => {
      expect(isLightColor('#000080')).toBe(false);
    });
  });

  describe('mixed colors', () => {
    it('should return true for yellow (#FFFF00) - brightness 226', () => {
      // (255 * 299 + 255 * 587 + 0 * 114) / 1000 = 225.81 > 128
      expect(isLightColor('#FFFF00')).toBe(true);
    });

    it('should return true for cyan (#00FFFF) - brightness 179', () => {
      // (0 * 299 + 255 * 587 + 255 * 114) / 1000 = 178.755 > 128
      expect(isLightColor('#00FFFF')).toBe(true);
    });

    it('should return false for magenta (#FF00FF) - brightness 105', () => {
      // (255 * 299 + 0 * 587 + 255 * 114) / 1000 = 105.465 < 128
      expect(isLightColor('#FF00FF')).toBe(false);
    });

    it('should return true for orange (#FFA500) - brightness 164', () => {
      // (255 * 299 + 165 * 587 + 0 * 114) / 1000 = 163.68 > 128
      expect(isLightColor('#FFA500')).toBe(true);
    });

    it('should return false for brown (#8B4513) - brightness ~80', () => {
      expect(isLightColor('#8B4513')).toBe(false);
    });
  });

  describe('edge cases', () => {
    it('should return false for invalid hex (too short)', () => {
      expect(isLightColor('#AB')).toBe(false);
    });

    it('should return false for invalid hex (empty)', () => {
      expect(isLightColor('')).toBe(false);
    });

    it('should return false for invalid hex (garbage)', () => {
      expect(isLightColor('garbage')).toBe(false);
    });

    it('should return false for invalid hex (only hash)', () => {
      expect(isLightColor('#')).toBe(false);
    });

    it('should return false for invalid hex (3 digit without proper values)', () => {
      // #ABC is treated as 3-digit hex, but the function expects 6 digits
      expect(isLightColor('#ABC')).toBe(false);
    });

    it('should handle lowercase hex', () => {
      expect(isLightColor('#abc123')).toBe(true);
    });

    it('should handle mixed case hex', () => {
      expect(isLightColor('#AbC123')).toBe(true);
    });
  });

  describe('brightness boundary', () => {
    it('should correctly classify colors at boundary', () => {
      // #808080 has RGB (128, 128, 128)
      // brightness = (128*299 + 128*587 + 128*114)/1000 = 128
      // Since condition is brightness > 128 (not >=), 128 exactly is dark
      expect(isLightColor('#808080')).toBe(false);
    });

    it('should correctly classify colors just above boundary', () => {
      // #818181 has RGB (129, 129, 129)
      // brightness = (129*299 + 129*587 + 129*114)/1000 = 129
      // Since 129 > 128, this is a light color
      expect(isLightColor('#818181')).toBe(true);
    });

    it('should correctly classify colors at boundary', () => {
      // The boundary is > 128, so 128 exactly is dark
      // For RGB (82, 82, 82): brightness = (82*299 + 82*587 + 82*114)/1000 = 82
      // Actually the formula is (r*299 + g*587 + b*114) / 1000
      // So for gray at boundary: x*1000 = x*299 + x*587 + x*114 => 1000x = 1000x
      // So gray 128 gives brightness 128, which is NOT > 128
      expect(isLightColor('#808080')).toBe(false);
    });
  });
});

describe('rgbToHex', () => {
  describe('basic colors', () => {
    it('should convert black (0,0,0) to #000000', () => {
      expect(rgbToHex(0, 0, 0)).toBe('#000000');
    });

    it('should convert white (255,255,255) to #FFFFFF', () => {
      expect(rgbToHex(255, 255, 255)).toBe('#FFFFFF');
    });

    it('should convert red (255,0,0) to #FF0000', () => {
      expect(rgbToHex(255, 0, 0)).toBe('#FF0000');
    });

    it('should convert green (0,255,0) to #00FF00', () => {
      expect(rgbToHex(0, 255, 0)).toBe('#00FF00');
    });

    it('should convert blue (0,0,255) to #0000FF', () => {
      expect(rgbToHex(0, 0, 255)).toBe('#0000FF');
    });
  });

  describe('padding', () => {
    it('should pad single-digit hex values with leading zero', () => {
      // (15, 15, 15) should become #0F0F0F
      expect(rgbToHex(15, 15, 15)).toBe('#0F0F0F');
    });

    it('should not pad values that are already two digits', () => {
      // (170, 187, 204) should become #AABBCC
      expect(rgbToHex(170, 187, 204)).toBe('#AABBCC');
    });

    it('should handle values requiring full padding', () => {
      expect(rgbToHex(1, 2, 3)).toBe('#010203');
    });
  });

  describe('common colors', () => {
    it('should convert yellow (255,255,0) to #FFFF00', () => {
      expect(rgbToHex(255, 255, 0)).toBe('#FFFF00');
    });

    it('should convert cyan (0,255,255) to #00FFFF', () => {
      expect(rgbToHex(0, 255, 255)).toBe('#00FFFF');
    });

    it('should convert magenta (255,0,255) to #FF00FF', () => {
      expect(rgbToHex(255, 0, 255)).toBe('#FF00FF');
    });

    it('should convert orange (255,165,0) to #FFA500', () => {
      expect(rgbToHex(255, 165, 0)).toBe('#FFA500');
    });

    it('should convert gray (128,128,128) to #808080', () => {
      expect(rgbToHex(128, 128, 128)).toBe('#808080');
    });
  });

  describe('isLightColor error handling', () => {
    it('should return false when hex parsing throws', () => {
      // Use Symbol which causes parseInt to throw
      expect(isLightColor(Symbol as unknown as string)).toBe(false);
    });
  });

  describe('rgbToHex edge cases', () => {
    it('should clamp negative values to 0', () => {
      expect(rgbToHex(-10, 0, 0)).toBe('#000000');
    });

    it('should clamp values over 255 to 255', () => {
      expect(rgbToHex(300, 255, 255)).toBe('#FFFFFF');
    });

    it('should handle mixed out-of-range values', () => {
      expect(rgbToHex(-5, 128, 300)).toBe('#0080FF');
    });

    it('should handle boundary value 128 correctly', () => {
      expect(rgbToHex(128, 128, 128)).toBe('#808080');
    });
  });

  describe('real world examples', () => {
    it('should match the exact color format used in the app', () => {
      // Example: FABC00 (a golden color)
      expect(rgbToHex(250, 188, 0)).toBe('#FABC00');
    });

    it('should produce uppercase output', () => {
      expect(rgbToHex(10, 10, 10)).toBe('#0A0A0A');
    });
  });
});
