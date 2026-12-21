import React, { createContext, useContext, useState, useCallback, useEffect } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { message } from 'antd';
import { useTranslation } from 'react-i18next';
import logger from '../utils/logger';
import { useSettingsContext } from './SettingsContext';

// 超时时间 5 秒
const INVOKE_TIMEOUT = 5000;

/**
 * 带超时的 invoke 调用
 */
async function invokeWithTimeout<T>(cmd: string, args?: Record<string, unknown>): Promise<T> {
  return Promise.race([
    invoke<T>(cmd, args),
    new Promise<never>((_, reject) =>
      setTimeout(
        () => reject(new Error(`${cmd} 调用超时 (${INVOKE_TIMEOUT / 1000}秒)`)),
        INVOKE_TIMEOUT
      )
    ),
  ]);
}

/**
 * 已连接的 ADB 设备信息
 */
export interface ConnectedDevice {
  /** 设备唯一标识 */
  id: string;
  /** 设备 IP 地址 */
  ip: string;
  /** ADB 连接端口 */
  port: string;
  /** 显示标签 */
  label: string;
  /** 是否已连接 */
  connected: boolean;
}

/**
 * 连接记录（历史记录）
 */
interface ConnectionRecord {
  /** 设备 IP 地址 */
  ip: string;
  /** ADB 连接端口 */
  port: string;
}

interface IpDialogContextValue {
  showIpDialog: boolean;
  confirmLoading: boolean;
  ipOctets: string[];
  portInput: string;
  setIpOctets: (octets: string[]) => void;
  setPortInput: (port: string) => void;
  handleIpConfirm: (ipOctets: string[], portInput: string) => void;
  handleIpCancel: () => void;
}

interface DeviceContextValue {
  // 状态
  connectedDevices: ConnectedDevice[];
  selectedDeviceId: string | null;
  connectStatus: string;
  messageInfo: string;
  isImporting: boolean;
  // IP 对话框
  ipDialog: IpDialogContextValue;
  // 操作
  doConnect: (input: string, closeDialog?: boolean) => Promise<void>;
  removeDevice: (deviceId: string) => void;
  linkDevice: () => Promise<void>;
  ensureRecentConnectionsLoaded: () => Promise<void>;
  setSelectedDeviceId: (id: string | null) => void;
  setMessageInfo: (msg: string) => void;
  setConnectStatus: (status: string) => void;
  setIsImporting: (importing: boolean) => void;
}

const DeviceContext = createContext<DeviceContextValue | null>(null);

