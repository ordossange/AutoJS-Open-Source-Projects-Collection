import { describe, it, expect } from 'vitest';
import { DEFAULT_SETTINGS, DEFAULT_SHORTCUTS, AppSettings, ShortcutConfig } from '../types';

describe('Types', () => {
  describe('ShortcutConfig interface', () => {
    it('should have all required properties', () => {
      const shortcut: ShortcutConfig = {
        addLeftAnchor: 'Q',
        addCenterAnchor: 'W',
        addRightAnchor: 'E',
        clearList: 'F1',
        zoomIn: '+',
        zoomOut: '-',
        screenshot: '',
        import: '',
        test: '',
        generate: '',
        copy: '',
        clear: '',
        settings: '',
        rotate: 'R',
        reset: '0',
      };
      expect(shortcut.addLeftAnchor).toBe('Q');
      expect(shortcut.clearList).toBe('F1');
      expect(shortcut.zoomIn).toBe('+');
      expect(shortcut.zoomOut).toBe('-');
    });

    it('should allow empty string values', () => {
      const shortcut: ShortcutConfig = {
        addLeftAnchor: '',
        addCenterAnchor: '',
        addRightAnchor: '',
        clearList: '',
        zoomIn: '',
        zoomOut: '',
        screenshot: '',
        import: '',
        test: '',
        generate: '',
        copy: '',
        clear: '',
        settings: '',
        rotate: '',
        reset: '',
      };
      expect(shortcut.addLeftAnchor).toBe('');
    });
  });

  describe('AppSettings interface', () => {
    it('should have all required properties', () => {
      const settings: AppSettings = {
        last_ip: null,
        last_port: null,
        last_selected_device_id: null,
        scale_index: 7,
        sim_index: 0,
        format_mode: '锚点找色测试',
        loupe_refresh_interval: 200,
        language: 'zh',
        theme: 'system',
        shortcuts: DEFAULT_SHORTCUTS,
        show_welcome_on_launch: true,
        successful_connections: [],
      };
      expect(settings.last_ip).toBeNull();
      expect(settings.scale_index).toBe(7);
      expect(settings.theme).toBe('system');
      expect(settings.shortcuts).toEqual(DEFAULT_SHORTCUTS);
    });

    it('should allow theme to be light', () => {
      const settings: AppSettings = {
        ...DEFAULT_SETTINGS,
        theme: 'light',
      };
      expect(settings.theme).toBe('light');
    });

    it('should allow theme to be dark', () => {
      const settings: AppSettings = {
        ...DEFAULT_SETTINGS,
        theme: 'dark',
      };
      expect(settings.theme).toBe('dark');
    });
  });

  describe('DEFAULT_SHORTCUTS', () => {
    it('should have all required shortcut keys', () => {
      expect(DEFAULT_SHORTCUTS).toHaveProperty('addLeftAnchor');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('addCenterAnchor');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('addRightAnchor');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('clearList');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('zoomIn');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('zoomOut');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('screenshot');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('import');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('test');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('generate');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('copy');
      expect(DEFAULT_SHORTCUTS).toHaveProperty('clear');
    });

    it('should have correct default value for addLeftAnchor', () => {
      expect(DEFAULT_SHORTCUTS.addLeftAnchor).toBe('Q');
    });

    it('should have correct default value for addCenterAnchor', () => {
      expect(DEFAULT_SHORTCUTS.addCenterAnchor).toBe('W');
    });

    it('should have correct default value for addRightAnchor', () => {
      expect(DEFAULT_SHORTCUTS.addRightAnchor).toBe('E');
    });

    it('should have correct default value for clearList', () => {
      expect(DEFAULT_SHORTCUTS.clearList).toBe('F1');
    });

    it('should have correct default values for zoom', () => {
      expect(DEFAULT_SHORTCUTS.zoomIn).toBe('+');
      expect(DEFAULT_SHORTCUTS.zoomOut).toBe('-');
    });

    it('should have correct defaults for action shortcuts', () => {
      expect(DEFAULT_SHORTCUTS.screenshot).toBe('S');
      expect(DEFAULT_SHORTCUTS.import).toBe('I');
      expect(DEFAULT_SHORTCUTS.test).toBe('T');
      expect(DEFAULT_SHORTCUTS.generate).toBe('G');
      expect(DEFAULT_SHORTCUTS.copy).toBe('C');
      expect(DEFAULT_SHORTCUTS.clear).toBe('D');
    });
  });

  describe('DEFAULT_SETTINGS', () => {
    it('should have all required settings keys', () => {
      expect(DEFAULT_SETTINGS).toHaveProperty('last_ip');
      expect(DEFAULT_SETTINGS).toHaveProperty('last_port');
      expect(DEFAULT_SETTINGS).toHaveProperty('scale_index');
      expect(DEFAULT_SETTINGS).toHaveProperty('sim_index');
      expect(DEFAULT_SETTINGS).toHaveProperty('format_mode');
      expect(DEFAULT_SETTINGS).toHaveProperty('loupe_refresh_interval');
      expect(DEFAULT_SETTINGS).toHaveProperty('language');
      expect(DEFAULT_SETTINGS).toHaveProperty('theme');
      expect(DEFAULT_SETTINGS).toHaveProperty('shortcuts');
      expect(DEFAULT_SETTINGS).toHaveProperty('show_welcome_on_launch');
    });

    it('should have correct default values for connection', () => {
      expect(DEFAULT_SETTINGS.last_ip).toBeNull();
      expect(DEFAULT_SETTINGS.last_port).toBeNull();
    });

    it('should have correct default values for display settings', () => {
      expect(DEFAULT_SETTINGS.scale_index).toBe(7);
      expect(DEFAULT_SETTINGS.sim_index).toBe(0);
      expect(DEFAULT_SETTINGS.format_mode).toBe('AutoJs找色');
    });

    it('should have correct default value for loupe_refresh_interval', () => {
      expect(DEFAULT_SETTINGS.loupe_refresh_interval).toBe(200);
    });

    it('should have correct default values for locale', () => {
      expect(DEFAULT_SETTINGS.language).toBe('zh');
      expect(DEFAULT_SETTINGS.theme).toBe('dark');
    });

    it('should show welcome on launch by default', () => {
      expect(DEFAULT_SETTINGS.show_welcome_on_launch).toBe(true);
    });

    it('should have shortcuts property with correct structure', () => {
      expect(DEFAULT_SETTINGS.shortcuts).toBeDefined();
      expect(DEFAULT_SETTINGS.shortcuts).toEqual(DEFAULT_SHORTCUTS);
    });

    it('should be of type AppSettings', () => {
      const check = (settings: AppSettings): boolean => {
        return settings.last_ip !== undefined;
      };
      expect(check(DEFAULT_SETTINGS)).toBe(true);
    });
  });
});
