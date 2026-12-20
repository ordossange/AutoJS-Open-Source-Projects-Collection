import React from 'react';
import { Collapse, Table, Tag, Typography, Spin } from 'antd';
import { CheckCircleOutlined, MinusCircleOutlined, CloseCircleOutlined } from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';

/** 状态动效：执行中旋转加载 / 已完成对勾弹跳 */
const pulseKeyframes = `
  @keyframes pf-check-pop {
    0% { transform: scale(0); opacity: 0; }
    60% { transform: scale(1.25); opacity: 1; }
    100% { transform: scale(1); opacity: 1; }
  }
`;
if (typeof document !== 'undefined') {
  const style = document.createElement('style');
  style.textContent = pulseKeyframes;
  document.head.appendChild(style);
}

const checkPop = { animation: 'pf-check-pop .45s ease-out' };
const spinIcon = <Spin size="small" style={{ marginRight: 2 }} />;

export interface TaskMilestone {
  id?: number;
  index: number;
  name: string;
  status: 'done' | 'running' | 'wait' | 'failed';
  /** ：被重规划替换（软删），淡化显示 */
  superseded?: boolean;
  cost?: string;
  /** 执行结果/反馈（result/reason/needed_page/deposit） */
  result?: string;
  reason?: string;
}

export interface TaskCardData {
  goal: string;
  status: 'pending' | 'running' | 'done' | 'failed' | 'aborted';
  milestones: TaskMilestone[];
  finalPage?: string;
  summary?: string;
  currentPage?: string;
  error?: string;
  /** 执行耗时（task2：报告 duration，如 23.5s） */
  duration?: string;
  /** 任务报告（execute: final_page；explore: app/explored_pages/verified_pages/conflicts） */
  report?: Record<string, any>;
}

interface Props {
  data: TaskCardData;
}

const STATUS_TAG: Record<string, { color: string; text: string; icon: React.ReactNode }> = {
  done: { color: 'success', text: '已完成', icon: <CheckCircleOutlined style={checkPop} /> },
  running: { color: 'processing', text: '执行中', icon: spinIcon },
  wait: { color: 'default', text: '待执行', icon: <MinusCircleOutlined /> },
  failed: { color: 'error', text: '失败', icon: <CloseCircleOutlined /> },
};

const CARD_STATUS: Record<string, { color: string; text: string; icon: React.ReactNode }> = {
  pending: { color: 'default', text: '规划中', icon: spinIcon },
  running: { color: 'processing', text: '执行中', icon: spinIcon },
  done: { color: 'success', text: '已完成', icon: <CheckCircleOutlined style={checkPop} /> },
  failed: { color: 'error', text: '失败', icon: <CloseCircleOutlined /> },
  aborted: { color: 'warning', text: '已中止', icon: <CloseCircleOutlined /> },
};

/** 对话内嵌任务卡片：可折叠，标题=目标，内含里程碑表格 + 结果 */
export default function TaskCard({ data }: Props) {
  const st = CARD_STATUS[data.status] || { color: 'default', text: data.status };

  const columns: ColumnsType<TaskMilestone> = [    {
      title: '#',
      dataIndex: 'index',
      width: 40,
      render: (v: number) => <span style={{ color: '#bfbfbf' }}>{v}</span>,
    },
    { title: '里程碑', dataIndex: 'name', render: (v: string, row: TaskMilestone) => (
      <div style={row.superseded ? { opacity: 0.45 } : undefined}>
        <div>{v}{row.superseded && <span style={{ color: '#bfbfbf', fontSize: 12 }}>（已重规划）</span>}</div>
        {row.reason && (
          <div style={{ color: '#bfbfbf', fontSize: 12 }} title={row.reason}>
            {row.reason.slice(0, 40)}
          </div>
        )}
      </div>
    ) },
    {
      title: '状态',
      dataIndex: 'status',
      width: 100,
      render: (s: string, row: TaskMilestone) => {
        const t = STATUS_TAG[s] || STATUS_TAG.wait;
        return (
          <Tag color={t.color} icon={t.icon} style={{ marginRight: 0, opacity: row.superseded ? 0.5 : 1 }}>
            {t.text}
          </Tag>
        );
      },
    },
    {
      title: '用时',
      dataIndex: 'cost',
      width: 70,
      render: (v?: string) => <span style={{ color: '#8c8c8c' }}>{v || '-'}</span>,
    },
  ];

  const title = (
    <div style={{ display: 'flex', alignItems: 'center', gap: 8, width: '100%' }}>
      <span style={{ fontWeight: 500 }}>🎯 {data.goal}</span>
      <Tag color={st.color} icon={st.icon} style={{ marginLeft: 4 }}>
        {st.text}
      </Tag>
    </div>
  );

  return (
    <Collapse
      size="small"
      defaultActiveKey={['1']}
      style={{
        background: '#fff',
        borderColor: '#e0e0e0',
        boxShadow: '0 1px 4px rgba(0,0,0,.06)',
      }}
      items={[
        {
          key: '1',
          label: title,
          children: (
            <div>
              <Table<TaskMilestone>
                rowKey="id"
                size="small"
                pagination={false}
                dataSource={data.milestones}
                columns={columns}
              />
              {data.status === 'done' && (
                <div style={{ marginTop: 8, fontSize: 13 }}>
                  <CheckCircleOutlined style={{ ...checkPop, color: '#52c41a', marginRight: 6 }} />
                  <Typography.Text type="success">
                    {data.report?.app ? '探索完成' : '目标达成'}
                  </Typography.Text>
                  {data.duration && (
                    <span style={{ color: '#8c8c8c', marginLeft: 8 }}>⏱ 执行耗时 {data.duration}</span>
                  )}
                  {data.finalPage && (
                    <span style={{ color: '#8c8c8c', marginLeft: 8 }}>终态页: {data.finalPage}</span>
                  )}
                  {data.report?.app && (
                    <div style={{ color: '#595959', marginTop: 4 }}>
                      已探索 {data.report.explored_pages ?? 0} 页 · 探针验证{' '}
                      {data.report.verified_pages ?? 0} 页 · 冲突 {data.report.conflicts?.length ?? 0} 个
                    </div>
                  )}
                  {data.summary && (
                    <div style={{ color: '#595959', marginTop: 4 }}>{data.summary}</div>
                  )}
                </div>
              )}
              {data.status === 'failed' && (
                <div style={{ marginTop: 8, fontSize: 13 }}>
                  <Typography.Text type="danger">❌ 目标未达成</Typography.Text>
                  {data.duration && (
                    <span style={{ color: '#8c8c8c', marginLeft: 8 }}>⏱ 执行耗时 {data.duration}</span>
                  )}
                  {data.summary && (
                    <div style={{ color: '#595959', marginTop: 4 }}>{data.summary}</div>
                  )}
                </div>
              )}
            </div>
          ),
        },
      ]}
    />
  );
}
