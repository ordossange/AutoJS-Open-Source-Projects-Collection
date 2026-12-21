import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { writeText } from '@tauri-apps/plugin-clipboard-manager';
import { message } from 'antd';
import { ColorInfo } from '../types';
import logger from '../utils/logger';
import { SIM_OPTIONS } from '../utils/constants';

/**
 * useCodeOperations Hook 的属性接口
 * 定义代码生成、测试和复制等功能所需的状态和回调
 *
 * 注意：simIndex、diySim、formatMode 现在通过 SettingsContext 获取，不再通过 props 传递
 *
 * @property state - 应用状态对象
 * @property getRect - 获取选择区域的回调函数
 * @property setMessageInfo - 设置消息提示的函数
 * @property t - i18n 翻译函数
 * @property setIsTestLoading - 设置测试加载状态的函数
 */
interface UseCodeOperationsProps {
  /** 应用状态对象 */
  state: {
    /** 颜色信息列表 */
    colorInfos: ColorInfo[];
    /** 用户选择的矩形区域 */
    selectRect: { x: number; y: number; w: number; h: number } | null;
    /** 区域文本描述（格式 "[x1,y1,x2,y2]"） */
    rectText: string;
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 生成的代码 */
    generatedCode: string;
    /** 测试结果文本 */
    testResult: string;
    /** 找到的点坐标（测试成功后显示） */
    foundPoint: { x: number; y: number } | null;
    /** 是否显示找到的点 */
    foundPointVisible: boolean;
    /** 是否正在加载 */
    isLoading: boolean;
    /** 是否正在测试 */
    isTestLoading: boolean;
    /** 加载提示消息 */
    loadingMessage: string;
    /** 复制成功状态 */
    copySuccess: boolean;
  };
  /** 相似度索引 */
  simIndex: number;
  /** 自定义相似度值（当 simIndex 超出预设范围时使用） */
  diySim: number;
  /** 代码格式模式 */
  formatMode: string;
  /** 获取选择区域的回调，返回 {left, top, right, bottom} 或 null */
  getRect: () => { left: number; top: number; right: number; bottom: number } | null;
  /** 设置消息提示 */
  setMessageInfo: (msg: string) => void;
  /** i18n 翻译函数 */
  t: (key: string) => string;
  /** 设置测试加载状态 */
  setIsTestLoading: (loading: boolean) => void;
}

