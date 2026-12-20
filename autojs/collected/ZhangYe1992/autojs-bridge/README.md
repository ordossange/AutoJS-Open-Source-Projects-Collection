# Auto.js Bridge

基于Auto.js Pro的HTTP桥接方案，为PRoot环境提供低延迟无障碍服务。

## 优势

| 对比项 | 文件桥接 | Auto.js Bridge |
|--------|---------|----------------|
| 部署难度 | 复杂 | ⭐ 简单 |
| 需要编译 | ✅ 需要 | ❌ 不需要 |
| 延迟 | 2-3秒 | **~50-100ms** |
| 稳定性 | 一般 | **好** |

## 快速开始

### 1. 安装 Auto.js Pro

- 下载地址: https://pro.autojs.org/
- 或酷安搜索 "Auto.js Pro"

### 2. 导入脚本

1. 打开Auto.js Pro
2. 点击右上角 **+** 新建文件
3. 命名为 `bridge.js`
4. 将 `bridge.js` 内容复制进去
5. 保存

### 3. 启动服务

1. 运行 `bridge.js`
2. 授予**无障碍权限**和**悬浮窗权限**
3. 屏幕出现悬浮窗 "Bridge: 8080" 即表示启动成功

### 4. 测试连接

```bash
# 在Termux中测试
curl http://localhost:8080/ping
# 返回: {"status":"ok","service":"AutoJS-Bridge"}
```

### 5. Python使用

```python
import sys
sys.path.insert(0, '/path/to/autojs-bridge')
from autojs_bridge import AutoJSBridge

client = AutoJSBridge()

# 获取UI树
elements = client.get_ui_tree()
print(f"获取到 {len(elements)} 个元素")

# 点击
client.tap(540, 1000)

# 下滑
client.swipe_down(times=3)
```

## API文档

| 端点 | 参数 | 说明 |
|------|------|------|
| `GET /ping` | - | 健康检查 |
| `GET /dump` | - | 获取UI树 |
| `GET /tap?x=540&y=1000` | x, y | 点击坐标 |
| `GET /swipe?x1=540&y1=800&x2=540&y2=1500` | x1,y1,x2,y2,duration | 滑动 |
| `GET /back` | - | 返回键 |
| `GET /home` | - | 主页键 |
| `GET /wake` | - | 唤醒屏幕 |
| `GET /input?text=hello` | text | 输入文本 |

## 保活设置（Root）

Auto.js本身有保活机制，Root用户可以：

```bash
# 禁用电池优化
pm disable com.stardust.autojs.pro/com.stardust.autojs.execution.ScriptExecuteActivity

# 或使用Migisk脚本
```

## 性能测试

```python
from autojs_bridge import AutoJSBridge
import time

client = AutoJSBridge()

# 测试延迟
start = time.time()
elements = client.get_ui_tree()
elapsed = time.time() - start

print(f"延迟: {elapsed*1000:.1f}ms")  # 约50-100ms
```

## 兼容原有代码

替换 `skills/android-control/scripts/android_body.py`：

```python
# 原来
from android_body import *

# 替换为
from autojs_bridge import see, tap, swipe, swipe_down, back, home
```

## 注意事项

1. **Auto.js Pro是付费软件** - 需要购买授权（约30元）
2. **免费替代** - 可用 Auto.js 4.1.1（免费版，功能略少）
3. **权限** - 必须开启无障碍和悬浮窗
4. **端口** - 默认8080，可在脚本中修改

## License

MIT
