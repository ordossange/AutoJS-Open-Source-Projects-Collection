# 云手机自动化数据采集技能

## 概述

本技能用于通过阿里云无影云手机实现抖音、视频号、微信公众号等平台的内容自动化采集。

## 核心架构

```
┌─────────────────────────────────────────────────────────────┐
│                    阿里云无影云手机 × 3                      │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐                  │
│  │ 云手机-1 │  │ 云手机-2 │  │ 云手机-3 │                  │
│  │ 抖音采集 │  │ 视频号   │  │ 公众号   │                  │
│  └──────────┘  └──────────┘  └──────────┘                  │
└────────────────────┬────────────────────────────────────────┘
                     │ ADB连接 (47.107.50.190:10001-10003)
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                  本地/云端控制脚本                           │
│  - cloud_phone_collector.py (Python + uiautomator2)         │
│  - autojs_douyin.js (AutoJS Pro 脚本)                       │
│  - wechat_monitor.js (微信公众号监听)                       │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                   数据存储 & 分析                            │
│  - GitHub (openclaw-real-estate)                            │
│  - JSON/Markdown 报告                                       │
└─────────────────────────────────────────────────────────────┘
```

## 前置条件

### 1. 阿里云配置

- **云手机实例**: 3台轻量型 (2c4g32G)
- **公网IP**: 47.107.50.190
- **端口映射**:
  - 10001 → 10.0.0.94:5555 (云手机1)
  - 10002 → 10.0.0.95:5555 (云手机2)
  - 10003 → 10.0.0.96:5555 (云手机3)
- **密钥对**: kp-jbz74a75ydd2xh05f

### 2. 本地环境

```bash
# 安装ADB
brew install android-platform-tools  # macOS
apt-get install adb                  # Linux

# 安装Python依赖
pip3 install uiautomator2 pillow

# 初始化uiautomator2
python3 -m uiautomator2 init
```

## 连接云手机

### 建立ADB连接

```bash
# 连接3台云手机
adb connect 47.107.50.190:10001
adb connect 47.107.50.190:10002
adb connect 47.107.50.190:10003

# 查看设备状态
adb devices -l
```

**预期输出**:
```
List of devices attached
47.107.50.190:10001    device product:cloudphone model:AICP device:cloudphone
47.107.50.190:10002    device product:cloudphone model:AICP device:cloudphone
47.107.50.190:10003    device product:cloudphone model:AICP device:cloudphone
```

> ⚠️ **重要**: 首次连接会弹出"允许USB调试"对话框，需要在云手机屏幕上点击"允许"并勾选"始终允许"。

## 数据采集方案

### 方案1: 抖音数据采集 (AutoJS Pro)

#### 1.1 安装AutoJS Pro

```bash
# 下载AutoJS Pro APK
# 通过ADB安装到云手机
adb -s 47.107.50.190:10001 install autojs-pro.apk
```

#### 1.2 核心脚本 (autojs_douyin.js)

