import { describe, it, expect } from 'vitest';
import {
  RIGHT_SIDER_WIDTH,
  SCALE_OPTIONS,
  SIM_OPTIONS,
  FORMAT_OPTIONS,
  DEFAULT_LEFT_SIDER_WIDTH,
} from '../utils/constants';

describe('Constants', () => {
  describe('RIGHT_SIDER_WIDTH', () => {
    it('should be 400', () => {
      expect(RIGHT_SIDER_WIDTH).toBe(400);
    });

    it('should be a positive number', () => {
      expect(RIGHT_SIDER_WIDTH).toBeGreaterThan(0);
    });
  });

  describe('DEFAULT_LEFT_SIDER_WIDTH', () => {
    it('should be 320', () => {
      expect(DEFAULT_LEFT_SIDER_WIDTH).toBe(320);
    });

    it('should be a positive number', () => {
      expect(DEFAULT_LEFT_SIDER_WIDTH).toBeGreaterThan(0);
    });

    it('should be different from RIGHT_SIDER_WIDTH', () => {
      expect(DEFAULT_LEFT_SIDER_WIDTH).not.toBe(RIGHT_SIDER_WIDTH);
    });
  });

  describe('SCALE_OPTIONS', () => {
    it('should have 13 scale options', () => {
      expect(SCALE_OPTIONS).toHaveLength(13);
    });

    it('should start with 0.3', () => {
      expect(SCALE_OPTIONS[0]).toBe(0.3);
    });

    it('should have 1.0 at index 7 (default)', () => {
      expect(SCALE_OPTIONS[7]).toBe(1.0);
    });

    it('should end with 2.0', () => {
      expect(SCALE_OPTIONS[12]).toBe(2.0);
    });

    it('should be in ascending order', () => {
      for (let i = 1; i < SCALE_OPTIONS.length; i++) {
        expect(SCALE_OPTIONS[i]).toBeGreaterThan(SCALE_OPTIONS[i - 1]);
      }
    });

    it('should contain all expected values', () => {
      const expected = [0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9, 1.0, 1.2, 1.4, 1.6, 1.8, 2.0];
      expect(SCALE_OPTIONS).toEqual(expected);
    });

    it('should include common scale values', () => {
      expect(SCALE_OPTIONS).toContain(0.5);
      expect(SCALE_OPTIONS).toContain(1.0);
      expect(SCALE_OPTIONS).toContain(2.0);
    });

    it('should be all numbers', () => {
      SCALE_OPTIONS.forEach((scale) => {
        expect(typeof scale).toBe('number');
      });
    });

    it('should have no NaN values', () => {
      SCALE_OPTIONS.forEach((scale) => {
        expect(Number.isNaN(scale)).toBe(false);
      });
    });
  });

  describe('SIM_OPTIONS', () => {
    it('should have 6 similarity options', () => {
      expect(SIM_OPTIONS).toHaveLength(6);
    });

    it('should start with 100 (exact match)', () => {
      expect(SIM_OPTIONS[0]).toBe(100);
    });

    it('should end with 0 (custom)', () => {
      expect(SIM_OPTIONS[5]).toBe(0);
    });

    it('should be in descending order', () => {
      for (let i = 1; i < SIM_OPTIONS.length; i++) {
        expect(SIM_OPTIONS[i]).toBeLessThan(SIM_OPTIONS[i - 1]);
      }
    });

    it('should have 100 at index 0', () => {
      expect(SIM_OPTIONS[0]).toBe(100);
    });

    it('should have 95 at index 1', () => {
      expect(SIM_OPTIONS[1]).toBe(95);
    });

    it('should have 90 at index 2', () => {
      expect(SIM_OPTIONS[2]).toBe(90);
    });

    it('should have 85 at index 3', () => {
      expect(SIM_OPTIONS[3]).toBe(85);
    });

    it('should have 80 at index 4', () => {
      expect(SIM_OPTIONS[4]).toBe(80);
    });

    it('should have 0 at index 5', () => {
      expect(SIM_OPTIONS[5]).toBe(0);
    });

    it('should be all numbers', () => {
      SIM_OPTIONS.forEach((sim) => {
        expect(typeof sim).toBe('number');
      });
    });

    it('should have valid similarity percentages', () => {
      const validPercentages = [100, 95, 90, 85, 80, 0];
      expect(SIM_OPTIONS).toEqual(validPercentages);
    });
  });

  describe('FORMAT_OPTIONS', () => {
    it('should have 5 format options', () => {
      expect(FORMAT_OPTIONS).toHaveLength(5);
    });

    it('should have value and i18nKey properties', () => {
      FORMAT_OPTIONS.forEach((option) => {
        expect(option).toHaveProperty('value');
        expect(option).toHaveProperty('i18nKey');
      });
    });

    it('should have correct AutoJs Find Color option', () => {
      const autoJsFind = FORMAT_OPTIONS.find((o) => o.value === 'AutoJs找色');
      expect(autoJsFind).toBeDefined();
      expect(autoJsFind?.i18nKey).toBe('autoJsFindColor');
    });

    it('should have correct AutoJs Compare option', () => {
      const autoJsCompare = FORMAT_OPTIONS.find((o) => o.value === 'AutoJs比色');
      expect(autoJsCompare).toBeDefined();
      expect(autoJsCompare?.i18nKey).toBe('autoJsCompare');
    });

    it('should have correct DM Find Color option', () => {
      const dmFind = FORMAT_OPTIONS.find((o) => o.value === '大漠找色');
      expect(dmFind).toBeDefined();
      expect(dmFind?.i18nKey).toBe('dmFindColor');
    });

    it('should have correct Anchor Find Color option', () => {
      const anchorFind = FORMAT_OPTIONS.find((o) => o.value === '锚点找色');
      expect(anchorFind).toBeDefined();
      expect(anchorFind?.i18nKey).toBe('anchorFindColor');
    });

    it('should have correct Anchor Compare option', () => {
      const anchorCompare = FORMAT_OPTIONS.find((o) => o.value === '锚点比色');
      expect(anchorCompare).toBeDefined();
      expect(anchorCompare?.i18nKey).toBe('anchorCompare');
    });

    it('should have unique values', () => {
      const values = FORMAT_OPTIONS.map((o) => o.value);
      const uniqueValues = new Set(values);
      expect(uniqueValues.size).toBe(values.length);
    });

    it('should have unique i18nKeys', () => {
      const i18nKeys = FORMAT_OPTIONS.map((o) => o.i18nKey);
      const uniqueKeys = new Set(i18nKeys);
      expect(uniqueKeys.size).toBe(i18nKeys.length);
    });

    it('should have all string values', () => {
      FORMAT_OPTIONS.forEach((option) => {
        expect(typeof option.value).toBe('string');
        expect(typeof option.i18nKey).toBe('string');
      });
    });

    it('should contain Chinese format names', () => {
      const values = FORMAT_OPTIONS.map((o) => o.value);
      expect(values).toContain('AutoJs找色');
      expect(values).toContain('AutoJs比色');
      expect(values).toContain('大漠找色');
      expect(values).toContain('锚点找色');
      expect(values).toContain('锚点比色');
    });
  });
});
