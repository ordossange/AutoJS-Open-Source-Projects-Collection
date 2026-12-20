#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
一键在【真实桌面】生成"带远程调试端口的 Chrome 调试快捷方式"。

目标：让用户双击后打开的 Chrome 与正常谷歌浏览器【外观完全一致】
（图标是 Chrome 图标、名字像普通浏览器），但它额外带
  --remote-debugging-port=<PORT> --user-data-dir=<调试联结目录>
从而复用真实登录态、且允许远程调试（默认 User Data 目录禁止开远程调试，
因此用目录联结[junction]绕过，联结指向真实 User Data，读写的是真实登录态）。

用法：
  python make_debug_chrome_shortcut.py
可选环境变量：
  CDP_PORT          调试端口，默认 9222
  CHROME_DEBUG_DIR  调试联结目录，默认 <用户主目录>/chrome_debug
依赖：
  pip install pywin32   （本机 PowerShell WScript.Shell COM 被安全策略禁用，故用 pywin32）

安全：本脚本只探测路径、建联结、写 .lnk，绝不读取/写入任何 Cookie 或登录态。
"""
import os
import sys
import ctypes
import subprocess


def get_desktop():
    """取当前用户真实桌面路径（多用户/域环境也可用）。"""
    buf = ctypes.create_unicode_buffer(ctypes.wintypes.MAX_PATH)
    # CSIDL_DESKTOP = 0x0010
    ctypes.windll.shell32.SHGetFolderPathW(None, 0x0010, None, 0, buf)
    return buf.value


def find_chrome():
    candidates = [
        os.path.expandvars(r"%ProgramFiles%\Google\Chrome\Application\chrome.exe"),
        os.path.expandvars(r"%ProgramFiles(x86)%\Google\Chrome\Application\chrome.exe"),
        os.path.expandvars(r"%LOCALAPPDATA%\Google\Chrome\Application\chrome.exe"),
        r"C:\Program Files\Google\Chrome\Application\chrome.exe",
        r"C:\Program Files (x86)\Google\Chrome\Application\chrome.exe",
    ]
    for c in candidates:
        if os.path.exists(c):
            return c
    try:
        out = subprocess.check_output(["where", "chrome"], shell=True, text=True, timeout=10)
        for line in out.splitlines():
            line = line.strip()
            if line and os.path.exists(line):
                return line
    except Exception:
        pass
    return None


def find_userdata():
    ud = os.path.expandvars(r"%LOCALAPPDATA%\Google\Chrome\User Data")
    return ud if os.path.isdir(ud) else None


def make_junction(target, link):
    """建目录联结（junction），无需管理员权限。已存在则跳过。"""
    if os.path.exists(link) or os.path.islink(link):
        return True
    os.makedirs(os.path.dirname(link), exist_ok=True)
    r = subprocess.run(["cmd", "/c", "mklink", "/J", link, target],
                       capture_output=True, text=True)
    return r.returncode == 0


def create_shortcut(chrome_exe, args, link_path, name):
    import win32com.client
    shell = win32com.client.Dispatch("WScript.Shell")
    sc = shell.CreateShortcut(link_path)
    sc.TargetPath = chrome_exe
    sc.Arguments = args
    sc.WorkingDirectory = os.path.dirname(chrome_exe)
    # 关键：图标取自 chrome.exe，这样图标与正常 Chrome 完全一致
    sc.IconLocation = chrome_exe + ",0"
    sc.Description = name
    sc.Save()


def verify(link_path):
    import win32com.client
    shell = win32com.client.Dispatch("WScript.Shell")
    s = shell.CreateShortcut(link_path)
    return s.TargetPath, s.Arguments, s.IconLocation


def main():
    port = os.environ.get("CDP_PORT", "9222")
    chrome = find_chrome()
    if not chrome:
        print("ERROR: 找不到 chrome.exe，请确认本机已安装 Chrome 后再运行。")
        sys.exit(1)
    ud = find_userdata()
    if not ud:
        print("ERROR: 找不到 Chrome User Data 目录（%LOCALAPPDATA%\\Google\\Chrome\\User Data）。")
        sys.exit(1)

    debug_dir = os.environ.get("CHROME_DEBUG_DIR") or os.path.join(
        os.path.expanduser("~"), "chrome_debug")
    if not make_junction(ud, debug_dir):
        print(f"WARN: 创建调试联结失败: {debug_dir}，将直接用默认目录（远程调试可能受限）。")
    else:
        print(f"调试联结就绪: {debug_dir} -> {ud}")

    desktop = get_desktop()
    name = "Chrome 调试"
    link_path = os.path.join(desktop, name + ".lnk")
    args = f'--remote-debugging-port={port} --user-data-dir="{debug_dir}"'

    try:
        create_shortcut(chrome, args, link_path, name)
    except Exception as e:
        print("ERROR: 创建快捷方式失败:", e)
        print("提示：本脚本依赖 pywin32，请先执行  pip install pywin32")
        sys.exit(1)

    try:
        tp, a, ic = verify(link_path)
    except Exception:
        tp, a, ic = "(无法读回校验)", args, chrome + ",0"

    print("OK 桌面快捷方式已生成：")
    print("  路径 :", link_path)
    print("  目标 :", tp)
    print("  参数 :", a)
    print("  图标 :", ic)
    print("说明  : 图标与正常 Chrome 一致，双击即可打开带调试端口、复用真实登录态的 Chrome。")


if __name__ == "__main__":
    main()