```javascript
/**
 * 抖音房产内容自动化采集脚本
 * 运行环境: AutoJS Pro
 */

// 配置
const CONFIG = {
    keywords: ["厦门楼市", "厦门房产", "厦门房价", "房产投资"],
    maxScrolls: 50,
    waitTime: 3000,
    savePath: "/sdcard/房产采集/",
    deviceId: "phone_01"
};

// 创建保存目录
function init() {
    if (!files.exists(CONFIG.savePath)) {
        files.createWithDirs(CONFIG.savePath);
    }
    // 开启无障碍服务
    auto.waitFor();
}

// 启动抖音
function launchDouyin() {
    app.launch("com.ss.android.ugc.aweme");
    sleep(CONFIG.waitTime * 2);
    
    // 处理弹窗
    handlePopups();
    return true;
}

// 处理弹窗
function handlePopups() {
    // 青少年模式
    if (text("我知道了").exists()) {
        text("我知道了").click();
        sleep(1000);
    }
    // 权限请求
    if (text("允许").exists()) {
        text("允许").click();
        sleep(1000);
    }
}

// 搜索关键词
function searchKeyword(keyword) {
    log("🔍 搜索: " + keyword);
    
    // 点击搜索按钮
    click(device.width * 0.9, device.height * 0.05);
    sleep(2000);
    
    // 输入关键词
    setText(keyword);
    sleep(1000);
    
    // 点击搜索
    text("搜索").click();
    sleep(CONFIG.waitTime);
    
    // 切换到"视频"标签
    if (text("视频").exists()) {
        text("视频").click();
        sleep(2000);
    }
}

// 采集视频信息
function collectVideoInfo() {
    let videos = [];
    
    for (let i = 0; i < CONFIG.maxScrolls; i++) {
        log(`滑动 ${i+1}/${CONFIG.maxScrolls}`);
        
        // 采集当前屏幕视频
        let items = id("com.ss.android.ugc.aweme:id/title").find();
        
        items.forEach(item => {
            try {
                let title = item.text();
                let author = item.parent().findOne(id("com.ss.android.ugc.aweme:id/nickname"));
                let authorName = author ? author.text() : "未知";
                let likes = item.parent().findOne(id("com.ss.android.ugc.aweme:id/like_count"));
                let likeCount = likes ? likes.text() : "0";
                
                let videoInfo = {
                    title: title,
                    author: authorName,
                    likes: likeCount,
                    timestamp: new Date().toISOString(),
                    device: CONFIG.deviceId
                };
                
                videos.push(videoInfo);
                log(`📹 ${authorName}: ${title.substring(0, 30)}...`);
                
            } catch (e) {
                log("采集错误: " + e);
            }
        });
        
        // 上滑
        swipe(device.width / 2, device.height * 0.8, 
              device.width / 2, device.height * 0.2, 500);
        sleep(2000 + random(0, 1000)); // 随机延迟防检测
    }
    
    return videos;
}

// 保存数据
function saveData(videos, keyword) {
    let filename = CONFIG.savePath + "douyin_" + keyword + "_" + 
                   new Date().toISOString().replace(/[:.]/g, "-") + ".json";
    
    let data = {
        platform: "douyin",
        keyword: keyword,
        device: CONFIG.deviceId,
        timestamp: new Date().toISOString(),
        count: videos.length,
        videos: videos
    };
    
    files.write(filename, JSON.stringify(data, null, 2));
    log("💾 已保存: " + filename);
    return filename;
}

// 上传数据到服务器 (可选)
function uploadData(filepath) {
    // 通过HTTP POST上传到本地服务器
    let url = "http://your-server:3000/upload";
    let res = http.postMultipart(url, {
        file: open(filepath)
    });
    log("上传结果: " + res.body.string());
}

// 主函数
function main() {
    log("=" * 50);
    log("🎬 抖音房产采集开始");
    log("=" * 50);
    
    init();
    launchDouyin();
    
    CONFIG.keywords.forEach(keyword => {
        log("\n📂 采集关键词: " + keyword);
        searchKeyword(keyword);
        let videos = collectVideoInfo();
        saveData(videos, keyword);
    });
    
    log("\n✅ 采集完成!");
    
    // 提示保存位置
    toast("数据已保存到: " + CONFIG.savePath);
}

// 运行
main();
```

#### 1.3 部署脚本

```bash
# 推送脚本到云手机
adb -s 47.107.50.190:10001 push autojs_douyin.js /sdcard/Scripts/

# 运行脚本 (通过AutoJS)
adb -s 47.107.50.190:10001 shell am start -n com.stardust.scriptproject/.MainActivity
```

### 方案2: 视频号数据采集

视频号较封闭，推荐两种方案：

#### 方案A: 无障碍服务 + 界面解析

```javascript
// wechat_video.js
function collectVideoChannels() {
    // 进入视频号
    click("发现");
    sleep(1000);
    click("视频号");
    sleep(3000);
    
    // 滑动采集
    for (let i = 0; i < 30; i++) {
        let videos = className("android.view.ViewGroup").find();
        videos.forEach(v => {
            let title = v.findOne(className("android.widget.TextView"));
            if (title && title.text().includes("房产")) {
                // 采集数据
                log(title.text());
            }
        });
        
        swipe(500, 1500, 500, 500, 500);
        sleep(2000);
    }
}
```

