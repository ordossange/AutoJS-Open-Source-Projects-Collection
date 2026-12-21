const customize = require("./图色文字");
// var Hid = require("./hid");
// const hid = new Hid();
// hid.envInit();
// while (!hid.deviceState()) {
//   hid.deviceConnect();
//   sleep(5000);
//   toast(
//     hid.deviceState()
//       ? "设备连接成功"
//       : "设备连接失败，请检查蓝牙是否连接到设备"
//   );
// }
if (images.getScreenCaptureOptions()) {
  console.log("截图权限已获取");
  listfile();
  appcyzq();
} else {
  if (!requestScreenCapture()) {
    console.log("请求截图权限失败");
    exit();
  } else {
    console.log("已获取到截图权限");
    listfile();
    sleep(3000);
    appcyzq();
  }
}
function listfile() {
  files.ensureDir("/sdcard/成语赚钱/");
  let pic1list = files.exists("/sdcard/成语赚钱/开红包.png");
  if (!pic1list) {
    let url =
      "/oss/earnings-rose/files/3/2db8d367-37df-4f6b-bfb7-6e4ea8758608";
    let immg = images.load(
      url.replace("/oss", "http://doudoubadingzi.cn:9000")
    );
    images.save(immg, "/sdcard/成语赚钱/开红包.png", "png", 100);
    immg.recycle();
  }
  let pic2list = files.exists("/sdcard/成语赚钱/主界面.png");
  if (!pic2list) {
    let url =
      "/oss/earnings-rose/files/3/22471675-0dd8-49f5-ba95-52c047a32143";
    let immg = images.load(
      url.replace("/oss", "http://doudoubadingzi.cn:9000")
    );
    images.save(immg, "/sdcard/成语赚钱/主界面.png", "png", 100);
    immg.recycle();
  }
  let pic3list = files.exists("/sdcard/成语赚钱/答案.png");
  if (!pic3list) {
    let url =
      "/oss/earnings-rose/files/3/bce491ed-b547-4424-b5d7-1d9be6d7873c";
    let immg = images.load(
      url.replace("/oss", "http://doudoubadingzi.cn:9000")
    );
    images.save(immg, "/sdcard/成语赚钱/答案.png", "png", 100);
    immg.recycle();
  }
  let pic4list = files.exists("/sdcard/成语赚钱/答案上.png");
  if (!pic4list) {
    let url =
      "/oss/earnings-rose/files/3/c048587f-affe-4ecb-a906-f13082c3cb01";
    let immg = images.load(
      url.replace("/oss", "http://doudoubadingzi.cn:9000")
    );
    images.save(immg, "/sdcard/成语赚钱/答案上.png", "png", 100);
    immg.recycle();
  }
  let pic5list = files.exists("/sdcard/成语赚钱/回答错误.png");
  if (!pic5list) {
    let url =
      "/oss/earnings-rose/files/3/06d3c418-e307-4d14-8243-95d6d7f46fd2";
    let immg = images.load(
      url.replace("/oss", "http://doudoubadingzi.cn:9000")
    );
    images.save(immg, "/sdcard/成语赚钱/回答错误.png", "png", 100);
    immg.recycle();
  }
}

function appcyzq() {
  var 提现次数 = 0;
  while (提现次数 != 2) {
    if (currentPackage() == "com.allsorts.guess.chengyu") {
      var 跳过 = 广告跳过();
      if (跳过) {
        sleep(10);
        if (广告读秒()) {
          console.log("广告播放中等待跳过");
        } else {
          console.log("广告播放完毕");
          sleep(customize.getrandomNum(1000, 2000));
          click(跳过.centerX(), 跳过.centerY());
          sleep(2000);
        }
      } else {
        var 右上X = 广告退出情况1();
        if (右上X) {
          sleep(10);
          if (广告读秒()) {
            console.log("广告播放中等待关闭");
          } else {
            console.log("广告播放完毕");
            sleep(customize.getrandomNum(1000, 2000));
            click(右上X.x, 右上X.y);
            sleep(2000);
          }
        } else {
          右上X = 广告退出情况2();
          if (右上X) {
            if (广告读秒()) {
              console.log("广告播放中等待跳过");
            } else {
              console.log("广告播放完成");
              sleep(customize.getrandomNum(1000, 2000));
              click(右上X.x, 右上X.y);
              sleep(2000);
            }
          } else {
            右上X = 广告退出情况3();
            if (右上X) {
              if (广告读秒()) {
                console.log("广告播放中等待跳过");
              } else {
                console.log("广告播放完成");
                sleep(customize.getrandomNum(1000, 2000));
                click(右上X.x, 右上X.y);
                sleep(2000);
              }
            } else {
              var 左侧退出按钮 = 左侧关闭按钮();
              if (左侧退出按钮) {
                sleep(customize.getrandomNum(1000, 2000));
                click(左侧退出按钮.x, 左侧退出按钮.y);
              } else {
                var 红包 = 点红包();
                if (红包) {
                  console.log("点击打开红包");
                  sleep(customize.getrandomNum(1000, 2000));
                  click(红包.x, 红包.y);
                  sleep(2000);
                } else {
                  var 设置按钮 = 主界面();
                  if (设置按钮) {
                    console.log("找到游戏主界面");
                    var 答案 = 寻找答案();
                    if (答案) {
                      console.log("开始答题");
                      sleep(customize.getrandomNum(1000, 2000));
                      click(答案.x, 答案.y);
                      sleep(2000);
                    } else {
                      var 答题结果 = 回答错误();
                      if (答题结果) {
                        console.log("回答错误跳过下一题");
                        sleep(customize.getrandomNum(1000, 2000));
                        click(答题结果.x, 答题结果.y);
                        sleep(2000);
                      }
                    }
                    打开广告();
                    sleep(10);
                    退出下载();
                    关闭app弹窗();
                    sleep(10);
                  } else {
                    console.log("寻找目标对象中");
                  }
                }
              }
            }
          }
        }
      }
      var 弹窗 = 残忍离开();
      if (弹窗) {
        console.log("关闭广告中弹窗");
        sleep(customize.getrandomNum(1000, 2000));
        click(弹窗.x, 弹窗.y);
        sleep(2000);
      }
    } else {
      console.log("未检测到程序运行,尝试重新打开APP");
      app.launch("com.allsorts.guess.chengyu");
      sleep(5000);
    }
  }
}

