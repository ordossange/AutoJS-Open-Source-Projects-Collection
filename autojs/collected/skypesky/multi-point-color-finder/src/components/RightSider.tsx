import React from 'react';
import { Layout, Space, Card, Typography, Divider, InputNumber } from 'antd';
import { useTranslation } from 'react-i18next';
import LoupeCanvas from './LoupeCanvas';
import ColorTable from './ColorTable';
import { useSettingsContext } from '../contexts/SettingsContext';
import { useImageContext } from '../contexts/ImageContext';

const { Sider } = Layout;
const { Title } = Typography;

interface RightSiderProps {
  width: number;
  mouseX: number;
  mouseY: number;
  hoverColor: string;
  onHoverPoint: (point: { x: number; y: number; index?: number } | null) => void;
  onColorItemClick: (index: number) => void;
  onDeleteColor: (index: number) => void;
  onToggleColorChecked: (index: number) => void;
  onUpdateAnchor: (index: number, anchor: string) => void;
  onCopyPoint: (x: number, y: number) => void;
  onCopyColor: (color: string) => void;
  onShowManualInputChange: (show: boolean) => void;
  onManualInputXChange: (value: string) => void;
  onManualInputYChange: (value: string) => void;
  onManualInputAdd: () => void;
  onClearColors: () => void;
  onContextMenu: (e: React.MouseEvent, index: number) => void;
  onLoupeColorClick: (color: string) => void;
}

const RightSider: React.FC<RightSiderProps> = ({
  width,
  mouseX,
  mouseY,
  hoverColor,
  onHoverPoint,
  onColorItemClick,
  onDeleteColor,
  onToggleColorChecked,
  onUpdateAnchor,
  onCopyPoint,
  onCopyColor,
  onShowManualInputChange,
  onManualInputXChange,
  onManualInputYChange,
  onManualInputAdd,
  onClearColors,
  onContextMenu,
  onLoupeColorClick,
}) => {
  const { t } = useTranslation();

  // 使用 ImageContext 获取图像相关状态
  const imageState = useImageContext();

  // 使用 SettingsContext 获取 loupe_refresh_interval
  const { settings, updateSetting } = useSettingsContext();
  const loupeRefreshInterval = settings.loupe_refresh_interval;

  return (
    <div className="right-sider-wrapper" style={{ width, position: 'relative' }}>
      <Sider width={width} className="right-sider">
        <Space
          orientation="vertical"
          size="middle"
          className="sider-content"
          style={{ width: '100%' }}
        >
          <Card size="small" style={{ marginTop: 8 }}>
            <Space orientation="vertical" size="small" style={{ width: '100%' }}>
              {/* 放大镜 */}
              <div
                style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}
              >
                <Title level={5} style={{ margin: 0 }}>
                  {t('loupe')}
                </Title>
                <div style={{ display: 'flex', alignItems: 'center', gap: 4 }}>
                  <span>{t('loupeRefresh')}:</span>
                  <InputNumber
                    value={loupeRefreshInterval}
                    onChange={(e) => updateSetting('loupe_refresh_interval', e || 200)}
                    min={50}
                    max={1000}
                    step={50}
                    size="small"
                    style={{ width: 60 }}
                  />
                  <span>ms</span>
                </div>
              </div>
              <Divider style={{ margin: '4px 0' }} />
              <LoupeCanvas
                loupePixels={imageState.loupePixels}
                mouseX={mouseX}
                mouseY={mouseY}
                hoverColor={hoverColor}
                onColorClick={onLoupeColorClick}
              />

              {/* 颜色信息 */}
              <Title level={5} style={{ margin: 0, marginTop: 16 }}>
                {t('colorInfo')}
              </Title>
              <ColorTable
                colorInfos={imageState.colorInfos}
                selectedColorIndex={imageState.selectedColorIndex}
                currentWidth={imageState.currentWidth}
                currentHeight={imageState.currentHeight}
                showManualInput={imageState.showManualInput}
                manualInputX={imageState.manualInputX}
                manualInputY={imageState.manualInputY}
                onColorItemClick={onColorItemClick}
                onDeleteColor={onDeleteColor}
                onToggleColorChecked={onToggleColorChecked}
                onUpdateAnchor={onUpdateAnchor}
                onHoverPoint={onHoverPoint}
                onCopyPoint={onCopyPoint}
                onCopyColor={onCopyColor}
                onShowManualInputChange={onShowManualInputChange}
                onManualInputXChange={onManualInputXChange}
                onManualInputYChange={onManualInputYChange}
                onManualInputAdd={onManualInputAdd}
                onClearColors={onClearColors}
                onContextMenu={onContextMenu}
              />
            </Space>
          </Card>
        </Space>
      </Sider>
    </div>
  );
};

export default RightSider;
