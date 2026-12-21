import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { message } from 'antd';
import logger from '../utils/logger';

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
 * 与 types/index.ts 中的 ConnectedDevice 接口相同，用于本模块内部
 *
 * @property id - 设备唯一标识，格式为 "ip:port"
 * @property ip - 设备 IP 地址
 * @property port - ADB 连接端口，默认 5555
 * @property label - 显示标签
 * @property connected - 是否已连接（绿点/灰点）
 */
interface ConnectedDevice {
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
 * 存储成功连接过的设备信息，用于下次快速连接
 *
 * @property ip - 设备 IP 地址
 * @property port - ADB 连接端口
 *
 * @example
 * const record: ConnectionRecord = {
 *   ip: "192.168.0.24",
 *   port: "5555"
 * };
 */
interface ConnectionRecord {
  /** 设备 IP 地址 */
  ip: string;
  /** ADB 连接端口 */
  port: string;
}

/**
 * useDeviceConnection Hook 的属性接口
 * 定义了设备连接管理所需的所有状态和回调函数
 *
 * @property state - 应用状态对象，包含 IP 输入对话框相关状态
 * @property selectedDeviceId - 当前选中的设备 ID（格式 "ip:port"）
 * @property t - i18n 翻译函数
 * @property setConnectedDevices - 设置已连接设备列表的函数
 * @property setSelectedDeviceId - 设置当前选中设备的函数
 * @property setMessageInfo - 设置消息提示的函数
 * @property setConnectStatus - 设置连接状态的函数
 */
interface UseDeviceConnectionProps {
  /** 应用状态对象 */
  state: {
    /** 是否显示 IP 输入对话框 */
    showIpDialog: boolean;
    /** IP 地址的四个八位组（用于分段输入） */
    ipOctets: string[];
    /** 端口输入值 */
    portInput: string;
  };
  /** 当前选中的设备 ID（格式 "ip:port"） */
  selectedDeviceId: string | null;
  /** i18n 翻译函数 */
  t: (key: string) => string;
  /** 设置已连接设备列表 */
  setConnectedDevices: React.Dispatch<React.SetStateAction<ConnectedDevice[]>>;
  /** 设置当前选中设备 */
  setSelectedDeviceId: (id: string | null) => void;
  /** 设置消息提示 */
  setMessageInfo: (msg: string) => void;
  /** 设置连接状态文本 */
  setConnectStatus: (status: string) => void;
  /** 上次从设置中恢复的设备 ID（用于判断是否需要自动选择） */
  lastSelectedDeviceId: string | null;
}

export function useDeviceConnection({
  state,
  selectedDeviceId,
  t,
  setConnectedDevices,
  setSelectedDeviceId,
  setMessageInfo,
  setConnectStatus,
  lastSelectedDeviceId,
}: UseDeviceConnectionProps) {
  // 实际执行 ADB 连接
  const doConnect = useCallback(
    async (input: string, closeDialog = true) => {
      if (closeDialog) {
        state.showIpDialog = false;
      }

      const parts = input.split(':');
      const ip = parts[0];
      const port = parts[1] || '5555';
      const deviceId = `${ip}:${port}`;

      // 无论连接成功还是失败，都保存本次输入的连接选项
      try {
        await invokeWithTimeout('update_last_connection', { ip, port });
      } catch (err) {
        logger.error('保存连接信息失败:', err);
      }

      const hideLoading = message.loading(t('connecting'));

      try {
        await invokeWithTimeout<string>('adb_connect', { ip, port });

        // 真实探测设备是否在线，不只是检查设备列表
        const isOnline = await invokeWithTimeout<boolean>('adb_probe_device', { deviceId });
        if (!isOnline) {
          message.error(t('notFound'));
          return;
        }

        // 添加到成功连接历史
          try {
            await invokeWithTimeout('add_successful_connection', { ip, port });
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
      }
    },
    [state, t, setConnectedDevices, setSelectedDeviceId]
  );

  // 删除设备（断开连接+删除记录）
  const removeDevice = useCallback(
    async (deviceId: string) => {
      // 解析 ip 和 port
      const parts = deviceId.split(':');
      const ip = parts[0];
      const port = parts[1] || '5555';

      // 断开 ADB 连接
      try {
        await invoke('disconnect_aj');
      } catch (err) {
        logger.error('断开连接失败:', err);
      }

      // 删除连接记录
      try {
        await invoke('remove_successful_connection', { ip, port });
      } catch (err) {
        logger.error('删除连接记录失败:', err);
      }

      // 更新本地状态
      setConnectedDevices((prev: ConnectedDevice[]) =>
        prev.filter((d: ConnectedDevice) => d.id !== deviceId)
      );
      if (selectedDeviceId === deviceId) {
        setSelectedDeviceId(null);
      }
    },
    [selectedDeviceId, setConnectedDevices, setSelectedDeviceId]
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

      // 尝试加载上次保存的 IP 和端口
      const [savedIp, savedPort] =
        await invokeWithTimeout<[string | null, string | null]>('get_last_connection');

      if (savedIp) {
        const octets = savedIp.split('.');
        if (octets.length === 4) {
          state.ipOctets = octets;
        }
      } else {
        const ips = await invokeWithTimeout<string[]>('get_local_ips');
        if (ips && ips.length > 0) {
          const localIp = ips[0];
          const octets = localIp.split('.');
          if (octets.length === 4) {
            state.ipOctets = octets;
          }
        }
      }

      state.portInput = savedPort || '5555';

      setMessageInfo('ADB 已就绪，请输入设备 IP:端口');
      state.showIpDialog = true;
    } catch (err) {
      logger.error(err);
      setConnectStatus('连接失败');
      setMessageInfo(`连接失败: ${err}`);
    }
  }, [state, setMessageInfo, setConnectStatus]);

