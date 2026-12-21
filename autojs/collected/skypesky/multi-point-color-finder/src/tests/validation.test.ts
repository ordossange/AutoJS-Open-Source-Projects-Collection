import { describe, it, expect } from 'vitest';
import {
  appSettingsSchema,
  shortcutConfigSchema,
  connectionRecordSchema,
  validateAndMigrateSettings,
} from '../utils/validation';

describe('validation.ts - Zod Schemas', () => {
  describe('connectionRecordSchema', () => {
    it('should accept valid connection record', () => {
      const valid = { ip: '192.168.1.1', port: '5000' };
      const result = connectionRecordSchema.safeParse(valid);
      expect(result.success).toBe(true);
    });

    it('should reject empty ip', () => {
      const invalid = { ip: '', port: '5000' };
      const result = connectionRecordSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should reject empty port', () => {
      const invalid = { ip: '192.168.1.1', port: '' };
      const result = connectionRecordSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });
  });

  describe('shortcutConfigSchema', () => {
    it('should accept valid shortcut config with all fields', () => {
      const valid = {
        addLeftAnchor: 'Q',
        addCenterAnchor: 'W',
        addRightAnchor: 'E',
        clearList: 'F1',
        zoomIn: '+',
        zoomOut: '-',
        screenshot: 'S',
        import: 'I',
        test: 'T',
        generate: 'G',
        copy: 'C',
        clear: 'D',
        settings: '',
        rotate: 'R',
        reset: '0',
      };
      const result = shortcutConfigSchema.safeParse(valid);
      expect(result.success).toBe(true);
    });

    it('should accept empty string for settings shortcut', () => {
      const valid = {
        addLeftAnchor: 'Q',
        addCenterAnchor: 'W',
        addRightAnchor: 'E',
        clearList: 'F1',
        zoomIn: '+',
        zoomOut: '-',
        screenshot: 'S',
        import: 'I',
        test: 'T',
        generate: 'G',
        copy: 'C',
        clear: 'D',
        settings: '',
        rotate: 'R',
        reset: '0',
      };
      const result = shortcutConfigSchema.safeParse(valid);
      expect(result.success).toBe(true);
    });
  });

  describe('appSettingsSchema - partial validation', () => {
    it('should accept valid scale_index', () => {
      const valid = { scale_index: 7 };
      const result = appSettingsSchema.safeParse(valid);
      expect(result.success).toBe(true);
    });

    it('should reject invalid scale_index (negative)', () => {
      const invalid = { scale_index: -1 };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should reject invalid scale_index (too large)', () => {
      const invalid = { scale_index: 13 };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should reject invalid sim_index', () => {
      const invalid = { sim_index: 11 };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should accept all valid format modes', () => {
      const validModes = [
        '锚点找色测试',
        '锚点比色测试',
        'AJ找色',
        'AJ比色',
        '自定义找色',
      ];
      validModes.forEach((mode) => {
        const result = appSettingsSchema.safeParse({ format_mode: mode });
        expect(result.success).toBe(true);
      });
    });

    it('should reject invalid format_mode', () => {
      const invalid = { format_mode: 'InvalidMode' };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should reject invalid loupe_refresh_interval (too low)', () => {
      const invalid = { loupe_refresh_interval: 49 };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should reject invalid loupe_refresh_interval (too high)', () => {
      const invalid = { loupe_refresh_interval: 2001 };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should accept boundary loupe_refresh_interval values', () => {
      const min = { loupe_refresh_interval: 50 };
      const max = { loupe_refresh_interval: 2000 };
      expect(appSettingsSchema.safeParse(min).success).toBe(true);
      expect(appSettingsSchema.safeParse(max).success).toBe(true);
    });

    it('should reject invalid language', () => {
      const invalid = { language: 'fr' };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should accept zh and en languages', () => {
      expect(appSettingsSchema.safeParse({ language: 'zh' }).success).toBe(true);
      expect(appSettingsSchema.safeParse({ language: 'en' }).success).toBe(true);
    });

    it('should reject invalid theme', () => {
      const invalid = { theme: 'blue' };
      const result = appSettingsSchema.safeParse(invalid);
      expect(result.success).toBe(false);
    });

    it('should accept all valid themes', () => {
      ['system', 'light', 'dark'].forEach((theme) => {
        const result = appSettingsSchema.safeParse({ theme });
        expect(result.success).toBe(true);
      });
    });

    it('should accept null for nullable fields', () => {
      const valid = {
        last_ip: null,
        last_port: null,
        last_selected_device_id: null,
      };
      const result = appSettingsSchema.safeParse(valid);
      expect(result.success).toBe(true);
    });
  });

  describe('validateAndMigrateSettings - integration', () => {
    it('should return validated settings for full valid input', () => {
      const valid = {
        last_ip: '192.168.1.1',
        last_port: '5000',
        last_selected_device_id: 'device-123',
        scale_index: 5,
        sim_index: 0,
        format_mode: '锚点找色测试',
        loupe_refresh_interval: 200,
        language: 'en',
        theme: 'dark',
        shortcuts: {
          addLeftAnchor: 'Q',
          addCenterAnchor: 'W',
          addRightAnchor: 'E',
          clearList: 'F1',
          zoomIn: '+',
          zoomOut: '-',
          screenshot: 'S',
          import: 'I',
          test: 'T',
          generate: 'G',
          copy: 'C',
          clear: 'D',
          settings: '',
          rotate: 'R',
          reset: '0',
        },
        show_welcome_on_launch: true,
        successful_connections: [{ ip: '192.168.1.1', port: '5000' }],
      };
      const result = validateAndMigrateSettings(valid);
      expect(result).not.toBeNull();
      if (result) {
        expect(result.scale_index).toBe(5);
        expect(result.language).toBe('en');
        expect(result.theme).toBe('dark');
      }
    });

    it('should apply defaults to partial input', () => {
      const partial = { language: 'en' };
      const result = validateAndMigrateSettings(partial);
      expect(result).not.toBeNull();
      if (result) {
        expect(result.scale_index).toBe(7); // default
        expect(result.theme).toBe('dark'); // default
        expect(result.language).toBe('en');
      }
    });

    it('should return null for invalid scale_index', () => {
      const invalid = { scale_index: 999 };
      const result = validateAndMigrateSettings(invalid);
      expect(result).toBeNull();
    });

    it('should return null for null input', () => {
      const result = validateAndMigrateSettings(null);
      expect(result).toBeNull();
    });

    it('should return null for undefined input', () => {
      const result = validateAndMigrateSettings(undefined);
      expect(result).toBeNull();
    });

    it('should return null for non-object input', () => {
      expect(validateAndMigrateSettings('string')).toBeNull();
      expect(validateAndMigrateSettings(123)).toBeNull();
    });

    it('should return null for array input', () => {
      expect(validateAndMigrateSettings([])).toBeNull();
    });

    it('should validate successful_connections array items', () => {
      const invalid = {
        successful_connections: [{ ip: '', port: '5000' }],
      };
      const result = validateAndMigrateSettings(invalid);
      expect(result).toBeNull();
    });

    it('should accept empty successful_connections', () => {
      const valid = { successful_connections: [] };
      const result = validateAndMigrateSettings(valid);
      expect(result).not.toBeNull();
    });

    it('should accept multiple valid connections', () => {
      const valid = {
        successful_connections: [
          { ip: '192.168.1.1', port: '5000' },
          { ip: '192.168.1.2', port: '5001' },
        ],
      };
      const result = validateAndMigrateSettings(valid);
      expect(result).not.toBeNull();
      if (result) {
        expect(result.successful_connections).toHaveLength(2);
      }
    });
  });
});
