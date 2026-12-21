import React from 'react';
import { Card, Button, Select, Space, Tooltip, Typography, Input, Divider, Flex } from 'antd';
import {
  DeleteOutlined,
  PlusOutlined,
  VideoCameraAddOutlined,
  FolderOpenOutlined,
  SaveOutlined,
  RotateRightOutlined,
  CloseCircleOutlined,
  PlayCircleOutlined,
  CheckCircleOutlined,
  CopyOutlined,
  ClearOutlined,
} from '@ant-design/icons';
import { useTranslation } from 'react-i18next';
import { useDevices } from '../contexts/DeviceContext';
import { useSettingsContext } from '../contexts/SettingsContext';
import { useImageContext } from '../contexts/ImageContext';

/**
 * LeftPanelTop 组件的属性接口
 * 左侧面板顶部组件，包含设备选择、图像操作按钮、参数设置、代码生成等功能
 *
 * 注意：scaleIndex 和 formatMode 现在通过 SettingsContext 获取，不再通过 props 传递
 *
 * @property currentImage - 当前图像
 * @property isLoading - 是否正在加载（截图中）
 * @property isImporting - 是否正在导入
 * @property isRotating - 是否正在旋转
 * @property selectionMode - 是否处于选择模式
 * @property selectRect - 当前选择的区域
 * @property rectText - 区域文本描述
 * @property generatedCode - 生成的代码
 * @property isTestLoading - 是否正在测试
 * @property onScreenshot - 截图回调
 * @property onImport - 导入回调
 * @property onSave - 保存回调
 * @property onRotate - 旋转回调
 * @property onToggleSelectionMode - 切换选择模式回调
 * @property onClearRect - 清除区域回调
 * @property onTestCode - 测试代码回调
 * @property onGenerateCode - 生成代码回调
 * @property onCopyCode - 复制代码回调
 * @property onClearAll - 清除全部回调
 * @property onRectContextMenu - 区域右键菜单回调
 */
interface LeftPanelTopProps {
  // Data props - now from ImageContext, kept for backward compatibility
  /** 当前显示的图像 */
  currentImage?: string | OffscreenCanvas | null;
  /** 是否正在加载（截图中） */
  isLoading?: boolean;
  /** 是否正在导入图像 */
  isImporting?: boolean;
  /** 是否正在旋转图像 */
  isRotating?: boolean;
  /** 是否处于区域选择模式 */
  selectionMode?: boolean;
  /** 当前选择的矩形区域 */
  selectRect?: { x: number; y: number; w: number; h: number } | null;
  /** 区域文本描述（格式 "x,y,w,h"） */
  rectText?: string;
  /** 生成的自动化脚本代码 */
  generatedCode?: string;
  /** 是否正在测试代码 */
  isTestLoading?: boolean;
  /** 执行截图操作 */
  onScreenshot: () => void;
  /** 导入本地图像 */
  onImport: () => void;
  /** 保存当前图像 */
  onSave: () => void;
  /** 旋转图像 */
  onRotate: () => void;
  /** 切换区域选择模式 */
  onToggleSelectionMode: () => void;
  /** 清除当前选择的区域 */
  onClearRect: () => void;
  /** 测试生成的代码 */
  onTestCode: () => void;
  /** 生成代码 */
  onGenerateCode: () => void;
  /** 复制代码到剪贴板 */
  onCopyCode: () => void;
  /** 清除所有标记和数据 */
  onClearAll: () => void;
  /** 区域右键菜单回调 */
  onRectContextMenu: (e: React.MouseEvent) => void;
}

const formatOptions = [
  { value: 'AutoJs找色', i18nKey: 'autoJsFindColor' },
  { value: 'AutoJs比色', i18nKey: 'autoJsCompare' },
  { value: '大漠找色', i18nKey: 'dmFindColor' },
  { value: '锚点找色', i18nKey: 'anchorFindColor' },
  { value: '锚点比色', i18nKey: 'anchorCompare' },
];

