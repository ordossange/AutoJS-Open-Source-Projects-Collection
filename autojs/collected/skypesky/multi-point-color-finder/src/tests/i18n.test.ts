import { describe, it, expect } from 'vitest';
import i18n from '../i18n';

// Get the translation resources directly from the i18n instance
const resources = i18n.store.data as Record<string, { translation: Record<string, string> }>;

describe('i18n Translations', () => {
  describe('English translations', () => {
    const enTranslations = resources['en']?.translation || {};

    it('should have appTitle', () => {
      expect(enTranslations.appTitle).toBe('七七多点找色助手');
    });

    it('should have all button labels', () => {
      expect(enTranslations.connect).toBe('Connect');
      expect(enTranslations.screenshot).toBe('Screenshot');
      expect(enTranslations.import).toBe('Import');
      expect(enTranslations.save).toBe('Save');
      expect(enTranslations.test).toBe('Test');
      expect(enTranslations.generate).toBe('Generate');
      expect(enTranslations.copy).toBe('Copy');
      expect(enTranslations.clear).toBe('Clear');
      expect(enTranslations.settings).toBe('Settings');
    });

    it('should have connection status translations', () => {
      expect(enTranslations.notConnected).toBe('Not Connected');
      expect(enTranslations.connecting).toBe('Connecting...');
      expect(enTranslations.connected).toBe('Connected');
      expect(enTranslations.disconnect).toBe('Disconnect');
      expect(enTranslations.disconnected).toBe('Disconnected');
    });

    it('should have test result translations', () => {
      expect(enTranslations.found).toBe('Found');
      expect(enTranslations.notFound).toBe('Not Found');
      expect(enTranslations.matchSuccess).toBe('Match Success');
      expect(enTranslations.matchFailed).toBe('Match Failed');
      expect(enTranslations.error).toBe('Error');
      expect(enTranslations.noColorData).toBe('No color data');
    });

    it('should have settings translations', () => {
      expect(enTranslations.general).toBe('General');
      expect(enTranslations.language).toBe('Language');
      expect(enTranslations.shortcuts).toBe('Keyboard Shortcuts');
      expect(enTranslations.theme).toBe('Theme');
      expect(enTranslations.similarity).toBe('Similarity');
      expect(enTranslations.scale).toBe('Scale');
    });

    it('should have format mode translations', () => {
      expect(enTranslations.anchorFindColorTest).toBe('Anchor Find Color Test');
      expect(enTranslations.anchorCompareTest).toBe('Anchor Compare Test');
    });

    it('should have anchor type translations', () => {
      expect(enTranslations.anchorNone).toBe('None');
      expect(enTranslations.anchorLeft).toBe('Left');
      expect(enTranslations.anchorCenter).toBe('Center');
      expect(enTranslations.anchorRight).toBe('Right');
    });

    it('should have message translations', () => {
      expect(enTranslations.screenshotSuccess).toBe('Screenshot success');
      expect(enTranslations.importSuccess).toBe('Import success');
      expect(enTranslations.saveSuccess).toBe('Save success');
      expect(enTranslations.rotateSuccess).toBe('Rotate success');
      expect(enTranslations.codeGenerated).toBe('Generate code success');
      expect(enTranslations.copiedToClipboard).toBe('Copied to clipboard');
      expect(enTranslations.listCleared).toBe('List cleared');
    });

    it('should have welcome guide translations', () => {
      expect(enTranslations.welcomeTitle).toBe('Welcome to 七七多点找色助手');
      expect(enTranslations.step1Title).toBe('1. Connect Device');
      expect(enTranslations.step2Title).toBe('2. Import Image');
      expect(enTranslations.step3Title).toBe('3. Add Colors');
      expect(enTranslations.step4Title).toBe('4. Test & Generate');
    });
  });

  describe('Chinese translations', () => {
    const zhTranslations = resources['zh']?.translation || {};

    it('should have appTitle', () => {
      expect(zhTranslations.appTitle).toBe('七七多点找色助手');
    });

    it('should have all button labels', () => {
      expect(zhTranslations.connect).toBe('连接');
      expect(zhTranslations.screenshot).toBe('截图');
      expect(zhTranslations.import).toBe('导入');
      expect(zhTranslations.save).toBe('保存');
      expect(zhTranslations.test).toBe('测试');
      expect(zhTranslations.generate).toBe('生成代码');
      expect(zhTranslations.copy).toBe('复制');
      expect(zhTranslations.clear).toBe('清空');
      expect(zhTranslations.settings).toBe('设置');
    });

    it('should have connection status translations', () => {
      expect(zhTranslations.notConnected).toBe('未连接');
      expect(zhTranslations.connecting).toBe('连接中...');
      expect(zhTranslations.connected).toBe('已连接');
      expect(zhTranslations.disconnect).toBe('断开连接');
      expect(zhTranslations.disconnected).toBe('已断开连接');
    });

    it('should have test result translations', () => {
      expect(zhTranslations.found).toBe('找到');
      expect(zhTranslations.notFound).toBe('未找到');
      expect(zhTranslations.matchSuccess).toBe('匹配成功');
      expect(zhTranslations.matchFailed).toBe('匹配失败');
      expect(zhTranslations.error).toBe('错误');
      expect(zhTranslations.noColorData).toBe('无颜色数据');
    });

    it('should have settings translations', () => {
      expect(zhTranslations.general).toBe('通用');
      expect(zhTranslations.language).toBe('语言');
      expect(zhTranslations.shortcuts).toBe('快捷键');
      expect(zhTranslations.theme).toBe('主题');
      expect(zhTranslations.similarity).toBe('相似度');
      expect(zhTranslations.scale).toBe('缩放');
    });

    it('should have format mode translations', () => {
      expect(zhTranslations.anchorFindColorTest).toBe('锚点找色测试');
      expect(zhTranslations.anchorCompareTest).toBe('锚点比色测试');
    });

    it('should have anchor type translations', () => {
      expect(zhTranslations.anchorNone).toBe('无');
      expect(zhTranslations.anchorLeft).toBe('左');
      expect(zhTranslations.anchorCenter).toBe('中');
      expect(zhTranslations.anchorRight).toBe('右');
    });

    it('should have message translations', () => {
      expect(zhTranslations.screenshotSuccess).toBe('截图成功');
      expect(zhTranslations.importSuccess).toBe('导入成功');
      expect(zhTranslations.saveSuccess).toBe('保存成功');
      expect(zhTranslations.rotateSuccess).toBe('旋转成功');
      expect(zhTranslations.codeGenerated).toBe('生成代码成功');
      expect(zhTranslations.copiedToClipboard).toBe('已复制到剪贴板');
      expect(zhTranslations.listCleared).toBe('已清空列表');
    });

    it('should have welcome guide translations', () => {
      expect(zhTranslations.welcomeTitle).toBe('欢迎使用七七多点找色助手');
      expect(zhTranslations.step1Title).toBe('1. 连接设备');
      expect(zhTranslations.step2Title).toBe('2. 导入图片');
      expect(zhTranslations.step3Title).toBe('3. 添加颜色');
      expect(zhTranslations.step4Title).toBe('4. 测试与生成');
    });
  });

  describe('i18n configuration', () => {
    it('should have en language configured', () => {
      expect(i18n.store.data).toHaveProperty('en');
    });

    it('should have zh language configured', () => {
      expect(i18n.store.data).toHaveProperty('zh');
    });

    it('should use zh as default language', () => {
      expect(i18n.language).toBe('zh');
    });

    it('should use en as fallback language', () => {
      expect(i18n.options.fallbackLng).toEqual(['en']);
    });

    it('should not escape values', () => {
      expect(i18n.options.interpolation).toHaveProperty('escapeValue', false);
    });
  });
});
