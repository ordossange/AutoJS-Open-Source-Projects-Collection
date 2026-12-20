import { defineConfig } from '@umijs/max';

export default defineConfig({
  title: 'PhoneFlow',
  antd: {},
  request: {},
  icons: false, // 禁用 umi icons esbuild pass（fresh .umi 重建时无法解析 .umi/exports，阻塞 dev server）
  mfsu: false, // 禁用 MFSU 预打包（缓存陈旧导致服务旧代码 + 依赖重建 Module not found）
  routes: [
    { path: '/login', name: '登录', component: './login' },
    { path: '/', redirect: '/execute' },
    { path: '/execute-test', name: '执行模式测试', icon: 'ExperimentOutlined', component: './execute-test' },
    { path: '/execute', name: '操作App', icon: 'ControlOutlined', component: './execute' },
    { path: '/explore', name: '探索App', icon: 'CompassOutlined', component: './explore' },
    { path: '/records', name: '操作记录', icon: 'HistoryOutlined', component: './records' },
    { path: '/apps', name: 'App信息列表', icon: 'AppstoreOutlined', component: './apps' },
    { path: '/devices', name: '设备列表', icon: 'MobileOutlined', component: './devices' },
  ],
  proxy: {
    '/api': {
      target: 'http://localhost:5000',
      changeOrigin: true,
    },
  },
  npmClient: 'npm',
});
