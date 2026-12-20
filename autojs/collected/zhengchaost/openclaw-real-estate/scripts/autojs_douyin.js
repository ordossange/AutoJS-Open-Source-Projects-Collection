"""
AutoJS 抖音自动化脚本
用于自动浏览、搜索、采集房产内容
保存到 /sdcard/抖音采集/ 目录
"""

import autojs from 'autojs'
import os from 'os'
import json from 'json'

// 配置
const CONFIG = {
    // 搜索关键词
    keywords: ["厦门楼市", "厦门房产", "厦门房价"],
    
    // 采集数量
    maxScrolls: 20,  // 滑动次数
    waitTime: 3000,  // 等待加载时间(ms)
    
    // 保存路径
    savePath: "/sdcard/抖音采集/"
};

// 创建保存目录
function init() {
    if (!files.exists(CONFIG.savePath)) {
        files.createWithDirs(CONFIG.savePath);
        log("✅ 创建目录: " + CONFIG.savePath);
    }
}

// 启动抖音
function launchDouyin() {
    log("🚀 启动抖音...");
    
    // 检查抖音是否已安装
    if (!app.launchPackage("com.ss.android.ugc.aweme")) {
        toast("请先安装抖音!");
        return false;
    }
    
    // 等待启动
    sleep(CONFIG.waitTime * 2);
    
    // 检查是否成功启动
    let current = currentPackage();
    log("当前应用: " + current);
    
    if (current === "com.ss.android.ugc.aweme") {
        log("✅ 抖音已启动");
        return true;
    }
    
    return false;
}

// 处理弹窗（青少年模式、权限等）
function handlePopups() {
    log("🔍 检查弹窗...");
    
    // 青少年模式 - 点击"我知道了"
    if (text("我知道了").exists()) {
        text("我知道了").click();
        log("关闭青少年模式提示");
        sleep(1000);
    }
    
    // 权限请求 - 点击"允许"
    if (text("允许").exists()) {
        text("允许").click();
        log("允许权限");
        sleep(1000);
    }
    
    // 关闭广告
    if (id("com.ss.android.ugc.aweme:id/close").exists()) {
        id("com.ss.android.ugc.aweme:id/close").click();
        log("关闭广告");
        sleep(1000);
    }
}

// 搜索关键词
function searchKeyword(keyword) {
    log("🔍 搜索: " + keyword);
    
    // 点击搜索按钮（通常在右上角）
    // 注意：坐标需要根据实际屏幕调整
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
    
    log("📱 开始采集视频...");
    
    for (let i = 0; i < CONFIG.maxScrolls; i++) {
        log(`第 ${i+1}/${CONFIG.maxScrolls} 次滑动`);
        
        // 采集当前屏幕上的视频
        let items = id("com.ss.android.ugc.aweme:id/title").find();
        
        items.forEach(item => {
            try {
                let title = item.text();
                let author = item.parent().findOne(id("com.ss.android.ugc.aweme:id/nickname"));
                let authorName = author ? author.text() : "未知";
                
                let videoInfo = {
                    title: title,
                    author: authorName,
                    time: new Date().toISOString()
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
        sleep(2000);
    }
    
    return videos;
}

// 保存数据
function saveData(videos, keyword) {
    let filename = CONFIG.savePath + "douyin_" + keyword + "_" + 
                   new Date().toISOString().replace(/[:.]/g, "-") + ".json";
    
    let data = {
        keyword: keyword,
        time: new Date().toISOString(),
        count: videos.length,
        videos: videos
    };
    
    files.write(filename, JSON.stringify(data, null, 2));
    log("💾 数据已保存: " + filename);
    
    return filename;
}

// 主函数
function main() {
    log("=" * 50);
    log("🎬 抖音房产内容采集脚本");
    log("=" * 50);
    
    // 初始化
    init();
    
    // 启动抖音
    if (!launchDouyin()) {
        toast("启动抖音失败!");
        return;
    }
    
    // 处理弹窗
    handlePopups();
    
    // 采集每个关键词
    CONFIG.keywords.forEach(keyword => {
        log("\n" + "=" * 50);
        log("📂 开始采集关键词: " + keyword);
        log("=" * 50);
        
        // 搜索
        searchKeyword(keyword);
        
        // 采集
        let videos = collectVideoInfo();
        
        // 保存
        let savedFile = saveData(videos, keyword);
        
        log(`✅ 关键词 "${keyword}" 采集完成，共 ${videos.length} 条`);
    });
    
    log("\n" + "=" * 50);
    log("🎉 所有关键词采集完成!");
    log("=" * 50);
    
    // 提示保存位置
    toast("数据已保存到: " + CONFIG.savePath);
}

// 运行
main();
