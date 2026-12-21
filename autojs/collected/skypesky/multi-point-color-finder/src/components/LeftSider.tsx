import React from 'react';
import { Layout, Space } from 'antd';
import LeftPanelTop from './LeftPanelTop';

const { Sider } = Layout;

interface LeftSiderProps {
  width: number;
  onStartResize: (e: React.MouseEvent) => void;
  isImporting: boolean;
  onScreenshot: () => void;
  onImport: () => void;
  onSave: () => void;
  onRotate: () => void;
  onToggleSelectionMode: () => void;
  onClearRect: () => void;
  onTestCode: () => void;
  onGenerateCode: () => void;
  onCopyCode: () => void;
  onClearAll: () => void;
  onRectContextMenu: (e: React.MouseEvent) => void;
}

const LeftSider: React.FC<LeftSiderProps> = ({
  width,
  isImporting,
  onStartResize,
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
  return (
    <div className="resizable-sider left-sider-wrapper" style={{ width, position: 'relative' }}>
      <div className="sider-resize-handle" onMouseDown={onStartResize} />
      <Sider width={width} className="left-sider">
        <Space
          orientation="vertical"
          size="middle"
          className="sider-content"
          style={{ width: '100%' }}
        >
          <LeftPanelTop
            isImporting={isImporting}
            onScreenshot={onScreenshot}
            onImport={onImport}
            onSave={onSave}
            onRotate={onRotate}
            onToggleSelectionMode={onToggleSelectionMode}
            onClearRect={onClearRect}
            onTestCode={onTestCode}
            onGenerateCode={onGenerateCode}
            onCopyCode={onCopyCode}
            onClearAll={onClearAll}
            onRectContextMenu={onRectContextMenu}
          />
        </Space>
      </Sider>
    </div>
  );
};

export default LeftSider;