export const DeviceProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const { t } = useTranslation();
  const { settings, updateSetting, saveSettings } = useSettingsContext();

  // 设备列表状态
  const [connectedDevices, setConnectedDevices] = useState<ConnectedDevice[]>([]);
  const [selectedDeviceId, setSelectedDeviceIdState] = useState<string | null>(null);
  const [connectStatus, setConnectStatus] = useState('未连接');
  const [messageInfo, setMessageInfo] = useState('');
  const [isImporting, setIsImporting] = useState(false);

  // IP 输入对话框状态（临时存放，用于在 linkDevice 和 doConnect 之间传递）
  const [ipDialogState, setIpDialogState] = useState({
    showIpDialog: false,
    confirmLoading: false,
    ipOctets: ['', '', '', ''] as string[],
    portInput: '5555',
  });

  // 设置选中的设备 ID 并保存到设置
  const setSelectedDeviceId = useCallback(
    (id: string | null) => {
      setSelectedDeviceIdState(id);
      if (id) {
        updateSetting('last_selected_device_id', id);
      }
    },
    [updateSetting]
  );

  // 实际执行 ADB 连接
  const doConnect = useCallback(
    async (input: string, closeDialog = true) => {
      // 对话框的关闭和 loading 清除由调用方控制

      const parts = input.split(':');
      const ip = parts[0];
      const port = parts[1] || '5555';
      const deviceId = `${ip}:${port}`;

      // 保存本次输入的连接选项（无论成功还是失败都应该保存）
      logger.info('准备保存连接信息: ip=%s, port=%s', ip, port);
      try {
        await invokeWithTimeout('update_last_connection', { ip, port });
        logger.info('update_last_connection 调用成功');
        // 立即保存到前端设置（使用展开操作符合并全部字段，避免漏掉新增字段）
        await saveSettings({
          ...settings,
          last_ip: ip,
          last_port: port,
          last_selected_device_id: deviceId,
        });
        logger.info('前端设置已保存: last_ip=%s, last_port=%s', ip, port);
      } catch (err) {
        logger.error('update_last_connection 调用失败:', err);
      }

      const hideLoading = message.loading(t('connecting'));

      try {
        await invokeWithTimeout<string>('adb_connect', { ip, port });

        // 真实探测设备是否在线，不只是检查设备列表
        const isOnline = await invokeWithTimeout<boolean>('adb_probe_device', { deviceId });
        if (!isOnline) {
          // 设备不在线，不需要抛异常，直接提示并返回
          hideLoading();
          message.warning(t('deviceOffline'));
          return;
        }

        // 添加到成功连接历史
        try {
          logger.info('准备调用 add_successful_connection:', { ip, port });
          await invokeWithTimeout('add_successful_connection', { ip, port });
          logger.info('add_successful_connection 返回成功');
          // 同步更新前端 successful_connections 并立即持久化，避免 debounced save 覆盖
          const currentConnections = settings.successful_connections || [];
          logger.info('当前 settings.successful_connections:', { currentConnections });
          const newConnections = [
            ...currentConnections.filter((c) => !(c.ip === ip && c.port === port)),
            { ip, port },
          ];
          logger.info('准备保存 settings.successful_connections:', { newConnections });
          // 使用展开操作符合并全部字段，避免漏掉新增字段
          await saveSettings({
            ...settings,
            last_ip: ip,
            last_port: port,
            last_selected_device_id: deviceId,
            successful_connections: newConnections,
          });
          logger.info('saveSettings 完成');
        } catch (err) {
          logger.error('保存成功连接历史失败:', err);
        }

        const newDevice: ConnectedDevice = {
          id: deviceId,
          ip,
          port,
          label: deviceId,
          connected: true,
        };

        setConnectedDevices((prev: ConnectedDevice[]) => {
          const existing = prev.find((d: ConnectedDevice) => d.id === deviceId);
          if (existing) {
            return prev.map((d: ConnectedDevice) =>
              d.id === deviceId ? { ...d, connected: true } : d
            );
          }
          return [...prev, newDevice];
        });

        setSelectedDeviceId(deviceId);
        hideLoading();
        message.success(t('connected'));
      } catch (err) {
        logger.error(err);
        hideLoading();
        message.error(`${t('error')}: ${err}`);
      } finally {
        // 无论成功失败，都要关闭对话框并清除 loading
        if (!closeDialog) {
          setIpDialogState((prev) => ({ ...prev, showIpDialog: false, confirmLoading: false }));
        }
      }
    },
    [t, settings, saveSettings, setSelectedDeviceId]
  );

  // 删除设备
  const removeDevice = useCallback(
    async (deviceId: string) => {
      // 解析 ip 和 port
      const parts = deviceId.split(':');
      const ip = parts[0];
      const port = parts[1] || '5555';

      // 调用 Rust 后端删除连接记录（持久化删除）
      try {
        await invokeWithTimeout('remove_successful_connection', { ip, port });
      } catch (err) {
        logger.error('删除连接记录失败:', err);
      }

      // 更新前端 successful_connections 状态（避免下次加载时重新出现）
      const newConnections = settings.successful_connections.filter(
        (c: { ip: string; port: string }) => !(c.ip === ip && c.port === port)
      );
      await saveSettings({
        ...settings,
        successful_connections: newConnections,
      });

      // 更新前端已连接设备列表
      setConnectedDevices((prev: ConnectedDevice[]) =>
        prev.filter((d: ConnectedDevice) => d.id !== deviceId)
      );
      if (selectedDeviceId === deviceId) {
        setSelectedDeviceId(null);
      }
    },
    [selectedDeviceId, settings, saveSettings, setConnectedDevices, setSelectedDeviceId]
  );

  // 显示 IP 输入对话框
  const linkDevice = useCallback(async () => {
    setMessageInfo('正在检查 ADB...');
    setConnectStatus('检查中...');

    try {
      const available = await invokeWithTimeout<boolean>('adb_is_available');
      if (!available) {
        setConnectStatus('连接失败');
        setMessageInfo('ADB 不可用，请确保已安装 ADB 并配置环境变量');
        return;
      }

      // 从设置中读取上次保存的 IP 和端口
      const savedIp = settings.last_ip;
      const savedPort = settings.last_port;

      const ipOctets = savedIp ? savedIp.split('.').filter((_, i) => i < 4) : ['', '', '', ''];
      const portInput = savedPort || '5555';

      setMessageInfo('ADB 已就绪，请输入设备 IP:端口');
      setIpDialogState({
        showIpDialog: true,
        confirmLoading: false,
        ipOctets,
        portInput,
      });
    } catch (err) {
      logger.error(err);
      setConnectStatus('连接失败');
      setMessageInfo(`连接失败: ${err}`);
    }
  }, [settings, setMessageInfo, setConnectStatus]);

  // 处理对话框确认 - 直接使用对话框传递的当前值，避免状态延迟问题
  const handleIpConfirm = useCallback(
    (ipOctets: string[], portInput: string) => {
      // 立即显示 loading 状态，不要关闭对话框
      setIpDialogState((prev) => ({ ...prev, confirmLoading: true }));
      const ip = ipOctets.join('.');
      const fullInput = `${ip}:${portInput}`;
      // 传入 closeDialog=false，让 doConnect 完成后自己关闭
      doConnect(fullInput, false);
    },
    [doConnect]
  );

  // 处理对话框取消
  const handleIpCancel = useCallback(() => {
    setIpDialogState((prev) => ({ ...prev, showIpDialog: false, confirmLoading: false }));
    setMessageInfo('已取消连接');
  }, [setMessageInfo]);

  // 重置连接（预留将来使用）
  // eslint-disable-next-line @typescript-eslint/no-unused-vars
  const _resetConnection = useCallback(async () => {
    try {
      await invokeWithTimeout('disconnect_aj');
      setConnectStatus(t('notconnected'));
      setMessageInfo(t('disconnected'));
      message.info(t('disconnected'));
    } catch (err) {
      logger.error(err);
    }
  }, [t, setConnectStatus, setMessageInfo]);

  // 确保历史连接记录已加载（页面加载时调用）
  const ensureRecentConnectionsLoaded = useCallback(async (): Promise<void> => {
    try {
      // 1. 获取历史连接记录
      const recentConnections = await invokeWithTimeout<ConnectionRecord[]>(
        'get_successful_connections'
      );

      // 2. 立即构建设备列表（所有设备默认 connected: false）
      const devices: ConnectedDevice[] = recentConnections.map((r) => {
        const id = `${r.ip}:${r.port}`;
        return {
          id,
          ip: r.ip,
          port: r.port,
          label: id,
          connected: false,
        };
      });

      // 3. 立即更新设备列表
      setConnectedDevices(devices);

      // 4. 设备选择逻辑
      const lastSelectedDeviceId = settings.last_selected_device_id;
      const deviceIds = new Set(devices.map((d) => d.id));
      if (lastSelectedDeviceId && deviceIds.has(lastSelectedDeviceId)) {
        setSelectedDeviceId(lastSelectedDeviceId);
      } else if (!selectedDeviceId && !lastSelectedDeviceId && recentConnections.length > 0) {
        const lastConnection = recentConnections[recentConnections.length - 1];
        const deviceId = `${lastConnection.ip}:${lastConnection.port}`;
        setSelectedDeviceId(deviceId);
      }

      // 5. 后台检测连接状态
      try {
        const connectedIds = await invokeWithTimeout<string[]>('adb_connect_batch', {
          connections: recentConnections,
        });

        const connectedSet = new Set(connectedIds);
        setConnectedDevices((prev) =>
          prev.map((d) => ({
            ...d,
            connected: connectedSet.has(d.id),
          }))
        );
      } catch (err) {
        logger.error('批量连接探测失败（不影响使用）:', err);
      }
    } catch (err) {
      logger.error('获取连接历史失败:', err);
    }
  }, [settings.last_selected_device_id, selectedDeviceId, setSelectedDeviceId]);

  // 初始化加载
  useEffect(() => {
    ensureRecentConnectionsLoaded();
  }, []);

  const ipDialogContext: IpDialogContextValue = {
    showIpDialog: ipDialogState.showIpDialog,
    confirmLoading: ipDialogState.confirmLoading,
    ipOctets: ipDialogState.ipOctets,
    portInput: ipDialogState.portInput,
    setIpOctets: (octets: string[]) => setIpDialogState((prev) => ({ ...prev, ipOctets: octets })),
    setPortInput: (port: string) => setIpDialogState((prev) => ({ ...prev, portInput: port })),
    handleIpConfirm,
    handleIpCancel,
  };

  const value: DeviceContextValue = {
    connectedDevices,
    selectedDeviceId,
    connectStatus,
    messageInfo,
    isImporting,
    ipDialog: ipDialogContext,
    doConnect,
    removeDevice,
    linkDevice,
    ensureRecentConnectionsLoaded,
    setSelectedDeviceId,
    setMessageInfo,
    setConnectStatus,
    setIsImporting,
  };

  return <DeviceContext.Provider value={value}>{children}</DeviceContext.Provider>;
};

// Hook to use device context
export const useDevices = (): DeviceContextValue => {
  const context = useContext(DeviceContext);
  if (!context) {
    throw new Error('useDevices must be used within a DeviceProvider');
  }
  return context;
};
