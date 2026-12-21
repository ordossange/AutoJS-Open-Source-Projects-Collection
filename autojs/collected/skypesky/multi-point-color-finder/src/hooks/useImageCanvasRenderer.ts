import { useEffect } from 'react';

interface UseImageCanvasRendererProps {
  currentImage: string | OffscreenCanvas | null;
  currentWidth: number;
  currentHeight: number;
  imageCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
}

export function useImageCanvasRenderer({
  currentImage,
  currentWidth,
  currentHeight,
  imageCanvasRef,
  rgbaDataRef,
}: UseImageCanvasRendererProps) {
  useEffect(() => {
    if (!currentImage || !imageCanvasRef.current) return;

    const canvas = imageCanvasRef.current;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    // 如果有 RGBA 数据，使用高效渲染（优先）
    if (rgbaDataRef.current && currentWidth > 0 && currentHeight > 0) {
      const rgbaData = rgbaDataRef.current;
      const w = currentWidth;
      const h = currentHeight;

      canvas.width = w;
      canvas.height = h;

      // 创建 ImageData 并直接写入 RGBA 数据
      const imageData = ctx.createImageData(w, h);
      imageData.data.set(rgbaData);
      ctx.putImageData(imageData, 0, 0);
    } else if (currentImage instanceof OffscreenCanvas) {
      // 如果是 OffscreenCanvas，直接绘制
      canvas.width = currentWidth;
      canvas.height = currentHeight;
      ctx.drawImage(currentImage, 0, 0);
    } else if (typeof currentImage === 'string') {
      // 回退到传统的 Image 方式渲染
      const img = new Image();
      img.src = currentImage;
      img.onload = () => {
        canvas.width = currentWidth;
        canvas.height = currentHeight;
        ctx.drawImage(img, 0, 0);
      };
    }
  }, [currentImage, currentWidth, currentHeight, imageCanvasRef, rgbaDataRef]);
}
