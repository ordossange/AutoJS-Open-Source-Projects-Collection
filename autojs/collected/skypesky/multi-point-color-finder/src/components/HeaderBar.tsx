import React from 'react';
import { Layout, Space, Button, Popover } from 'antd';
import { SettingOutlined, QuestionCircleOutlined } from '@ant-design/icons';
import { useTranslation } from 'react-i18next';

const { Header } = Layout;

interface HeaderBarProps {
  onShowWelcome: () => void;
  onShowSettings: () => void;
}

const HeaderBar: React.FC<HeaderBarProps> = ({
  onShowWelcome,
  onShowSettings,
}) => {
  const { t } = useTranslation();

  return (
    <Header className="title-bar">
      <Space style={{ width: '100%', justifyContent: 'flex-end' }}>
        <Space>
          <Popover
            content={t('tooltipHelp')}
            overlayClassName="license-popover"
            trigger="hover"
            placement="bottom"
          >
            <Button type="text" icon={<QuestionCircleOutlined />} onClick={onShowWelcome} />
          </Popover>
          <Popover
            content={t('tooltipSettings')}
            overlayClassName="license-popover"
            trigger="hover"
            placement="bottom"
          >
            <Button type="text" icon={<SettingOutlined />} onClick={onShowSettings} />
          </Popover>
        </Space>
      </Space>
    </Header>
  );
};

export default HeaderBar;