  // 处理对话框确认
  const handleIpConfirm = useCallback(() => {
    const ip = state.ipOctets.join('.');
    const fullInput = `${ip}:${state.portInput}`;
    doConnect(fullInput);
  }, [state.ipOctets, state.portInput, doConnect]);

  // 处理对话框取消
  const handleIpCancel = useCallback(() => {
    state.showIpDialog = false;
    setMessageInfo('已取消连接');
  }, [state, setMessageInfo]);

  // 重置连接
  const resetConnection = useCallback(async () => {
    try {
      await invokeWithTimeout('disconnect_aj');
      setConnectStatus(t('notconnected'));
      setMessageInfo(t('disconnected'));
      message.info(t('disconnected'));
    } catch (err) {
      logger.error(err);
    }
  }, [t, setConnectStatus, setMessageInfo]);

  // 刷新设备状态（检测哪些设备在线，并加载历史设备）
  const refreshDeviceStatus = useCallback(async (): Promise<void> => {
    try {
      const available = await invokeWithTimeout<boolean>('adb_is_available').catch((err) => {
        logger.error('[refreshDeviceStatus] adb_is_available error:', err);
        throw err;
      });
      if (!available) {
        return;
      }

      // 获取当前 ADB 设备列表
      const devices = await invokeWithTimeout<{ index: number; id: string }[]>('adb_get_devices');

      // 获取历史连接记录
      let recentConnections: ConnectionRecord[] = [];
      try {
        recentConnections = await invokeWithTimeout<ConnectionRecord[]>(
          'get_successful_connections'
        );
      } catch (err) {
        logger.error('获取连接历史失败:', err);
      }

      // 更新已连接设备列表
      setConnectedDevices((prev: ConnectedDevice[]) => {
        const updated = prev.map((d: ConnectedDevice) => {
          const isActuallyconnected = devices.some((dev) => dev.id === d.id);
          // 直接使用 ADB 返回的真实连接状态
          return {
            ...d,
            connected: isActuallyconnected,
          };
        });

        // 添加新连接成功的设备（从历史记录中找到的）
        for (const record of recentConnections) {
          const id = `${record.ip}:${record.port}`;
          if (!updated.some((d) => d.id === id) && devices.some((dev) => dev.id === id)) {
            updated.push({
              id,
              ip: record.ip,
              port: record.port,
              label: id,
              connected: true,
            });
          }
        }

        return updated;
      });
    } catch (err) {
      logger.error('刷新设备状态失败:', err);
    }
  }, [setConnectedDevices]);

  // 确保历史连接记录已加载（页面加载时调用）
  const ensureRecentConnectionsLoaded = useCallback(async (): Promise<void> => {
    try {
      // 1. 获取历史连接记录
      const recentConnections = await invokeWithTimeout<ConnectionRecord[]>(
        'get_successful_connections'
      );

      // 2. 立即构建设备列表（所有设备默认 connected: false）
      // 这样下拉列表可以立即显示，不需要等待检测完成
      const devices: ConnectedDevice[] = recentConnections.map((r) => {
        const id = `${r.ip}:${r.port}`;
        return {
          id,
          ip: r.ip,
          port: r.port,
          label: id,
          connected: false, // 默认未连接，检测后更新
        };
      });

      // 3. 立即更新设备列表（让下拉列表立即可用）
      setConnectedDevices(devices);

      // 4. 设备选择逻辑
      const deviceIds = new Set(devices.map((d) => d.id));
      if (lastSelectedDeviceId && deviceIds.has(lastSelectedDeviceId)) {
        setSelectedDeviceId(lastSelectedDeviceId);
      } else if (!selectedDeviceId && !lastSelectedDeviceId && recentConnections.length > 0) {
        const lastConnection = recentConnections[recentConnections.length - 1];
        const deviceId = `${lastConnection.ip}:${lastConnection.port}`;
        setSelectedDeviceId(deviceId);
      }

      // 5. 后台检测连接状态（不阻塞下拉列表显示）
      try {
        const connectedIds = await invokeWithTimeout<string[]>('adb_connect_batch', {
          connections: recentConnections,
        });

        // 检测完成后更新设备的连接状态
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
  }, [selectedDeviceId, lastSelectedDeviceId, setSelectedDeviceId, setConnectedDevices]);

  return {
    doConnect,
    removeDevice,
    linkDevice,
    handleIpConfirm,
    handleIpCancel,
    resetConnection,
    refreshDeviceStatus,
    ensureRecentConnectionsLoaded,
  };
}
