var zh = {}
zh.tools = require("../tools")
// //寻找跳过和X
// function ZH(config) {
//     this.config = config;
// }
// //广告模块
// ////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
// function 广告模块() {
//     var 广告模块识别结果;
//     var 广告模块yoloX识别结果;
//     for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
//         if (Date.now() - startTime > duration * 1000 * 60) {
//             return;
//         }
//         打开APP();
//         utils.log("进入广告模块正在处理");
//         广告模块yoloX识别结果 = 识别全屏yoloX();
//         sleep(100);
//         广告模块识别结果 = 识别全屏OCR();
//         //广告授权流程
//         let 广告授权 = FF([{ text: "权限申请", region: [0, device.height * 0.3, device.width, device.height * 0.5] }, { text: "拒绝", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "同意去开启", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], 广告模块识别结果);
//         if (广告授权.success) {
//             utils.log("关闭个性化广告权限");
//             let 拒绝按钮位置 = 广告授权.rigion.find((item) =>
//                 item.text.includes("拒绝")
//             ).center;
//             HID.mouseClick(拒绝按钮位置[0], 拒绝按钮位置[1]);
//             sleep(1000);
//         } else {
//             //判断是否还处在广告内,根据当前app修改
//             var 判断是否在主界面 = FF([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
//             var 判断是否在任务界面 = FW("开宝箱得金币", 广告模块识别结果, 0, device.height * 0.8, device.width, device.height);
//             var 判断是否在任务界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
//             var 判断是否在提现界面 = FF([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], 广告模块识别结果);
//             //判断是否还处在广告内,根据当前app修改
//             if (判断是否在主界面.success || 判断是否在任务界面 || 判断是否在任务界面倒计时.success || 判断是否在提现界面.success) {
//                 utils.log("广告模块调用结束");
//                 return;
//             } else {
//                 if (再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (进入微信程序(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else if (正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
//                     sleep(500);
//                 } else {
//                     广告退出(广告模块识别结果, 广告模块yoloX识别结果);
//                 }
//             }
//         }
//         sleep(500);
//     }
//     utils.log("广告模块循环结束");
// }
// //
// function 广告退出(inputton, yoloinputton) {
//     var 跳过位置 = 跳过(inputton, yoloinputton);
//     if (跳过位置) {
//         var 读取计时 = 读秒(inputton, 0, 跳过位置.y - 40, device.width, 跳过位置.y + 40);
//         var 读取计时左 = 读秒(inputton, device.width * 0.06, device.height * 0.09, device.width * 0.37, device.height * 0.26);
//         utils.log("右边计时:" + 读取计时, "左边计时:" + 读取计时左);
//         if (读取计时 || 读取计时左) {
//             if (yoloinputton) {
//                 let 右下角是否有X = yoloinputton
//                 if (右下角是否有X.x >= device.width * 0.7 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.9) {
//                     utils.log("关闭广告中右下角退出按钮");
//                     HID.mouseClick(右下角是否有X.x, 右下角是否有X.y);
//                     sleep(1000);
//                 }
//             } else {
//                 let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
//                 let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
//                 if (是否去体验广告) {
//                     utils.log("去体验可领取奖励");
//                     HID.mouseClick(device.width * 0.5, device.height * 0.5);
//                     sleep(1000);
//                     HID.keyBack();
//                     关闭快应用广告(20000)
//                 } else if (是否需要点击) {
//                     utils.log("点击广告可领取奖励");
//                     HID.mouseClick(device.width * 0.5, device.height * 0.9);
//                     sleep(1000);
//                     HID.keyBack();
//                     关闭快应用广告(5000)
//                 } else {
//                     utils.log("广告播放中等待关闭");
//                     sleep(500);
//                 }
//             }
//         } else {
//             var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
//             utils.log("左上计时:" + 判断右边数字);
//             if (判断右边数字.match(/\d+/g)) {
//                 if (yoloinputton) {
//                     let 右下角是否有X = yoloinputton
//                     if (右下角是否有X.x >= device.width * 0.7 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.9) {
//                         utils.log("关闭广告中右下角弹弹窗");
//                         HID.mouseClick(右下角是否有X.x, 右下角是否有X.y);
//                         sleep(判断右边数字.match(/\d+/g)[0] * 1000);
//                     }
//                 } else {
//                     utils.log("广告播放中继续等待");
//                     sleep(500);
//                 }
//             } else {
//                 let 右下角是否有X = yoloinputton
//                 let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
//                 let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
//                 if (是否去体验广告) {
//                     utils.log("去体验可领取奖励");
//                     HID.mouseClick(device.width * 0.5, device.height * 0.5);
//                     sleep(1000);
//                     HID.keyBack();
//                     关闭快应用广告(20000)
//                 } else if (是否需要点击) {
//                     utils.log("点击广告可领取奖励");
//                     HID.mouseClick(device.width * 0.5, device.height * 0.9);
//                     sleep(1000);
//                     HID.keyBack();
//                     关闭快应用广告(5000)
//                 } else if (右下角是否有X && 右下角是否有X.x >= device.width * 0.7 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.9) {
//                     utils.log("发现右下角弹窗");
//                     HID.mouseClick(右下角是否有X.x, 右下角是否有X.y);
//                     sleep(30000);
//                 } else {
//                     utils.log("跳过广告");
//                     HID.mouseClick(跳过位置.region - 20, 跳过位置.y);
//                     sleep(500);
//                     HID.keyBack();
//                     sleep(2000);
//                 }
//             }
//         }
//     } else {
//         var 右上X位置 = 右上角X(inputton, yoloinputton);
//         if (右上X位置) {
//             var 读取时间 = 读秒(inputton, 0, 右上X位置.y - 40, device.width, 右上X位置.y + 40);
//             if (读取时间) {
//                 utils.log("广告播放中等待关闭");
//                 sleep(500);
//             } else {
//                 let 界面判断 = FW("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
//                 let 界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
//                 if (界面判断 || 界面倒计时.success) {
//                     utils.log("当前不在广告界面");
//                 } else {
//                     utils.log("关闭广告");
//                     HID.mouseClick(右上X位置.x, 右上X位置.y);
//                     sleep(500);
//                     HID.keyBack();
//                     sleep(2000);
//                 }
//             }
//         } else {
//             HID.keyBack();
//             sleep(1000);

