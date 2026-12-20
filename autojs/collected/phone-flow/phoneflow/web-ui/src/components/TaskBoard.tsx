import React, { useEffect, useMemo, useRef, useState } from 'react';
import { Button, Card, Descriptions, Empty, Steps, Tag, Timeline, message } from 'antd';
import { abortTask } from '@/services/api';
import type { API } from '@/services/types';

const STATUS_MAP: Record<string, { color: string; text: string }> = {
  pending: { color: 'default', text: '排队中' },
  running: { color: 'processing', text: '执行中' },
  done: { color: 'success', text: '完成' },
  failed: { color: 'error', text: '失败' },
  aborted: { color: 'warning', text: '已中止' },
  unplanable: { color: 'warning', text: '不可达成' },
};

const MILESTONE_STATUS: Record<string, 'wait' | 'process' | 'finish' | 'error'> = {
  planned: 'wait',
  running: 'process',
  completed: 'finish',
  failed: 'error',
};

interface Props {
  task: API.TaskState | null;
  onEvent?: (env: API.WsEnvelope) => void;
  onRetry?: (taskId: number) => void;
}

/** 结构化进度看板：任务卡 + 里程碑 Steps + 事件流 + 结果卡 */
export default function TaskBoard({ task, onEvent, onRetry }: Props) {
  const [busy, setBusy] = useState(false);
  const eventsRef = useRef<HTMLDivElement>(null);

  // 事件流滚动到底部
  useEffect(() => {
    if (eventsRef.current) {
      eventsRef.current.scrollTop = eventsRef.current.scrollHeight;
    }
  }, [task?.events.length]);

  const running = task && (task.status === 'running' || task.status === 'pending');
  const st = task ? STATUS_MAP[task.status] || { color: 'default', text: task.status } : null;

  const handleAbort = async () => {
    if (!task) return;
    setBusy(true);
    try {
      const r = await abortTask(task.task_id);
      if (r.ok) message.success('已发送中止指令');
      else message.error(r.error || '中止失败');
    } catch (e: any) {
      message.error(String(e?.message || e));
    } finally {
      setBusy(false);
    }
  };

  const milestones = useMemo(() => {
    if (!task || !task.milestones || task.milestones.length === 0) {
      return [
        { step_index: 1, description: '等待任务执行', status: 'planned' },
      ];
    }
    return task.milestones;
  }, [task]);

  return (
    <div style={{ display: 'flex', flexDirection: 'column', gap: 12 }}>
      {/* 任务卡 */}
      {task ? (
        <Card size="small" title="任务" styles={{ body: { padding: 12 } }}>
          <Descriptions size="small" column={2}>
            <Descriptions.Item label="状态">
              <Tag color={st?.color}>{st?.text}</Tag>
            </Descriptions.Item>
            <Descriptions.Item label="目标">{task.params?.goal || '-'}</Descriptions.Item>
            <Descriptions.Item label="App">{task.params?.app_id || '-'}</Descriptions.Item>
            <Descriptions.Item label="设备">{task.params?.device_id || '-'}</Descriptions.Item>
            <Descriptions.Item label="开始时间">
              {task.created_at ? task.created_at.slice(0, 19) : '-'}
            </Descriptions.Item>
            <Descriptions.Item label="结束时间">
              {task.finished_at ? task.finished_at.slice(0, 19) : '-'}
            </Descriptions.Item>
          </Descriptions>
          {running && (
            <div style={{ marginTop: 8 }}>
              <Button size="small" danger loading={busy} onClick={handleAbort}>
                中止
              </Button>
              {task.status === 'failed' && onRetry && (
                <Button size="small" style={{ marginLeft: 8 }} onClick={() => onRetry(task.task_id)}>
                  重试
                </Button>
              )}
            </div>
          )}
          {task.status === 'failed' && task.error && (
            <Tag color="error" style={{ marginTop: 8, whiteSpace: 'normal', height: 'auto' }}>
              失败原因: {task.error}
            </Tag>
          )}
        </Card>
      ) : (
        <Card size="small">
          <Empty image={Empty.PRESENTED_IMAGE_SIMPLE} description="暂无任务，提交后显示进度" />
        </Card>
      )}

      {/* 里程碑 */}
      <Card size="small" title="执行进度" styles={{ body: { padding: 16 } }}>
        <Steps
          direction="vertical"
          size="small"
          current={milestones.findIndex((m) => m.status === 'running')}
          items={milestones.map((m) => ({
            title: m.description || `步骤 ${m.step_index}`,
            status: MILESTONE_STATUS[m.status] || 'wait',
          }))}
        />
      </Card>

      {/* 事件流 */}
      {task && task.events && task.events.length > 0 && (
        <Card size="small" title="详细进度" styles={{ body: { padding: 12, maxHeight: 220, overflow: 'auto' } }}>
          <div ref={eventsRef}>
            <Timeline
              items={task.events
                .slice()
                .reverse()
                .map((e) => ({
                  color: e.event.includes('failed') ? 'red' : e.event.includes('done') ? 'green' : 'blue',
                  children: (
                    <div style={{ fontSize: 12 }}>
                      <span style={{ color: '#8c8c8c' }}>{e.ts ? e.ts.slice(11, 19) : ''}</span>{' '}
                      <b>{e.event}</b> {JSON.stringify(e.data || {})}
                    </div>
                  ),
                }))}
            />
          </div>
        </Card>
      )}

      {/* 结果卡 */}
      {task && task.report && (task.status === 'done' || task.status === 'failed') && (
        <Card size="small" title="结果">
          <Descriptions size="small" column={2}>
            <Descriptions.Item label="达成">{task.report.ok ? '✅ 是' : '❌ 否'}</Descriptions.Item>
            {task.report.final_page && (
              <Descriptions.Item label="终态页">{task.report.final_page}</Descriptions.Item>
            )}
            {task.report.completed !== undefined && (
              <Descriptions.Item label="完成里程碑">{task.report.completed}</Descriptions.Item>
            )}
            {task.report.explored_pages !== undefined && (
              <Descriptions.Item label="探索页数">{task.report.explored_pages}</Descriptions.Item>
            )}
            {task.report.verified_pages !== undefined && (
              <Descriptions.Item label="verified">
                {task.report.verified_pages} conflicts={Array.isArray(task.report.conflicts) ? task.report.conflicts.length : 0}
              </Descriptions.Item>
            )}
          </Descriptions>
        </Card>
      )}
    </div>
  );
}
