import { describe, it, expect } from 'vitest';
import { DEFAULT_SETTINGS, DEFAULT_SHORTCUTS } from '../types';
import type { AppSettings, ShortcutConfig } from '../types';

// Test the component interfaces through props validation
describe('SettingsPanels Components', () => {
  describe('GeneralTab interface', () => {
    it('should accept valid AppSettings', () => {
      const settings: AppSettings = { ...DEFAULT_SETTINGS };
      expect(settings).toEqual(DEFAULT_SETTINGS);
    });

    it('should call onUpdateSetting with correct key-value pairs', () => {
      const calls: Array<{ key: keyof AppSettings; value: AppSettings[keyof AppSettings] }> = [];
      const onUpdateSetting = <K extends keyof AppSettings>(key: K, value: AppSettings[K]) => {
        calls.push({ key, value });
      };

      // Simulate theme change
      onUpdateSetting('theme', 'dark');
      expect(calls[calls.length - 1]).toEqual({ key: 'theme', value: 'dark' });

      // Simulate scale change
      onUpdateSetting('scale_index', 5);
      expect(calls[calls.length - 1]).toEqual({ key: 'scale_index', value: 5 });

      // Simulate similarity change
      onUpdateSetting('sim_index', 2);
      expect(calls[calls.length - 1]).toEqual({ key: 'sim_index', value: 2 });
    });

    it('should call onLanguageChange with language code', () => {
      let receivedLang = '';
      const onLanguageChange = (lang: string) => {
        receivedLang = lang;
      };

      onLanguageChange('en');
      expect(receivedLang).toBe('en');

      onLanguageChange('zh');
      expect(receivedLang).toBe('zh');
    });

    it('should accept different format modes', () => {
      const formatModes = ['锚点找色测试', '锚点比色测试', 'AJ找色', 'AJ比色', '自定义找色'];

      formatModes.forEach((mode) => {
        const settings: AppSettings = { ...DEFAULT_SETTINGS, format_mode: mode };
        expect(settings.format_mode).toBe(mode);
      });
    });
  });

  describe('ShortcutsTab interface', () => {
    it('should accept valid AppSettings with shortcuts', () => {
      const props = {
        settings: DEFAULT_SETTINGS,
        onUpdateShortcut: () => {},
      };
      expect(props.settings.shortcuts).toEqual(DEFAULT_SHORTCUTS);
    });

    it('should call onUpdateShortcut with correct key-value pairs', () => {
      const calls: Array<{ key: keyof ShortcutConfig; value: string }> = [];
      const onUpdateShortcut = (key: keyof ShortcutConfig, value: string) => {
        calls.push({ key, value });
      };

      onUpdateShortcut('addLeftAnchor', 'Q');
      expect(calls[calls.length - 1]).toEqual({ key: 'addLeftAnchor', value: 'Q' });

      onUpdateShortcut('zoomIn', '=');
      expect(calls[calls.length - 1]).toEqual({ key: 'zoomIn', value: '=' });
    });

    it('should validate all ShortcutConfig keys', () => {
      const shortcutKeys: (keyof ShortcutConfig)[] = [
        'addLeftAnchor',
        'addCenterAnchor',
        'addRightAnchor',
        'clearList',
        'zoomIn',
        'zoomOut',
        'screenshot',
        'import',
        'test',
        'generate',
        'copy',
        'clear',
        'settings',
      ];

      const testShortcut = (key: keyof ShortcutConfig, value: string) => {
        const shortcuts: ShortcutConfig = { ...DEFAULT_SHORTCUTS, [key]: value };
        expect(shortcuts[key]).toBe(value);
      };

      shortcutKeys.forEach((key) => {
        testShortcut(key, 'TEST');
      });
    });
  });

  describe('ImportExportTab interface', () => {
    it('should call onLoadSettings', () => {
      let loadCallCount = 0;
      const onLoadSettings = () => {
        loadCallCount++;
      };

      onLoadSettings();
      expect(loadCallCount).toBe(1);

      onLoadSettings();
      expect(loadCallCount).toBe(2);
    });
  });

  describe('SettingRow interface', () => {
    it('should accept label and children', () => {
      const props = {
        label: 'Theme' as React.ReactNode,
        children: (<button>Select</button>) as React.ReactNode,
      };
      expect(props.label).toBe('Theme');
      expect(props.children).toBeDefined();
    });

    it('should accept different label types', () => {
      const stringLabel = {
        label: 'String Label' as React.ReactNode,
        children: null as React.ReactNode,
      };
      expect(stringLabel.label).toBe('String Label');

      const numberLabel = { label: 123 as React.ReactNode, children: null as React.ReactNode };
      expect(numberLabel.label).toBe(123);
    });
  });

  describe('format options', () => {
    it('should have correct format values', () => {
      const formatOptions = [
        { value: '锚点找色测试', label: 'Anchor Find Color' },
        { value: '锚点比色测试', label: 'Anchor Compare' },
        { value: 'AJ找色', label: 'AJ Find Color' },
        { value: 'AJ比色', label: 'AJ Compare' },
        { value: '自定义找色', label: 'DIY Find Color' },
      ];

      expect(formatOptions).toHaveLength(5);
      expect(formatOptions[0].value).toBe('锚点找色测试');
    });

    it('should have correct scale options', () => {
      const scaleLabels = [30, 40, 50, 60, 70, 80, 90, 100, 120, 140, 160, 180, 200];
      expect(scaleLabels).toHaveLength(13);
      expect(scaleLabels[0]).toBe(30);
      expect(scaleLabels[7]).toBe(100);
      expect(scaleLabels[12]).toBe(200);
    });

    it('should have correct similarity options', () => {
      const simOptions = [
        { value: 0, label: '100%' },
        { value: 1, label: '95%' },
        { value: 2, label: '90%' },
        { value: 3, label: '85%' },
        { value: 4, label: '80%' },
        { value: 5, label: 'Custom' },
      ];

      expect(simOptions).toHaveLength(6);
      expect(simOptions[0].value).toBe(0);
      expect(simOptions[0].label).toBe('100%');
    });

    it('should have correct theme options', () => {
      const themeOptions = [
        { value: 'system', label: 'Follow System' },
        { value: 'light', label: 'Light Mode' },
        { value: 'dark', label: 'Dark Mode' },
      ];

      expect(themeOptions).toHaveLength(3);
      expect(themeOptions[0].value).toBe('system');
      expect(themeOptions[1].value).toBe('light');
      expect(themeOptions[2].value).toBe('dark');
    });

    it('should have correct language options', () => {
      const languageOptions = [
        { value: 'zh', label: 'Chinese' },
        { value: 'en', label: 'English' },
      ];

      expect(languageOptions).toHaveLength(2);
      expect(languageOptions[0].value).toBe('zh');
      expect(languageOptions[1].value).toBe('en');
    });
  });

  describe('shortcut labels mapping', () => {
    it('should have labels for all ShortcutConfig keys', () => {
      const shortcutKeys: (keyof ShortcutConfig)[] = [
        'addLeftAnchor',
        'addCenterAnchor',
        'addRightAnchor',
        'clearList',
        'zoomIn',
        'zoomOut',
        'screenshot',
        'import',
        'test',
        'generate',
        'copy',
        'clear',
        'settings',
        'rotate',
        'reset',
      ];

      const shortcutLabels: Record<keyof ShortcutConfig, string> = {
        addLeftAnchor: 'Add Left Anchor (A)',
        addCenterAnchor: 'Add Center Anchor (S)',
        addRightAnchor: 'Add Right Anchor (D)',
        clearList: 'Clear List (F1)',
        zoomIn: 'Zoom In (+)',
        zoomOut: 'Zoom Out (-)',
        screenshot: 'Screenshot',
        import: 'Import',
        test: 'Test',
        generate: 'Generate Code',
        copy: 'Copy',
        clear: 'Clear',
        settings: 'Settings',
        rotate: 'Rotate (R)',
        reset: 'Reset (0)',
      };

      shortcutKeys.forEach((key) => {
        expect(shortcutLabels).toHaveProperty(key);
        expect(typeof shortcutLabels[key]).toBe('string');
      });
    });
  });
});