#### 方案B: 网页版采集 (更稳定)

通过搜狗微信/其他第三方网站采集公众号内容，避开移动端限制。

### 方案3: 微信公众号采集

#### 3.1 RSSHub + 搜狗方案 (已部署)

```python
# wechat_rss_collector.py
import feedparser
import json
from datetime import datetime

class WechatRSSCollector:
    def __init__(self, max_age_days=7):
        self.max_age_days = max_age_days
        
    def collect(self, account_name):
        url = f"http://127.0.0.1:1200/wechat/sogou/{account_name}"
        feed = feedparser.parse(url)
        
        articles = []
        for entry in feed.entries:
            article = {
                'title': entry.title,
                'link': entry.link,
                'published': entry.published,
                'summary': entry.get('summary', '')[:200]
            }
            articles.append(article)
        
        # 过滤近期文章
        recent = self.filter_recent(articles)
        return recent
    
    def filter_recent(self, articles):
        # 实现日期过滤逻辑
        from dateutil import parser
        from datetime import datetime, timedelta
        
        cutoff = datetime.now() - timedelta(days=self.max_age_days)
        recent = []
        
        for article in articles:
            try:
                pub_date = parser.parse(article['published'])
                if pub_date > cutoff:
                    recent.append(article)
            except:
                continue
        
        return recent
```

#### 3.2 云手机监听方案 (备用)

```javascript
// wechat_monitor.js
// 监听微信通知，自动采集新文章

events.observeNotification();
events.onNotification(function(n) {
    if (n.getPackageName() === "com.tencent.mm") {
        let text = n.getText();
        if (text && text.includes("公众号")) {
            // 点击通知进入
            n.click();
            sleep(2000);
            
            // 采集文章内容
            collectArticle();
        }
    }
});

function collectArticle() {
    let title = textMatches(/.*公众号.*/).findOne().text();
    let content = className("android.widget.TextView").find();
    
    // 保存到本地
    let data = {
        title: title,
        content: content,
        time: new Date().toISOString()
    };
    
    files.append("/sdcard/wechat_articles.json", JSON.stringify(data) + "\n");
}
```

## 自动化控制

### Python统一控制器

```python
#!/usr/bin/env python3
"""
云手机自动化统一控制器
管理多台设备的协同采集
"""

import uiautomator2 as u2
import json
import time
from datetime import datetime
from concurrent.futures import ThreadPoolExecutor

DEVICES = [
    {"name": "抖音采集机", "addr": "47.107.50.190:10001", "task": "douyin"},
    {"name": "视频号采集机", "addr": "47.107.50.190:10002", "task": "video"},
    {"name": "公众号采集机", "addr": "47.107.50.190:10003", "task": "wechat"},
]

class CloudPhoneController:
    def __init__(self, device_config):
        self.name = device_config["name"]
        self.addr = device_config["addr"]
        self.task = device_config["task"]
        self.d = None
        
    def connect(self):
        """连接设备"""
        try:
            self.d = u2.connect(self.addr)
            info = self.d.device_info
            print(f"✅ {self.name} 连接成功: {info['model']}")
            return True
        except Exception as e:
            print(f"❌ {self.name} 连接失败: {e}")
            return False
    
    def run_task(self):
        """执行采集任务"""
        if not self.d:
            return None
        
        print(f"🚀 {self.name} 开始执行任务: {self.task}")
        
        if self.task == "douyin":
            return self.collect_douyin()
        elif self.task == "video":
            return self.collect_video()
        elif self.task == "wechat":
            return self.collect_wechat()
        
        return None
    
    def collect_douyin(self):
        """抖音采集逻辑"""
        # 启动抖音
        self.d.app_start("com.ss.android.ugc.aweme")
        time.sleep(5)
        
        # 截图检查
        screenshot = self.d.screenshot()
        screenshot.save(f"douyin_{datetime.now().strftime('%Y%m%d_%H%M%S')}.png")
        
        # TODO: 实现完整采集逻辑
        return {"platform": "douyin", "status": "running"}
    
    def collect_video(self):
        """视频号采集逻辑"""
        # 启动微信
        self.d.app_start("com.tencent.mm")
        time.sleep(3)
        return {"platform": "video", "status": "running"}
    
    def collect_wechat(self):
        """公众号采集逻辑"""
        # 启动微信
        self.d.app_start("com.tencent.mm")
        time.sleep(3)
        return {"platform": "wechat", "status": "running"}
    
    def get_screen_info(self):
        """获取屏幕信息"""
        if not self.d:
            return None
        return {
            "size": self.d.window_size(),
            "current_app": self.d.app_current()
        }

def main():
    """主函数 - 启动所有采集任务"""
    print("=" * 60)
    print("🤖 云手机自动化采集系统")
    print("=" * 60)
    
    controllers = [CloudPhoneController(d) for d in DEVICES]
    
    # 连接所有设备
    print("\n📱 连接设备...")
    for c in controllers:
        c.connect()
    
    # 并行执行采集任务
    print("\n🚀 启动采集任务...")
    with ThreadPoolExecutor(max_workers=3) as executor:
        futures = [executor.submit(c.run_task) for c in controllers]
        results = [f.result() for f in futures]
    
    # 保存结果
    report = {
        "timestamp": datetime.now().isoformat(),
        "results": results
    }
    
    with open(f"collection_report_{datetime.now().strftime('%Y%m%d')}.json", "w") as f:
        json.dump(report, f, ensure_ascii=False, indent=2)
    
    print("\n✅ 采集完成!")
    print(f"📄 报告已保存")

if __name__ == "__main__":
    main()
```