export function useCodeOperations({
  state,
  simIndex,
  diySim,
  formatMode,
  getRect,
  setMessageInfo,
  t,
  setIsTestLoading,
}: UseCodeOperationsProps) {
  const showFoundPoint = useCallback(
    (x: number, y: number) => {
      state.foundPoint = { x, y };
      state.foundPointVisible = true;
      setTimeout(() => {
        state.foundPointVisible = false;
      }, 3000);
    },
    [state]
  );

  const hideFoundPoint = useCallback(() => {
    state.foundPointVisible = false;
  }, [state]);

  const generateCode = useCallback(async () => {
    if (state.colorInfos.length === 0) {
      setMessageInfo(t('pleaseAddColorFirst'));
      message.warning(t('pleaseAddColorFirst'));
      return;
    }

    const checkedColors = state.colorInfos.filter((c) => c.isChecked);
    if (checkedColors.length === 0) {
      setMessageInfo(t('pleaseSelectColorFirst'));
      message.warning(t('pleaseSelectColorFirst'));
      return;
    }

    try {
      const rect = getRect();

      const code = await invoke<string>('create_code', {
        mode: formatMode,
        colorInfos: checkedColors,
        rect,
        screenWidth: state.currentWidth,
        screenHeight: state.currentHeight,
      });
      state.generatedCode = code;
      setMessageInfo(t('codeGenerated'));
      message.success(t('codeGenerated'));
    } catch (err) {
      logger.error(err);
      setMessageInfo(`${t('generateFailed')}: ${err}`);
      message.error(`${t('generateFailed')}: ${err}`);
    }
  }, [state.colorInfos, getRect, t, formatMode, state.currentWidth, state.currentHeight]);

  const copyCode = useCallback(async () => {
    if (state.generatedCode) {
      await writeText(state.generatedCode);
      setMessageInfo(t('copiedToClipboard'));
      state.copySuccess = true;
      setTimeout(() => {
        state.copySuccess = false;
      }, 1500);
      message.success(t('copiedToClipboard'));
    }
  }, [state.generatedCode, t]);

  const testCode = useCallback(async () => {
    const checkedColors = state.colorInfos.filter((c) => c.isChecked);
    if (checkedColors.length === 0) {
      state.testResult = t('noColorData');
      message.warning(t('noColorData'));
      return;
    }

    setIsTestLoading(true);
    state.loadingMessage = t('test') + '...';

    const sim = SIM_OPTIONS[simIndex] || diySim;

    try {
      // 如果有框选区域，先验证所有颜色点是否在框选区域内
      if (state.selectRect) {
        const rect = {
          left: state.selectRect.x,
          top: state.selectRect.y,
          right: state.selectRect.x + state.selectRect.w,
          bottom: state.selectRect.y + state.selectRect.h,
        };

        // 检查所有点是否都在框选区域内
        const allPointsInRect = checkedColors.every(
          (c) => c.x >= rect.left && c.x <= rect.right && c.y >= rect.top && c.y <= rect.bottom
        );

        if (!allPointsInRect) {
          state.testResult = t('notFound');
          setMessageInfo(`${t('testFailed')}: 点位不在框选区域内`);
          hideFoundPoint();
          message.error(t('notFound'));
          setIsTestLoading(false);
          state.loadingMessage = '';
          return;
        }

        const result = await invoke<{ x: number; y: number; found: boolean }>('find_multi_color', {
          firstColor: checkedColors[0].color,
          colorInfos: checkedColors.slice(1).map((c) => ({
            x: c.x - checkedColors[0].x,
            y: c.y - checkedColors[0].y,
            color: c.color,
            anchor: c.anchor,
            isChecked: c.isChecked,
          })),
          rect,
          sim,
        });

        if (result.found) {
          state.testResult = `${t('found')}: (${result.x}, ${result.y})`;
          setMessageInfo(`${t('testSuccess')}: ${t('found')} (${result.x}, ${result.y})`);
          showFoundPoint(result.x, result.y);
          message.success(`${t('found')}: (${result.x}, ${result.y})`);
        } else {
          state.testResult = t('notFound');
          setMessageInfo(`${t('testFailed')}: ${t('notFound')}`);
          hideFoundPoint();
          message.error(t('notFound'));
        }
      } else {
        // 没有框选区域，使用全图查找
        const result = await invoke<{ x: number; y: number; found: boolean }>('find_multi_color', {
          firstColor: checkedColors[0].color,
          colorInfos: checkedColors.slice(1).map((c) => ({
            x: c.x - checkedColors[0].x,
            y: c.y - checkedColors[0].y,
            color: c.color,
            anchor: c.anchor,
            isChecked: c.isChecked,
          })),
          rect: null,
          sim,
        });

        if (result.found) {
          state.testResult = `${t('found')}: (${result.x}, ${result.y})`;
          setMessageInfo(`${t('testSuccess')}: ${t('found')} (${result.x}, ${result.y})`);
          showFoundPoint(result.x, result.y);
          message.success(`${t('found')}: (${result.x}, ${result.y})`);
        } else {
          state.testResult = t('notFound');
          setMessageInfo(`${t('testFailed')}: ${t('notFound')}`);
          hideFoundPoint();
          message.error(t('notFound'));
        }
      }
    } catch (err) {
      logger.error(err);
      state.testResult = `${t('error')}: ${err}`;
      message.error(`${t('error')}: ${err}`);
    } finally {
      setIsTestLoading(false);
      state.loadingMessage = '';
    }
  }, [state.colorInfos, state.selectRect, showFoundPoint, hideFoundPoint, setIsTestLoading, t]);

  return {
    showFoundPoint,
    hideFoundPoint,
    generateCode,
    copyCode,
    testCode,
  };
}
