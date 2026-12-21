#!/usr/bin/env python3
"""
Markdown to HTML converter for docs directory
"""
import os
import re
from pathlib import Path

def convert_md_to_html(md_content, title="文档"):
    """Convert Markdown content to HTML"""
    
    # Escape HTML entities in code blocks first
    def protect_code_blocks(text):
        code_blocks = []
        def save_code(match):
            code_blocks.append(match.group(0))
            return f"___CODE_BLOCK_{len(code_blocks)-1}___"
        text = re.sub(r'```[\s\S]*?```', save_code, text)
        text = re.sub(r'`[^`\n]+`', save_code, text)
        return text, code_blocks
    
    def restore_code_blocks(text, code_blocks):
        for i, block in enumerate(code_blocks):
            text = text.replace(f"___CODE_BLOCK_{i}___", block)
        return text
    
    html_content, code_blocks = protect_code_blocks(md_content)
    
    # Headers
    html_content = re.sub(r'^######\s+(.+)$', r'<h6>\1</h6>', html_content, flags=re.MULTILINE)
    html_content = re.sub(r'^#####\s+(.+)$', r'<h5>\1</h5>', html_content, flags=re.MULTILINE)
    html_content = re.sub(r'^####\s+(.+)$', r'<h4>\1</h4>', html_content, flags=re.MULTILINE)
    html_content = re.sub(r'^###\s+(.+)$', r'<h3>\1</h3>', html_content, flags=re.MULTILINE)
    html_content = re.sub(r'^##\s+(.+)$', r'<h2>\1</h2>', html_content, flags=re.MULTILINE)
    html_content = re.sub(r'^#\s+(.+)$', r'<h1>\1</h1>', html_content, flags=re.MULTILINE)
    
    # Restore code blocks
    html_content = restore_code_blocks(html_content, code_blocks)
    
    # Code blocks with language
    def convert_code_block(match):
        lang = match.group(1) or ''
        code = match.group(2)
        code = code.replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;')
        return f'<pre><code class="language-{lang}">{code}</code></pre>'
    
    html_content = re.sub(r'```(\w*)\n([\s\S]*?)```', convert_code_block, html_content)
    
    # Inline code
    html_content = re.sub(r'`([^`\n]+)`', r'<code>\1</code>', html_content)
    
    # Bold
    html_content = re.sub(r'\*\*(.+?)\*\*', r'<strong>\1</strong>', html_content)
    html_content = re.sub(r'__(.+?)__', r'<strong>\1</strong>', html_content)
    
    # Italic
    html_content = re.sub(r'\*(.+?)\*', r'<em>\1</em>', html_content)
    html_content = re.sub(r'_(.+?)_', r'<em>\1</em>', html_content)
    
    # Links
    html_content = re.sub(r'\[([^\]]+)\]\(([^\)]+)\)', r'<a href="\2">\1</a>', html_content)
    
    # Images
    html_content = re.sub(r'!\[([^\]]*)\]\(([^\)]+)\)', r'<img src="\2" alt="\1">', html_content)
    
    # Unordered lists
    def convert_ul(text):
        lines = text.split('\n')
        result = []
        in_list = False
        
        for line in lines:
            if re.match(r'^[\*\-]\s+', line):
                if not in_list:
                    result.append('<ul>')
                    in_list = True
                content = re.sub(r'^[\*\-]\s+', '', line)
                result.append(f'<li>{content}</li>')
            else:
                if in_list:
                    result.append('</ul>')
                    in_list = False
                result.append(line)
        
        if in_list:
            result.append('</ul>')
        
        return '\n'.join(result)
    
    html_content = convert_ul(html_content)
    
    # Horizontal rules
    html_content = re.sub(r'^---+$', '<hr>', html_content, flags=re.MULTILINE)
    html_content = re.sub(r'^\*\*\*+$', '<hr>', html_content, flags=re.MULTILINE)
    
    # Blockquotes
    html_content = re.sub(r'^>\s+(.+)$', r'<blockquote>\1</blockquote>', html_content, flags=re.MULTILINE)
    
    # Paragraphs
    paragraphs = html_content.split('\n\n')
    html_paragraphs = []
    for para in paragraphs:
        para = para.strip()
        if para and not any(para.startswith(tag) for tag in ['<h', '<ul', '<ol', '<pre', '<hr', '<blockquote']):
            para = f'<p>{para}</p>'
        html_paragraphs.append(para)
    
    html_content = '\n'.join(html_paragraphs)
    
    # Line breaks
    html_content = html_content.replace('\n', '<br>\n')
    
    return html_content

