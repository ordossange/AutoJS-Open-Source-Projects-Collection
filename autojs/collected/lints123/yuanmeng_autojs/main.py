"""
游戏自动化脚本主入口
"""
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))

from src.automation import GameAutomation
from config.settings import *


def main():
    # 初始化自动化实例
    bot = GameAutomation(GAME_WINDOW_TITLE)

    # 查找游戏窗口
    if not bot.find_window():
        print(f"未找到窗口: {GAME_WINDOW_TITLE}")
        print("请修改 config/settings.py 中的 GAME_WINDOW_TITLE")
        return

    # 将窗口置于前台
    bot.bring_to_front()
    print(f"已连接到窗口: {GAME_WINDOW_TITLE}")

    # 定义自动化动作
    def auto_action():
        # 在这里编写你的自动化逻辑
        # 示例：点击某个图片
        # if bot.click_image("assets/buttons/start.png"):
        #     print("点击了开始按钮")
        pass

    # 运行自动化
    try:
        bot.run_loop(auto_action, interval=ACTION_INTERVAL)
    except KeyboardInterrupt:
        print("\n用户中断")


if __name__ == "__main__":
    main()
