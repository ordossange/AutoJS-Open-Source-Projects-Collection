import React from 'react';
import { useTranslation } from 'react-i18next';
import { UploadOutlined, CameraOutlined, DragOutlined } from '@ant-design/icons';
import { Typography } from 'antd';

const { Text } = Typography;

const ImagePlaceholder: React.FC = () => {
  const { t } = useTranslation();

  return (
    <div className="placeholder">
      <div style={{ textAlign: 'center', marginBottom: 16 }}>
        <Text strong className="text-lg" style={{ color: 'inherit' }}>
          {t('howToImportImage')}
        </Text>
      </div>
      <div style={{ display: 'flex', flexDirection: 'column', gap: 12 }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
          <CameraOutlined style={{ fontSize: 18 }} />
          <Text>{t('method1Screenshot')}</Text>
        </div>
        <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
          <UploadOutlined style={{ fontSize: 18 }} />
          <Text>{t('method3Import')}</Text>
        </div>
        <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
          <DragOutlined style={{ fontSize: 18 }} />
          <Text>{t('method4Drag')}</Text>
        </div>
      </div>
    </div>
  );
};

export default ImagePlaceholder;