def create_html_page(content, title, sidebar_html=""):
    """Create full HTML page with styling - optimized for Android"""
    return f"""<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=5.0, user-scalable=yes">
    <meta name="color-scheme" content="light dark">
    <title>{title}</title>
    <style>
        * {{
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            -webkit-tap-highlight-color: transparent;
        }}
        
        body {{
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, "Noto Sans", sans-serif, "Apple Color Emoji", "Segoe UI Emoji";
            line-height: 1.7;
            color: #333;
            background: #f5f5f5;
            font-size: 16px;
            -webkit-font-smoothing: antialiased;
        }}
        
        .menu-toggle {{
            display: none;
            position: fixed;
            top: 15px;
            left: 15px;
            z-index: 1001;
            background: #3498db;
            color: white;
            border: none;
            width: 44px;
            height: 44px;
            border-radius: 8px;
            font-size: 24px;
            cursor: pointer;
            box-shadow: 0 2px 8px rgba(0,0,0,0.3);
            touch-action: manipulation;
        }}
        
        .container {{
            display: flex;
            max-width: 1400px;
            margin: 0 auto;
            background: white;
            min-height: 100vh;
        }}
        
        .sidebar {{
            width: 280px;
            background: #2c3e50;
            color: white;
            padding: 20px;
            overflow-y: auto;
            position: sticky;
            top: 0;
            height: 100vh;
        }}
        
        .sidebar h2 {{
            margin-bottom: 20px;
            color: #3498db;
            font-size: 22px;
            font-weight: 600;
        }}
        
        .sidebar ul {{
            list-style: none;
        }}
        
        .sidebar li {{
            margin: 6px 0;
        }}
        
        .sidebar a {{
            color: #ecf0f1;
            text-decoration: none;
            display: block;
            padding: 10px 12px;
            border-radius: 6px;
            transition: background 0.2s;
            font-size: 15px;
            min-height: 44px;
            display: flex;
            align-items: center;
        }}
        
        .sidebar a:active {{
            background: #34495e;
        }}
        
        .content {{
            flex: 1;
            padding: 30px 20px;
            max-width: 900px;
        }}
        
        h1 {{
            color: #2c3e50;
            margin: 20px 0 16px;
            padding-bottom: 10px;
            border-bottom: 3px solid #3498db;
            font-size: 28px;
            line-height: 1.3;
        }}
        
        h2 {{
            color: #34495e;
            margin: 24px 0 12px;
            font-size: 24px;
            line-height: 1.3;
        }}
        
        h3 {{
            color: #34495e;
            margin: 20px 0 10px;
            font-size: 20px;
            line-height: 1.4;
        }}
        
        h4 {{
            color: #555;
            margin: 16px 0 8px;
            font-size: 18px;
        }}
        
        h5, h6 {{
            color: #666;
            margin: 14px 0 8px;
            font-size: 16px;
        }}
        
        p {{
            margin: 12px 0;
            line-height: 1.7;
            font-size: 16px;
        }}
        
        code {{
            background: #f4f4f4;
            padding: 3px 8px;
            border-radius: 4px;
            font-family: "Consolas", "Monaco", "Courier New", monospace;
            font-size: 15px;
            color: #e74c3c;
            word-break: break-word;
        }}
        
        pre {{
            background: #2d2d2d;
            color: #f8f8f2;
            padding: 16px;
            border-radius: 8px;
            overflow-x: auto;
            margin: 16px 0;
            line-height: 1.5;
            -webkit-overflow-scrolling: touch;
        }}
        
        pre code {{
            background: none;
            color: inherit;
            padding: 0;
            font-size: 14px;
            word-break: normal;
        }}
        
        ul, ol {{
            margin: 14px 0;
            padding-left: 28px;
        }}
        
        li {{
            margin: 8px 0;
            line-height: 1.6;
        }}
        
        a {{
            color: #3498db;
            text-decoration: none;
            word-break: break-word;
        }}
        
        a:active {{
            color: #2980b9;
        }}
        
        hr {{
            border: none;
            border-top: 2px solid #eee;
            margin: 24px 0;
        }}
        
        blockquote {{
            border-left: 4px solid #3498db;
            padding-left: 16px;
            margin: 16px 0;
            color: #555;
            background: #f9f9f9;
            padding: 12px 16px;
            border-radius: 0 6px 6px 0;
        }}
        
        table {{
            width: 100%;
            border-collapse: collapse;
            margin: 16px 0;
            font-size: 15px;
            overflow-x: auto;
            display: block;
        }}
        
        th, td {{
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }}
        
        th {{
            background: #3498db;
            color: white;
            font-weight: 600;
        }}
        
        img {{
            max-width: 100%;
            height: auto;
            margin: 16px 0;
            border-radius: 6px;
        }}
        
        .back-to-top {{
            position: fixed;
            bottom: 20px;
            right: 20px;
            background: #3498db;
            color: white;
            width: 48px;
            height: 48px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            opacity: 0;
            transition: opacity 0.3s;
            font-size: 24px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.3);
            z-index: 999;
            touch-action: manipulation;
        }}
        
        .back-to-top.show {{
            opacity: 1;
        }}
        
        .back-to-top:active {{
            background: #2980b9;
            transform: scale(0.95);
        }}
        
        /* Mobile optimizations */
        @media (max-width: 768px) {{
            .menu-toggle {{
                display: block;
            }}
            
            .container {{
                flex-direction: column;
            }}
            
            .sidebar {{
                position: fixed;
                top: 0;
                left: -100%;
                width: 80%;
                max-width: 300px;
                height: 100vh;
                z-index: 1000;
                transition: left 0.3s ease;
                box-shadow: 2px 0 8px rgba(0,0,0,0.2);
            }}
            
            .sidebar.active {{
                left: 0;
            }}
            
            .sidebar-overlay {{
                position: fixed;
                top: 0;
                left: 0;
                right: 0;
                bottom: 0;
                background: rgba(0,0,0,0.5);
                z-index: 999;
                display: none;
            }}
            
            .sidebar-overlay.active {{
                display: block;
            }}
            
            .content {{
                padding: 70px 16px 20px;
                width: 100%;
            }}
            
            h1 {{
                font-size: 24px;
            }}
            
            h2 {{
                font-size: 20px;
            }}
            
            h3 {{
                font-size: 18px;
            }}
            
            h4 {{
                font-size: 16px;
            }}
            
            pre {{
                padding: 12px;
                font-size: 13px;
                margin: 12px -8px;
                border-radius: 6px;
            }}
            
            code {{
                font-size: 14px;
            }}
            
            .back-to-top {{
                bottom: 16px;
                right: 16px;
                width: 44px;
                height: 44px;
            }}
        }}
        
        /* Dark mode support */
        @media (prefers-color-scheme: dark) {{
            body {{
                background: #1a1a1a;
                color: #e0e0e0;
            }}
            
            .container {{
                background: #2d2d2d;
            }}
            
            .content {{
                color: #e0e0e0;
            }}
            
            h1, h2, h3 {{
                color: #e0e0e0;
            }}
            
            h4, h5, h6 {{
                color: #c0c0c0;
            }}
            
            code {{
                background: #3a3a3a;
                color: #ff6b6b;
            }}
            
            hr {{
                border-top-color: #444;
            }}
            
            blockquote {{
                background: #3a3a3a;
                color: #c0c0c0;
            }}
            
            th, td {{
                border-color: #444;
            }}
        }}
    </style>
</head>
<body>
    <button class="menu-toggle" onclick="toggleSidebar()">☰</button>
    <div class="sidebar-overlay" onclick="toggleSidebar()"></div>
    <div class="container">
        <div class="sidebar">
            <h2>API 文档</h2>
            {sidebar_html}
        </div>
        <div class="content">
            {content}
        </div>
    </div>
    <div class="back-to-top" onclick="window.scrollTo({{top: 0, behavior: 'smooth'}})">↑</div>
    <script>
        function toggleSidebar() {{
            const sidebar = document.querySelector('.sidebar');
            const overlay = document.querySelector('.sidebar-overlay');
            sidebar.classList.toggle('active');
            overlay.classList.toggle('active');
        }}
        
        // Show/hide back to top button
        window.addEventListener('scroll', function() {{
            const backToTop = document.querySelector('.back-to-top');
            if (window.pageYOffset > 300) {{
                backToTop.classList.add('show');
            }} else {{
                backToTop.classList.remove('show');
            }}
        }});
        
        // Auto close sidebar on link click (mobile)
        document.querySelectorAll('.sidebar a').forEach(link => {{
            link.addEventListener('click', function() {{
                if (window.innerWidth <= 768) {{
                    toggleSidebar();
                }}
            }});
        }});
        
        // Smooth scroll for anchor links
        document.querySelectorAll('a[href^="#"]').forEach(anchor => {{
            anchor.addEventListener('click', function (e) {{
                e.preventDefault();
                const target = document.querySelector(this.getAttribute('href'));
                if (target) {{
                    target.scrollIntoView({{ behavior: 'smooth' }});
                }}
            }});
        }});
    </script>
</body>
</html>"""

