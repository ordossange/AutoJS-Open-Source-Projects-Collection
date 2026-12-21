import { useTranslation } from 'react-i18next';
import { Modal, Steps, Button, Checkbox, Space } from 'antd';
import { DesktopOutlined, SearchOutlined, BgColorsOutlined, CodeOutlined } from '@ant-design/icons';
import { useState } from 'react';

interface WelcomeGuideProps {
  onClose: () => void;
  onDontShowAgain?: () => void;
  showDontShowAgain?: boolean;
}

const steps = [
  {
    title: '连接设备',
    description: '连接您的安卓设备',
    icon: <DesktopOutlined />,
  },
  {
    title: '截图导入',
    description: '截取或导入图片',
    icon: <SearchOutlined />,
  },
  {
    title: '选择颜色',
    description: '点击图片选择颜色点',
    icon: <BgColorsOutlined />,
  },
  {
    title: '生成代码',
    description: '生成可用的找色代码',
    icon: <CodeOutlined />,
  },
];

export function WelcomeGuide({
  onClose,
  onDontShowAgain,
  showDontShowAgain = true,
}: WelcomeGuideProps) {
  const { t } = useTranslation();
  const [dontShowAgain, setDontShowAgain] = useState(false);

  const handleClose = () => {
    if (dontShowAgain && onDontShowAgain) {
      onDontShowAgain();
    }
    onClose();
  };

  return (
    <Modal
      title={t('welcomeTitle')}
      open
      onCancel={handleClose}
      footer={
        <Space style={{ width: '100%', justifyContent: 'flex-end' }} key="footer">
          {showDontShowAgain && (
            <Checkbox checked={dontShowAgain} onChange={(e) => setDontShowAgain(e.target.checked)}>
              {t('dontShowAgain')}
            </Checkbox>
          )}
          <Button type="primary" key="close" onClick={handleClose}>
            {t('gotIt')}
          </Button>
        </Space>
      }
      width={520}
      centered
      closable
    >
      <Steps
        current={4}
        direction="vertical"
        items={steps.map((step, index) => ({
          title: t(`step${index + 1}Title`) || step.title,
          description: t(`step${index + 1}Desc`) || step.description,
          icon: step.icon,
        }))}
      />
    </Modal>
  );
}
