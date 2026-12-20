# fut-market-auto

FUT 市场自动化油猴脚本的纯逻辑文件，托管于此仓库，由 Cloudflare Pages 自动部署为静态资源。

- `market-auto.js` — 纯逻辑，油猴加载器通过 `@require` 从 Cloudflare Pages 加载

Cloudflare Pages 连接本仓库后，构建命令留空、输出目录填 `/`，即可通过
`https://fut-market-auto.pages.dev/market-auto.js` 访问。
