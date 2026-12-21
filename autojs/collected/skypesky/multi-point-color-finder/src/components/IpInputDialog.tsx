import React from 'react';
import { useTranslation } from 'react-i18next';
import { Modal, Input, Button, Space, Typography } from 'antd';

const { Text } = Typography;

interface IpInputDialogProps {
  open: boolean;
  confirmLoading: boolean;
  ipOctets: string[];
  portInput: string;
  onIpChange: (index: number, value: string) => void;
  onPortChange: (value: string) => void;
  onConfirm: (ipOctets: string[], portInput: string) => void;
  onCancel: () => void;
}

export function IpInputDialog({
  open,
  confirmLoading,
  ipOctets,
  portInput,
  onIpChange,
  onPortChange,
  onConfirm,
  onCancel,
}: IpInputDialogProps) {
  const handleConfirm = () => {
    onConfirm(ipOctets, portInput);
  };
  const { t } = useTranslation();

  return (
    <Modal
      title={t('connectDevice')}
      open={open}
      onCancel={onCancel}
      footer={[
        <Button key="cancel" onClick={onCancel}>
          {t('cancel')}
        </Button>,
        <Button key="confirm" type="primary" loading={confirmLoading} onClick={handleConfirm}>
          {t('connect')}
        </Button>,
      ]}
      width={420}
      centered
    >
      <Space orientation="vertical" size="middle" style={{ width: '100%' }}>
        <Text style={{ color: 'var(--text-color)' }}>{t('enterIpPort')}:</Text>
        <Space.Compact>
          {[0, 1, 2, 3].map((i) => (
            <React.Fragment key={i}>
              {i > 0 && (
                <span
                  style={{
                    alignSelf: 'flex-end',
                    marginBottom: 4,
                    padding: '0 4px',
                    fontSize: '14px',
                    color: 'var(--text-color)',
                    lineHeight: 1,
                  }}
                >
                  .
                </span>
              )}
              <Input
                value={ipOctets[i]}
                onChange={(e) => {
                  const val = e.target.value.replace(/\D/g, '').slice(-3);
                  onIpChange(i, val);
                }}
                onPressEnter={handleConfirm}
                maxLength={3}
                style={{ width: 50, textAlign: 'center' }}
              />
            </React.Fragment>
          ))}
          <Text
            style={{
              verticalAlign: 'middle',
              padding: '0 4px',
              fontSize: '16px',
              color: 'var(--text-color)',
            }}
          >
            :
          </Text>
          <Input
            value={portInput}
            onChange={(e) => {
              const val = e.target.value.replace(/\D/g, '').slice(-5);
              onPortChange(val);
            }}
            onPressEnter={handleConfirm}
            maxLength={5}
            style={{ width: 70, textAlign: 'center' }}
          />
        </Space.Compact>
      </Space>
    </Modal>
  );
}
