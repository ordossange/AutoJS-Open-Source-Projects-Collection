import React from 'react';

/** 手机画面（执行模式测试 · 占位）：右侧窄宽等比缩放 */
export default function DeviceViewDemo() {
  return (
    <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 8, padding: '8px 4px' }}>
      <div
        style={{
          width: '100%',
          maxWidth: 300,
          aspectRatio: '720/1600',
          background: '#fafafa',
          borderRadius: 16,
          border: '1px solid #e8e8e8',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'center',
          overflow: 'hidden',
          position: 'relative',
        }}
      >
        {/* 占位：模拟手机截图 */}
        <div style={{ position: 'absolute', top: 0, width: '100%', height: 24, background: '#000', borderBottomLeftRadius: 8, borderBottomRightRadius: 8 }} />
        <div style={{ color: '#bfbfbf', fontSize: 13, textAlign: 'center', padding: 20 }}>
          手机画面
          <br />
          <span style={{ fontSize: 11 }}>(截图占位)</span>
        </div>
      </div>
      <div style={{ fontSize: 11, color: '#bfbfbf' }}>设备 test0 · 实时画面</div>
    </div>
  );
}
