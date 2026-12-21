# 管理后台登录加固:哈希子域名 + 仅 SSO

目标:后台登录入口不对外暴露(只在一个随机子域名上提供),并且只允许通过 GPO Management 的 SSO 登录;账号密码登录关闭,保留应急开关。

## 三道闸

| 层 | 做什么 | 配置 |
|---|---|---|
| nginx | 只有哈希子域名的 `server` 块提供后台前端 + 反代 `/api/admin`;主域名和 `api.elitepay8.com` 上 `/api/admin` 直接 404 | 见下方配置 |
| 后端 `adminHostGuard` | `/api/admin/*` 只接受 `ADMIN_HOSTS` 里的 Host(只看 `Host` 头;`X-Forwarded-Host` 客户端可伪造,默认忽略,除非 `ADMIN_TRUST_XFH=1`) | `ADMIN_HOSTS=<哈希子域名>` |
| 后端登录方式 | `ADMIN_PASSWORD_LOGIN=0` 时 `/api/admin/auth/login` 返回 403,登录页只显示 SSO 入口 | `ADMIN_PASSWORD_LOGIN=0`、`SSO_ENTRY_URL` |

`ADMIN_HOSTS` 逗号分隔可以填多个,换域名时新旧并行一段时间再删旧的。`ADMIN_HOSTS` 留空 = 不限制(本地开发)。

## 子域名

由随机 12 位十六进制生成,例如 `9f3c1e7ab204.elitepay8.com`(部署时用 `openssl rand -hex 6` 现生成,不要复用文档里的示例)。
DNS 加一条 A/CNAME 指向后台服务器。**证书必须用泛域名 `*.elitepay8.com`**:单独给这个子域名签证书会把它写进证书透明度(CT)日志,任何人都能查到,等于白藏。

## nginx

```nginx
# 后台:只在哈希子域名上提供
server {
    listen 443 ssl http2;
    server_name 9f3c1e7ab204.elitepay8.com;          # ← 换成实际生成的
    # ssl_certificate ... (泛域名证书)

    root /root/paygpo/frontend/dist;
    index index.html;
    location / { try_files $uri $uri/ /index.html; }

    location /api/ {
        proxy_pass http://127.0.0.1:3900;
        proxy_set_header Host $host;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto https;
    }
}

# 商户 API / 回调域名:后台接口一律 404,也不提供后台前端
server {
    listen 443 ssl http2;
    server_name api.elitepay8.com;
    location /api/admin/ { return 404; }
    location /api/ {
        proxy_pass http://127.0.0.1:3900;
        proxy_set_header Host $host;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }
}
```

## 上线步骤

1. 生成子域名、配 DNS 与证书,按上面加 nginx `server` 块,`nginx -t && systemctl reload nginx`。
2. `/root/paygpo/backend/.env` 加:
   ```
   ADMIN_HOSTS=9f3c1e7ab204.elitepay8.com
   ADMIN_PASSWORD_LOGIN=0
   SSO_ENTRY_URL=https://<GPO Management 地址>/...
   ```
   `pm2 restart paygpo-backend`。
3. GPO Management 侧把跳转到 paygpo 的地址改成 `https://9f3c1e7ab204.elitepay8.com/sso-login?token=...`(手机端加 `&mobile=1`)。
4. 验证:旧域名打开后台 → 404;新域名登录页只显示"仅支持 SSO 登录";从 GPO Management 点进来能登录。
5. 应急:SSO 出问题时把 `ADMIN_PASSWORD_LOGIN=1` 重启,密码登录恢复;处理完改回 0。

## 备注

- `super_admin` 固定绑定 `SUPER_ADMIN_USERNAME`(默认 wayne),SSO 建的账号用户名必须与之一致才会成为超管。
- 移动端后台(`/m/*`)同样只在哈希子域名上可用,SSO 跳转带 `mobile=1`。
- elitepay 后台做同样的事:哈希子域名与现有 `f.elitepay8.com` 并行一段时间,之后删掉简单域名。