const LeftPanelTop: React.FC<LeftPanelTopProps> = ({
  isImporting,
  onScreenshot,
  onImport,
  onSave,
  onRotate,
  onToggleSelectionMode,
  onClearRect,
  onTestCode,
  onGenerateCode,
  onCopyCode,
  onClearAll,
  onRectContextMenu,
}) => {
  const { t } = useTranslation();

  // 使用 DeviceContext 获取设备相关状态和操作
  const {
    connectedDevices,
    selectedDeviceId,
    doConnect,
    linkDevice,
    setSelectedDeviceId,
    ensureRecentConnectionsLoaded,
    removeDevice,
  } = useDevices();

  // 使用 SettingsContext 获取设置
  const { settings, updateSetting } = useSettingsContext();
  const scaleIndex = settings.scale_index;
  const formatMode = settings.format_mode;

  // 使用 ImageContext 获取图像相关状态
  const imageState = useImageContext();

  // allDevices 直接使用 connectedDevices（已包含所有历史设备）
  const allDevices = connectedDevices;

  const handleSelectChange = (value: string) => {
    if (value === '__add__') {
      linkDevice();
    } else {
      const device = allDevices.find((d) => d.id === value);
      if (device) {
        if (device.connected) {
          // DeviceContext 的 setSelectedDeviceId 会自动保存到设置
          setSelectedDeviceId(value);
        } else {
          doConnect(`${device.ip}:${device.port}`);
        }
      }
    }
  };

  return (
    <>
      {/* 设备与操作 */}
      <Card size="small" style={{ marginTop: 8 }}>
        <Space orientation="vertical" size="small" style={{ width: '100%' }}>
          {/* 设备选择 */}
          <Typography.Title level={5} style={{ margin: 0 }}>
            {t('device')}
          </Typography.Title>
          <Divider style={{ margin: '4px 0' }} />
          <Select
            value={selectedDeviceId}
            placeholder={t('clickToConnectDevice')}
            onChange={handleSelectChange}
            onOpenChange={(open) => {
              // 下拉展开时刷新连接状态（后台进行，不阻塞下拉显示）
              if (open) {
                ensureRecentConnectionsLoaded();
              }
            }}
            style={{ width: '100%' }}
            size="middle"
            options={allDevices.map((device) => ({
              value: device.id,
              label: (
                <Flex justify="space-between" align="center" style={{ width: '100%' }}>
                  <Space>
                    {/*
                     * 设备状态圆点
                     * - device.connected = true: 绿色圆点 (.device-online)
                     * - device.connected = false: 灰色圆点 (.device-offline)
                     *
                     * 注意：必须使用 className 而不是内联 style 来设置颜色
                     * 原因：Ant Design Select 下拉菜单的 CSS 使用了 !important 规则覆盖所有文字颜色
                     * 内联样式无法覆盖 !important 规则
                     * 解决方案：在 App.css 中使用更高优先级的选择器来设置颜色
                     * 详见 App.css 中 .ant-select-dropdown 下对 .device-status-dot 的样式定义
                     */}
                    <span
                      className={`device-status-dot ${device.connected ? 'device-online' : 'device-offline'}`}
                      style={{ fontSize: '12px' }}
                    >
                      ●
                    </span>
                    <span>{device.label}</span>
                  </Space>
                  <DeleteOutlined
                    className="device-delete-icon"
                    style={{ color: '#ff4d4f' }}
                    onClick={(e) => {
                      e.stopPropagation();
                      removeDevice(device.id);
                    }}
                  />
                </Flex>
              ),
            }))}
            popupRender={(menu) => (
              <div>
                {menu}
                <Flex
                  className="add-device-item"
                  onClick={() => {
                    linkDevice();
                  }}
                >
                  <PlusOutlined /> {t('addDevice')}
                </Flex>
              </div>
            )}
          />

          {/* 操作 */}
          <Typography.Title level={5} style={{ margin: 0, marginTop: 16 }}>
            {t('operations')}
          </Typography.Title>
          <Divider style={{ margin: '4px 0' }} />
          <Flex gap={8} wrap style={{ display: 'grid', gridTemplateColumns: '1fr 1fr' }}>
            <Tooltip
              title={!selectedDeviceId ? t('tooltipScreenshotDisabled') : t('tooltipScreenshot')}
            >
              <Button
                icon={<VideoCameraAddOutlined />}
                onClick={onScreenshot}
                disabled={!selectedDeviceId}
                loading={imageState.isLoading}
                size="middle"
                block
              >
                {t('screenshot')}
              </Button>
            </Tooltip>
            <Tooltip title={t('tooltipImport')}>
              <Button
                icon={<FolderOpenOutlined />}
                onClick={onImport}
                loading={isImporting}
                size="middle"
                block
              >
                {t('import')}
              </Button>
            </Tooltip>
            <Tooltip
              title={!imageState.currentImage ? t('tooltipSaveDisabled') : t('tooltipSave')}
              placement="bottom"
            >
              <Button
                icon={<SaveOutlined />}
                onClick={onSave}
                disabled={!imageState.currentImage}
                size="middle"
                block
              >
                {t('save')}
              </Button>
            </Tooltip>
            <Tooltip
              title={!imageState.currentImage ? t('tooltipRotateDisabled') : t('tooltipRotate')}
              placement="bottom"
            >
              <Button
                icon={<RotateRightOutlined />}
                onClick={onRotate}
                disabled={!imageState.currentImage}
                loading={imageState.isRotating}
                size="middle"
                block
              >
                {t('rotate')}
              </Button>
            </Tooltip>
          </Flex>

          {/* 参数 */}
          <Typography.Title level={5} style={{ margin: 0, marginTop: 16 }}>
            {t('parameters')}
          </Typography.Title>
          <Divider style={{ margin: '4px 0' }} />
          <Space style={{ justifyContent: 'space-between', width: '100%' }} size="middle">
            <Typography.Text className="param-label">{t('format')}</Typography.Text>
            <Select
              value={t(formatOptions.find((o) => o.value === formatMode)?.i18nKey || '')}
              onChange={(selectedLabel) => {
                const option = formatOptions.find((o) => o.i18nKey === selectedLabel);
                if (option) updateSetting('format_mode', option.value);
              }}
              style={{ width: 180 }}
              size="middle"
            >
              {formatOptions.map((option) => (
                <Select.Option key={option.value} value={option.i18nKey}>
                  {t(option.i18nKey)}
                </Select.Option>
              ))}
            </Select>
          </Space>
          <Space style={{ justifyContent: 'space-between', width: '100%' }} size="middle">
            <Typography.Text className="param-label">{t('scale')}</Typography.Text>
            <Select
              value={scaleIndex}
              onChange={(value) => updateSetting('scale_index', value)}
              style={{ width: 180 }}
              size="middle"
            >
              {[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12].map((i) => (
                <Select.Option key={i} value={i}>
                  {[30, 40, 50, 60, 70, 80, 90, 100, 120, 140, 160, 180, 200][i]}%
                </Select.Option>
              ))}
            </Select>
          </Space>

          {/* 范围 */}
          <Space style={{ justifyContent: 'space-between', width: '100%' }} size="middle">
            <Typography.Text className="param-label">范围</Typography.Text>
            <Input
              readOnly
              value={imageState.rectText}
              placeholder={t('rectRange')}
              size="middle"
              style={{ width: 180 }}
              onClick={onToggleSelectionMode}
              onContextMenu={onRectContextMenu}
              suffix={
                <Tooltip
                  title={
                    !imageState.selectRect && !imageState.rectText
                      ? t('tooltipClearRectDisabled')
                      : t('tooltipClearRect')
                  }
                >
                  <Button
                    type="text"
                    size="small"
                    icon={<CloseCircleOutlined />}
                    onClick={onClearRect}
                    disabled={!imageState.selectRect && !imageState.rectText}
                    style={{ padding: 0, height: 'auto', marginRight: -6 }}
                  />
                </Tooltip>
              }
            />
          </Space>

          {/* 测试与生成 */}
          <Typography.Title level={5} style={{ margin: 0, marginTop: 16 }}>
            {t('testAndGenerate')}
          </Typography.Title>
          <Divider style={{ margin: '4px 0' }} />
          <Space style={{ width: '100%' }} size="small">
            <Button
              icon={<PlayCircleOutlined />}
              onClick={onTestCode}
              loading={imageState.isTestLoading}
              style={{ flex: 1 }}
              size="middle"
            >
              {t('test')}
            </Button>
            <Button icon={<CheckCircleOutlined />} onClick={onGenerateCode} size="middle">
              {t('generate')}
            </Button>
          </Space>
          <Input.TextArea
            readOnly
            value={imageState.generatedCode}
            placeholder={t('codePlaceholder')}
            rows={4}
            size="middle"
          />
          <Space style={{ width: '100%' }} size="small">
            <Tooltip
              title={!imageState.generatedCode ? t('tooltipCopyDisabled') : t('tooltipCopy')}
            >
              <Button
                icon={<CopyOutlined />}
                onClick={onCopyCode}
                disabled={!imageState.generatedCode}
                type="default"
                size="middle"
              >
                {t('copy')}
              </Button>
            </Tooltip>
            <Tooltip title={t('tooltipClear')}>
              <Button icon={<ClearOutlined />} onClick={onClearAll} size="middle">
                {t('clear')}
              </Button>
            </Tooltip>
          </Space>
        </Space>
      </Card>
    </>
  );
};

export default LeftPanelTop;
