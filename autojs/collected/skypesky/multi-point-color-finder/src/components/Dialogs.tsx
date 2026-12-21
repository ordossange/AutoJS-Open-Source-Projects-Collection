import React from 'react';
import { WelcomeGuide } from './WelcomeGuide';
import { Settings } from './Settings';
import { IpInputDialog } from './IpInputDialog';
import { useDevices } from '../contexts/DeviceContext';
import { useSettingsContext } from '../contexts/SettingsContext';
import { useImageContext } from '../contexts/ImageContext';

/**
 * Dialogs 组件的属性接口
 * 统一管理所有对话框（欢迎向导、设置、IP输入）
 */
interface DialogsProps {
  /** 关闭欢迎向导 */
  onWelcomeClose: () => void;
  /** 不再显示欢迎向导（记住用户选择） */
  onWelcomeDontShowAgain: () => void;
  /** 关闭设置对话框 */
  onSettingsClose: () => void;
}

const Dialogs: React.FC<DialogsProps> = ({
  onWelcomeClose,
  onWelcomeDontShowAgain,
  onSettingsClose,
}) => {
  // 使用 ImageContext 获取对话框显示状态
  const { showWelcome, showWelcomeManually, showSettings } = useImageContext();

  // 使用 DeviceContext 获取 IP 对话框相关状态
  const { ipDialog } = useDevices();
  // 使用 SettingsContext 获取设置相关状态和操作
  const { settings, updateSetting, updateShortcut, loadSettings } = useSettingsContext();

  const handleIpChange = (index: number, value: string) => {
    const newOctets = [...ipDialog.ipOctets];
    newOctets[index] = value;
    ipDialog.setIpOctets(newOctets);
  };

  return (
    <>
      {/* 欢迎引导 */}
      {(showWelcome || showWelcomeManually) && (
        <WelcomeGuide
          onClose={onWelcomeClose}
          onDontShowAgain={onWelcomeDontShowAgain}
          showDontShowAgain={showWelcome}
        />
      )}

      {/* 设置界面 */}
      {showSettings && (
        <Settings
          settings={settings}
          onUpdateSetting={updateSetting}
          onUpdateShortcut={updateShortcut}
          onClose={onSettingsClose}
          onLoadSettings={loadSettings}
        />
      )}

      {/* IP 输入对话框 - 使用 DeviceContext 中的状态 */}
      <IpInputDialog
        open={ipDialog.showIpDialog}
        confirmLoading={ipDialog.confirmLoading}
        ipOctets={ipDialog.ipOctets}
        portInput={ipDialog.portInput}
        onIpChange={handleIpChange}
        onPortChange={ipDialog.setPortInput}
        onConfirm={ipDialog.handleIpConfirm}
        onCancel={ipDialog.handleIpCancel}
      />
    </>
  );
};

export default Dialogs;
