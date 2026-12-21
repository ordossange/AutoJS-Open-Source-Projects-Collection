import React, { useMemo } from 'react';
import {
  Table,
  Select,
  Button,
  Space,
  Tag,
  Tooltip,
  Typography,
  InputNumber,
  Popover,
  Card,
} from 'antd';
import { DeleteOutlined, EditOutlined, PlusOutlined, ClearOutlined } from '@ant-design/icons';
import { useTranslation } from 'react-i18next';
import { ColorInfo } from '../types';

/**
 * ColorTable 组件的属性接口
 * 颜色信息表格组件，用于显示和管理已标记的颜色点列表
 *
 * @property colorInfos - 颜色信息列表
 * @property selectedColorIndex - 当前选中的颜色索引（-1 表示无选中）
 * @property currentWidth - 当前图像宽度
 * @property currentHeight - 当前图像高度
 * @property showManualInput - 是否显示手动输入坐标面板
 * @property manualInputX - 手动输入的 X 坐标
 * @property manualInputY - 手动输入的 Y 坐标
 * @property onColorItemClick - 颜色项点击回调
 * @property onDeleteColor - 删除颜色回调
 * @property onToggleColorChecked - 切换颜色选中状态回调
 * @property onUpdateAnchor - 更新锚点类型回调
 * @property onHoverPoint - 悬停颜色点回调（用于高亮显示）
 * @property onCopyPoint - 复制坐标回调
 * @property onCopyColor - 复制颜色值回调
 * @property onShowManualInputChange - 显示手动输入面板变化回调
 * @property onManualInputXChange - 手动输入 X 坐标变化回调
 * @property onManualInputYChange - 手动输入 Y 坐标变化回调
 * @property onManualInputAdd - 添加手动输入点回调
 * @property onClearColors - 清空所有颜色回调
 * @property onContextMenu - 右键菜单回调
 */
interface ColorTableProps {
  /** 颜色信息列表 */
  colorInfos: ColorInfo[];
  /** 当前选中的颜色索引（-1 表示无选中） */
  selectedColorIndex: number;
  /** 当前图像宽度（用于验证坐标范围） */
  currentWidth: number;
  /** 当前图像高度（用于验证坐标范围） */
  currentHeight: number;
  /** 是否显示手动输入坐标面板 */
  showManualInput: boolean;
  /** 手动输入的 X 坐标 */
  manualInputX: string;
  /** 手动输入的 Y 坐标 */
  manualInputY: string;
  /** 颜色项点击回调（用于选中和显示详情） */
  onColorItemClick: (index: number) => void;
  /** 删除指定索引的颜色 */
  onDeleteColor: (index: number) => void;
  /** 切换颜色的选中状态（用于决定是否生成到代码） */
  onToggleColorChecked: (index: number) => void;
  /** 更新锚点类型 */
  onUpdateAnchor: (index: number, anchor: string) => void;
  /** 悬停颜色点时的高亮回调 */
  onHoverPoint: (point: { x: number; y: number; index?: number } | null) => void;
  /** 复制坐标到剪贴板 */
  onCopyPoint: (x: number, y: number) => void;
  /** 复制颜色值到剪贴板 */
  onCopyColor: (color: string) => void;
  /** 显示/隐藏手动输入面板 */
  onShowManualInputChange: (show: boolean) => void;
  /** 手动输入 X 坐标变化 */
  onManualInputXChange: (value: string) => void;
  /** 手动输入 Y 坐标变化 */
  onManualInputYChange: (value: string) => void;
  /** 添加手动输入的坐标点 */
  onManualInputAdd: () => void;
  /** 清空所有颜色点 */
  onClearColors: () => void;
  /** 右键菜单回调 */
  onContextMenu: (e: React.MouseEvent, index: number) => void;
}

