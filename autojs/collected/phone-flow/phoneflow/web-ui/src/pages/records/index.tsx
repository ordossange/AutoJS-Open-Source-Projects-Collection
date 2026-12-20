import React, { useCallback, useEffect, useState } from 'react';
import { Button, Card, Descriptions, Drawer, message, Space, Table, Tag, Typography } from 'antd';
import { abortTask, getTask, listTasks, retryTask } from '@/services/api';
import TaskBoard from '@/components/TaskBoard';
import type { API } from '@/services/types';

const STATUS_TAG: Record<string, { color: string; text: string }> = {
  pending: { color: 'default', text: '排队中' },
  running: { color: 'processing', text: '执行中' },
  done: { color: 'success', text: '完成' },
  failed: { color: 'error', text: '失败' },
  aborted: { color: 'warning', text: '已中止' },
  analyzing: { color: 'default', text: '分析中' },
};

/** 操作记录页（读）：任务列表 + 详情抽屉回看 */
export default function RecordsPage() {
  const [tasks, setTasks] = useState<API.TaskItem[]>([]);
  const [loading, setLoading] = useState(false);
  const [detail, setDetail] = useState<API.TaskState | null>(null);
  const [drawerOpen, setDrawerOpen] = useState(false);

  const load = useCallback(async (mode = '', status = '') => {
    setLoading(true);
    try {
      const r = await listTasks({ mode, status });
      setTasks(r.tasks);
    } catch (e: any) {
      // 拦截器已统一弹窗
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    load();
  }, [load]);

  const openDetail = async (taskId: number) => {
    try {
      const r = await getTask(taskId);
      setDetail(r);
      setDrawerOpen(true);
    } catch (e: any) {
      // 拦截器已统一弹窗
    }
  };

  const handleRetry = async (taskId: number) => {
    try {
      const r = await retryTask(taskId);
      message.success(`已重新提交 (id=${r.task_id})`);
      load();
    } catch (e: any) {
      // 拦截器已统一弹窗
    }
  };

  const columns = [
    { title: 'ID', dataIndex: 'task_id', width: 60 },
    { title: '模式', dataIndex: 'mode', width: 80, render: (v: string) => <Tag color={v === 'execute' ? 'blue' : 'purple'}>{v}</Tag> },
    { title: '目标', dataIndex: 'goal', ellipsis: true },
    { title: 'App', dataIndex: 'app_id', width: 120, ellipsis: true },
    { title: '设备', dataIndex: 'device_id', width: 90 },
    {
      title: '状态',
      dataIndex: 'status',
      width: 90,
      render: (v: string) => {
        const s = STATUS_TAG[v] || { color: 'default', text: v };
        return <Tag color={s.color}>{s.text}</Tag>;
      },
    },
    { title: '创建时间', dataIndex: 'created_at', width: 160, render: (v: string) => (v ? v.slice(0, 19) : '-') },
    {
      title: '操作',
      width: 140,
      render: (_: any, row: API.TaskItem) => (
        <Space>
          <Button size="small" type="link" onClick={() => openDetail(row.task_id)}>
            详情
          </Button>
          <Button size="small" type="link" onClick={() => handleRetry(row.task_id)}>
            重试
          </Button>
        </Space>
      ),
    },
  ];

  return (
    <Card size="small" title="操作记录">
      <Table
        rowKey="task_id"
        size="small"
        loading={loading}
        dataSource={tasks}
        columns={columns}
        pagination={{ pageSize: 20, showSizeChanger: false }}
      />
      <Drawer
        title={`任务 #${detail?.task_id || ''} 详情`}
        width={520}
        open={drawerOpen}
        onClose={() => setDrawerOpen(false)}
      >
        {detail ? <TaskBoard task={detail} /> : <Typography.Text type="secondary">加载中...</Typography.Text>}
      </Drawer>
    </Card>
  );
}
