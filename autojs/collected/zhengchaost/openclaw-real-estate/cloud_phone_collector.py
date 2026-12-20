#!/usr/bin/env python3
"""
无影云手机自动化采集脚本
用于抖音、微信等平台的自动化内容采集
"""

import uiautomator2 as u2
import time
import json
from datetime import datetime

# 云手机配置
DEVICES = [
    {"name": "云手机1", "addr": "47.107.50.190:10001", "ip": "10.0.0.94"},
    {"name": "云手机2", "addr": "47.107.50.190:10002", "ip": "10.0.0.95"},
    {"name": "云手机3", "addr": "47.107.50.190:10003", "ip": "10.0.0.96"},
]

class CloudPhoneCollector:
    def __init__(self, device_addr):
        self.addr = device_addr
        self.d = u2.connect(device_addr)
        self.session = None
        
    def connect(self):
        """连接设备并初始化"""
        print(f"🔗 连接设备: {self.addr}")
        print(f"   设备信息: {self.d.device_info}")
        return self
    
    def screenshot(self, filename=None):
        """截图"""
        if filename is None:
            filename = f"screenshot_{datetime.now().strftime('%Y%m%d_%H%M%S')}.png"
        self.d.screenshot(filename)
        print(f"📸 截图已保存: {filename}")
        return filename
    
    def launch_app(self, package_name):
        """启动应用"""
        print(f"📱 启动应用: {package_name}")
        self.d.app_start(package_name)
        time.sleep(3)
        return self
    
    def stop_app(self, package_name):
        """停止应用"""
        print(f"🛑 停止应用: {package_name}")
        self.d.app_stop(package_name)
        return self
    
    def click(self, x, y):
        """点击坐标"""
        self.d.click(x, y)
        return self
    
    def swipe_up(self, duration=0.5):
        """上滑"""
        w, h = self.d.window_size()
        self.d.swipe(w/2, h*0.8, w/2, h*0.2, duration)
        return self
    
    def swipe_down(self, duration=0.5):
        """下滑"""
        w, h = self.d.window_size()
        self.d.swipe(w/2, h*0.2, w/2, h*0.8, duration)
        return self
    
    def find_and_click(self, text, timeout=10):
        """查找并点击文本"""
        try:
            element = self.d(text=text)
            if element.exists(timeout=timeout):
                element.click()
                print(f"✅ 点击: {text}")
                return True
            else:
                print(f"❌ 未找到: {text}")
                return False
        except Exception as e:
            print(f"❌ 错误: {e}")
            return False
    
    def douyin_search(self, keyword):
        """抖音搜索关键词"""
        print(f"🔍 抖音搜索: {keyword}")
        # 这里需要根据实际情况编写抖音的自动化操作
        # 示例：点击搜索框 -> 输入关键词 -> 搜索
        pass
    
    def wechat_search(self, keyword):
        """微信搜索公众号文章"""
        print(f"🔍 微信搜索: {keyword}")
        # 这里需要根据实际情况编写微信的自动化操作
        pass
    
    def get_screen_info(self):
        """获取屏幕信息"""
        info = {
            "size": self.d.window_size(),
            "current_package": self.d.app_current(),
            "device_info": self.d.device_info
        }
        return info


def test_all_devices():
    """测试所有设备连接"""
    print("=" * 50)
    print("🧪 测试所有云手机连接")
    print("=" * 50)
    
    results = []
    for device in DEVICES:
        try:
            collector = CloudPhoneCollector(device["addr"])
            collector.connect()
            info = collector.get_screen_info()
            results.append({
                "name": device["name"],
                "addr": device["addr"],
                "status": "✅ 正常",
                "screen": info["size"]
            })
            print(f"✅ {device['name']}: 连接成功")
        except Exception as e:
            results.append({
                "name": device["name"],
                "addr": device["addr"],
                "status": f"❌ 错误: {e}",
                "screen": None
            })
            print(f"❌ {device['name']}: 连接失败 - {e}")
    
    print("\n" + "=" * 50)
    print("📊 测试结果")
    print("=" * 50)
    for r in results:
        print(f"{r['name']} ({r['addr']})")
        print(f"  状态: {r['status']}")
        if r['screen']:
            print(f"  分辨率: {r['screen']}")
        print()
    
    return results


if __name__ == "__main__":
    # 测试所有设备
    test_all_devices()
