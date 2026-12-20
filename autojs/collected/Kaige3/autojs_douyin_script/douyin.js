/**
 * AutoX.js 抖音短视频数据自动化采集系统 (逻辑修正版)
 */

auto.waitFor(); 

// --- 1. 全局配置层 ---
const CONFIG = {
    keywords: ["唐造女装旗舰店", "啊Q"], 
    videoLimit: 40,                  
    reportUrl: "http://192.168.110.178:3001/api/mobile/upload", 
    pkg: "com.ss.android.ugc.aweme", 
    devWidth: 1080,                 
    devHeight: 2400                 
};

// --- 2. 智能操作器 (核心：属性优先，坐标兜底) ---
const Action = {
    /**
     * 智能点击
     */
    smartClick: function(selector, label) {
        log(`[尝试点击] ${label}`);
        let node = selector.visibleToUser(true).findOne(2000);
        if (node) {
            if (node.click()) {
                log(`[属性点击成功] ${label}`);
                return true;
            }
            // 属性不可点，用中心坐标点
            let b = node.bounds();
            if (click(b.centerX(), b.centerY())) {
                log(`[坐标中心点击成功] ${label}`);
                return true;
            }
        }
        log(`[属性查找失败] ${label}，跳过属性逻辑`);
        return false;
    },

    /**
     * 智能输入
     */
    smartInput: function(keyword) {
        let input = smartClick("搜索用户备注或名字")
        if (input) {
            input.click();
            sleep(500);
            // 尝试属性输入
            input.setText(""); 
            if (input.setText(keyword)) {
                log(`[属性输入成功] ${keyword}`);
            } else {
                // 坐标+剪贴板兜底
                log(`[属性输入失败] 切换剪贴板操作`);
                setClip(keyword);
                input.paste();
            }
            sleep(1000);
            KeyCode.ENTER;
            return true;
        }
        return false;
    }
};

setScreenMetrics(CONFIG.devWidth, CONFIG.devHeight);

// --- 2. 增强型智能点击器 (Clicker) ---
const Clicker = {
    smartClick: function(label, idStr) {
        log(`[探测] 准备点击: "${label}"` + (idStr ? ` (ID: ${idStr})` : ""));

        if (!idStr && label && click(label)) {
            log(`[成功] 方案1: 直接点击文本 "${label}"`);
            sleep(1500);
            return true;
        }

        let selector = label ? text(label) : null;
        if (idStr) {
            selector = selector ? id(idStr).text(label) : id(idStr);
        }
        
        let node = selector ? selector.visibleToUser(true).findOne(2000) : null;
        if (node) {
            if (node.click()) {
                log(`[成功] 方案2: 属性点击成功`);
                return true;
            }
            let b = node.bounds();
            sleep(1500);
            if (b && click(b.centerX(), b.centerY())) {
                log(`[成功] 方案3: 中心坐标点击 (${b.centerX()}, ${b.centerY()-300})`);
                return true;
            }
        }
        log(`[警告] 无法点击 "${label}"`);
        return false;
    }
};

