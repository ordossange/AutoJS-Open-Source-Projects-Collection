# autojsPro9 使用nodejs本地资源部署
- 支持文件选择
- 支持拍照
- 支持全屏播放
# 配置文件
`./config.json`
# 静态资源目录,替换成你自己的
`./dist`
# 文件说明
- config.js 配置端口号、是否使用x5核
- expressApp.js 通用服务器，导出serverApp方便自定义路由
- server.notebook.node.js 自定义路由
- server-bridge.mjs 在vite.config.js中(mjs)可以导入cjs
- webview-util.js 封装webview相关方法（文件选择、拍照、全屏）以支持autojsPro中使用webview
- main.node.js 主程序
- x5.dex 当使用x5核时会用到
- classes_merge_1.dex 一些工具包，包括jsInterface