function 广告退出情况1() {
  var w = customize.findcoloscustom(
    "#f6f6f6",
    [
      [1, 0, "#f6f6f6"],
      [2, 0, "#f6f6f6"],
      [1, 1, "#ffffff"],
      [2, 1, "#ffffff"],
      [1, 2, "#ffffff"],
      [2, 2, "#ffffff"],
      [1, 3, "#f6f6f6"],
      [2, 3, "#f6f6f6"],
    ],
    device.width / 1.2,
    0,
    device.width,
    device.height / 8.5,
    1.0
  );
  if (w) {
    console.log(w);
    return w;
  } else {
    return false;
  }
}
function 广告退出情况2() {
  var w = boundsInside(device.width / 2, 0, device.width, device.height / 3)
    .packageName("com.allsorts.guess.chengyu")
    .className("android.widget.ImageView")
    .clickable(true)
    .depth(5)
    .findOne(500);
  if (w) {
    var C = w.bounds();
    return {
      x: C.centerX(),
      y: C.centerY(),
    };
  } else {
    return false;
  }
}
function 广告退出情况3() {
  let 关闭位置 = customize.findcoloscustom(
    "#fefefe",
    [
      [1, 0, "#fefefe"],
      [1, 1, "#fefefe"],
      [0, 1, "#fefefe"],
      [-1, 1, "#fefefe"],
      [-1, 2, "#fefefe"],
      [0, 2, "#fefefe"],
      [1, 2, "#fefefe"],
      [2, 2, "#fefefe"],
      [-2, 3, "#fefefe"],
      [-1, 3, "#fefefe"],
      [0, 3, "#fefefe"],
      [1, 3, "#fefefe"],
      [2, 3, "#fefefe"],
      [3, 3, "#fefefe"],
      [3, 4, "#fefefe"],
      [4, 5, "#fefefe"],
      [5, 6, "#fefefe"],
      [6, 7, "#fefefe"],
      [7, 8, "#fefefe"],
    ],
    device.width / 1.2,
    0,
    device.width,
    device.height / 8.5,
    1.0
  );
  if (关闭位置) {
    console.log(关闭位置);
    return 关闭位置;
  } else {
    return false;
  }
}
function 左侧关闭按钮() {
  let 按钮位置 = customize.findcoloscustom(
    "#a4a4a4",
    [
      [0, 1, "#a4a4a4"],
      [0, 2, "#a4a4a4"],
      [0, 3, "#a4a4a4"],
      [1, 3, "#a4a4a4"],
      [2, 4, "#a4a4a4"],
      [3, 5, "#a4a4a4"],
      [4, 6, "#a4a4a4"],
      [5, 7, "#a4a4a4"],
      [6, 8, "#a4a4a4"],
      [7, 9, "#a4a4a4"],
      [8, 10, "#a4a4a4"],
      [9, 11, "#a4a4a4"],
    ],
    0,
    0,
    device.width / 3.77,
    device.height / 8.44,
    0.95
  );
  if (按钮位置) {
    return {
      x: 按钮位置.x + customize.getrandomNum(10, 30),
      y: 按钮位置.y + customize.getrandomNum(10, 30),
    };
  } else {
    return null;
  }
}
function 广告跳过() {
  var w = boundsInside(0, 0, device.width, device.height / 3)
    .packageName("com.allsorts.guess.chengyu")
    .textContains("跳过")
    .findOne(500);
  if (w) {
    return w.bounds();
  } else {
    return false;
  }
}
function 广告读秒() {
  var w = boundsInside(0, 0, device.width, device.height / 4.67)
    .packageName("com.allsorts.guess.chengyu")
    .textContains("s")
    .findOne(500);
  if (w) {
    if (w.text().length < 8) {
      return true;
    } else {
      var X = boundsInside(0, 0, device.width, device.height / 4.67)
        .packageName("com.allsorts.guess.chengyu")
        .textContains("秒")
        .findOne(500);
      if (X) {
        return true;
      } else {
        return false;
      }
    }
  } else {
    var X = boundsInside(0, 0, device.width, device.height / 4.67)
      .packageName("com.allsorts.guess.chengyu")
      .textContains("秒")
      .findOne(500);
    if (X) {
      return true;
    } else {
      return false;
    }
  }
}
function 残忍离开() {
  var w = boundsInside(0, device.height / 2, device.width, device.height)
    .packageName("com.allsorts.guess.chengyu")
    .text("残忍离开")
    .findOne(500);
  if (w) {
    var C = w.bounds();
    return {
      x: C.centerX(),
      y: C.centerY(),
    };
  } else {
    return false;
  }
}
function 打开广告() {
  let 弹窗位置 = boundsInside(0, device.height / 2, device.width, device.height)
    .packageName("com.allsorts.guess.chengyu")
    .className("android.widget.TextView")
    .text("查看广告详情")
    .findOne(500);
  if (弹窗位置) {
    sleep(customize.getrandomNum(1000, 2000));
    var C = 弹窗位置.bounds();
    click(C.centerX(), C.centerY());
  }
}
function 退出下载() {
  下载界面 = customize.findcoloscustom(
    "#666666",
    [
      [1, 1, "#666666"],
      [2, 2, "#666666"],
      [3, 3, "#666666"],
      [4, 4, "#666666"],
      [5, 5, "#666666"],
      [6, 6, "#666666"],
      [7, 7, "#666666"],
      [8, 8, "#666666"],
      [9, 9, "#666666"],
      [10, 10, "#666666"],
      [11, 11, "#666666"],
      [12, 12, "#666666"],
      [13, 13, "#666666"],
      [14, 14, "#666666"],
      [15, 15, "#666666"],
      [16, 16, "#666666"],
      [17, 17, "#666666"],
      [18, 18, "#666666"],
      [19, 19, "#666666"],
    ],
    device.width / 1.2,
    0,
    device.width,
    device.height / 8.5,
    0.98
  );
  console.log(下载界面);

  if (下载界面) {
    sleep(customize.getrandomNum(1000, 2000));
    back();
    console.log("关闭下载界面");
  }
}
function 关闭app弹窗() {
  let 弹窗位置 = boundsInside(0, device.height / 2, device.width, device.height)
    .packageName("com.allsorts.guess.chengyu")
    .className("android.widget.TextView")
    .text("放弃福利")
    .findOne(500);
  if (弹窗位置) {
    sleep(customize.getrandomNum(1000, 2000));
    var C = 弹窗位置.bounds();
    click(C.centerX(), C.centerY());
  }
}
function 点红包() {
  let 红包位置 = customize.findpic(
    "/sdcard/成语赚钱/开红包.png",
    0,
    0,
    device.width,
    device.height / 2,
    1.0,
    false
  );
  if (红包位置) {
    return {
      x: 红包位置.x + customize.getrandomNum(10, 30),
      y: 红包位置.y + customize.getrandomNum(10, 30),
    };
  } else {
    return null;
  }
}
function 主界面() {
  let 主界面位置 = customize.findpic(
    "/sdcard/成语赚钱/主界面.png",
    0,
    0,
    device.width,
    device.height / 2,
    0.95,
    false
  );
  if (主界面位置) {
    return true;
  } else {
    return null;
  }
}
function 寻找答案() {
  var 答案位置 = customize.findpic(
    "/sdcard/成语赚钱/答案.png",
    0,
    device.height / 2,
    device.width,
    device.height,
    0.7,
    false
  );
  if (答案位置) {
    let 随机位置 = customize.getrandomNum(1, 2);
    if (随机位置 == 1) {
      var 答案位置上 = customize.findpic(
        "/sdcard/成语赚钱/答案上.png",
        0,
        device.height / 2,
        device.width,
        device.height,
        0.7,
        false
      );
      if (答案位置上) {
        return {
          x: 答案位置上.x + customize.getrandomNum(100, 500),
          y: 答案位置上.y + customize.getrandomNum(10, 30),
        };
      } else {
        return null;
      }
    } else {
      return {
        x: 答案位置.x + customize.getrandomNum(100, 500),
        y: 答案位置.y + customize.getrandomNum(10, 30),
      };
    }
  } else {
    return null;
  }
}
function 回答错误() {
  var 错误位置 = customize.findpic(
    "/sdcard/成语赚钱/回答错误.png",
    0,
    device.height / 2,
    device.width,
    device.height,
    0.8,
    false
  );
  if (错误位置) {
    var 跳过下一题位置 = customize.findWordsappoint(
      "进入下一题",
      0,
      device.height / 2,
      device.width,
      device.height
    );
    if (跳过下一题位置) {
      return {
        x: 跳过下一题位置.x + customize.getrandomNum(10, 80),
        y: 跳过下一题位置.y + customize.getrandomNum(0, 20),
      };
    } else {
      return null;
    }
  } else {
    return null;
  }
}