//         }
//     }
// }
// /////////////
// function 再看一个获取更多奖励(inputton, yoloinputton) {
//     var 再看一个获取更多奖励按钮 = FW("再看一个获取更多奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
//     if (再看一个获取更多奖励按钮) {
//         HID.mouseClick(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
//         sleep(500);
//         utils.log("再看一个获取更多奖励");
//         return true;
//     }
// }
// //
// function 我要直接拿奖励(inputton, yoloinputton) {
//     var 我要直接拿奖励按钮 = FW("我要直接", inputton, 0, device.height * 0.5, device.width, device.height * 0.8);
//     if (我要直接拿奖励按钮) {
//         if (yoloinputton) {
//             if (yoloinputton.x >= 我要直接拿奖励按钮.x - 241 && yoloinputton.x <= 我要直接拿奖励按钮.x && yoloinputton.y >= 我要直接拿奖励按钮.y, + 400 && yoloinputton.y <= 我要直接拿奖励按钮.y + 500) {
//                 utils.log("关闭直接拿奖励");
//                 HID.mouseClick(yoloinputton.x, yoloinputton.y);
//                 广告循环次数 = 0
//                 return true;
//             }
//         }
//         var 检测时间 = FW("自动放弃", inputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
//         if (检测时间) {
//             if (检测时间.text.match(/\d+/g)) {
//                 sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000)
//                 广告循环次数 = 0
//                 return true;
//             } else {
//                 广告循环次数 = 0
//                 return true;
//             }
//         } else {
//             let 右上角跳过 = 跳过(inputton, yoloinputton);
//             if (右上角跳过) {
//                 let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
//                 if (离开时间) {
//                     utils.log("我要直接拿奖励");
//                     HID.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
//                     广告循环次数 = 0
//                     sleep(3000);
//                     关闭快应用广告(离开时间 * 1000 + 2000);
//                     return true;
//                 } else {
//                     utils.log("我要直接拿奖励");
//                     HID.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
//                     广告循环次数 = 0
//                     sleep(3000);
//                     关闭快应用广告(5000);
//                     return true;
//                 }
//             } else {
//                 utils.log("我要直接拿奖励");
//                 HID.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
//                 广告循环次数 = 0
//                 sleep(3000);
//                 关闭快应用广告(5000);
//                 return true;
//             }
//         }
//     }
//     return null;
// }
// //
// function 抓住奖励机会(inputton, yoloinputton) {
//     var 抓住奖励机会按钮 = FF([{ text: "抓住奖励机会", region: [0, device.height / 2, device.width, device.height] }, { text: "放弃奖励离开", region: [0, device.height / 2, device.width, device.height] }], inputton);
//     if (抓住奖励机会按钮.success) {
//         广告循环次数 = 0
//         utils.log("抓住奖励机会");
//         let 按钮位置 = 抓住奖励机会按钮.rigion.find((item) =>
//             item.text.includes("抓住奖励机会")
//         ).center;
//         HID.mouseClick(按钮位置[0], 按钮位置[1]);
//         sleep(1000);
//         return true;
//     }
// }
// //
// function 继续观看(inputton, yoloinputton) {
//     var 继续观看按钮位置 = FWW("继续观看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (继续观看按钮位置) {
//         utils.log("继续观看");
//         广告循环次数 = 0
//         HID.mouseClick(继续观看按钮位置.x, 继续观看按钮位置.y);
//         sleep(1000);
//         return true;
//     }
// }
// //
// function 放弃福利(inputton, yoloinputton) {
//     var 放弃福利按钮位置 = FW("放弃福利", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (放弃福利按钮位置) {
//         广告循环次数 = 0
//         utils.log("放弃福利");
//         HID.mouseClick(放弃福利按钮位置.x, 放弃福利按钮位置.y);
//         sleep(1000);
//         return true;
//     }
// }
// //
// function 留下看看(inputton, yoloinputton) {
//     var 留下看看按钮位置 = FW("留下看看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (留下看看按钮位置) {
//         广告循环次数 = 0
//         utils.log("留下看看");
//         HID.mouseClick(留下看看按钮位置.x, 留下看看按钮位置.y);
//         sleep(3000);
//         return true;
//     }
// }
// //
// function 残忍离开(inputton, yoloinputton) {
//     var 残忍离开按钮位置 = FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (残忍离开按钮位置) {
//         广告循环次数 = 0
//         utils.log("残忍离开");
//         HID.mouseClick(残忍离开按钮位置.x, 残忍离开按钮位置.y);
//         sleep(1000);
//         return true;
//     }
// }
// //
// function 去领取奖励(inputton, yoloinputton) {
//     var 去领取奖励广告 = FF([{ text: "去领取奖励", region: [0, device.height / 2, device.width, device.height] }, { text: "坚持退出", region: [0, device.height / 2, device.width, device.height] }], inputton);
//     if (去领取奖励广告.success) {
//         utils.log("去领取奖励");
//         let 按钮位置 = 去领取奖励广告.rigion.find((item) =>
//             item.text.includes("去领取奖励")
//         ).center;
//         广告循环次数 = 0
//         HID.mouseClick(按钮位置[0], 按钮位置[1]);
//         sleep(1000);
//         return true;
//     }
// }
// //
// function 返回继续体验(inputton, yoloinputton) {
//     var 返回继续体验广告 = FW("返回继续体验", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (返回继续体验广告) {
//         let 右上角跳过 = 跳过(inputton, yoloinputton);
//         if (右上角跳过) {
//             let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
//             if (离开时间) {
//                 utils.log("返回继续体验");
//                 HID.mouseClick(返回继续体验广告.x, 返回继续体验广告.y);
//                 广告循环次数 = 0
//                 sleep(5000);
//                 关闭快应用广告(离开时间 * 1000 + 2000);
//                 return true;
//             } else {
//                 return false;
//             }
//         }
//         return false;
//     }
// }
// //
// function 进入微信程序(inputton, yoloinputton) {
//     var 进入微信程序广告 = FW("进入微信小", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (进入微信程序广告) {
//         utils.log("进入微信小程序试玩");
//         let 离开时间 = 读秒(inputton, 0, 0, device.width, device.width * 0.3);
//         if (离开时间) {
//             HID.mouseClick(进入微信程序广告.x, 进入微信程序广告.y);
//             广告循环次数 = 0
//             sleep(2000);
//             关闭快应用广告(离开时间 * 1000 + 2000);
//             return true;
//         } else {
//             return false;
//         }
//     }
//     return false;
// }
// //
// function 查看广告详情(inputton, yoloinputton) {
//     var 进入查询广告 = FW("查看广告详情", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (进入查询广告) {
//         utils.log("查看广告详情");
//         HID.mouseClick(进入查询广告.x, 进入查询广告.y);
//         广告循环次数 = 0
//         sleep(2000);
//         关闭快应用广告(2000);
//         return true;
//     }
//     return false;
// }
// //
// function 右上角X(inputton, yoloinputton) {
//     var 右上X位置 = yoloinputton
//     if (右上X位置) {
//         if (右上X位置.x >= device.width * 0.6 && 右上X位置.x <= device.width && 右上X位置.y >= 0 && 右上X位置.y <= device.height * 0.3) {
//             return 右上X位置;
//         } else {
//             return false;
//         }
//     }
// }
// //
// function 读秒(inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
//     let 时间位置 = FW("秒", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
//     if (时间位置) {
//         if (时间位置.text.match(/\d+/g)) {
//             return Number(时间位置.text.match(/\d+/g)[0]);
//         }
//     } else {
//         let S = FW("S", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
//         if (S) {
//             if (S.text.match(/\d+/g)) {
//                 return Number(S.text.match(/\d+/g)[0]);
//             }
//         } else {
//             let s = FW("s", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
//             if (s) {
//                 if (s.text.match(/\d+/g)) {
//                     return Number(s.text.match(/\d+/g)[0]);
//                 }
//             }
//         }
//     }
//     return 0;
// }
// //
// function 跳过(inputton, yoloinputton) {
//     var 跳过位置 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
//     if (跳过位置) {
//         return 跳过位置;
//     } else {
//         return false;
//     }
// }
// //
// function 点击广告可领取(inputton, yoloinputton) {
//     let 点击广告可领取位置 = FW("点击广告可领取", inputton, 0, 0, device.width, device.height * 0.3);
//     if (点击广告可领取位置) {
//         return 点击广告可领取位置;
//     }
// }
// //
// function 体验可领取奖励(inputton, yoloinputton) {
//     let 体验可领取奖励位置 = FF([{ text: "体验", region: [0, 0, device.width, device.height * 0.3] }, { text: "可", region: [0, 0, device.width, device.height * 0.3] }], inputton);
//     if (体验可领取奖励位置.success) {
//         return 体验可领取奖励位置;
//     }
// }
// //处理快应用广告,(需要改动,打开APP()功能换成自己的)
// function 关闭快应用广告(自定义延迟time) {
//     let 机器型号 = device.brand.toUpperCase();
//     if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
//         HID.keyRecent();
//         sleep(3000);
//         for (let i = 0; i < 15; i++) {
//             let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
//             if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
//                 sleep(1000);
//                 utils.log("找到系统功能界面");
//                 sleep(自定义延迟time);
//                 utils.log("返回到APP");
//                 launchPackage(this.config.包名)
//                 sleep(1000);
//                 HID.keyBack();
//                 break;
//             } else {
//                 utils.log("尝试关闭快应用广告");
//                 HID.keyRecent();
//                 sleep(3000);
//             }
//         }
//     } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
//         HID.keyRecent();
//         sleep(3000);
//         for (let i = 0; i < 15; i++) {
//             let 机型型号X = yolofindOne("2", ["X"], [0, device.height * 0.83, device.width, device.height], { prob: 0.3, Nms: 0.45, size: 960 });
//             if (机型型号X) {
//                 sleep(1000);
//                 utils.log("找到系统功能界面");
//                 sleep(自定义延迟time);
//                 utils.log("返回到APP");
//                 // 打开APP();
//                 launchPackage(this.config.包名)
//                 sleep(1000);
//                 HID.keyBack();
//                 break;
//             } else {
//                 utils.log("尝试关闭快应用广告");
//                 HID.keyRecent();
//                 sleep(3000);
//             }
//         }
//     } else {
//         HID.keyRecent();
//         sleep(3000);
//         for (let i = 0; i < 15; i++) {
//             let 机器型号OCR = 识别全屏OCR();
//             let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
//             if (查找清除按钮) {
//                 sleep(1000);
//                 utils.log("找到系统功能界面");
//                 sleep(自定义延迟time);
//                 utils.log("返回到APP");
//                 launchPackage(this.config.包名)
//                 sleep(1000);
//                 HID.keyBack();
//                 break;
//             } else {
//                 utils.log("尝试关闭快应用广告");
//                 HID.keyRecent();
//                 sleep(3000);
//             }
//         }
//     }
// }
// //
// function 正在逛街(inputton, yoloinputton) {
//     var 查找逛街位置标签;
//     查找逛街位置标签 = FW("再逛", inputton, 0, 0, device.width, device.height * 0.3);
//     if (查找逛街位置标签) {
//         广告循环次数 = 0
//         var 是否有弹窗 = yoloinputton;
//         if (是否有弹窗) {
//             if (是否有弹窗.x >= 0 && 是否有弹窗.x <= device.width && 是否有弹窗.y >= device.height * 0.5 && 是否有弹窗.y <= device.height * 0.9) {
//                 utils.log("关闭逛街弹窗");
//                 HID.mouseClick(是否有弹窗.x, 是否有弹窗.y);
//                 sleep(1000);
//                 return true;
//             }
//         } else {
//             utils.log("正在广告逛街");
//             HID.mouseSwipe1(random(344, 711), 1700, random(343, 648), 466, 3, 2);
//             sleep(5000);
//             return true;
//         }
//     }
// }
// //
// function 去下载拿奖励(inputton, yoloinputton) {
//     let 去下载按钮 = FW("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
//     if (去下载按钮) {
//         utils.log("去下载拿奖励");
//         HID.mouseClick(去下载按钮.x, 去下载按钮.y);
//         sleep(1000);
//         关闭快应用广告(2000);
//         return true;
//     }
// }
// //
// function 去看下载领取奖励(inputton, yoloinputton) {
//     var 去看下载领取奖励按钮;
//     去看下载领取奖励按钮 = FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2] }, { text: "下载可", region: [0, 0, device.width, device.height * 0.2] }, { text: "秒", region: [0, 0, device.width, device.height * 0.2] }], inputton);
//     if (去看下载领取奖励按钮.success) {
//         广告循环次数 = 0
//         utils.log("等待自动放弃");
//         return true;
//     }
// }

