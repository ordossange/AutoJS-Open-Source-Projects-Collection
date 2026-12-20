// log(device.width, device.height)

// //测试清理后台
// setScreenMetrics(1264, 2780)
// recents()
// sleep(1500);
// click(632, 2528)
// sleep(1500);
// click(632, 2528)
// sleep(3000);
// setScreenMetrics(1264, 2780)
// console.log("打开最近任务列表...");
// recents();
// text("清除").findOne()
// sleep(1000);
// click(632, 2528)
// sleep(800);


//测试进入去赚钱按钮
//885, 2696
//1108, 4271
//1108, 3135
// 方法1：直接点击控件（最推荐）
// let widget = desc("去赚钱").findOne(3000);
// if (widget) {
//     widget.click();  // 直接点击，AutoJS会自动处理坐标转换
// }
// else{
//     console.log("去赚钱按钮未找到");
// }
// log(device.width, device.height)


//请求截图
// if(!requestScreenCapture()){
//     toast("请求截图失败");
//     exit();
// }
// else{
//     captureScreen("/storage/emulated/0/screenshot.png");
// }

function clickByUiObject(UiObject, timeout = 3000) {
        try {
            const bounds = UiObject.bounds();
            return click(bounds.centerX(), bounds.centerY());
        } catch (error) {
            console.error("点击失败:", error);
            return false;
        }
}




// function fanqiePopupCloseButton(timeout = 5000) {
//     return className("android.widget.ImageView")
//         .depth(21)
//         .findOne(timeout);
// }

// // 使用示例
// let widget = fanqiePopupCloseButton();
// if (widget) {
//     console.log("找到控件:", widget);
// } else {
//     console.log("未找到控件");
// }
widget = className("android.widget.RelativeLayout").desc(" 标签").find();
if (widget) {
    console.log("找到控件:", widget.length);
} else {
    console.log("未找到控件");
}


/**
 * 测试传统点击签到按钮
 */


// let vertify = false;
// for (let i = 0; i < 3; i++) {
//             console.log(`第 ${i + 1}/3 次尝试点击签到按钮`);
//             if (vertify) {
//                 console.log("这次是检查！");
//             }
//             // 1. 先尝试传统方法查找签到按钮
//             console.log("→ 尝试使用UI选择器查找签到按钮...");
//             const checkInButton = text("去签到").desc("去签到").findOne(4000) ||
//                                   text("签到领金币").desc("签到领金币").findOne(4000);
            
//             if (checkInButton) {
//                 console.log("✓ 找到签到按钮，准备点击");
//                 const clickSuccess = clickByUiObject(checkInButton);
//                 if (clickSuccess) {
//                     console.log("✓ 成功点击签到按钮");
//                     sleep(2000);
//                     if (vertify) {
//                         break;
//                     }
//                     vertify = true;
//                     continue;
//                     // 再检查一次
//                 } else {
//                     console.log("✗ 点击签到按钮失败");
//                 }
//             }
//         }


/**
 * 测试OCR识别签到按钮
 */

// /**
//  * 使用 OCR 识别并点击包含指定文字的控件
//  * @param {string} targetText - 要查找的目标文字（支持部分匹配）
//  * @param {Object} options - 配置选项
//  * @returns {boolean} 是否成功识别并点击
//  */
// function clickByOCR(targetText, options = {}) {
//     const maxAttempts = options.maxAttempts || 5;
//     const waitTime = options.waitTime || 4000;
    
//     console.log(`开始OCR识别: [${targetText.join(', ')}]`);
    
//     if (!images.requestScreenCapture(false)) {
//         console.error("截图权限申请失败");
//         return false;
//     }
//     attemptResult = []
//     for (let attempt = 1; attempt <= maxAttempts; attempt++) {
//         console.log(`第 ${attempt} 次尝试`);
//         sleep(5000);
//         attemptResult.push(false);

        
        
//         let img = images.captureScreen();
//         if (!img) {
//             console.error("截图失败");
//             continue;
//         }
        
//         let results = ocr.detect(img);
//         img.recycle();
        
//         if (!results || results.length === 0) {
//             console.log("未识别到文字");
//             sleep(2000);
//             continue;
//         }
        
//         // 查找目标文字并点击
//         for (let result of results) {
//             let text = result.text || result.label || "";
            
//             for (let target of targetText) {
//                 if (text.includes(target)) {
//                     console.log(`找到目标: "${text}"`);
                    
//                     let bounds = result.bounds;
//                     if (bounds) {
//                         let centerX = bounds.centerX();
//                         let centerY = bounds.centerY();
                        
//                         console.log(`点击坐标: (${centerX}, ${centerY})`);
//                         click(centerX, centerY);
//                         attemptResult[attempt - 1] = true;
//                         if(attempt > 1 && attemptResult[attemptResult.length - 2] && attemptResult[attemptResult.length - 1]){
//                             return true;
//                         }
//                         sleep(waitTime);
                        
//                         // 简单验证：再次截图检查目标是否消失
//                         let verifyImg = images.captureScreen();
//                         let verifyResults = ocr.detect(verifyImg);
//                         verifyImg.recycle();
                        
//                         let stillExists = false;
//                         if (verifyResults) {
//                             for (let verifyResult of verifyResults) {
//                                 let verifyText = verifyResult.text || verifyResult.label || "";
//                                 for (let target of targetText) {
//                                     if (verifyText.includes(target)) {
//                                         stillExists = true;
//                                         break;
//                                     }
//                                 }
//                             }
//                         }
                        
//                         if (!stillExists) {
//                             console.log("✓ 点击成功，目标已消失");
//                             return true;
//                         } else {
//                             console.log("⚠ 目标仍存在，可能点击失败");
//                         }
//                     }
//                 }
//             }
//         }
        
//         sleep(2000);
//     }
    
//     console.log("未找到目标文字");
//     return false;
// }







