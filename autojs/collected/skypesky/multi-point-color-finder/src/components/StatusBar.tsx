import React from 'react';
import { Layout, Space } from 'antd';
import { useTranslation } from 'react-i18next';
import { useDevices } from '../contexts/DeviceContext';
import { useImageContext } from '../contexts/ImageContext';

const { Header } = Layout;

interface StatusBarProps {
  mouseX: number;
  mouseY: number;
  scale: number;
}

const StatusBar: React.FC<StatusBarProps> = ({ mouseX, mouseY, scale }) => {
  const { t } = useTranslation();
  const { selectedDeviceId, messageInfo } = useDevices();
  const imageState = useImageContext();

  return (
    <Header className="status-bar">
      <Space separator={<span style={{ color: '#666' }}>|</span>}>
        <span>
          {t('device')}: {selectedDeviceId || t('notConnected')}
        </span>
        <span>{messageInfo}</span>
        <span>
          {t('point')}: {mouseX}, {mouseY}
        </span>
        <span>
          {t('size')}: {imageState.currentWidth}x{imageState.currentHeight} | {t('zoom')}:{' '}
          {Math.round(scale * 100)}%
        </span>
      </Space>
    </Header>
  );
};

export default StatusBar;