// //////////////////////////////////////////////////////////////////////////////////
// /**
//  * 在屏幕上查找第一个指定标签
//  * @param {string} yoloName - 使用的模型名称
//  * @param {string[]} labels - 要查找的标签数组
//  * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
//  * @param {Object} [config] - 其他配置参数
//  * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
//  */
// function yolofindOne(yoloName, labels, region, config) {
//     config = config || {}
//     region = region || [0, 0, $device.width, $device.height];
//     // var bbox = YOLO.detect(captureScreen(), { prob: config.prob || 0.3, Nms: config.Nms || 0.45, imageSize: config.size || 640, yoloName: yoloName || '2' })
//     var bbox = YOLO.detect(captureScreen(), config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName || '2')
//     var filterBbox = bbox.filter((e) => {
//         var x = e.x1 + (e.x2 - e.x1) / 2;
//         var y = e.y1 + (e.y2 - e.y1) / 2;
//         return (
//             labels.includes(e.label) &&
//             x > region[0] &&
//             x < region[2] &&
//             y > region[1] &&
//             y < region[3]
//         );
//     });
//     // utils.log(filterBbox);
//     if (filterBbox.length === 0) {
//         return null;
//     }
//     return {
//         x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
//         y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
//     };
// };
// ///////////
// function 识别全屏OCR() {
//     var ppOCR = $plugins.load("com.daowuya.ppocrv3");
//     ppOCR.init(false);
//     var confidence = 0.3;
//     var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
//     var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
//     var result = ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
//     ppOCR.exit();
//     return result;
// }
// function 识别全屏yoloX() {
//     return yolofindOne("2", ["X"], false, { prob: 0.3, Nms: 0.45, size: 960 });
// }
// function 全屏识别指定yoloTrash() {
//     return yolofindOne("trash", ["trash"], false, { prob: 0.9, Nms: 0.45, size: 680 });
// }
// //查找文字判断多个预选的文字是否在预定的区域内
// function FF(searchs, rigion) {
//     var success = searchs.every((target) => {
//         return rigion.some((item) => {
//             return (item.text.includes(target.text) && item.center[0] >= target.region[0] && item.center[0] <= target.region[2] && item.center[1] >= target.region[1] && item.center[1] <= target.region[3]);
//         });
//     });
//     return {
//         success, rigion: rigion.filter((item) => searchs.find((i) => item.text.includes(i.text))),
//     };
// }
// //查找指定的文字是否在预定的区域内
// function FW(Word, KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
//     var result = KKresult;
//     var resultfn = result.filter((item) =>
//         item.text.includes(Word) &&
//         item.center[0] >= XTOP &&
//         item.center[0] <= XBOTTOM &&
//         item.center[1] >= YTOP &&
//         item.center[1] <= YBOTTOM
//     ).sort((a, b) => a.center[0] - b.center[0]).sort((a, b) => a.center[1] - b.center[1]);
//     if (resultfn.length > 0) {
//         var [x, y] = resultfn[0].center;
//         return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
//     } return null;
// }
// //查找指定的文字是否在预定的区域内绝对相等
// function FWW(Word, YYresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
//     var result = YYresult;
//     var resultfn = result.filter((item) =>
//         item.text === Word &&
//         item.center[0] >= XTOP &&
//         item.center[0] <= XBOTTOM &&
//         item.center[1] >= YTOP &&
//         item.center[1] <= YBOTTOM
//     ).sort((a, b) => a.center[0] - b.center[0]).sort((a, b) => a.center[1] - b.center[1]);
//     if (resultfn.length > 0) {
//         var [x, y] = resultfn[0].center;
//         return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
//     }
//     return null;
// }
// ///////////////////////////
// function 跳过最左边是否有数字(inputton, yoloinputton) {
//     let 判断跳过的坐标 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
//     if (判断跳过的坐标) {
//         let validItems = inputton.filter(item => item.center[1] < 判断跳过的坐标.y + 30 && item.center[1] > 判断跳过的坐标.y - 30);
//         let leftmostItem = validItems.reduce((prev, curr) => curr.center[0] < prev.center[0] ? curr : prev, validItems[0]);
//         return leftmostItem.text;
//     }
//     return 0;
// }
// //命名配置文件的功能
// function getCurrentDateYyyyMmDd() {
//     const now = new Date();
//     const year = now.getFullYear();
//     const month = (now.getMonth() + 1).toString().padStart(2, "0"); // 月份从0开始
//     const day = now.getDate().toString().padStart(2, "0");
//     return `${year}${month}${day}`;
// }
// //读取TXT文件指定行
// function readSpecificLine(filePath, lineNumber) {
//     let writer = files.open(filePath, "r");
//     let content = writer.read();
//     let lines = content.split("\n");
//     if (lineNumber < 1 || lineNumber > lines.length) {
//         writer.close();
//         return null;
//     }
//     writer.close();
//     return lines[lineNumber - 1].trim();
// }
// //写入TXT文件指定行
// function writeToSpecificLine(filePath, lineNumber, newContent) {
//     let file = open(filePath, "r");
//     let lines = file.readlines();
//     file.close();
//     if (lineNumber < 1 || lineNumber > lines.length + 1) {
//         return;
//     }
//     if (lineNumber <= lines.length) {
//         lines[lineNumber - 1] = newContent;
//     } else {
//         return;
//     }
//     file = open(filePath, "w");
//     file.writelines(lines);
//     file.close();
// }

module.exports = zh