// --- 3. 独立功能测试注册表 (Tester) ---
const Tester = {
    registry: {
        "http": function() {
            log("正在执行 HTTP 上报测试...");
            reportData({ title: "测试视频", like: "99k", comment: "123" });
        },
        "search_input": function() {
            log("正在测试搜索框筛选...");
            let input = className("android.widget.EditText").visibleToUser(true).findOne(2000);
            if (input) {
                input.click();
                setText(0, "测试输入");
                log("找到输入框并完成模拟输入");
            } else { log("未找到目标 EditText 控件"); }
        },
        "me_tab": function() {
            log("正在测试进入‘我’界面...");
            if (!Clicker.smartClick("我")) {
                click(device.width * 0.9, device.height * 0.95);
            }
        },
        "follow_list": function() {
            log("正在测试点击‘关注’进入列表...");
            // 修正：抖音个人页的“关注”通常是 textMatches 或带有特定 ID
            if (!Clicker.smartClick("关注") && !Clicker.smartClick("关注列表")) {
                log("尝试通过 ID 点击关注按钮...");
                Clicker.smartClick("", "com.ss.android.ugc.aweme:id/follow_container");
            }
        },
        "capture": function() {
            log("正在测试数据抓取逻辑...");
            let data = captureVideoData();
            log("抓取数据结果: " + JSON.stringify(data));
        },
        // 新增：专门针对向输入框输入文本的测试
// --- 测试项 1: 增强型输入测试 ---
        "input_keyword": function() {
            log("正在执行增强版输入测试...");
            let input = className("android.widget.EditText").visibleToUser(true).findOne(2000);
            
            if (input) {
                // 1. 强制获取焦点并点击
                input.click(); 
                sleep(800);
                
                // 2. 尝试三种输入方案，总有一种能奏效
                let word = CONFIG.keywords[0];
                log("尝试向输入框写入: " + word);
                
                // 方案 A: 控件对象直接设置 (最推荐)
                input.setText(word); 
                
                // 方案 B: 如果 A 无效，尝试全局索引设置
                // setText(0, word); 
                
                sleep(1000);
                
                // 3. 检查输入是否成功 (部分系统 setText 后需要触发一次回车才能刷新 UI)
                KeyCode.ENTER; 
                log("已发送输入指令并模拟回车");
            } else {
                log("错误：未能定位到输入框");
            }
        },

        // --- 测试项 2: 点击第一条搜索结果测试 ---
        "click_first_result": function() {
            log("正在测试：点击第一条搜索结果...");
            let keyword = CONFIG.keywords[0];
            
            // 方案 1: 精确文本匹配 (针对用户备注或名字)
            let target = text(keyword).visibleToUser(true).findOne(2000);
            
            // 方案 2: 如果找不到精确文本，尝试查找包含关键字的列表项
            if (!target) {
                log("尝试模糊匹配关键字: " + keyword);
                target = textContains(keyword).visibleToUser(true).findOne(2000);
            }

            if (target) {
                log("找到目标文字，执行点击...");
                // 抖音的搜索结果通常需要点击父布局
                if (!target.click()) {
                    log("文字不可点击，尝试点击其父容器...");
                    click(360,550)
                }
                log("点击指令已发送");
            } else {
                log("错误：在当前页面未找到包含 '" + keyword + "' 的搜索结果");
                // 打印当前页面所有文本辅助调试
                log("当前页面文本探测: " + className("android.widget.TextView").find().map(v => v.text()).join(" | "));
            }
        },
         // --- 测试项 3: 测试进入作品选项卡 ---

        "test_works_tab": function() {

            log("正在测试：定位并点击‘作品’...");

            // 抖音主页通常有“作品 n”、“橱窗”、“动态”

            let tab = textMatches(/作品.*/).visibleToUser(true).findOne(2000);

            if (tab) {

                log("找到作品栏: " + tab.text());

                if (!tab.parent().click()) {

                    let b = tab.bounds();

                    click(b.centerX() - 30, b.centerY()-150);
                    
                }

                log("点击指令已发送");

            } else {

                log("未找到‘作品’选项卡，请确认当前处于用户主页");

            }
        },
        // --- 核心修复：切换‘最热’排序 ---
        "test_sort_hot": function() {
            log("正在测试：切换‘最热’排序...");
            let sortBtn = textMatches(/最新|排序/).visibleToUser(true).findOne(2000) || 
                          idContains("sort").visibleToUser(true).findOne(2000);
            
            if (sortBtn) {
                log("找到排序按钮，执行展开...");
                let sb = sortBtn.bounds();
                click(sb.centerX(), sb.centerY());
                sleep(1500); // 等待菜单动画

                let hotBtn = text("最热").visibleToUser(true).findOne(2000);
                if (hotBtn) {
                    // 正确的坐标获取方式：调用方法而非读取属性
                    let rect = hotBtn.bounds();
                    let x = rect.centerX(); 
                    let y = rect.centerY();
                    log(`执行‘最热’物理点击: (${x}, ${y})`);
                    click(x, y);
                } else {
                    log("未找到‘最热’文字，执行坐标偏移兜底");
                    let b = sortBtn.bounds();
                    click(b.centerX(), b.centerY() + 150); // 向下偏移
                }
            } else {
                log("未找到排序按钮");
            }
        },
       "test_search_input": function() {
            log("正在测试：基于精确属性的搜索框输入...");
            let keyword = CONFIG.keywords[0];
            
            // 终极组合定位：指定类名 + 指定默认文本 (去掉 visibleToUser 放宽限制)
            let searchField = className("android.widget.EditText").text("搜索用户备注或名字").findOne(3000);
            
            // 如果上面找不到，用你截图里的 ID 兜底
            if (!searchField) {
                log("组合定位失败，尝试使用 ID 定位...");
                searchField = id("com.ss.android.ugc.aweme:id/fou").findOne(2000);
            }

            if (searchField) {
                log("成功锁定搜索框控件！");
                
                // 1. 物理坐标点击获取焦点 (比 node.click() 更强硬)
                // let b = searchField.bounds();
                // if (b && b.centerX() > 0) {
                //     click(b.centerX(), b.centerY());
                //     log(`已点击输入框中心坐标: (${b.centerX()}, ${b.centerY()})`);
                // } else {
                //     searchField.click();
                // }
                sleep(1000); // 等待软键盘完全弹起
                
                // 2. 尝试赋值
                searchField.setText(keyword);
                log("已发送 setText 指令");
                sleep(1000);
                
                // 3. 防御性检查：看看字填进去了没有
                // 注意：由于填入文字后，控件的 text 属性会变成关键字，所以要重新获取一下控件状态
                let currentTextNode = className("android.widget.EditText").text(keyword).findOne(1000);
                
                if (!currentTextNode) {
                    log("检测到字可能没写进去，启动剪贴板粘贴大法！");
                    setClip(keyword);
                    sleep(500);
                    // 再次点击确保焦点
                    click(b.centerX(), b.centerY());
                    sleep(500);
                    searchField.paste(); 
                    sleep(1000);
                } else {
                    log("字已经成功填入！");
                }

                // 4. 触发搜索回车
                log("准备发送回车指令...");
                // AutoX.js 推荐写全键名字元串
                KeyCode("KEYCODE_ENTER"); 
                
                // 兜底：有的输入法回车键按了没反应，尝试找屏幕右下角的搜索按钮
                sleep(1000);
                let searchBtnText = textMatches(/搜索|搜一下/).findOne(1000);
                if (searchBtnText) {
                    log("发现界面上的[搜索]按钮，尝试点击");
                    searchBtnText.click();
                }

            } else {
                log("❌ 彻底未找到输入框，请确认截图中的页面是否在最上层展示。");
            }
        },

        // 2. 测试点击搜索出的用户结果
        "test_click_user": function() {
            log("正在测试：点击用户搜索结果...");
            let keyword = CONFIG.keywords[0];
            // 控件优先，坐标兜底
            if (!Clicker.smartClick(keyword)) {
                log("属性查找失败，尝试坐标点击结果区域");
                click(360, 550); // 根据你之前的截图，第一条结果大约在此位置
            }
        },

        // 3. 测试用户主页的操作（作品Tab与最热排序）
        "test_profile_ops": function() {
            log("正在测试：作品Tab切换与排序选择...");
            // 连续点击两次“作品”确保选中
            Clicker.smartClick("作品");
            sleep(500);
            Clicker.smartClick("作品");
            
            sleep(1000);
            // 处理排序逻辑测试
            if (textMatches(/最新|排序/).exists()) {
                log("找到排序按钮，准备点击...");
                let sortBtn = textMatches(/最新|排序/).findOne(1000);
                if (sortBtn) {
                    let b = sortBtn.bounds();
                    click(b.centerX(), b.centerY());
                    sleep(1500);
                    Clicker.smartClick("最热");
                }
            } else {
                log("未发现排序按钮，可能该账号作品较少");
            }
        },

        // 4. 测试识别封面并进入视频播放器
        "test_enter_video": function() {
            log("正在测试：查找视频封面并进入...");
            let video = idContains("cover").findOne(3000);
            if (video) {
                log("找到封面，准备点击 ID: " + video.id());
                // 方案：点击封面中心坐标
                let b = video.bounds();
                click(b.centerX(), b.centerY());
            } else {
                log("未找到视频封面，请确认当前处于作品列表页");
            }
        },

        // 5. 完整 processTask 单次运行测试
        "test_full_process": function() {
            log("开始执行 processTask 完整逻辑测试...");
            processTask(CONFIG.keywords[0]);
            log("测试执行完毕");
        },

        "test_swipe": function() {
            log("正在测试：视频滑动手势...");
            gestureSwipe();
        },
        "test_clisk": function() {
                    // 2. 尝试赋值
                click(858, 279); // 点击空白区域重置焦点
        },
        "复制": function() {
            setClip("123123");
            sleep(2500);
            log("睡眠2.5秒后准备获取剪贴板内容...");
            if (Clicker.smartClick("分享链接")) {

                sleep(2500);
                log("2.5s后尝试获取剪贴板内容...");
                let link = getClip();
                log("获取剪贴板内容: " + link);
            } else {
                log("未找到分享链接按钮，无法测试剪贴板获取");
            }
            log("准备获取剪贴板内容...",getClip());
            sleep(1500);
            click(500,500); // 关闭分享菜单
        },
        "时间": function(){
            let node = descMatches(/.*发布时间.*/).visibleToUser(true).findOne(1000);
            let title = id("com.ss.android.ugc.aweme:id/title").exists() ? id("title").findOne(500).text() : "null"
            log(node.contentDescription)
            log("视频标题: " + title);
        }
    },
    run: function(testKey) {
        if (this.registry[testKey]) {
            log(`\n=== >>> [START TEST: ${testKey}] <<< ===`);
            this.registry[testKey]();
            log(`=== >>> [END TEST: ${testKey}] <<< ===\n`);
        } else {
            log(`[错误] 测试项 "${testKey}" 不存在。`);
        }
    }
};

