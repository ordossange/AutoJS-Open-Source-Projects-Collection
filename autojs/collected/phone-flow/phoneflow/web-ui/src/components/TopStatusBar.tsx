import React, { useEffect, useState } from 'react';
import { Button, Select, Space, Tag, Tooltip } from 'antd';
import { LockOutlined, UnlockOutlined } from '@ant-design/icons';
import { getApps, getDevices } from '@/services/api';
import type { API } from '@/services/types';
import type { LockState } from '@/hooks/useDeviceLock';

interface Props {
  deviceId?: string;
  appId?: string;
  lockState?: LockState;
  onDeviceChange?: (deviceId: string) => void;
  onAppChange?: (appId: string) => void;
  onRelease?: () => void;
  onRetryLock?: () => void;
}

/** 顶部状态栏（header 注入）：设备/App/锁状态
 * execute 页传真实数据；execute-test 参考页不传 props 时展示写死示例 */
export default function TopStatusBar({
  deviceId = 'test0',
  appId = '高德地图',
  lockState = 'locked',
  onDeviceChange,
  onAppChange,
  onRelease,
  onRetryLock,
}: Props) {
  const [devices, setDevices] = useState<API.Device[]>([]);
  const [apps, setApps] = useState<API.App[]>([]);

  useEffect(() => {
    getDevices()
      .then(setDevices)
      .catch(() => {});
    getApps()
      .then((d) => setApps(d.apps))
      .catch(() => {});
  }, []);

  const lockTag =
    lockState === 'locked' ? (
      <Tag color="green" icon={<LockOutlined />}>
        已锁定
      </Tag>
    ) : lockState === 'busy' ? (
      <Tag color="red" icon={<LockOutlined />}>
        占用
      </Tag>
    ) : lockState === 'creating' || lockState === 'locking' ? (
      <Tag>获取锁中...</Tag>
    ) : lockState === 'error' ? (
      <Tag color="error">锁错误</Tag>
    ) : (
      <Tag icon={<UnlockOutlined />}>未锁定</Tag>
    );

  return (
    <div style={{ display: 'flex', alignItems: 'center', gap: 16, flexWrap: 'nowrap', marginRight: 16 }}>
      {/* 设备选择 */}
      <Space size={4}>
        <span style={{ color: '#8c8c8c', fontSize: 13 }}>设备</span>
        <Select
          value={deviceId}
          size="small"
          style={{ width: 120 }}
          onChange={onDeviceChange}
          options={devices.map((d) => ({
            value: d.device_id,
            label: `${d.online ? '🟢' : '🔴'} ${d.device_id}`,
          }))}
        />
      </Space>

      {/* 设备锁状态 */}
      <Space size={4}>
        <span style={{ color: '#8c8c8c', fontSize: 13 }}>锁</span>
        <Tooltip title={lockState === 'busy' ? '设备被其他会话占用' : lockState === 'locked' ? '已锁定，可执行任务' : ''}>
          {lockTag}
        </Tooltip>
        {lockState === 'busy' ? (
          <Button size="small" type="link" style={{ padding: 0 }} onClick={onRetryLock}>
            重试
          </Button>
        ) : (
          <Button size="small" type="link" style={{ padding: 0 }} disabled={lockState !== 'locked'} onClick={onRelease}>
            释放锁
          </Button>
        )}
      </Space>

      {/* App 选择 */}
      <Space size={4}>
        <span style={{ color: '#8c8c8c', fontSize: 13 }}>App</span>
        <Select
          value={appId}
          size="small"
          style={{ width: 140 }}
          onChange={onAppChange}
          showSearch
          options={apps.map((a) => ({ value: a.app_id, label: a.l1_name }))}
        />
      </Space>
    </div>
  );
}
