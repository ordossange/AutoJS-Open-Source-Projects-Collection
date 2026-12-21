import React, { RefObject, useRef } from 'react';
import { useDrag } from '@use-gesture/react';
import ImagePlaceholder from './ImagePlaceholder';
import { useImageContext } from '../contexts/ImageContext';

interface ImageDisplayProps {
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
  onTap?: (x: number, y: number) => void;
}

const ImageDisplay: React.FC<ImageDisplayProps> = ({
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
  const { currentImage, currentWidth, currentHeight, selectionMode } = useImageContext();
  // 拖拽起始偏移量 ref
  const dragStartOffsetRef = useRef({ x: 0, y: 0 });
  // 标记是否真正发生了拖拽（超过阈值）
  const didDragRef = useRef(false);
  // 点击坐标 ref
  const clickXYRef = useRef({ x: 0, y: 0 });

  // 使用 @use-gesture/react 处理拖拽和点击
  const bind = useDrag(
    ({ movement: [mx, my], xy: [x, y], first, last, active, tap }) => {
      if (first) {
        dragStartOffsetRef.current = { x: panOffsetRef.current.x, y: panOffsetRef.current.y };
        didDragRef.current = false;
        clickXYRef.current = { x, y };
      }

      if (tap) {
        // 这是点击事件（移动距离小于阈值）
        // 注意：这里使用 first 时的 xy 而不是 tap 时的 xy
        // 因为 first 时的 xy 才是用户意图点击的位置
        didDragRef.current = false;
        // 如果处于框选模式，不触发点击添加颜色点
        if (onTap && !selectionMode) {
          onTap(x, y); // 使用当前的 xy 坐标（tap 发生时的坐标）
        }
      }

      if (active) {
        // 拖拽中（超过阈值）
        // 注意：movement 是 CSS 像素，需要除以 scale 才能得到正确的视觉位移
        // 因为 transform 的视觉位移 = translate * scale
        // 框选模式下不移动图片，只绘制选择矩形
        if (!selectionMode) {
          didDragRef.current = true;
          const newX = dragStartOffsetRef.current.x + mx / scale;
          const newY = dragStartOffsetRef.current.y + my / scale;
          if (imageWrapperRef.current) {
            imageWrapperRef.current.style.transform = `translate(${newX}px, ${newY}px) scale(${scale}) rotate(${displayRotation}deg)`;
          }
        }
      }

      if (last) {
        // 拖拽结束
        // 注意：这里也需要除以 scale，保持与 active 期间视觉位移一致
        // 框选模式下不更新 panOffset
        if (didDragRef.current && !selectionMode) {
          panOffsetRef.current = {
            x: dragStartOffsetRef.current.x + mx / scale,
            y: dragStartOffsetRef.current.y + my / scale,
          };
        }
      }
    },
    {
      pointer: { touch: false },
      filterTaps: true, // 点击和拖拽分离
    }
  );

  return (
    <div
      ref={imageAreaRef}
      className={`image-area ${selectionMode ? 'selection-mode' : ''}`}
      onMouseMove={onMouseMove}
      onMouseDown={onMouseDown}
      onMouseUp={onMouseUp}
      onMouseEnter={onMouseEnter}
      onMouseLeave={onMouseLeave}
    >
      {currentImage ? (
        <div
          ref={imageWrapperRef}
          className="image-wrapper"
          style={{
            transform: `translate(${panOffsetX}px, ${panOffsetY}px) scale(${scale}) rotate(${displayRotation}deg)`,
          }}
          {...bind()}
        >
          <canvas
            ref={imageCanvasRef}
            className="image-canvas"
            width={currentWidth}
            height={currentHeight}
          />

          {/* 标记点 Canvas (绘制所有标记点、框选矩形) */}
          <canvas
            ref={markersCanvasRef}
            className="markers-canvas"
            style={{
              position: 'absolute',
              left: 0,
              top: 0,
              pointerEvents: 'none',
              zIndex: 1000,
            }}
          />
        </div>
      ) : (
        <ImagePlaceholder />
      )}
    </div>
  );
};

export default ImageDisplay;
