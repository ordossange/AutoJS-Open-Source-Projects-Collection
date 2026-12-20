import React, { useState } from 'react';
import { Button, Card, Form, Input, message, Typography } from 'antd';
import { LockOutlined, UserOutlined } from '@ant-design/icons';
import { useNavigate, useSearchParams } from '@umijs/max';
import { login } from '@/services/api';

/** 登录页（权限系统，2026-08-30）：用户名 + 密码 → 写 session cookie → 回跳 redirect */
export default function LoginPage() {
  const navigate = useNavigate();
  const [searchParams] = useSearchParams();
  const [loading, setLoading] = useState(false);
  const redirect = searchParams.get('redirect') || '/execute';

  const onFinish = async (values: { username: string; password: string }) => {
    setLoading(true);
    try {
      const u = await login(values.username, values.password);
      message.success(`欢迎，${u.username}`);
      navigate(redirect.startsWith('/') ? redirect : '/execute', { replace: true });
    } catch {
      /* 拦截器已统一弹错；登录页 inline 错误由 Form 交互提示 */
    } finally {
      setLoading(false);
    }
  };

  return (
    <div
      style={{
        height: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        background: '#f0f2f5',
      }}
    >
      <Card style={{ width: 360, boxShadow: '0 2px 12px rgba(0,0,0,.08)' }}>
        <Typography.Title level={4} style={{ textAlign: 'center', marginBottom: 24 }}>
          PhoneFlow 登录
        </Typography.Title>
        <Form onFinish={onFinish} size="large">
          <Form.Item name="username" rules={[{ required: true, message: '请输入用户名' }]}>
            <Input prefix={<UserOutlined />} placeholder="用户名" autoComplete="username" />
          </Form.Item>
          <Form.Item name="password" rules={[{ required: true, message: '请输入密码' }]}>
            <Input.Password prefix={<LockOutlined />} placeholder="密码" autoComplete="current-password" />
          </Form.Item>
          <Form.Item style={{ marginBottom: 0 }}>
            <Button type="primary" htmlType="submit" block loading={loading}>
              登 录
            </Button>
          </Form.Item>
        </Form>
      </Card>
    </div>
  );
}