// --- 4. 核心业务与数据层 ---

function main() {
    log("脚本工作正式启动...");
    // waitForPackage(CONFIG.pkg);
    sleep(2);

    // app.launch(CONFIG.pkg);
    // sleep(5000); // 等待应用完全启动
    // 1. 进入个人中心
    if (!Clicker.smartClick("我")) {
        click(device.width * 0.9, device.height * 0.95);
    }
    sleep(2000); // 等待个人主页加载

    // 2. [新增核心步骤] 点击关注，进入关注列表页面
    log("正在进入关注列表...");
    if (!Clicker.smartClick("关注")) {
        // 如果文字点击失败，尝试使用 ID 或查找包含“关注”字样的节点
        let followNode = textMatches(/关注/).findOne(2000);
        if (followNode) followNode.parent().click();
    }
    sleep(2000); // 等待列表页加载

    // 3. 遍历执行关键词任务
    CONFIG.keywords.forEach(kw => {
        try {
            processTask(kw);
        } catch (e) {
            log(`[错误] 任务中断: ${e}`);
            resetState();
        }
    });
}

function resetState() {
    back(); sleep(2000);
    back(); sleep(3000);
}

function reportData(data) {
    try {
        http.postJson(CONFIG.reportUrl, data);
        log("[HTTP] 上报成功");
    } catch (e) {
        log("[HTTP] 上报失败: " + e.message);
    }
}

    function processTask(keyword) {
        log(`>>> 处理关键词: ${keyword}`);
        // 定位关注列表顶部的搜索框 (通常 ID 为 search_edit_text)
        // let searchField = className("android.widget.EditText").visibleToUser(true).findOne(3000);
        // 终极组合定位：指定类名 + 指定默认文本 (去掉 visibleToUser 放宽限制)
        let searchField = className("android.widget.EditText").text("搜索用户备注或名字").findOne(3000);
        
        if (searchField) {
            log("成功锁定搜索框控件！");
            
            // 1. 强制点击控件中心获取焦点（必须获取焦点，否则无法粘贴）
            let b = searchField.bounds();
            click(b.centerX(), b.centerY());
            sleep(1500); // 等待软键盘完全弹起
            
            // 2. 暴力清空旧内容
            log("正在清空搜索框...");
            // 尝试寻找输入框右侧原生的“X”清空按钮（抖音通常都有）
            // let clearBtn = className("android.widget.ImageView").descContains("清空").findOne(1000) || 
            //                idEndsWith("clear").findOne(1000); 
            // if (clearBtn) {
            //     clearBtn.click();
            //     sleep(800);
            // } else {
            //     // 兜底清空：使用 setText("") 虽然不触发 UI，但能配合退格键使用
            //     searchField.setText(""); 
            //     sleep(500);
            //     // 模拟按两下删除键，确保触发 UI 更新
            //     KeyCode(67); 
            //     sleep(200);
            // }

            // 3. 核心修复：直接上“剪贴板粘贴大法”，废弃 setText
            // log("已重置界面状态，使用剪贴板填入新关键词: " + keyword);
            // setClip(keyword);
            // sleep(500);
            // searchField.paste(); 
            // sleep(2000); // 等待抖音反应并弹出下拉搜索列表
            
            // // 4. 防御性检查及重试机制
            // let currentTextNode = className("android.widget.EditText").text(keyword).findOne(2000);
            // if (!currentTextNode) {
            //     log("第一轮粘贴似乎未生效，再次尝试！");
            //     click(b.centerX(), b.centerY());
            //     sleep(500);
            //     searchField.paste(); 
            //     sleep(2000);
            // } else {
            //     log("字已经成功填入，UI已更新！");
            // }

            // ⚠️ 关键点：点击下拉列表中的结果，而不是点击搜索框自己
            // 你的 smartClick 如果只是根据文本点击，很容易再次点回 EditText
            // 建议在这里加上限制条件，比如寻找 TextView 类型的 keyword
            //     if (Clicker.smartClick(keyword)) {
            //         sleep(2000);
            //         Clicker.smartClick("作品");
            //         Clicker.smartClick("作品");
                    
            //         // ... [下方保留你原有的排序和滑动逻辑] ...
            //         if (Clicker.smartClick("最新") || textContains("排序").exists()) {
            //             let sortBtn = textMatches(/最新|排序/).findOne(1000);
            //             if (sortBtn) sortBtn.click();
            //             sleep(500);
            //             Clicker.smartClick("最热");
            //         }
            // }

        // 如果上面找不到，用你截图里的 ID 兜底
          if (!searchField) {
              log("组合定位失败，尝试使用 ID 定位...");
              searchField = id("com.ss.android.ugc.aweme:id/fou").findOne(2000);
          }

          if (searchField) {
              log("成功锁定搜索框控件！");
           
              sleep(3000); // 等待软键盘完全弹起
           
              // 2. 尝试赋值
              searchField.setText("")
              log("已重置界面状态，准备下一个关键词");
              sleep(1000);
              searchField.setText(keyword);
              log("已发送 setText 指令");
              sleep(1000);
           
              // 3. 防御性检查：看看字填进去了没有
              // 注意：由于填入文字后，控件的 text 属性会变成关键字，所以要重新获取一下控件状态
              let currentTextNode = className("android.widget.EditText").text(keyword).findOne(3000);
           
              if (!currentTextNode) {
                  log("检测到字可能没写进去，启动剪贴板粘贴大法！");
                  setClip(keyword);
                  sleep(500);
                  // 再次点击确保焦点
                  click(b.centerX(), b.centerY());
                  sleep(500);
                  searchField.paste(); 
                  sleep(1000);
              } else {
                  log("字已经成功填入！");
              }
           }

          if (Clicker.smartClick(keyword)) {
              sleep(2000);
              Clicker.smartClick("作品");
              Clicker.smartClick("作品");
              // 处理排序
              if (Clicker.smartClick("最新") || textContains("排序").exists()) {
                  let sortBtn = textMatches(/最新|排序/).findOne(1000);
                  if (sortBtn) sortBtn.click();
                  sleep(500);
                  Clicker.smartClick("最热");
              }
            sleep(2000);
            click(180,1741); // 点击第一条作品进入视频播放页
             for (let i = 0; i < CONFIG.videoLimit; i++) {
                    let info = captureVideoData();
                    reportData(info);
                    // 使用你的坐标：从 1800 (下) 到 400 (上)，耗时 600ms
                    log(`正在滑动到下一视频... (第 ${i + 1} 次)`);  
                    sleep(2000)
                    gestureSwipe();
                }
            }
          }  let video = idContains("cover").findOne(3000);
              if (video && Clicker.smartClick("", video.id())) {
                  sleep(2000);
          
        // 返回到关注列表搜索状态，准备下一个词
        log("返回到关注列表搜索状态...");
        resetState();

    }

/**
 * 修复版滑动手势 (适配 Redmi 23078RKD5C)
 */
function gestureSwipe() {
    log("正在执行：视频滑动手势...");
    sleep(500); // 确保前一个操作完全结束
    // 1. 确保所有参数都是纯数字
    let duration = 500; 
    let startPoint = [540, 1800]; // 起点 (x, y)
    let endPoint = [540, 500];   // 终点 (x, y)

    try {
        // 使用标准的 gesture(duration, [x1, y1], [x2, y2], ...) 格式
        // 显式指定全局对象以防 remote 模式干扰
        let result = global.gesture(duration, startPoint, endPoint);
        
        if (result) {
            log("手势发送成功");
            sleep(1500); // 等待滑动动画完成
        } else {
            log("手势发送失败：请检查无障碍服务是否被系统自动关闭");
        }
    } catch (e) {
        log("执行异常：" + e.message);
        // 保底方案：尝试使用更简单的 swipe
        swipe(540, 1800, 540, 500, 500);
    }


}

/**
 * 视频数据采集
 */
function captureVideoData() {
    
    const fetchStat = (reg, type) => {
        // 如果没有传入 type，则默认赋值为 "number"
        type = type || "number";
        let node = descMatches(reg).visibleToUser(true).findOne(1000);
        if (node) {
            let descStr = node.desc();
            
            // 如果是时间类型，走特殊的截取逻辑
            if (type === "time") {
                // 1. 替换掉前面的“发布时间：”或“发布时间:”
                // 2. 以“IP属地”作为分隔符截断，保留前面的部分
                // 3. trim() 去除两端多余的空格
                let timeStr = descStr.replace(/.*发布时间[:：]?\s*/, "").split(/\s*IP属地/)[0].trim();
                return timeStr || "N/A";
            } 
            
            // 否则走原有的数字提取逻辑
            let match = descStr.match(/\d+(\.\d+)?[万亿wW]?/);
            return match ? match[0] : "0";
        }
        return type === "time" ? "N/A" : "0";
    };

    let data = {
        title: idContains("desc").exists() ? idContains("desc").findOne(500).text() : "N/A",
        like: fetchStat(/.*赞.*|.*喜欢.*/,"number"),
        author: id("com.ss.android.ugc.aweme:id/title").exists() ? id("title").findOne(500).text() : "null",
        comment: fetchStat(/.*评论.*/,"number"),
        collect: fetchStat(/.*收藏.*/,"number"),
        share: fetchStat(/.*分享.*/,"number"),
        time: fetchStat(/.*发布时间.*/,"time"),
        link: ""
    };

    // --- 分享按钮点击逻辑：属性优先 -> 用户提供坐标保底 ---
    log("尝试点击分享...");
    let shareSelector = descMatches(/.*分享.*/).visibleToUser(true);
    
    if (Action.smartClick(shareSelector, "分享按钮")) {
        sleep(1500);
    } else {
        log(`[保底] 属性探测失败，执行用户指定坐标点击: (${CONFIG.shareX}, ${CONFIG.shareY})`);
        click(CONFIG.shareX, CONFIG.shareY);
        sleep(1500);
    }

    // 获取链接
    if (Clicker.smartClick("分享链接")) {
        data.link = getClip();
        log("链接获取成功");
    }
    sleep(1500);
    click(500,500); // 关闭分享菜单
    log("视频数据采集结果: " ,data);
    
    return data;
}
}

/**
 * 修改 TEST_TARGET 来运行特定测试。
 * 空字符串 "" 则运行完整 main()。
 * 可选测试项: "http", "search_input", "me_tab", "follow_list", "capture"
 */
const TEST_TARGET = ""; // <-- 在这里修改测试项

if (TEST_TARGET !== "") {
    Tester.run(TEST_TARGET); 
} else {
    main();
}