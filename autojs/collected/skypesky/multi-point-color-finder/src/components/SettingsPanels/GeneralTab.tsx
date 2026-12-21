import { useTranslation } from 'react-i18next';
import { Select, Space, Switch } from 'antd';
import { AppSettings } from '../../types';
import { SettingRow } from './SettingRow';

interface GeneralTabProps {
  settings: AppSettings;
  onUpdateSetting: <K extends keyof AppSettings>(key: K, value: AppSettings[K]) => void;
  onLanguageChange: (lang: string) => void;
}

export function GeneralTab({ settings, onUpdateSetting, onLanguageChange }: GeneralTabProps) {
  const { t } = useTranslation();

  const formatOptions = [
    { value: 'AutoJs找色', label: t('autoJsFindColor') },
    { value: 'AutoJs比色', label: t('autoJsCompare') },
    { value: '大漠找色', label: t('dmFindColor') },
    { value: '锚点找色', label: t('anchorFindColor') },
    { value: '锚点比色', label: t('anchorCompare') },
  ];

  const scaleOptions = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12].map((i) => ({
    value: i,
    label: `${[30, 40, 50, 60, 70, 80, 90, 100, 120, 140, 160, 180, 200][i]}%`,
  }));

  const themeOptions = [
    { value: 'system', label: t('themeSystem') },
    { value: 'light', label: t('themeLight') },
    { value: 'dark', label: t('themeDark') },
  ];

  const languageOptions = [
    { value: 'zh', label: t('chinese') },
    { value: 'en', label: t('english') },
  ];

  return (
    <Space orientation="vertical" style={{ width: '100%', padding: '16px 0' }} size="middle">
      <SettingRow label={t('language')}>
        <Select
          value={settings.language}
          onChange={onLanguageChange}
          options={languageOptions}
          style={{ width: 200 }}
        />
      </SettingRow>

      <SettingRow label={t('theme')}>
        <Select
          value={settings.theme}
          onChange={(value) => onUpdateSetting('theme', value)}
          options={themeOptions}
          style={{ width: 200 }}
        />
      </SettingRow>

      <SettingRow label={t('scale')}>
        <Select
          value={settings.scale_index}
          onChange={(value) => onUpdateSetting('scale_index', value)}
          options={scaleOptions}
          style={{ width: 200 }}
        />
      </SettingRow>

      <SettingRow label={t('format')}>
        <Select
          value={settings.format_mode}
          onChange={(value) => onUpdateSetting('format_mode', value)}
          options={formatOptions}
          style={{ width: 200 }}
        />
      </SettingRow>

      <SettingRow label={t('showWelcomeOnLaunch')}>
        <Switch
          checked={settings.show_welcome_on_launch}
          onChange={(checked) => onUpdateSetting('show_welcome_on_launch', checked)}
        />
      </SettingRow>
    </Space>
  );
}
