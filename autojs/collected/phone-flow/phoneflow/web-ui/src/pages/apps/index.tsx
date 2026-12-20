import React, { useEffect, useState } from 'react';
import { Card, Drawer, Table, Tag } from 'antd';
import { getApps, getMetaTree } from '@/services/api';
import type { API } from '@/services/types';

/** App信息列表页（读）：App 元信息列表，点击查看元信息详情 */
export default function AppsPage() {
  const [apps, setApps] = useState<API.App[]>([]);
  const [loading, setLoading] = useState(false);
  const [tree, setTree] = useState<API.MetaTree | null>(null);
  const [drawerOpen, setDrawerOpen] = useState(false);

  useEffect(() => {
    setLoading(true);
    getApps()
      .then((d) => setApps(d.apps))
      .catch(() => {})
      .finally(() => setLoading(false));
  }, []);

  const openDetail = async (appId: string) => {
    try {
      const r = await getMetaTree(appId);
      setTree(r);
      setDrawerOpen(true);
    } catch (e: any) {
      // 拦截器已统一弹窗
    }
  };

  const columns = [
    { title: 'App', dataIndex: 'l1_name', render: (v: string, row: API.App) => <a onClick={() => openDetail(row.app_id)}>{v}</a> },
    { title: 'app_id', dataIndex: 'app_id', width: 120 },
    { title: '包名', dataIndex: 'l2_package', width: 160, ellipsis: true },
    {
      title: '探索状态',
      dataIndex: 'explore_status',
      width: 100,
      render: (v: string) => <Tag color={v === 'done' ? 'green' : 'orange'}>{v || '未探索'}</Tag>,
    },
  ];

  return (
    <Card size="small" title="App 信息列表">
      <Table rowKey="app_id" size="small" loading={loading} dataSource={apps} columns={columns} pagination={false} />
      <Drawer title={tree?.app?.l1_name || 'App 元信息'} width={480} open={drawerOpen} onClose={() => setDrawerOpen(false)}>
        {tree && (
          <>
            <div style={{ marginBottom: 8 }}>
              <b>{tree.app.l1_name}</b> <Tag>{tree.app.l2_package}</Tag>{' '}
              <Tag color={tree.app.explore_status === 'done' ? 'green' : 'orange'}>{tree.app.explore_status || '未探索'}</Tag>
            </div>
            {(tree.app_funs || []).map((f) => (
              <div key={`af-${f.fun_id}`} style={{ padding: '4px 0' }}>
                <Tag color="blue">{f.fun_type}</Tag> {f.l1_name} <Tag color={f.test_status === 'verified' ? 'green' : 'default'}>{f.test_status}</Tag>
              </div>
            ))}
            {(tree.pages || []).map((p) => (
              <div key={p.page_id} style={{ padding: '6px 0', borderBottom: '1px solid #f0f0f0' }}>
                <b>{p.l1_name || p.page_id}</b> <Tag color={p.verified === 'verified' ? 'green' : 'default'}>{p.verified}</Tag>
                {(p.funs || []).map((f) => (
                  <div key={`${p.page_id}-${f.fun_id}`} style={{ padding: '2px 0 2px 16px', fontSize: 12 }}>
                    <Tag color={f.fun_type === 'navigation' ? 'purple' : 'cyan'}>{f.fun_type}</Tag> {f.l1_name}
                  </div>
                ))}
              </div>
            ))}
          </>
        )}
      </Drawer>
    </Card>
  );
}
