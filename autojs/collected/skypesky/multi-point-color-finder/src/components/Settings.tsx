import { useState } from 'react';
import { useTranslation } from 'react-i18next';
import { Modal, Tabs, Button, Popconfirm, message } from 'antd';
import { AppSettings, ShortcutConfig, DEFAULT_SHORTCUTS, DEFAULT_SETTINGS } from '../types';
import { GeneralTab, ShortcutsTab, ImportExportTab } from './SettingsPanels';

interface SettingsProps {
  settings: AppSettings;
  onUpdateSetting: <K extends keyof AppSettings>(key: K, value: AppSettings[K]) => void;
  onUpdateShortcut: (key: keyof ShortcutConfig, value: string) => void;
  onClose: () => void;
  onLoadSettings: () => void;
}

export function Settings({
  settings,
  onUpdateSetting,
  onUpdateShortcut,
  onClose,
  onLoadSettings,
}: SettingsProps) {
  const { t, i18n } = useTranslation();
  const [activeTab, setActiveTab] = useState('general');

  const handleLanguageChange = (lang: string) => {
    i18n.changeLanguage(lang);
    onUpdateSetting('language', lang);
  };

  const handleRestoreDefaults = () => {
    if (activeTab === 'general') {
      onUpdateSetting('language', DEFAULT_SETTINGS.language);
      onUpdateSetting('theme', DEFAULT_SETTINGS.theme);
      onUpdateSetting('sim_index', DEFAULT_SETTINGS.sim_index);
      onUpdateSetting('scale_index', DEFAULT_SETTINGS.scale_index);
      onUpdateSetting('format_mode', DEFAULT_SETTINGS.format_mode);
    } else {
      (Object.keys(DEFAULT_SHORTCUTS) as (keyof ShortcutConfig)[]).forEach((key) => {
        onUpdateShortcut(key, DEFAULT_SHORTCUTS[key]);
      });
    }
    message.success(t('restoredDefaultsSuccess'));
  };

  const showRestoreButton = activeTab !== 'importExport';

  const items = [
    {
      key: 'general',
      label: t('general'),
      children: (
        <GeneralTab
          settings={settings}
          onUpdateSetting={onUpdateSetting}
          onLanguageChange={handleLanguageChange}
        />
      ),
    },
    {
      key: 'shortcuts',
      label: t('shortcuts'),
      children: <ShortcutsTab settings={settings} onUpdateShortcut={onUpdateShortcut} />,
    },
    {
      key: 'importExport',
      label: t('importExport'),
      children: <ImportExportTab onLoadSettings={onLoadSettings} />,
    },
  ];

  return (
    <Modal
      title={t('settingsTitle')}
      open
      onCancel={onClose}
      mask={{ closable: false }}
      keyboard={false}
      footer={
        showRestoreButton
          ? [
              <Popconfirm
                key="restore"
                title={t('restoreDefaultsConfirm')}
                description={t('restoreDefaultsConfirmDesc')}
                onConfirm={handleRestoreDefaults}
                okText={t('confirm')}
                cancelText={t('cancel')}
                okButtonProps={{ danger: true }}
              >
                <Button>{t('restoreDefaults')}</Button>
              </Popconfirm>,
            ]
          : null
      }
      width={480}
      centered
    >
      <Tabs activeKey={activeTab} onChange={setActiveTab} items={items} />
    </Modal>
  );
}
