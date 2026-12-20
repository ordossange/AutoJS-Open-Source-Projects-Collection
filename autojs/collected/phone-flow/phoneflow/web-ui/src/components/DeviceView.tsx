import React, { useCallback, useEffect, useState } from 'react';
import { Button, Card, Empty } from 'antd';
import { ReloadOutlined } from '@ant-design/icons';

interface Props {
  deviceId: string;
  /** WS 推送的新截图 url */
  screenshotUrl?: string;
}

/** 设备展示区：手机截图（自动刷新 + 手动兜底） */
export default function DeviceView({ deviceId, screenshotUrl }: Props) {
  const [url, setUrl] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const refresh = useCallback(async () => {
    if (!deviceId) return;
    setLoading(true);
    setError('');
    try {
      const r = await fetch(`/api/screenshot?device=${encodeURIComponent(deviceId)}&t=${Date.now()}`);
      const d = await r.json();
      if (d && d.url) {
        setUrl(d.url);
      } else {
        setError(d.error || '截图失败');
      }
    } catch (e: any) {
      setError(String(e?.message || e));
    } finally {
      setLoading(false);
    }
  }, [deviceId]);

  // WS 推送的新截图
  useEffect(() => {
    if (screenshotUrl) setUrl(screenshotUrl);
  }, [screenshotUrl]);

  useEffect(() => {
    setUrl('');
    if (deviceId) refresh();
  }, [deviceId, refresh]);

  return (
    <Card
      size="small"
      title="设备画面"
      extra={
        <Button size="small" icon={<ReloadOutlined />} loading={loading} onClick={refresh}>
          刷新
        </Button>
      }
      styles={{ body: { padding: 0 } }}
    >
      {url ? (
        <img src={url} alt="设备截图" style={{ width: '100%', borderRadius: 8 }} />
      ) : (
        <div style={{ padding: 20 }}>
          <Empty
            image={Empty.PRESENTED_IMAGE_SIMPLE}
            description={error || '暂无画面'}
          />
        </div>
      )}
    </Card>
  );
}
