import { describe, it, expect } from 'vitest';
import { lightTheme, darkTheme } from '../theme';

describe('Theme', () => {
  describe('lightTheme', () => {
    it('should have required token properties', () => {
      const { token } = lightTheme;
      expect(token).toHaveProperty('colorPrimary');
      expect(token).toHaveProperty('colorSuccess');
      expect(token).toHaveProperty('colorError');
      expect(token).toHaveProperty('colorWarning');
      expect(token).toHaveProperty('colorInfo');
      expect(token).toHaveProperty('colorBgBase');
      expect(token).toHaveProperty('colorTextBase');
      expect(token).toHaveProperty('colorBorder');
      expect(token).toHaveProperty('borderRadius');
      expect(token).toHaveProperty('fontSize');
      expect(token).toHaveProperty('fontFamily');
    });

    it('should have correct primary color', () => {
      expect(lightTheme.token!.colorPrimary).toBe('#268bd2');
    });

    it('should have Solarized Light colors', () => {
      expect(lightTheme.token!.colorBgBase).toBe('#ded6c1');
      expect(lightTheme.token!.colorTextBase).toBe('#073642');
      expect(lightTheme.token!.colorBorder).toBe('#93a1a1');
    });

    it('should have components configuration', () => {
      expect(lightTheme.components!).toHaveProperty('Layout');
      expect(lightTheme.components!).toHaveProperty('Button');
      expect(lightTheme.components!).toHaveProperty('Input');
      expect(lightTheme.components!).toHaveProperty('Select');
      expect(lightTheme.components!).toHaveProperty('Table');
      expect(lightTheme.components!).toHaveProperty('Card');
      expect(lightTheme.components!).toHaveProperty('Modal');
      expect(lightTheme.components!).toHaveProperty('Tabs');
      expect(lightTheme.components!).toHaveProperty('Menu');
      expect(lightTheme.components!).toHaveProperty('Dropdown');
      expect(lightTheme.components!).toHaveProperty('Tooltip');
    });

    it('should have correct Layout component colors', () => {
      expect(lightTheme.components!.Layout!.headerColor).toBe('#073642');
      expect(lightTheme.components!.Layout!.bodyBg).toBe('#ded6c1');
      expect(lightTheme.components!.Layout!.siderBg).toBe('#ded6c1');
    });

    it('should have correct Button component colors', () => {
      expect(lightTheme.components!.Button!.primaryColor).toBe('#ffffff');
      expect(lightTheme.components!.Button!.colorPrimary).toBe('#268bd2');
      expect(lightTheme.components!.Button!.defaultBg).toBe('#ded6c1');
      expect(lightTheme.components!.Button!.defaultBorderColor).toBe('#93a1a1');
      expect(lightTheme.components!.Button!.defaultColor).toBe('#073642');
    });

    it('should have correct Input component colors', () => {
      expect(lightTheme.components!.Input!.activeBg).toBe('#ded6c1');
      expect(lightTheme.components!.Input!.activeBorderColor).toBe('#268bd2');
      expect(lightTheme.components!.Input!.hoverBg).toBe('#ded6c1');
      expect(lightTheme.components!.Input!.hoverBorderColor).toBe('#268bd2');
      expect(lightTheme.components!.Input!.colorBgContainer).toBe('#ded6c1');
      expect(lightTheme.components!.Input!.colorBorder).toBe('#93a1a1');
      expect(lightTheme.components!.Input!.colorText).toBe('#073642');
      expect(lightTheme.components!.Input!.colorTextPlaceholder).toBe('#586e75');
    });

    it('should have correct Select component colors', () => {
      expect(lightTheme.components!.Select!.optionSelectedBg).toBe('#c8dce8');
      expect(lightTheme.components!.Select!.colorBgContainer).toBe('#ded6c1');
      expect(lightTheme.components!.Select!.colorBorder).toBe('#93a1a1');
      expect(lightTheme.components!.Select!.colorText).toBe('#073642');
      expect(lightTheme.components!.Select!.colorTextPlaceholder).toBe('#586e75');
    });

    it('should have correct Table component colors', () => {
      expect(lightTheme.components!.Table!.headerBg).toBe('#ded6c1');
      expect(lightTheme.components!.Table!.headerColor).toBe('#073642');
      expect(lightTheme.components!.Table!.rowHoverBg).toBe('#d5d0c0');
      expect(lightTheme.components!.Table!.colorBgContainer).toBe('#ded6c1');
      expect(lightTheme.components!.Table!.colorBorder).toBe('#93a1a1');
    });

    it('should have correct border radius', () => {
      expect(lightTheme.token!.borderRadius).toBe(6);
    });

    it('should have correct font size', () => {
      expect(lightTheme.token!.fontSize).toBe(14);
    });

    it('should have font family defined', () => {
      expect(lightTheme.token!.fontFamily).toContain('apple-system');
    });
  });

  describe('darkTheme', () => {
    it('should have required token properties', () => {
      const { token } = darkTheme;
      expect(token).toHaveProperty('colorPrimary');
      expect(token).toHaveProperty('colorSuccess');
      expect(token).toHaveProperty('colorError');
      expect(token).toHaveProperty('colorWarning');
      expect(token).toHaveProperty('colorInfo');
      expect(token).toHaveProperty('colorBgBase');
      expect(token).toHaveProperty('colorTextBase');
      expect(token).toHaveProperty('colorBorder');
      expect(token).toHaveProperty('borderRadius');
      expect(token).toHaveProperty('fontSize');
      expect(token).toHaveProperty('fontFamily');
    });

    it('should have correct primary color', () => {
      expect(darkTheme.token!.colorPrimary).toBe('#268bd2');
    });

    it('should have Solarized Dark colors', () => {
      expect(darkTheme.token!.colorBgBase).toBe('#003947');
      expect(darkTheme.token!.colorTextBase).toBe('#ffffff');
      expect(darkTheme.token!.colorBorder).toBe('#004d61');
    });

    it('should have components configuration', () => {
      expect(darkTheme.components!).toHaveProperty('Layout');
      expect(darkTheme.components!).toHaveProperty('Button');
      expect(darkTheme.components!).toHaveProperty('Input');
      expect(darkTheme.components!).toHaveProperty('Select');
      expect(darkTheme.components!).toHaveProperty('Table');
      expect(darkTheme.components!).toHaveProperty('Card');
      expect(darkTheme.components!).toHaveProperty('Modal');
      expect(darkTheme.components!).toHaveProperty('Tabs');
      expect(darkTheme.components!).toHaveProperty('Menu');
      expect(darkTheme.components!).toHaveProperty('Dropdown');
      expect(darkTheme.components!).toHaveProperty('Tooltip');
    });

    it('should have correct Layout component colors', () => {
      expect(darkTheme.components!.Layout!.headerColor).toBe('#ffffff');
      expect(darkTheme.components!.Layout!.bodyBg).toBe('#003947');
      expect(darkTheme.components!.Layout!.siderBg).toBe('#003947');
    });

    it('should have correct Button component colors', () => {
      expect(darkTheme.components!.Button!.primaryColor).toBe('#ffffff');
      expect(darkTheme.components!.Button!.colorPrimary).toBe('#268bd2');
      expect(darkTheme.components!.Button!.defaultBg).toBe('#003947');
      expect(darkTheme.components!.Button!.defaultBorderColor).toBe('#004d61');
      expect(darkTheme.components!.Button!.defaultColor).toBe('#ffffff');
    });

    it('should have correct Input component colors', () => {
      expect(darkTheme.components!.Input!.activeBg).toBe('#003947');
      expect(darkTheme.components!.Input!.activeBorderColor).toBe('#268bd2');
      expect(darkTheme.components!.Input!.hoverBg).toBe('#003947');
      expect(darkTheme.components!.Input!.hoverBorderColor).toBe('#268bd2');
      expect(darkTheme.components!.Input!.colorBgContainer).toBe('#003947');
      expect(darkTheme.components!.Input!.colorBorder).toBe('#004d61');
      expect(darkTheme.components!.Input!.colorText).toBe('#ffffff');
      expect(darkTheme.components!.Input!.colorTextPlaceholder).toBe('#b0c4cc');
    });

    it('should have correct Select component colors', () => {
      expect(darkTheme.components!.Select!.optionSelectedBg).toBe('#004d61');
      expect(darkTheme.components!.Select!.colorBgContainer).toBe('#003947');
      expect(darkTheme.components!.Select!.colorBorder).toBe('#004d61');
      expect(darkTheme.components!.Select!.colorText).toBe('#ffffff');
      expect(darkTheme.components!.Select!.colorTextPlaceholder).toBe('#b0c4cc');
    });

    it('should have correct Table component colors', () => {
      expect(darkTheme.components!.Table!.headerBg).toBe('#003947');
      expect(darkTheme.components!.Table!.headerColor).toBe('#ffffff');
      expect(darkTheme.components!.Table!.rowHoverBg).toBe('#004d61');
      expect(darkTheme.components!.Table!.colorBgContainer).toBe('#003947');
      expect(darkTheme.components!.Table!.colorBorder).toBe('#004d61');
    });

    it('should have correct border radius', () => {
      expect(darkTheme.token!.borderRadius).toBe(6);
    });

    it('should have correct font size', () => {
      expect(darkTheme.token!.fontSize).toBe(14);
    });

    it('should have font family defined', () => {
      expect(darkTheme.token!.fontFamily).toContain('apple-system');
    });
  });

  describe('theme comparison', () => {
    it('should have different background colors for light and dark themes', () => {
      expect(lightTheme.token!.colorBgBase).not.toBe(darkTheme.token!.colorBgBase);
    });

    it('should have different text colors for light and dark themes', () => {
      expect(lightTheme.token!.colorTextBase).not.toBe(darkTheme.token!.colorTextBase);
    });

    it('should have same primary color for both themes', () => {
      expect(lightTheme.token!.colorPrimary).toBe(darkTheme.token!.colorPrimary);
    });

    it('should have same border radius for both themes', () => {
      expect(lightTheme.token!.borderRadius).toBe(darkTheme.token!.borderRadius);
    });

    it('should have same font size for both themes', () => {
      expect(lightTheme.token!.fontSize).toBe(darkTheme.token!.fontSize);
    });
  });
});
