# 游戏自动化脚本

基于 Python 的游戏自动化脚本框架，支持图像识别和模拟操作。

## 目录结构

```
youxi_script/
├── config/
│   └── settings.py      # 配置文件
├── src/
│   └── automation.py    # 核心自动化模块
├── assets/
│   ├── screenshots/     # 截图存放
│   └── logs/            # 日志存放
├── main.py              # 主入口
└── requirements.txt     # 依赖
```

## 安装

```bash
pip install -r requirements.txt
```

## 配置

修改 `config/settings.py`:

```python
# 游戏窗口标题
GAME_WINDOW_TITLE = "你的游戏窗口标题"

# 操作间隔（秒）
ACTION_INTERVAL = 0.5

# 图像匹配置信度阈值
MATCH_CONFIDENCE = 0.8
```

## 使用

1. 运行主脚本:
```bash
python main.py
```

2. 紧急停止: 移动鼠标到屏幕左上角

## API 参考

### GameAutomation 类

| 方法 | 说明 | 参数 |
|------|------|------|
| `find_window()` | 查找游戏窗口 | - |
| `bring_to_front()` | 窗口置前 | - |
| `capture_window()` | 截取窗口 | - |
| `find_image(path, confidence)` | 查找图片 | path: 图片路径, confidence: 置信度 |
| `click_at(x, y, relative)` | 点击坐标 | relative: 是否相对窗口坐标 |
| `click_image(path, confidence)` | 点击图片 | - |
| `wait_for_image(path, timeout, interval)` | 等待图片 | timeout: 超时秒数 |
| `run_loop(action_func, interval)` | 循环执行 | action_func: 动作函数 |

## 示例

```python
def auto_action():
    # 点击开始按钮
    if bot.click_image("assets/screenshots/start_btn.png"):
        print("点击了开始按钮")

    # 等待某个界面出现
    if bot.wait_for_image("assets/screenshots/ready.png", timeout=5):
        bot.click_at(100, 200)  # 点击相对坐标
```

## 注意事项

- 运行前确保游戏窗口已打开
- 图像识别图片存放在 `assets/screenshots/`
- 移动鼠标到左上角可紧急停止脚本
