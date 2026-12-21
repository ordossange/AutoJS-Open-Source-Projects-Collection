import React from 'react';
import { Layout } from 'antd';
import HeaderBar from './HeaderBar';
import LeftSider from './LeftSider';
import ImageTabs from './ImageTabs';
import ImageDisplay from './ImageDisplay';
import RightSider from './RightSider';
import StatusBar from './StatusBar';
import ContextMenu from './ContextMenu';
import Dialogs from './Dialogs';

// Re-export child component props types for use in App.tsx
export interface AppShellHeaderBarProps {
  onShowWelcome: () => void;
  onShowSettings: () => void;
}

export interface AppShellLeftSiderProps {
  width: number;
  isImporting: boolean;
  onStartResize: (e: React.MouseEvent) => void;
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

export interface AppShellMainContentProps {
  onTabChange: (index: number) => void;
  onTabClose: (index: number) => void;
  imageAreaRef: React.RefObject<HTMLDivElement | null>;
  imageWrapperRef: React.RefObject<HTMLDivElement | null>;
  imageCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  markersCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  scale: number;
  displayRotation: number;
  panOffsetX: number;
  panOffsetY: number;
  onMouseMove: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseDown: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseUp: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseEnter: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseLeave: (e: React.MouseEvent<HTMLDivElement>) => void;
  onClick?: (e: React.MouseEvent<HTMLDivElement>) => void;
  panOffsetRef: React.MutableRefObject<{ x: number; y: number }>;
  onTap?: (x: number, y: number) => void;
}

export interface AppShellRightSiderProps {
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

export interface AppShellStatusBarProps {
  mouseX: number;
  mouseY: number;
  scale: number;
}

export interface AppShellContextMenuProps {
  items: { key: string; label: string; onClick: () => void }[];
  onOpenChange: (open: boolean) => void;
}

export interface AppShellDialogsProps {
  onWelcomeClose: () => void;
  onWelcomeDontShowAgain: () => void;
  onSettingsClose: () => void;
}

export interface AppShellProps {
  onDrop: (e: React.DragEvent) => void;
  onDragOver: (e: React.DragEvent) => void;
  headerBar: AppShellHeaderBarProps;
  leftSider: AppShellLeftSiderProps;
  mainContent: AppShellMainContentProps;
  rightSider: AppShellRightSiderProps;
  statusBar: AppShellStatusBarProps;
  contextMenu: AppShellContextMenuProps;
  dialogs: AppShellDialogsProps;
}

const AppShell: React.FC<AppShellProps> = ({
  onDrop,
  onDragOver,
  headerBar,
  leftSider,
  mainContent,
  rightSider,
  statusBar,
  contextMenu,
  dialogs,
}) => {
  return (
    <Layout className="app" onDrop={onDrop} onDragOver={onDragOver}>
      {/* 标题栏 */}
      <HeaderBar
        onShowWelcome={headerBar.onShowWelcome}
        onShowSettings={headerBar.onShowSettings}
      />

      {/* 主内容区 */}
      <Layout className="main-layout">
        {/* 左侧面板 */}
        <LeftSider
          width={leftSider.width}
          isImporting={leftSider.isImporting}
          onStartResize={leftSider.onStartResize}
          onScreenshot={leftSider.onScreenshot}
          onImport={leftSider.onImport}
          onSave={leftSider.onSave}
          onRotate={leftSider.onRotate}
          onToggleSelectionMode={leftSider.onToggleSelectionMode}
          onClearRect={leftSider.onClearRect}
          onTestCode={leftSider.onTestCode}
          onGenerateCode={leftSider.onGenerateCode}
          onCopyCode={leftSider.onCopyCode}
          onClearAll={leftSider.onClearAll}
          onRectContextMenu={leftSider.onRectContextMenu}
        />

        {/* 中间面板 */}
        {/* 中间面板 */}
        <Layout.Content className="center-content">
          {/* Tab 栏 */}
          <ImageTabs onTabChange={mainContent.onTabChange} onTabClose={mainContent.onTabClose} />

          {/* 图像显示区域 */}
          <ImageDisplay
            imageAreaRef={mainContent.imageAreaRef}
            imageWrapperRef={mainContent.imageWrapperRef}
            imageCanvasRef={mainContent.imageCanvasRef}
            markersCanvasRef={mainContent.markersCanvasRef}
            scale={mainContent.scale}
            displayRotation={mainContent.displayRotation}
            panOffsetX={mainContent.panOffsetX}
            panOffsetY={mainContent.panOffsetY}
            panOffsetRef={mainContent.panOffsetRef}
            onMouseMove={mainContent.onMouseMove}
            onMouseDown={mainContent.onMouseDown}
            onMouseUp={mainContent.onMouseUp}
            onMouseEnter={mainContent.onMouseEnter}
            onMouseLeave={mainContent.onMouseLeave}
            {...(mainContent.onClick && { onClick: mainContent.onClick })}
            onTap={mainContent.onTap}
          />
        </Layout.Content>

        {/* 右侧面板 */}
        <RightSider
          width={rightSider.width}
          mouseX={rightSider.mouseX}
          mouseY={rightSider.mouseY}
          hoverColor={rightSider.hoverColor}
          onHoverPoint={rightSider.onHoverPoint}
          onColorItemClick={rightSider.onColorItemClick}
          onDeleteColor={rightSider.onDeleteColor}
          onToggleColorChecked={rightSider.onToggleColorChecked}
          onUpdateAnchor={rightSider.onUpdateAnchor}
          onCopyPoint={rightSider.onCopyPoint}
          onCopyColor={rightSider.onCopyColor}
          onShowManualInputChange={rightSider.onShowManualInputChange}
          onManualInputXChange={rightSider.onManualInputXChange}
          onManualInputYChange={rightSider.onManualInputYChange}
          onManualInputAdd={rightSider.onManualInputAdd}
          onClearColors={rightSider.onClearColors}
          onContextMenu={rightSider.onContextMenu}
          onLoupeColorClick={rightSider.onLoupeColorClick}
        />
      </Layout>

      {/* 状态栏 */}
      <StatusBar mouseX={statusBar.mouseX} mouseY={statusBar.mouseY} scale={statusBar.scale} />

      {/* 右键菜单 */}
      <ContextMenu items={contextMenu.items} onOpenChange={contextMenu.onOpenChange} />

      {/* 所有对话框 */}
      <Dialogs
        onWelcomeClose={dialogs.onWelcomeClose}
        onWelcomeDontShowAgain={dialogs.onWelcomeDontShowAgain}
        onSettingsClose={dialogs.onSettingsClose}
      />
    </Layout>
  );
};

export default AppShell;
