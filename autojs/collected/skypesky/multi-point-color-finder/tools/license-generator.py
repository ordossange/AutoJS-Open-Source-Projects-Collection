#!/usr/bin/env python3
"""
License Generator Tool - 图形化许可证生成工具

功能：
1. 生成 RSA 密钥对
2. 生成许可证
3. 验证许可证

依赖：Python 3.x (内置 tkinter)
运行：python3 license-generator.py
"""

import tkinter as tk
from tkinter import ttk, messagebox, filedialog
import os
import base64
import hashlib
import struct
import time
from datetime import datetime

# RSA 简单实现（用于演示）
# 实际项目中请使用 rsa 库: pip install rsa
try:
    import rsa
    HAS_RSA_LIB = True
except ImportError:
    HAS_RSA_LIB = False
    # 内置简化实现
    pass


class LicenseGenerator:
    """许可证生成器核心类"""

    # 有效期选项（天数）
    DURATION_OPTIONS = {
        "1 天": 1,
        "1 个月": 30,
        "6 个月": 180,
        "1 年": 365,
    }

    def __init__(self):
        self.private_key = None
        self.public_key = None

    def generate_keypair(self):
        """生成 RSA 密钥对"""
        if HAS_RSA_LIB:
            self.public_key, self.private_key = rsa.newkeys(2048)
            return True
        else:
            messagebox.showerror("错误", "请安装 rsa 库: pip install rsa")
            return False

    def load_private_key(self, filepath):
        """加载私钥"""
        try:
            with open(filepath, 'rb') as f:
                key_data = f.read()
            if HAS_RSA_LIB:
                self.private_key = rsa.PrivateKey.load_pkcs1(key_data)
                self.public_key = rsa.PublicKey.load_pkcs1(
                    self.private_key.save_pkcs1().split(b'-----BEGIN RSA PUBLIC KEY-----')[0] +
                    b'-----BEGIN RSA PUBLIC KEY-----\n' +
                    self.private_key.save_pkcs1().split(b'-----END RSA PUBLIC KEY-----')[1]
                )
                # 简化处理
                self.private_key = rsa.PrivateKey.load_pkcs1(key_data)
            return True
        except Exception as e:
            messagebox.showerror("错误", f"加载私钥失败: {e}")
            return False

    def save_private_key(self, filepath):
        """保存私钥"""
        if not self.private_key:
            messagebox.showerror("错误", "没有可保存的私钥")
            return False
        try:
            with open(filepath, 'wb') as f:
                f.write(self.private_key.save_pkcs1())
            return True
        except Exception as e:
            messagebox.showerror("错误", f"保存私钥失败: {e}")
            return False

    def save_public_key(self, filepath):
        """保存公钥"""
        if not self.public_key:
            messagebox.showerror("错误", "没有可保存的公钥")
            return False
        try:
            with open(filepath, 'wb') as f:
                f.write(self.public_key.save_pkcs1())
            return True
        except Exception as e:
            messagebox.showerror("错误", f"保存公钥失败: {e}")
            return False

    def generate_license(self, device_id, duration_days):
        """生成许可证"""
        if not self.private_key:
            messagebox.showerror("错误", "请先加载或生成私钥")
            return None

        try:
            # 创建时间戳（秒级）
            create_timestamp = int(time.time())

            # 构造签名字符串
            message = f"{device_id}:{create_timestamp}:{duration_days}"

            # RSA-SHA256 签名
            if HAS_RSA_LIB:
                signature = rsa.sign(message.encode('utf-8'), self.private_key, 'SHA-256')
                license_str = base64.b64encode(signature).decode('ascii')
            else:
                messagebox.showerror("错误", "需要安装 rsa 库")
                return None

            return {
                'message': message,
                'license': license_str,
                'create_time': create_timestamp,
                'duration_days': duration_days,
                'expire_time': create_timestamp + duration_days * 24 * 3600,
            }
        except Exception as e:
            messagebox.showerror("错误", f"生成许可证失败: {e}")
            return None

    def verify_license(self, device_id, license_str, public_key_pem=None):
        """验证许可证"""
        try:
            signature = base64.b64decode(license_str)

            # 获取公钥
            if public_key_pem:
                pub_key = rsa.PublicKey.load_pkcs1(public_key_pem)
            elif self.public_key:
                pub_key = self.public_key
            else:
                messagebox.showerror("错误", "没有可用的公钥")
                return None

            # 需要尝试多种时间戳组合来验证
            now = int(time.time())

            # 尝试不同的有效期
            for days in [1, 30, 180, 365]:
                # 尝试当前时间和过去7天内的时间戳
                for offset in [0, -3600, -7200, -21600, -43200, -86400, -172800, -259200, -432000, -604800]:
                    ts = now + offset
                    message = f"{device_id}:{ts}:{days}"
                    try:
                        if HAS_RSA_LIB:
                            result = rsa.verify(message.encode('utf-8'), signature, pub_key)
                            if result == 'SHA-256':
                                return {
                                    'valid': True,
                                    'message': message,
                                    'timestamp': ts,
                                    'days': days,
                                    'expire_time': ts + days * 24 * 3600,
                                }
                    except:
                        continue

            return {'valid': False, 'error': '验证失败 - 时间戳超出范围或许可证无效'}
        except Exception as e:
            return {'valid': False, 'error': f'验证失败: {e}'}


