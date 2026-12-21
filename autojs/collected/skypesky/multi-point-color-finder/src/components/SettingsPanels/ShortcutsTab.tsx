import { useTranslation } from 'react-i18next';
import { Input, Space, message } from 'antd';
import { AppSettings, ShortcutConfig, DEFAULT_SHORTCUTS } from '../../types';
import { SettingRow } from './SettingRow';

interface ShortcutsTabProps {
  settings: AppSettings;
  onUpdateShortcut: (key: keyof ShortcutConfig, value: string) => void;
}

// 将按键事件转换为快捷键字符串
function keyEventToShortcut(e: React.KeyboardEvent): string | null {
  const key = e.key;

  // 忽略修饰键单独按下
  if (['Control', 'Alt', 'Shift', 'Meta'].includes(key)) {
    return null;
  }

  // Escape - 清除快捷键
  if (key === 'Escape') {
    return '';
  }

  // Backspace/Delete - 清除快捷键
  if (key === 'Backspace' || key === 'Delete') {
    return '';
  }

  // 功能键
  if (key.startsWith('F') && /^(F\d+)$/.test(key)) {
    return key;
  }

  // 方向键
  if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight'].includes(key)) {
    return key;
  }

  // 其他可见字符
  if (key.length === 1) {
    return e.shiftKey ? key.toUpperCase() : key.toUpperCase();
  }

  return null;
}

export function ShortcutsTab({ settings, onUpdateShortcut }: ShortcutsTabProps) {
  const { t } = useTranslation();

  // 去掉翻译中的快捷键后缀 (如 "添加锚点 (A)" -> "添加锚点")
  const removeShortcutHint = (str: string) => str.replace(/\s*\([^)]*\)\s*$/, '');

  const shortcutLabels: Record<keyof ShortcutConfig, string> = {
    addLeftAnchor: removeShortcutHint(t('addLeftAnchor')),
    addCenterAnchor: removeShortcutHint(t('addCenterAnchor')),
    addRightAnchor: removeShortcutHint(t('addRightAnchor')),
    clearList: removeShortcutHint(t('clearList')),
    zoomIn: removeShortcutHint(t('zoomIn')),
    zoomOut: removeShortcutHint(t('zoomOut')),
    screenshot: t('screenshot'),
    import: t('import'),
    test: t('test'),
    generate: t('generate'),
    copy: t('copy'),
    clear: t('clear'),
    settings: t('settings'),
    rotate: t('rotate'),
    reset: removeShortcutHint(t('reset')),
  };

  const handleKeyDown = (key: keyof ShortcutConfig, e: React.KeyboardEvent<HTMLInputElement>) => {
    const shortcut = keyEventToShortcut(e);
    if (shortcut === null) {
      return;
    }

    // 检测重复快捷键
    if (shortcut !== '' && shortcut !== settings.shortcuts[key]) {
      const existingKey = (Object.keys(settings.shortcuts) as (keyof ShortcutConfig)[]).find(
        (k) => k !== key && settings.shortcuts[k] === shortcut
      );
      if (existingKey) {
        message.warning(t('shortcutDuplicate', { shortcut, name: shortcutLabels[existingKey] }));
        return;
      }
    }

    e.preventDefault();
    e.stopPropagation();
    onUpdateShortcut(key, shortcut);
  };

  return (
    <Space orientation="vertical" style={{ width: '100%', padding: '16px 0' }} size="middle">
      {(Object.keys(DEFAULT_SHORTCUTS) as (keyof ShortcutConfig)[]).map((key) => (
        <SettingRow key={key} label={shortcutLabels[key]}>
          <Input
            value={settings.shortcuts[key] || ''}
            onKeyDown={(e) => handleKeyDown(key, e)}
            maxLength={3}
            style={{ width: 80, textAlign: 'center', cursor: 'pointer' }}
            placeholder={t('notSet')}
            readOnly
          />
        </SettingRow>
      ))}
    </Space>
  );
}