const ColorTable: React.FC<ColorTableProps> = ({
  colorInfos,
  selectedColorIndex,
  currentWidth,
  currentHeight,
  showManualInput,
  manualInputX,
  manualInputY,
  onColorItemClick,
  onDeleteColor,
  onToggleColorChecked,
  onUpdateAnchor,
  onHoverPoint,
  onCopyPoint,
  onCopyColor,
  onShowManualInputChange,
  onManualInputXChange,
  onManualInputYChange,
  onManualInputAdd,
  onClearColors,
  onContextMenu,
}) => {
  const { t } = useTranslation();

  // 使用 useMemo 缓存 dataSource，避免每次渲染都重新创建
  const dataSource = useMemo(() => colorInfos.map((c, i) => ({ ...c, key: i })), [colorInfos]);

  // 判断颜色是否明亮
  const isLightColor = (hex: string) => {
    try {
      const r = parseInt(hex.slice(1, 3), 16);
      const g = parseInt(hex.slice(3, 5), 16);
      const b = parseInt(hex.slice(5, 7), 16);
      const brightness = (r * 299 + g * 587 + b * 114) / 1000;
      return brightness > 128;
    } catch {
      return false;
    }
  };

  const anchorOptions = [
    { value: 'None', label: 'N' },
    { value: 'Left', label: 'L' },
    { value: 'Center', label: 'C' },
    { value: 'Right', label: 'R' },
  ];

  const colorColumns = useMemo(
    () => [
      {
        title: '#',
        dataIndex: 'index',
        key: 'index',
        width: 36,
        render: (_: unknown, record: ColorInfo, index: number) => (
          <div
            onClick={() => onToggleColorChecked(index)}
            className="color-index-badge"
            style={{
              backgroundColor: record.isChecked ? 'var(--primary-color)' : 'transparent',
              color: record.isChecked ? '#ffffff' : 'var(--primary-color)',
              border: record.isChecked ? 'none' : '1px solid var(--primary-color)',
            }}
          >
            {index + 1}
          </div>
        ),
      },
      {
        title: t('anchor'),
        dataIndex: 'anchor',
        key: 'anchor',
        width: 64,
        render: (val: string, _record: unknown, index: number) => (
          <Select
            value={val}
            onChange={(value) => onUpdateAnchor(index, value)}
            size="small"
            style={{
              width: 52,
            }}
            options={anchorOptions}
          />
        ),
      },
      {
        title: t('point'),
        dataIndex: 'x',
        key: 'point',
        width: 64,
        render: (_: unknown, record: ColorInfo, index: number) => (
          <span
            className="point-text"
            onClick={() => onCopyPoint(record.x, record.y)}
            onMouseEnter={() => onHoverPoint({ x: record.x, y: record.y, index })}
            onMouseLeave={() => onHoverPoint(null)}
            style={{ cursor: 'pointer' }}
          >
            {record.x},{record.y}
          </span>
        ),
      },
      {
        title: t('color'),
        dataIndex: 'color',
        key: 'color',
        width: 90,
        render: (val: string) => (
          <div
            style={{
              display: 'flex',
              alignItems: 'center',
              gap: 6,
            }}
          >
            <Tooltip title={`${t('clickToCopy')}: ${val}`}>
              <div
                onClick={() => onCopyColor(val)}
                style={{
                  backgroundColor: val,
                  border: `1px solid ${isLightColor(val) ? '#999' : '#fff'}`,
                  boxShadow: '0 1px 3px rgba(0,0,0,0.3)',
                  width: 16,
                  height: 16,
                  cursor: 'pointer',
                  flexShrink: 0,
                }}
              />
            </Tooltip>
            <span onClick={() => onCopyColor(val)} className="color-value-text" style={{ cursor: 'pointer' }}>
              {val}
            </span>
          </div>
        ),
      },
      {
        title: t('action') || 'Action',
        key: 'actions',
        width: 50,
        render: (_: unknown, _record: unknown, index: number) => (
          <Button
            type="text"
            size="small"
            icon={<DeleteOutlined />}
            onClick={() => onDeleteColor(index)}
            style={{
              padding: '2px 2px',
              color: 'var(--error-color)',
            }}
          />
        ),
      },
    ],
    [t, onToggleColorChecked, onUpdateAnchor, onCopyPoint, onHoverPoint, onCopyColor, onDeleteColor]
  );

  return (
    <Card
      size="small"
      title={
        <Space style={{ justifyContent: 'space-between', width: '100%' }}>
          <Space>
            {t('multiColorCompare')}
            {colorInfos.length > 0 && (
              <Tag
                color="blue"
                onMouseEnter={() => {
                  onHoverPoint({ x: 0, y: 0, index: -1 });
                }}
                onMouseLeave={() => onHoverPoint(null)}
                style={{ cursor: 'pointer' }}
              >
                {colorInfos.length} {t('colors')}
              </Tag>
            )}
          </Space>
          <Space size="small">
            <Popover
              content={
                <Space orientation="vertical" size="small">
                  <Typography.Text type="secondary" className="text-sm">
                    {t('manualInputDesc') || 'Enter X and Y coordinates'}
                  </Typography.Text>
                  <Space>
                    <InputNumber
                      placeholder="X"
                      value={manualInputX ? parseInt(manualInputX, 10) : null}
                      onChange={(val) => onManualInputXChange(val !== null ? String(val) : '')}
                      min={0}
                      max={currentWidth > 0 ? currentWidth - 1 : 9999}
                      style={{ width: 80 }}
                      size="small"
                    />
                    <InputNumber
                      placeholder="Y"
                      value={manualInputY ? parseInt(manualInputY, 10) : null}
                      onChange={(val) => onManualInputYChange(val !== null ? String(val) : '')}
                      onKeyDown={(e) => {
                        if (e.key === 'Enter' && manualInputX && manualInputY) {
                          onManualInputAdd();
                        }
                      }}
                      min={0}
                      max={currentHeight > 0 ? currentHeight - 1 : 9999}
                      style={{ width: 80 }}
                      size="small"
                    />
                  </Space>
                  <Button
                    type="primary"
                    size="small"
                    onClick={onManualInputAdd}
                    disabled={!manualInputX || !manualInputY}
                    block
                  >
                    {t('add') || 'Add'}
                  </Button>
                </Space>
              }
              title={t('manualInputTitle') || 'Manual Input'}
              trigger="click"
              open={showManualInput}
              onOpenChange={onShowManualInputChange}
            >
              <Tooltip title={t('manualInputTip') || 'Manual input coordinates'}>
                <Button size="small" icon={<PlusOutlined />} />
              </Tooltip>
            </Popover>
            <Tooltip title={t('clearList')}>
              <Button
                size="small"
                icon={<ClearOutlined />}
                onClick={onClearColors}
                disabled={colorInfos.length === 0}
              />
            </Tooltip>
          </Space>
        </Space>
      }
    >
      <Table
        dataSource={dataSource}
        columns={colorColumns}
        size="small"
        pagination={false}
        scroll={{ y: 300 }}
        locale={{
          emptyText: (
            <Space orientation="vertical" align="center">
              <EditOutlined style={{ fontSize: 24, color: '#999' }} />
              <Typography.Text type="secondary">{t('clickToAddColor')}</Typography.Text>
            </Space>
          ),
        }}
        rowClassName={(_, index) => (index === selectedColorIndex ? 'selected-row' : '')}
        onRow={(_, index) => ({
          onClick: () => onColorItemClick(index!),
          onContextMenu: (e) => onContextMenu(e, index!),
        })}
      />
    </Card>
  );
};

export default ColorTable;
