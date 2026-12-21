import { useTranslation } from 'react-i18next';
import { Button, Space, message } from 'antd';
import { invoke } from '@tauri-apps/api/core';
import { open, save } from '@tauri-apps/plugin-dialog';
import { AppSettings } from '../../types';
import { SettingRow } from './SettingRow';
import logger from '../../utils/logger';

interface ImportExportTabProps {
  onLoadSettings: () => void;
}

export function ImportExportTab({ onLoadSettings }: ImportExportTabProps) {
  const { t } = useTranslation();

  const handleExportSettings = async () => {
    try {
      const selected = await save({
        filters: [{ name: 'JSON', extensions: ['json'] }],
        defaultPath: 'qi-qi-multi-point-color-finder-settings.json',
      });
      if (selected) {
        await invoke('export_settings', { path: selected });
        message.success(t('exportSuccess'));
      }
    } catch (err) {
      logger.error(err);
      message.error(`${t('exportFailed')}: ${err}`);
    }
  };

  const handleImportSettings = async () => {
    try {
      const selected = await open({
        multiple: false,
        filters: [{ name: 'JSON', extensions: ['json'] }],
      });
      if (selected) {
        await invoke<AppSettings>('import_settings', { path: selected as string });
        onLoadSettings();
        message.success(t('settingsImportSuccess'));
      }
    } catch (err) {
      logger.error(err);
      message.error(`${t('settingsImportFailed')}: ${err}`);
    }
  };

  const handleOpenLogDir = async () => {
    try {
      await invoke('open_log_dir');
    } catch (err) {
      logger.error(err);
      message.error(`${t('openLogDirFailed')}: ${err}`);
    }
  };

  return (
    <Space orientation="vertical" style={{ width: '100%', padding: '16px 0' }} size="middle">
      <SettingRow label={t('exportSettings')}>
        <Button onClick={handleExportSettings}>{t('exportBtn')}</Button>
      </SettingRow>
      <SettingRow label={t('importSettings')}>
        <Button onClick={handleImportSettings}>{t('importBtn')}</Button>
      </SettingRow>
      <SettingRow label={t('openLogDir')}>
        <Button onClick={handleOpenLogDir}>{t('openLogDirBtn')}</Button>
      </SettingRow>
    </Space>
  );
}
