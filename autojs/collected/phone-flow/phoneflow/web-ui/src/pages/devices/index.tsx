import React, { useEffect, useState } from 'react';
import { Button, Card, message, Popconfirm, Space, Table, Tag, Tooltip } from 'antd';
import { forceUnlockDevice, getDevices } from '@/services/api';
import type { API } from '@/services/types';

/** 设备列表页（读）：设备状态总览 + 锁状态 + 强制释放锁（管理级） */
export default function DevicesPage() {
  const [devices, setDevices] = useState<API.Device[]>([]);
  const [loading, setLoading] = useState(false);
  const [releasing, setReleasing] = useState('');

  const load = async () => {
    setLoading(true);
    try {
      const d = await getDevices();
      setDevices(d);
    } catch (e: any) {
      // 拦截器已统一弹窗
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    load();
  }, []);

  const handleForceUnlock = async (deviceId: string) => {
    setReleasing(deviceId);
    try {
      const r = await forceUnlockDevice(deviceId);
      message.success(`已释放设备 ${deviceId} 的锁${r.released ? ` (${r.released}个)` : ''}`);
      load();
    } catch (e: any) {
      // 拦截器已统一弹窗
    } finally {
      setReleasing('');
    }
  };

  const columns = [
    { title: '设备', dataIndex: 'name', render: (v: string) => <b>{v}</b> },
    { title: 'device_id', dataIndex: 'device_id', width: 140 },
    {
      title: '状态',
      dataIndex: 'online',
      width: 90,
      render: (v: boolean, row: API.Device) => <Tag color={v ? 'green' : 'red'}>{v ? '在线' : '离线'}</Tag>,
    },
    { title: 'state', dataIndex: 'state', width: 100 },
    {
      title: '锁',
      key: 'lock',
      width: 260,
      render: (_: any, row: API.Device) => {
        const l = row.lock;
        if (!l || !l.locked) return <Tag>无锁</Tag>;
        return (
          <Tooltip title={`gate=${l.gate_id || '-'} 到期=${l.expires_at || '-'}`}>
            <Tag color="red">🔒 {l.owner_id || '未知'}</Tag>
          </Tooltip>
        );
      },
    },
    {
      title: '操作',
      key: 'action',
      width: 110,
      render: (_: any, row: API.Device) =>
        row.lock && row.lock.locked ? (
          <Popconfirm
            title="强制释放设备锁？"
            description={`释放 ${row.device_id} 当前锁（owner=${row.lock.owner_id || '-'}）。释放后原占用会话的操作将中止。`}
            onConfirm={() => handleForceUnlock(row.device_id)}
            okText="释放"
            okButtonProps={{ danger: true }}
            cancelText="取消"
          >
            <Button size="small" danger loading={releasing === row.device_id}>
              释放锁
            </Button>
          </Popconfirm>
        ) : (
          <Button size="small" disabled>
            释放锁
          </Button>
        ),
    },
  ];

  return (
    <Card
      size="small"
      title="设备列表"
      extra={<Button size="small" onClick={load}>刷新</Button>}
    >
      <Table rowKey="device_id" size="small" loading={loading} dataSource={devices} columns={columns} pagination={false} />
    </Card>
  );
}