class LicenseGeneratorGUI:
    """图形界面主类"""

    def __init__(self):
        self.root = tk.Tk()
        self.root.title("许可证生成工具 v1.0")
        self.root.geometry("700x550")
        self.root.resizable(True, True)

        self.generator = LicenseGenerator()
        self.current_license = None

        self.create_widgets()

    def create_widgets(self):
        """创建所有控件"""
        # 创建选项卡
        notebook = ttk.Notebook(self.root)
        notebook.pack(fill='both', expand=True, padx=10, pady=10)

        # Tab 1: 生成许可证
        self.tab_generate = ttk.Frame(notebook)
        notebook.add(self.tab_generate, text="生成许可证")
        self.create_generate_tab()

        # Tab 2: 验证许可证
        self.tab_verify = ttk.Frame(notebook)
        notebook.add(self.tab_verify, text="验证许可证")
        self.create_verify_tab()

        # Tab 3: 密钥管理
        self.tab_keys = ttk.Frame(notebook)
        notebook.add(self.tab_keys, text="密钥管理")
        self.create_keys_tab()

        # 状态栏
        self.statusbar = tk.Label(self.root, text="就绪", bd=1, relief=tk.SUNKEN, anchor=tk.W)
        self.statusbar.pack(side=tk.BOTTOM, fill=tk.X)

    def create_generate_tab(self):
        """创建生成许可证选项卡"""
        frame = ttk.Frame(self.tab_generate, padding="20")
        frame.pack(fill='both', expand=True)

        # 私钥选择
        ttk.Label(frame, text="私钥文件:").grid(row=0, column=0, sticky=tk.W, pady=5)
        self.key_path_var = tk.StringVar(value="private.pem")
        ttk.Entry(frame, textvariable=self.key_path_var, width=50).grid(row=0, column=1, pady=5, padx=5)
        ttk.Button(frame, text="浏览...", command=self.browse_key_file).grid(row=0, column=2, pady=5)

        # 设备ID
        ttk.Label(frame, text="设备ID:").grid(row=1, column=0, sticky=tk.W, pady=5)
        self.device_id_var = tk.StringVar()
        ttk.Entry(frame, textvariable=self.device_id_var, width=50).grid(row=1, column=1, columnspan=2, pady=5)

        # 有效期
        ttk.Label(frame, text="有效期:").grid(row=2, column=0, sticky=tk.W, pady=5)
        self.duration_var = tk.StringVar(value="1 天")
        duration_combo = ttk.Combobox(frame, textvariable=self.duration_var,
                                       values=list(LicenseGenerator.DURATION_OPTIONS.keys()),
                                       state='readonly', width=20)
        duration_combo.grid(row=2, column=1, sticky=tk.W, pady=5)

        # 生成按钮
        ttk.Button(frame, text="生成许可证", command=self.generate_license_action).grid(
            row=3, column=0, columnspan=3, pady=20)

        # 分隔线
        ttk.Separator(frame, orient='horizontal').grid(row=4, column=0, columnspan=3, sticky='ew', pady=10)

        # 生成的许可证显示
        ttk.Label(frame, text="生成的许可证:").grid(row=5, column=0, sticky=tk.NW, pady=5)
        self.license_text = tk.Text(frame, height=8, width=60, wrap=tk.WORD)
        self.license_text.grid(row=5, column=1, columnspan=2, pady=5)

        # 复制按钮
        ttk.Button(frame, text="复制到剪贴板", command=self.copy_license).grid(
            row=6, column=1, sticky=tk.E, pady=5)

        # 信息显示
        self.info_label = tk.Label(frame, text="", foreground="blue", wraplength=500)
        self.info_label.grid(row=7, column=0, columnspan=3, pady=10)

    def create_verify_tab(self):
        """创建验证许可证选项卡"""
        frame = ttk.Frame(self.tab_verify, padding="20")
        frame.pack(fill='both', expand=True)

        # 设备ID
        ttk.Label(frame, text="设备ID:").grid(row=0, column=0, sticky=tk.W, pady=5)
        self.verify_device_id_var = tk.StringVar()
        ttk.Entry(frame, textvariable=self.verify_device_id_var, width=50).grid(row=0, column=1, columnspan=2, pady=5)

        # 公钥文件（可选）
        ttk.Label(frame, text="公钥文件(可选):").grid(row=1, column=0, sticky=tk.W, pady=5)
        self.verify_pubkey_var = tk.StringVar()
        ttk.Entry(frame, textvariable=self.verify_pubkey_var, width=50).grid(row=1, column=1, pady=5, padx=5)
        ttk.Button(frame, text="浏览...", command=self.browse_pubkey_file).grid(row=1, column=2, pady=5)

        # 许可证字符串
        ttk.Label(frame, text="许可证:").grid(row=2, column=0, sticky=tk.NW, pady=5)
        self.verify_license_text = tk.Text(frame, height=6, width=60, wrap=tk.WORD)
        self.verify_license_text.grid(row=2, column=1, columnspan=2, pady=5)

        # 验证按钮
        ttk.Button(frame, text="验证", command=self.verify_license_action).grid(
            row=3, column=0, columnspan=3, pady=20)

        # 结果显示
        self.verify_result_text = tk.Text(frame, height=8, width=60, wrap=tk.WORD)
        self.verify_result_text.grid(row=4, column=0, columnspan=3, pady=5)

    def create_keys_tab(self):
        """创建密钥管理选项卡"""
        frame = ttk.Frame(self.tab_keys, padding="20")
        frame.pack(fill='both', expand=True)

        # 说明
        info_text = """密钥管理

1. 生成新密钥对：
   - 点击"生成新密钥对"按钮
   - 私钥会自动保存到选定的文件

2. 加载现有密钥：
   - 在生成许可证选项卡中输入私钥文件路径
   - 程序会自动加载

注意：请妥善保管您的私钥！任何拥有私钥的人都可以生成有效的许可证。"""
        ttk.Label(frame, text=info_text, justify=tk.LEFT, wraplength=600).pack(pady=20)

        # 生成密钥按钮
        ttk.Button(frame, text="生成新密钥对 (RSA-2048)", command=self.generate_keys_action).pack(pady=10)

        # 状态显示
        self.keys_status = tk.Label(frame, text="", foreground="green")
        self.keys_status.pack(pady=10)

    def browse_key_file(self):
        """浏览私钥文件"""
        filename = filedialog.askopenfilename(
            title="选择私钥文件",
            filetypes=[("PEM files", "*.pem"), ("All files", "*.*")]
        )
        if filename:
            self.key_path_var.set(filename)

    def browse_pubkey_file(self):
        """浏览公钥文件"""
        filename = filedialog.askopenfilename(
            title="选择公钥文件",
            filetypes=[("PEM files", "*.pem"), ("All files", "*.*")]
        )
        if filename:
            self.verify_pubkey_var.set(filename)

    def generate_license_action(self):
        """生成许可证操作"""
        key_path = self.key_path_var.get().strip()
        device_id = self.device_id_var.get().strip()
        duration_str = self.duration_var.get()

        if not key_path:
            messagebox.showerror("错误", "请输入私钥文件路径")
            return

        if not device_id:
            messagebox.showerror("错误", "请输入设备ID")
            return

        # 尝试加载私钥
        if not os.path.exists(key_path):
            messagebox.showerror("错误", f"私钥文件不存在: {key_path}")
            return

        # 加载私钥
        self.generator.load_private_key(key_path)

        # 获取有效期天数
        duration_days = LicenseGenerator.DURATION_OPTIONS.get(duration_str, 1)

        # 生成许可证
        result = self.generator.generate_license(device_id, duration_days)

        if result:
            self.current_license = result['license']
            self.license_text.delete(1.0, tk.END)
            self.license_text.insert(1.0, result['license'])

            # 显示信息
            expire_dt = datetime.fromtimestamp(result['expire_time'])
            info = f"""签名消息: {result['message']}
创建时间: {datetime.fromtimestamp(result['create_time'])}
过期时间: {expire_dt.strftime('%Y-%m-%d %H:%M:%S')}
有效期: {result['duration_days']} 天"""
            self.info_label.config(text=info)
            self.statusbar.config(text="许可证生成成功！")

    def copy_license(self):
        """复制许可证到剪贴板"""
        if self.current_license:
            self.root.clipboard_clear()
            self.root.clipboard_append(self.current_license)
            self.statusbar.config(text="已复制到剪贴板！")
            messagebox.showinfo("成功", "许可证已复制到剪贴板！")
        else:
            messagebox.showwarning("警告", "没有可复制的许可证")

    def verify_license_action(self):
        """验证许可证操作"""
        device_id = self.verify_device_id_var.get().strip()
        license_str = self.verify_license_text.get(1.0, tk.END).strip()

        if not device_id:
            messagebox.showerror("错误", "请输入设备ID")
            return

        if not license_str:
            messagebox.showerror("错误", "请输入许可证")
            return

        # 获取公钥
        pub_key_pem = None
        pubkey_path = self.verify_pubkey_var.get().strip()
        if pubkey_path and os.path.exists(pubkey_path):
            with open(pubkey_path, 'rb') as f:
                pub_key_pem = f.read()

        # 验证
        result = self.generator.verify_license(device_id, license_str, pub_key_pem)

        self.verify_result_text.delete(1.0, tk.END)
        if result and result.get('valid'):
            expire_dt = datetime.fromtimestamp(result['expire_time'])
            info = f"""✅ 验证成功！

签名消息: {result['message']}
创建时间: {datetime.fromtimestamp(result['timestamp'])}
过期时间: {expire_dt.strftime('%Y-%m-%d %H:%M:%S')}
有效期: {result['days']} 天"""
            self.verify_result_text.insert(1.0, info)
            self.statusbar.config(text="许可证验证成功！")
        else:
            error = result.get('error', '未知错误') if result else '验证失败'
            self.verify_result_text.insert(1.0, f"❌ 验证失败\n\n{error}")
            self.statusbar.config(text="许可证验证失败！")

    def generate_keys_action(self):
        """生成密钥对操作"""
        if not HAS_RSA_LIB:
            messagebox.showerror("错误", "需要安装 rsa 库\n请运行: pip install rsa")
            return

        # 选择保存位置
        filename = filedialog.asksaveasfilename(
            title="保存私钥",
            defaultextension=".pem",
            filetypes=[("PEM files", "*.pem"), ("All files", "*.*")],
            initialfile="private.pem"
        )

        if not filename:
            return

        try:
            # 生成密钥对
            self.generator.generate_keypair()

            # 保存私钥
            self.generator.save_private_key(filename)

            # 保存公钥
            pub_filename = filename.replace('.pem', '_public.pem')
            self.generator.save_public_key(pub_filename)

            self.keys_status.config(
                text=f"✅ 密钥对已生成！\n私钥: {filename}\n公钥: {pub_filename}",
                foreground="green"
            )
            self.statusbar.config(text="密钥对生成成功！")
            messagebox.showinfo("成功", f"密钥对已生成！\n\n私钥: {filename}\n公钥: {pub_filename}")

            # 更新生成选项卡中的路径
            self.key_path_var.set(filename)

        except Exception as e:
            messagebox.showerror("错误", f"生成密钥失败: {e}")

    def run(self):
        """运行程序"""
        self.root.mainloop()


def main():
    """主函数"""
    # 检查依赖
    if not HAS_RSA_LIB:
        print("提示: 为了完整功能，请安装 rsa 库:")
        print("  pip install rsa")
        print()

    # 启动 GUI
    app = LicenseGeneratorGUI()
    app.run()


if __name__ == "__main__":
    main()
