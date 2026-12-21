import { useCallback } from 'react';

/**
 * useImageAreaClickHandler Hook 的属性接口
 * 处理图像区域的点击事件，用于隐藏找到的点标记
 *
 * @property hideFoundPoint - 隐藏找到的点标记的回调
 */
interface UseImageAreaClickHandlerProps {
  /** 隐藏找到的点标记（测试成功后显示的高亮点） */
  hideFoundPoint: () => void;
}

export function useImageAreaClickHandler({ hideFoundPoint }: UseImageAreaClickHandlerProps) {
  const handleImageAreaClick = useCallback(
    (e: React.MouseEvent<HTMLDivElement>) => {
      const target = e.target as HTMLElement;
      if (!target.closest('.image-wrapper') && !target.closest('.ant-tabs-nav')) {
        hideFoundPoint();
      }
    },
    [hideFoundPoint]
  );

  return {
    handleImageAreaClick,
  };
}
