import { message } from 'antd';

/**
 * 运行时配置（@umijs/max request 插件）
 * 统一接口契约（27-接口规范方案）：
 *   - 后端返回 envelope {code, message, data}
 *   - code===1 成功 → 返回 data（页面直接用）
 *   - code!==1 异常 → 统一 message.error(message) 弹窗 + 抛错（页面 catch 处理）
 */
export const request: any = {
  timeout: 60000,
  // 权限系统：跨源(dev :8000→:5000)带 cookie
  withCredentials: true,
  // 响应拦截器：解包 envelope（仅成功态；HTTP 401 由 axios 走错误路径 → errorHandler）
  responseInterceptors: [
    (response: any) => {
      const body = response?.data;
      // 非 JSON（文件/SSE/空）原样返回
      if (!body || typeof body !== 'object' || !('code' in body)) {
        return response;
      }
      if (body.code === 1) {
        // 成功：把 data 直接挂在返回上，页面 request<T> 直接得 data
        response.data = body.data;
        return response;
      }
      // 业务异常：统一弹窗 + 抛错（不特判任何 code）
      message.error(body.message || '请求失败');
      const error = new Error(body.message || '请求失败');
      (error as any).code = body.code;
      (error as any).response = response;
      throw error;
    },
  ],
  errorConfig: {
    errorThrower: () => {},
    errorHandler: (error: any) => {
      const { response } = error;
      // 未登录/登录过期（HTTP 401，axios 拒绝态）→ 跳登录页（保留原路径，登录后回跳）
      if (response?.status === 401) {
        const path = window.location.pathname + window.location.search;
        if (!path.startsWith('/login')) {
          const redirect = encodeURIComponent(path || '/execute');
          window.location.href = `/login?redirect=${redirect}`;
        }
        return;
      }
      // HTTP 非 200（如 500 兜底）且未走业务弹窗时兜底提示
      if (response && response.status >= 500) {
        const msg = response.data?.message || `服务端异常(${response.status})`;
        message.error(msg);
        console.warn('[request]', msg);
      }
    },
  },
};
