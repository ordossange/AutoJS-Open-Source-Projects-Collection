# Auto.js Bridge

这个项目实现一条常驻主循环：

1. 手机端一直运行主循环，按每天 `08:00`、`14:30`、`20:00` 定时执行 `function1()`。
2. 在等待下一个定时点的过程中，循环会持续轮询 Mac 有没有一次性命令。
3. 你在 Mac 终端运行一次脚本后，手机端会插入执行一次 `function2()`，再把当前剪切板内容回传给 Mac。
4. Mac 端拿到结果后立即退出，手机端则继续回到原来的定时循环里。

## 文件

- `auto-client.js`: 跑在 Android Auto.js 上的主循环
- `mac-server.js`: 跑在 Mac 上的一次性等待脚本

## Mac 端一次性发起请求

```bash
cd /Users/xanchen/code/adbdev/autojs-bridge
node mac-server.js --deviceId android-device-1 --x 540 --y 1200
```

这个命令会：

1. 在 Mac 上临时监听 `3000` 端口
2. 等手机的 Auto.js 轮询过来取命令
3. 手机执行一次 `function2()`
4. 手机把剪切板内容回传给 Mac
5. 终端打印结果并退出

## Android 端配置

先修改 `auto-client.js` 里的这两个值：

```javascript
deviceId: "android-device-1",
macBaseUrl: "http://192.168.1.100:3000",
```

- `deviceId` 是这台 Android 的标识
- `macBaseUrl` 要改成你 Mac 在局域网里的真实 IP

你也可以指定超时时间和端口：

```bash
node mac-server.js \
  --deviceId android-device-1 \
  --x 540 \
  --y 1200 \
  --port 3000 \
  --timeoutMs 60000
```

Auto.js 下一次轮询到这个脚本后会：

1. 执行 `function2()`
2. 读取剪切板
3. 回传到这个终端脚本
4. 终端输出剪切板内容并结束进程

## 说明

- `function1()` 目前沿用了你原始 `demo.js` 里的点击序列
- `function2()` 目前只做一个基础点击，坐标来自 Mac 命令里的 `--x` 和 `--y`
- 如果你要更像“即时中断”，可以把 `interruptPollIntervalMs` 从 `3000` 改小
- Mac 和手机需要在同一个局域网里，且手机能访问到 `macBaseUrl`