## 定时任务配置

### GitHub Actions 或 本地 Cron

```yaml
# .github/workflows/collect.yml
name: Daily Content Collection

on:
  schedule:
    - cron: '0 6,18 * * *'  # 每天 6:00 和 18:00 (北京时间)
  workflow_dispatch:

jobs:
  collect:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      
      - name: Setup Python
        uses: actions/setup-python@v4
        with:
          python-version: '3.10'
      
      - name: Install dependencies
        run: |
          pip install uiautomator2 requests
          
      - name: Connect to Cloud Phones
        run: |
          adb connect 47.107.50.190:10001
          adb connect 47.107.50.190:10002
          adb connect 47.107.50.190:10003
          
      - name: Run Collection
        run: python cloud_phone_controller.py
        
      - name: Commit results
        run: |
          git add output/
          git commit -m "📱 自动采集 - $(date +%Y-%m-%d)"
          git push
```

## 常见问题

### Q1: ADB连接显示 unauthorized
**解决**: 需要在云手机屏幕上点击"允许USB调试"。如果无法操作屏幕，可以尝试：
1. 通过阿里云控制台Web客户端连接
2. 使用`adb kill-server && adb start-server`重启
3. 删除`~/.android/adbkey`重新授权

### Q2: AutoJS脚本被抖音检测
**解决**:
- 增加随机延迟
- 使用更自然的滑动轨迹
- 降低采集频率
- 考虑使用Root权限的Xposed方案

### Q3: 微信公众号采集不稳定
**解决**: 
- 优先使用RSSHub方案（已稳定运行）
- 搜狗搜索作为备用
- 新榜API作为兜底（付费但稳定）

### Q4: 视频号无法采集
**解决**:
- 视频号风控最严，建议改用网页端方案
- 或人工筛选后批量采集

## 扩展建议

1. **OCR识别**: 对采集的截图进行OCR，提取文字内容
2. **情感分析**: 对采集的内容进行情感分析，识别负面/正面信息
3. **去重机制**: 建立文章指纹，避免重复采集
4. **数据可视化**: 将采集数据生成可视化报告

## 参考资源

- AutoJS文档: https://hyb1996.github.io/AutoJs-Docs/
- uiautomator2: https://github.com/openatx/uiautomator2
- 阿里云无影云手机: https://help.aliyun.com/zh/ecp/
