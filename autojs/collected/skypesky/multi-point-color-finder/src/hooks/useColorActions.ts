import { useCallback } from 'react';
import { writeText } from '@tauri-apps/plugin-clipboard-manager';
import { message } from 'antd';
import { ColorInfo } from '../types';
import logger from '../utils/logger';

/**
 * 颜色信息相关状态的类型定义
 * 包含颜色列表、选中状态、选择区域等
 *
 * @property colorInfos - 颜色信息列表
 * @property selectedColorIndex - 当前选中的颜色索引（-1 表示无选中）
 * @property selectRect - 用户在图像上拖拽选择的矩形区域
 * @property rectText - 区域文本描述（格式 "[x1,y1,x2,y2]"）
 * @property currentWidth - 当前图像宽度
 * @property currentHeight - 当前图像高度
 * @property contextMenu - 右键菜单状态（null 表示菜单关闭）
 */
interface ColorInfosState {
  /** 颜色信息列表 */
  colorInfos: ColorInfo[];
  /** 当前选中的颜色索引（-1 表示无选中） */
  selectedColorIndex: number;
  /** 用户拖拽选择的矩形区域 */
  selectRect: { x: number; y: number; w: number; h: number } | null;
  /** 区域文本描述（格式 "[x1,y1,x2,y2]"） */
  rectText: string;
  /** 当前图像宽度（像素） */
  currentWidth: number;
  /** 当前图像高度（像素） */
  currentHeight: number;
  /** 右键菜单状态 */
  contextMenu: { x: number; y: number; colorIndex: number } | null;
}

/**
 * useColorActions Hook 的属性接口
 * 定义颜色操作（删除、复制、切换选中等）所需的状态和回调
 *
 * @property state - 颜色信息相关状态
 * @property rgbaDataRef - 当前图像的 RGBA 像素数据引用
 * @property rgbaWidthRef - 当前图像宽度的引用
 * @property rgbaHeightRef - 当前图像高度的引用
 * @property setMessageInfo - 设置消息提示的函数
 * @property t - i18n 翻译函数
 */
interface UseColorActionsProps {
  /** 颜色信息相关状态 */
  state: ColorInfosState;
  /** 当前图像的 RGBA 像素数据（用于获取指定坐标的颜色） */
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  /** 当前图像宽度的 Ref */
  rgbaWidthRef: React.MutableRefObject<number>;
  /** 当前图像高度的 Ref */
  rgbaHeightRef: React.MutableRefObject<number>;
  /** 设置消息提示 */
  setMessageInfo: (msg: string) => void;
  /** i18n 翻译函数 */
  t: (key: string) => string;
}

export function useColorActions({
  state,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
  setMessageInfo,
  t,
}: UseColorActionsProps) {
  const deleteColor = useCallback(
    (index: number) => {
      const newColors = state.colorInfos
        .filter((_, i) => i !== index)
        .map((c, i) => ({ ...c, index: i }));
      state.colorInfos = newColors;
      state.selectedColorIndex = -1;
      setMessageInfo(`${t('clear')}: #${index + 1}`);
      state.contextMenu = null;
    },
    [state, t, setMessageInfo]
  );

  const clearColors = useCallback(() => {
    state.colorInfos = [];
    state.selectedColorIndex = -1;
    message.success(t('listCleared'));
    state.contextMenu = null;
  }, [state, t]);

  const resetColorAtPoint = useCallback(
    async (index: number) => {
      const color = state.colorInfos[index];
      if (color) {
        try {
          // 直接从 rgbaDataRef 读取像素颜色，而非调用 Rust 命令
          const data = rgbaDataRef.current;
          const width = rgbaWidthRef.current;
          const height = rgbaHeightRef.current;
          let c = 'rgb(0,0,0)';
          if (data && width > 0 && height > 0) {
            const { x, y } = color;
            if (x >= 0 && x < width && y >= 0 && y < height) {
              const dataIndex = (y * width + x) * 4;
              const r = data[dataIndex];
              const g = data[dataIndex + 1];
              const b = data[dataIndex + 2];
              c = `rgb(${r},${g},${b})`;
            }
          }
          const newColors = [...state.colorInfos];
          newColors[index] = { ...newColors[index], color: c };
          state.colorInfos = newColors;
          setMessageInfo(`Point ${color.x},${color.y} color reset`);
        } catch (err) {
          logger.error(err);
        }
      }
      state.contextMenu = null;
    },
    [state, setMessageInfo, rgbaDataRef, rgbaWidthRef, rgbaHeightRef]
  );

  const deleteSelectedColor = useCallback(() => {
    if (state.selectedColorIndex >= 0) {
      deleteColor(state.selectedColorIndex);
    }
    state.contextMenu = null;
  }, [state, deleteColor]);

  const copyPoint = useCallback(async () => {
    if (state.selectedColorIndex >= 0) {
      const color = state.colorInfos[state.selectedColorIndex];
      if (color) {
        await writeText(`${color.x},${color.y}`);
        setMessageInfo(`${t('copied')}: ${color.x},${color.y}`);
        message.success(`${t('copied')}: ${color.x},${color.y}`);
      }
    }
    state.contextMenu = null;
  }, [state, t, setMessageInfo]);

  const copyColorValue = useCallback(async () => {
    if (state.selectedColorIndex >= 0) {
      const color = state.colorInfos[state.selectedColorIndex];
      if (color) {
        await writeText(color.color);
        setMessageInfo(`${t('copied')}: ${color.color}`);
        message.success(`${t('copied')}: ${color.color}`);
      }
    }
    state.contextMenu = null;
  }, [state, t, setMessageInfo]);

  const toggleColorChecked = useCallback(
    (index: number) => {
      const newColors = [...state.colorInfos];
      newColors[index] = {
        ...newColors[index],
        isChecked: !newColors[index].isChecked,
      };
      state.colorInfos = newColors;
    },
    [state]
  );

  const updateAnchor = useCallback(
    (index: number, anchor: string) => {
      const newColors = [...state.colorInfos];
      newColors[index] = {
        ...newColors[index],
        anchor,
      };
      state.colorInfos = newColors;
    },
    [state]
  );

  const getRect = useCallback(() => {
    if (state.selectRect) {
      return {
        left: state.selectRect.x,
        top: state.selectRect.y,
        right: Math.min(state.selectRect.x + state.selectRect.w, state.currentWidth - 1),
        bottom: Math.min(state.selectRect.y + state.selectRect.h, state.currentHeight - 1),
      };
    }
    if (state.rectText) {
      const match = state.rectText.match(/\[(\d+),(\d+),(\d+),(\d+)\]/);
      if (match) {
        return {
          left: parseInt(match[1]),
          top: parseInt(match[2]),
          right: parseInt(match[3]),
          bottom: parseInt(match[4]),
        };
      }
    }
    return null;
  }, [state.selectRect, state.rectText, state.currentWidth, state.currentHeight]);

  return {
    deleteColor,
    clearColors,
    resetColorAtPoint,
    deleteSelectedColor,
    copyPoint,
    copyColorValue,
    toggleColorChecked,
    updateAnchor,
    getRect,
  };
}
