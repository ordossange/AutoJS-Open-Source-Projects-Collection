import React, { RefObject } from 'react';
import { Layout } from 'antd';
import ImageTabs from './ImageTabs';
import ImageDisplay from './ImageDisplay';

const { Content } = Layout;

interface MainContentProps {
  // ImageTabs props
  onTabChange: (index: number) => void;
  onTabClose: (index: number) => void;
  // ImageDisplay props
  imageAreaRef: RefObject<HTMLDivElement | null>;
  imageWrapperRef: RefObject<HTMLDivElement | null>;
  imageCanvasRef: RefObject<HTMLCanvasElement | null>;
  markersCanvasRef: RefObject<HTMLCanvasElement | null>;
  scale: number;
  displayRotation: number;
  panOffsetX: number;
  panOffsetY: number;
  panOffsetRef: React.MutableRefObject<{ x: number; y: number }>;
  onMouseMove: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseDown: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseUp: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseEnter: (e: React.MouseEvent<HTMLDivElement>) => void;
  onMouseLeave: (e: React.MouseEvent<HTMLDivElement>) => void;
  onClick?: (e: React.MouseEvent<HTMLDivElement>) => void;
  onTap?: (x: number, y: number) => void;
}

const MainContent: React.FC<MainContentProps> = ({
  onTabChange,
  onTabClose,
  imageAreaRef,
  imageWrapperRef,
  imageCanvasRef,
  markersCanvasRef,
  scale,
  displayRotation,
  panOffsetX,
  panOffsetY,
  panOffsetRef,
  onMouseMove,
  onMouseDown,
  onMouseUp,
  onMouseEnter,
  onMouseLeave,
  onTap,
}) => {
  return (
    <Content className="center-content">
      {/* Tab 栏 */}
      <ImageTabs onTabChange={onTabChange} onTabClose={onTabClose} />

      {/* 图像显示区域 */}
      <ImageDisplay
        imageAreaRef={imageAreaRef}
        imageWrapperRef={imageWrapperRef}
        imageCanvasRef={imageCanvasRef}
        markersCanvasRef={markersCanvasRef}
        scale={scale}
        displayRotation={displayRotation}
        panOffsetX={panOffsetX}
        panOffsetY={panOffsetY}
        panOffsetRef={panOffsetRef}
        onMouseMove={onMouseMove}
        onMouseDown={onMouseDown}
        onMouseUp={onMouseUp}
        onMouseEnter={onMouseEnter}
        onMouseLeave={onMouseLeave}
        onTap={onTap}
      />
    </Content>
  );
};

export default MainContent;
