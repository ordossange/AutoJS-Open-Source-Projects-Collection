/**
 * 图片坐标选择器共享工具函数
 *
 * 用于 InlineImageSelector 等组件，处理 object-contain 缩放、
 * 鼠标坐标转换、区域构建等通用逻辑。
 */

import type { Region } from '@/types/config';

/** object-contain 缩放后的图片显示矩形 */
export interface ImgRect {
  left: number;
  top: number;
  width: number;
  height: number;
  scale: number;
}

/**
 * 计算 object-contain 缩放后的图片显示矩形
 *
 * @param imgW  图片原始宽度
 * @param imgH  图片原始高度
 * @param maxW  容器宽度
 * @param maxH  容器高度
 */
export function computeImgRect(imgW: number, imgH: number, maxW: number, maxH: number): ImgRect {
  if (!imgW || !imgH || !maxW || !maxH) {
    return { left: 0, top: 0, width: maxW, height: maxH, scale: 1 };
  }
  const scaleX = maxW / imgW;
  const scaleY = maxH / imgH;
  const scale = Math.min(scaleX, scaleY);
  const displayW = imgW * scale;
  const displayH = imgH * scale;
  const left = (maxW - displayW) / 2;
  const top = (maxH - displayH) / 2;
  return { left, top, width: displayW, height: displayH, scale };
}

/** 鼠标事件转换结果 */
export interface CoordsResult {
  /** 图片像素坐标 */
  img: { x: number; y: number };
  /** 容器内坐标 */
  container: { x: number; y: number };
  /** 是否在图片范围内 */
  overImage: boolean;
}

/**
 * 将鼠标事件转换为图片像素坐标和容器坐标
 *
 * @param e           鼠标事件
 * @param container   容器 DOM 元素
 * @param imgRect     图片显示矩形
 * @param imgW        图片原始宽度
 * @param imgH        图片原始高度
 */
export function mouseToCoords(
  e: { clientX: number; clientY: number },
  container: HTMLElement,
  imgRect: ImgRect,
  imgW: number,
  imgH: number,
): CoordsResult | null {
  if (!imgW || !imgH) return null;

  const rect = container.getBoundingClientRect();
  const cx = e.clientX - rect.left;
  const cy = e.clientY - rect.top;

  const ix = cx - imgRect.left;
  const iy = cy - imgRect.top;

  const overImage = ix >= 0 && iy >= 0 && ix <= imgRect.width && iy <= imgRect.height;

  const px = Math.max(0, Math.min(imgW - 1, Math.round(ix / imgRect.scale)));
  const py = Math.max(0, Math.min(imgH - 1, Math.round(iy / imgRect.scale)));

  return {
    img: { x: px, y: py },
    container: { x: cx, y: cy },
    overImage,
  };
}

/**
 * 从两个角点构建矩形区域 [x, y, w, h]
 */
export function toRegion(a: { x: number; y: number }, b: { x: number; y: number }): Region {
  const x = Math.min(a.x, b.x);
  const y = Math.min(a.y, b.y);
  const w = Math.abs(b.x - a.x);
  const h = Math.abs(b.y - a.y);
  return [x, y, w, h];
}

/**
 * 将图片像素坐标转换为 CSS 样式（相对于图片显示区域）
 */
export function imgCoordToStyle(
  x: number,
  y: number,
  w?: number,
  h?: number,
  scale: number = 1,
): React.CSSProperties {
  const style: React.CSSProperties = {
    position: 'absolute',
    left: x * scale,
    top: y * scale,
  };
  if (w !== undefined) style.width = w * scale;
  if (h !== undefined) style.height = h * scale;
  return style;
}
