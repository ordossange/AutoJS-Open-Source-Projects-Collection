import React, { useRef, useEffect, useMemo } from 'react';
import { Tag, Space } from 'antd';
import { writeText } from '@tauri-apps/plugin-clipboard-manager';
import { useSettingsContext } from '../contexts/SettingsContext';

interface LoupePixel {
  color: string;
}

interface LoupeCanvasProps {
  loupePixels: LoupePixel[][];
  mouseX: number;
  mouseY: number;
  hoverColor: string;
  onColorClick: (color: string) => void;
}

const LoupeCanvas: React.FC<LoupeCanvasProps> = ({
  loupePixels,
  mouseX,
  mouseY,
  hoverColor,
  onColorClick,
}) => {
  const loupeCanvasRef = useRef<HTMLCanvasElement>(null);

  // 使用 useSettings 获取主题设置
  const { settings } = useSettingsContext();
  const theme = settings.theme;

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

  // 放大镜网格线颜色
  const gridColor = useMemo(() => {
    return theme === 'dark' ? '#268bd2' : '#073642';
  }, [theme]);

  const gridCols = 25;
  const gridRows = 15;

  // 动态计算像素大小以填满容器宽度
  const [canvasSize, setCanvasSize] = React.useState({ width: 200, height: 120 });
  const containerRef = React.useRef<HTMLDivElement>(null);

  // 监听容器尺寸变化
  React.useEffect(() => {
    const container = containerRef.current;
    if (!container) return;

    let rafId: number | null = null;

    const updateSize = () => {
      if (rafId !== null) {
        cancelAnimationFrame(rafId);
      }
      rafId = requestAnimationFrame(() => {
        const containerWidth = container.clientWidth;
        if (containerWidth > 0) {
          const pixelSize = Math.floor(containerWidth / gridCols);
          const width = pixelSize * gridCols;
          const height = pixelSize * gridRows;
          setCanvasSize({ width, height });
        }
      });
    };

    updateSize();
    const observer = new ResizeObserver(updateSize);
    observer.observe(container);

    return () => {
      observer.disconnect();
      if (rafId !== null) {
        cancelAnimationFrame(rafId);
      }
    };
  }, [gridCols, gridRows]);

  const pixelSize = canvasSize.width / gridCols;

  // 放大镜 Canvas 绘制
  useEffect(() => {
    const canvas = loupeCanvasRef.current;
    if (!canvas) return;

    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    const gridLineWidth = 1;

    // 清空画布
    ctx.clearRect(0, 0, canvas.width, canvas.height);

    // 绘制像素块
    if (loupePixels.length > 0) {
      for (let row = 0; row < gridRows; row++) {
        for (let col = 0; col < gridCols; col++) {
          const pixel = loupePixels[row]?.[col];
          if (pixel) {
            ctx.fillStyle = pixel.color;
            ctx.fillRect(col * pixelSize, row * pixelSize, pixelSize, pixelSize);

            // 高亮中心像素
            if (row === Math.floor(gridRows / 2) && col === Math.floor(gridCols / 2)) {
              ctx.strokeStyle = '#f44336';
              ctx.lineWidth = 2;
              ctx.strokeRect(
                col * pixelSize + 1,
                row * pixelSize + 1,
                pixelSize - 2,
                pixelSize - 2
              );
            }
          }
        }
      }
    }

    // 绘制网格线
    ctx.strokeStyle = gridColor;
    ctx.lineWidth = gridLineWidth;

    for (let col = 0; col <= gridCols; col++) {
      const x = col * pixelSize + 0.5;
      ctx.beginPath();
      ctx.moveTo(x, 0);
      ctx.lineTo(x, gridRows * pixelSize);
      ctx.stroke();
    }

    for (let row = 0; row <= gridRows; row++) {
      const y = row * pixelSize + 0.5;
      ctx.beginPath();
      ctx.moveTo(0, y);
      ctx.lineTo(gridCols * pixelSize, y);
      ctx.stroke();
    }
  }, [loupePixels, gridColor, gridRows, gridCols, pixelSize]);

  return (
    <Space orientation="vertical" size="small" style={{ width: '100%' }}>
      <div ref={containerRef} style={{ width: '100%', textAlign: 'center' }}>
        <canvas
          ref={loupeCanvasRef}
          width={canvasSize.width + 1}
          height={canvasSize.height + 1}
          style={{
            width: canvasSize.width + 1,
            height: canvasSize.height + 1,
            display: 'inline-block',
          }}
        />
      </div>
      <div
        className="loupe-info"
        style={{
          display: 'flex',
          justifyContent: 'flex-end',
          alignItems: 'center',
          gap: 8,
          flexWrap: 'wrap',
        }}
      >
        <Tag>
          ({mouseX}, {mouseY})
        </Tag>
        <Tag
          color={isLightColor(hoverColor) ? 'light' : 'dark'}
          style={{
            color: isLightColor(hoverColor) ? '#333' : '#fff',
            cursor: 'pointer',
          }}
          onClick={() => {
            writeText(hoverColor);
            onColorClick(hoverColor);
          }}
        >
          {hoverColor}
        </Tag>
      </div>
    </Space>
  );
};

export default LoupeCanvas;
