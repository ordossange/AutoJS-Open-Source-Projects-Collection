import React, { createContext, useCallback, useContext, useEffect, useState } from 'react';
import { Button, Spin } from 'antd';
import { ProLayout } from '@ant-design/pro-components';
import { Outlet, useNavigate, useLocation } from '@umijs/max';
import { logout, me } from '@/services/api';
import type { API } from '@/services/types';

/** header 右侧插槽：由页面自行注入内容（useHeaderActions），离开页面自动清空 */
const HeaderActionsContext = createContext<(node: React.ReactNode) => void>(() => {});

/** 页面在 header 右侧挂载自定义操作区（设备/App/锁/WS 状态等），每个页面独立控制 */
export function useHeaderActions(node: React.ReactNode) {
  const set = useContext(HeaderActionsContext);
  useEffect(() => {
    set(node);
    return () => set(null);
  }, [node, set]);
}

/** 根布局：登录守卫 + ProLayout 侧边栏导航 + header 用户/退出 */
export default function BasicLayout() {
  const navigate = useNavigate();
  const location = useLocation();
  const [actions, setActions] = useState<React.ReactNode>(null);
  const [user, setUser] = useState<API.AuthUser | null>(null);
  const [checking, setChecking] = useState(true);
  const setHeaderActions = useCallback((node: React.ReactNode) => setActions(node), []);

  const isLogin = location.pathname.startsWith('/login');

  // 登录守卫：非登录页挂载/切换时校验登录态（401 拦截器会硬跳 /login，这里兜底）
  useEffect(() => {
    if (isLogin) {
      setChecking(false);
      return;
    }
    setChecking(true);
    me()
      .then((d) => setUser(d))
      .catch(() => setUser(null))
      .finally(() => setChecking(false));
  }, [location.pathname, isLogin]);

  const handleLogout = useCallback(async () => {
    try {
      await logout();
    } catch {
      /* 已无会话，忽略 */
    }
    setUser(null);
    navigate('/login');
  }, [navigate]);

  if (isLogin) {
    return (
      <HeaderActionsContext.Provider value={setHeaderActions}>
        <Outlet />
      </HeaderActionsContext.Provider>
    );
  }

  if (checking) {
    return (
      <div style={{ display: 'flex', justifyContent: 'center', marginTop: 120 }}>
        <Spin size="large" />
      </div>
    );
  }

  if (!user) {
    // 拦截器会跳 /login；此处渲染登录页占位避免白屏（守卫导航在 401 分支）
    return (
      <HeaderActionsContext.Provider value={setHeaderActions}>
        <Outlet />
      </HeaderActionsContext.Provider>
    );
  }

  return (
    <ProLayout
      title="PhoneFlow"
      logo={false}
      layout="mix"
      fixSiderbar
      location={{ pathname: location.pathname }}
      headerContentRender={() => (actions ? <div style={{ marginLeft: 125 }}>{actions}</div> : null)}
      actionsRender={() => [
        <span key="user" style={{ color: 'rgba(0,0,0,.65)', marginRight: 8 }}>
          👤 {user.username}
        </span>,
        <Button key="logout" size="small" type="link" onClick={handleLogout}>
          退出
        </Button>,
      ]}
      menuItemRender={(item, dom) => (
        <a onClick={() => item.path && navigate(item.path)}>{dom}</a>
      )}
      menuDataRender={() => [
        { path: '/execute', name: '操作App', icon: '🔧' },
        { path: '/explore', name: '探索App', icon: '🧭' },
        { path: '/records', name: '操作记录', icon: '📋' },
        { path: '/apps', name: 'App信息列表', icon: '🗂️' },
        { path: '/devices', name: '设备列表', icon: '📱' },
      ]}
    >
      <HeaderActionsContext.Provider value={setHeaderActions}>
        <Outlet />
      </HeaderActionsContext.Provider>
    </ProLayout>
  );
}
