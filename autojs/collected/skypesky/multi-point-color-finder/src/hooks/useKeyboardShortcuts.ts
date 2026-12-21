import { useEffect } from 'react';
import { useTranslation } from 'react-i18next';
import { ShortcutConfig, DEFAULT_SHORTCUTS } from '../types';

/**
 * useKeyboardShortcuts Hook 的属性接口
 * 负责注册和管理全局键盘快捷键
 *
 * @property mouseX - 当前鼠标 X 坐标（相对于图像）
 * @property mouseY - 当前鼠标 Y 坐标（相对于图像）
 * @property scaleIndex - 当前缩放索引
 * @property scaleOptions - 缩放选项数组（百分比）
 * @property shortcuts - 快捷键配置（从设置中读取）
 * @property onAddColorAtPoint - 在指定坐标添加颜色点
 * @property onScreenshot - 执行截图
 * @property onImportImage - 导入图像
 * @property onTestCode - 测试代码
 * @property onGenerateCode - 生成代码
 * @property onCopyCode - 复制代码
 * @property onClearColors - 清空颜色列表
 * @property onClearAll - 清空全部
 * @property onRotateImage - 旋转图像
 * @property onScaleIndexChange - 缩放索引变化
 * @property onMessageChange - 消息变化回调
 */
interface UseKeyboardShortcutsProps {
  /** 当前鼠标 X 坐标（相对于图像） */
  mouseX: number;
  /** 当前鼠标 Y 坐标（相对于图像） */
  mouseY: number;
  /** 当前缩放索引 */
  scaleIndex: number;
  /** 缩放选项数组（对应百分比，如 [0.3, 0.4, 0.5...]） */
  scaleOptions: number[];
  /** 快捷键配置（从设置中读取，为空时使用默认配置） */
  shortcuts: ShortcutConfig | undefined;
  /** 在指定坐标添加颜色点 */
  onAddColorAtPoint: (x: number, y: number) => void;
  /** 执行截图操作 */
  onScreenshot: () => void;
  /** 导入本地图像 */
  onImportImage: () => void;
  /** 测试生成的代码 */
  onTestCode: () => void;
  /** 生成代码 */
  onGenerateCode: () => void;
  /** 复制代码到剪贴板 */
  onCopyCode: () => void;
  /** 清空颜色列表 */
  onClearColors: () => void;
  /** 清空所有标记和数据 */
  onClearAll: () => void;
  /** 旋转图像 */
  onRotateImage: () => void;
  /** 缩放索引变化 */
  onScaleIndexChange: (index: number) => void;
  /** 消息提示变化 */
  onMessageChange: (msg: string) => void;
}

export function useKeyboardShortcuts({
  mouseX,
  mouseY,
  scaleIndex,
  scaleOptions,
  shortcuts,
  onAddColorAtPoint,
  onScreenshot,
  onImportImage,
  onTestCode,
  onGenerateCode,
  onCopyCode,
  onClearColors,
  onClearAll,
  onRotateImage,
  onScaleIndexChange,
  onMessageChange,
}: UseKeyboardShortcutsProps) {
  const { t } = useTranslation();

  useEffect(() => {
    const handleKeyDown = (e: KeyboardEvent) => {
      if (
        e.target instanceof HTMLInputElement ||
        e.target instanceof HTMLTextAreaElement ||
        e.target instanceof HTMLSelectElement
      ) {
        return;
      }

      const key = e.key.toUpperCase();
      const shortcutsConfig = shortcuts || DEFAULT_SHORTCUTS;

      // 添加锚点颜色
      if (
        (shortcutsConfig.addLeftAnchor && key === shortcutsConfig.addLeftAnchor.toUpperCase()) ||
        (shortcutsConfig.addCenterAnchor && key === shortcutsConfig.addCenterAnchor.toUpperCase()) ||
        (shortcutsConfig.addRightAnchor && key === shortcutsConfig.addRightAnchor.toUpperCase())
      ) {
        e.preventDefault();
        if (mouseX > 0 || mouseY > 0) {
          onAddColorAtPoint(mouseX, mouseY);
        }
      }
      // 清空颜色列表
      else if (shortcutsConfig.clearList && key === shortcutsConfig.clearList.toUpperCase()) {
        e.preventDefault();
        onClearColors();
      }
      // 放大图片
      else if (
        shortcutsConfig.zoomIn &&
        (key === shortcutsConfig.zoomIn.toUpperCase() || e.code === 'Equal')
      ) {
        e.preventDefault();
        if (scaleIndex < scaleOptions.length - 1) {
          onScaleIndexChange(scaleIndex + 1);
          onMessageChange(`${t('zoom')}: ${Math.round(scaleOptions[scaleIndex + 1] * 100)}%`);
        }
      }
      // 缩小图片
      else if (shortcutsConfig.zoomOut && key === shortcutsConfig.zoomOut.toUpperCase()) {
        e.preventDefault();
        if (scaleIndex > 0) {
          onScaleIndexChange(scaleIndex - 1);
          onMessageChange(`${t('zoom')}: ${Math.round(scaleOptions[scaleIndex - 1] * 100)}%`);
        }
      }
      // 回正（重置为50%）
      else if (shortcutsConfig.reset && key === shortcutsConfig.reset.toUpperCase()) {
        e.preventDefault();
        onScaleIndexChange(2); // 50% = scaleOptions[2] = 0.5
        onMessageChange(`${t('zoom')}: 50%`);
      }
      // 截图
      else if (shortcutsConfig.screenshot && key === shortcutsConfig.screenshot.toUpperCase()) {
        e.preventDefault();
        onScreenshot();
      }
      // 导入图片
      else if (shortcutsConfig.import && key === shortcutsConfig.import.toUpperCase()) {
        e.preventDefault();
        onImportImage();
      }
      // 测试
      else if (shortcutsConfig.test && key === shortcutsConfig.test.toUpperCase()) {
        e.preventDefault();
        onTestCode();
      }
      // 生成代码
      else if (shortcutsConfig.generate && key === shortcutsConfig.generate.toUpperCase()) {
        e.preventDefault();
        onGenerateCode();
      }
      // 复制代码
      else if (shortcutsConfig.copy && key === shortcutsConfig.copy.toUpperCase()) {
        e.preventDefault();
        onCopyCode();
      }
      // 清空
      else if (shortcutsConfig.clear && key === shortcutsConfig.clear.toUpperCase()) {
        e.preventDefault();
        onClearAll();
      }
      // 旋转图片
      else if (shortcutsConfig.rotate && key === shortcutsConfig.rotate.toUpperCase()) {
        e.preventDefault();
        onRotateImage();
      }
    };

    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, [
    mouseX,
    mouseY,
    scaleIndex,
    scaleOptions,
    shortcuts,
    t,
    onAddColorAtPoint,
    onScreenshot,
    onImportImage,
    onTestCode,
    onGenerateCode,
    onCopyCode,
    onClearColors,
    onClearAll,
    onRotateImage,
    onScaleIndexChange,
    onMessageChange,
  ]);
}