def generate_sidebar(docs_dir):
    """Generate sidebar navigation from markdown files"""
    md_files = sorted([f for f in os.listdir(docs_dir) if f.endswith('.md') and f not in ['README.md', '_sidebar.md', 'repomix-output.md']])
    
    sidebar_html = '<ul>'
    for filename in md_files:
        title = filename.replace('-api.md', '').replace('.md', '').title()
        html_filename = filename.replace('.md', '.html')
        sidebar_html += f'<li><a href="{html_filename}">{title}</a></li>'
    sidebar_html += '</ul>'
    
    return sidebar_html

def convert_docs():
    """Convert all markdown files to HTML"""
    docs_dir = Path('docs')
    output_dir = Path('docs-html')
    
    # Create output directory
    output_dir.mkdir(exist_ok=True)
    
    # Generate sidebar
    sidebar_html = generate_sidebar(docs_dir)
    
    # Convert each markdown file
    md_files = [f for f in docs_dir.glob('*.md') if f.name not in ['_sidebar.md', 'repomix-output.md']]
    
    for md_file in md_files:
        print(f"Converting {md_file.name}...")
        
        try:
            with open(md_file, 'r', encoding='utf-8') as f:
                md_content = f.read()
            
            # Extract title from first heading or filename
            title_match = re.search(r'^#\s+(.+)$', md_content, re.MULTILINE)
            title = title_match.group(1) if title_match else md_file.stem.replace('-', ' ').title()
            
            # Convert markdown to HTML
            html_content = convert_md_to_html(md_content, title)
            
            # Create full HTML page
            full_html = create_html_page(html_content, title, sidebar_html)
            
            # Write to output file
            output_file = output_dir / md_file.name.replace('.md', '.html')
            with open(output_file, 'w', encoding='utf-8') as f:
                f.write(full_html)
            
            print(f"[OK] Created {output_file.name}")
        
        except Exception as e:
            print(f"[ERROR] Error converting {md_file.name}: {e}")
    
    # Create index.html
    index_content = f"""<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>RichAuto API 文档</title>
    <style>
        body {{
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
            max-width: 1200px;
            margin: 0 auto;
            padding: 40px 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }}
        .container {{
            background: white;
            border-radius: 12px;
            padding: 40px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.2);
        }}
        h1 {{
            color: #2c3e50;
            text-align: center;
            margin-bottom: 10px;
            font-size: 48px;
        }}
        .subtitle {{
            text-align: center;
            color: #7f8c8d;
            margin-bottom: 40px;
            font-size: 18px;
        }}
        .api-grid {{
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 20px;
            margin-top: 30px;
        }}
        .api-card {{
            background: #f8f9fa;
            padding: 20px;
            border-radius: 8px;
            text-decoration: none;
            color: #2c3e50;
            transition: all 0.3s;
            border: 2px solid transparent;
        }}
        .api-card:hover {{
            transform: translateY(-5px);
            box-shadow: 0 5px 20px rgba(0,0,0,0.1);
            border-color: #3498db;
        }}
        .api-card h3 {{
            color: #3498db;
            margin: 0 0 10px 0;
            font-size: 20px;
        }}
        .api-card p {{
            color: #7f8c8d;
            margin: 0;
            font-size: 14px;
        }}
        .footer {{
            text-align: center;
            margin-top: 40px;
            color: #95a5a6;
            font-size: 14px;
        }}
    </style>
</head>
<body>
    <div class="container">
        <h1>RichAuto API 文档</h1>
        <p class="subtitle">AutoJS6 增强版 - 完整 API 参考手册</p>
        <div class="api-grid">
"""
    
    # Add API cards
    api_docs = {
        'app-api.html': ('App API', '应用管理、启动和信息查询'),
        'automator-api.html': ('Automator API', '无障碍服务自动化'),
        'barcode-api.html': ('Barcode API', '条形码和二维码识别'),
        'base64-api.html': ('Base64 API', 'Base64 编码解码'),
        'colors-api.html': ('Colors API', '颜色处理和转换'),
        'console-api.html': ('Console API', '控制台日志输出'),
        'coordinates-api.html': ('Coordinates API', '坐标转换和处理'),
        'crypto-api.html': ('Crypto API', '加密解密功能'),
        'device-api.html': ('Device API', '设备信息查询'),
        'dialogs-api.html': ('Dialogs API', '对话框和输入'),
        'engines-api.html': ('Engines API', '脚本引擎管理'),
        'events-api.html': ('Events API', '事件监听和触发'),
        'files-api.html': ('Files API', '文件系统操作'),
        'floaty-api.html': ('Floaty API', '悬浮窗管理'),
        'global-api.html': ('Global API', '全局函数和工具'),
        'http-api.html': ('HTTP API', '网络请求'),
        'images-api.html': ('Images API', '图像处理和识别'),
        'jsox-api.html': ('JSOX API', 'JSON 扩展格式'),
        'keys-api.html': ('Keys API', '按键模拟'),
        'media-api.html': ('Media API', '媒体播放控制'),
        'notice-api.html': ('Notice API', '通知管理'),
        'ocr-api.html': ('OCR API', '文字识别'),
        'opencc-api.html': ('OpenCC API', '简繁转换'),
        'permissions-api.html': ('Permissions API', '权限管理'),
        'pinyin-api.html': ('Pinyin API', '拼音转换'),
        'plugins-api.html': ('Plugins API', '插件系统'),
        'recorder-api.html': ('Recorder API', '录音功能'),
        'scale-api.html': ('Scale API', '屏幕适配'),
        'sensors-api.html': ('Sensors API', '传感器访问'),
        'shell-api.html': ('Shell API', 'Shell 命令执行'),
        'shizuku-api.html': ('Shizuku API', 'Shizuku 服务'),
        'sqlite-api.html': ('SQLite API', '数据库操作'),
        'storages-api.html': ('Storages API', '本地存储'),
        'tasks-api.html': ('Tasks API', '定时任务'),
        'threads-api.html': ('Threads API', '多线程'),
        'timers-api.html': ('Timers API', '定时器'),
        'toast-api.html': ('Toast API', '消息提示'),
        'ui-api.html': ('UI API', '用户界面'),
        'web-api.html': ('Web API', 'WebView 控制'),
        'yolo-api.html': ('YOLO API', '物体检测识别'),
    }
    
    for filename, (title, desc) in api_docs.items():
        index_content += f"""
            <a href="{filename}" class="api-card">
                <h3>{title}</h3>
                <p>{desc}</p>
            </a>
"""
    
    index_content += """
        </div>
        <div class="footer">
            <p>© 2024 RichAuto - AutoJS6 Enhanced</p>
        </div>
    </div>
</body>
</html>
"""
    
    with open(output_dir / 'index.html', 'w', encoding='utf-8') as f:
        f.write(index_content)
    
    print(f"\n[OK] Conversion complete! Output directory: {output_dir}")
    print(f"[OK] Open {output_dir / 'index.html'} in your browser")

if __name__ == '__main__':
    convert_docs()
