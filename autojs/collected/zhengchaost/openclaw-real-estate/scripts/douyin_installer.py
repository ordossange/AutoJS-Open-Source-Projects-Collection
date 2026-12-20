#!/usr/bin/env python3
"""
云手机自动化测试脚本 - 安装抖音并测试
"""

import uiautomator2 as u2
import time
import subprocess

def install_douyin(device_addr, device_name):
    """在指定云手机上安装抖音"""
    print(f"\n{'='*50}")
    print(f"📱 {device_name} ({device_addr})")
    print(f"{'='*50}")
    
    try:
        # 连接设备
        d = u2.connect(device_addr)
        print(f"✅ 设备已连接: {d.device_info['model']}")
        
        # 截图 - 初始状态
        d.screenshot(f"/root/{device_name}_initial.png")
        print(f"📸 已截图: {device_name}_initial.png")
        
        # 检查是否已有抖音
        douyin_pkg = "com.ss.android.ugc.aweme"
        if d.app_info(douyin_pkg):
            print("✅ 抖音已安装")
            return True
        
        print("🚀 启动浏览器下载抖音...")
        
        # 启动Chrome浏览器（或其他浏览器）
        browser_pkg = "com.android.chrome"
        try:
            d.app_start(browser_pkg)
        except:
            # 如果没有Chrome，尝试系统浏览器
            browser_pkg = "com.android.browser"
            try:
                d.app_start(browser_pkg)
            except:
                print("⚠️ 无法启动浏览器，尝试直接安装APK")
                return install_apk_directly(d, device_addr)
        
        time.sleep(3)
        
        # 访问抖音下载页面
        print("🌐 打开抖音官网...")
        # 这里可以通过adb shell输入网址
        d.shell("am start -a android.intent.action.VIEW -d https://www.douyin.com/")
        time.sleep(5)
        
        d.screenshot(f"/root/{device_name}_browser.png")
        print(f"📸 浏览器截图已保存")
        
        # 由于网页安装复杂，改用ADB直接安装
        print("📥 尝试直接安装APK...")
        return install_apk_directly(d, device_addr)
        
    except Exception as e:
        print(f"❌ 错误: {e}")
        return False


def install_apk_directly(d, device_addr):
    """通过ADB直接安装APK"""
    try:
        # 先检查本地是否有APK
        result = subprocess.run(
            ["ls", "-lh", "/root/douyin.apk"],
            capture_output=True, text=True
        )
        if "No such file" in result.stderr or result.returncode != 0:
            print("❌ 本地没有APK文件")
            print("💡 建议手动下载抖音APK后上传到服务器")
            return False
        
        # 使用ADB安装
        print("📦 正在安装APK...")
        result = subprocess.run(
            ["adb", "-s", device_addr, "install", "-r", "/root/douyin.apk"],
            capture_output=True, text=True, timeout=120
        )
        
        if "Success" in result.stdout:
            print("✅ 安装成功!")
            return True
        else:
            print(f"⚠️ 安装输出: {result.stdout}")
            print(f"⚠️ 安装错误: {result.stderr}")
            return False
            
    except Exception as e:
        print(f"❌ 安装失败: {e}")
        return False


def test_basic_operations(device_addr, device_name):
    """测试基础操作"""
    print(f"\n{'='*50}")
    print(f"🧪 {device_name} 基础操作测试")
    print(f"{'='*50}")
    
    try:
        d = u2.connect(device_addr)
        
        # 1. 获取屏幕信息
        info = d.device_info
        print(f"设备: {info['model']}")
        print(f"分辨率: {d.window_size()}")
        
        # 2. 截图
        screenshot_path = f"/root/{device_name}_test.png"
        d.screenshot(screenshot_path)
        print(f"✅ 截图: {screenshot_path}")
        
        # 3. 获取当前界面信息
        current = d.app_current()
        print(f"当前应用: {current}")
        
        # 4. 模拟点击屏幕中央
        w, h = d.window_size()
        print(f"🖱️  点击屏幕中央 ({w//2}, {h//2})")
        d.click(w//2, h//2)
        time.sleep(1)
        
        # 5. 模拟滑动（上滑）
        print(f"👆 模拟上滑")
        d.swipe(w//2, h*0.8, w//2, h*0.2)
        time.sleep(1)
        
        print(f"✅ {device_name} 基础测试完成!")
        return True
        
    except Exception as e:
        print(f"❌ 测试失败: {e}")
        return False


def main():
    """主函数"""
    devices = [
        ("47.107.50.190:10001", "云手机1"),
        ("47.107.50.190:10002", "云手机2"),
        ("47.107.50.190:10003", "云手机3"),
    ]
    
    print("🚀 开始云手机自动化测试")
    print("="*60)
    
    results = []
    
    # 先测试基础操作
    for addr, name in devices:
        success = test_basic_operations(addr, name)
        results.append((name, "基础测试", success))
    
    print("\n" + "="*60)
    print("📊 测试结果汇总")
    print("="*60)
    for name, test_type, success in results:
        status = "✅ 通过" if success else "❌ 失败"
        print(f"{name} - {test_type}: {status}")
    
    print("\n💡 提示:")
    print("1. 所有截图已保存到 /root/ 目录")
    print("2. 如需安装抖音，请手动上传APK文件")
    print("3. 云手机已可以通过ADB和uiautomator2完全控制")


if __name__ == "__main__":
    main()
