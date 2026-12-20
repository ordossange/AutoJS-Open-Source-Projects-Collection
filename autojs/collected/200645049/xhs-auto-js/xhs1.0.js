toast("开始");

const now = new Date();
console.log(now);

var packageName = "com.xingin.xhs";
//depth 20
var scrollClassName = "androidx.recyclerview.widget.RecyclerView";
//depth 9
var buttonParentClassName = "android.view.ViewGroup";
//10
var buttonClasName = "android.widget.Button";
//11
var textClassName = "android.widget.TextView";
//关注作者列表
var authors = ["李", "刘", "周"];
//最多点赞次数
var maxLikeNum = 3;
//记录点赞次数
var database = {};
//截图保存目录
var year = now.getFullYear();
var month = now.getMonth() + 1;
var day = now.getDate();
var baseSaveDir =
  files.cwd() + "/screenshots/" + year + "" + month + "" + day + "/";

//申请截图权限
if (!requestScreenCapture()) {
  toast("请求截图失败");
  exit();
}

//启动app
launchApp();

//开始循环滚动
main();

function launchApp() {
  var a1 = app.launchPackage(packageName);
  console.log("a1", a1);
  //等待页面加载完毕
  sleep(5000);
}

function reLaunchApp() {
  // 打开应用设置页
  app.openAppSetting(packageName);
  sleep(1500);
  //点击「结束运行 / 强行停止」
  let btn = textMatches(/(结束运行|强行停止)/).findOne(3000);
  if (btn) {
    btn.click();
    sleep(1000);
  }
  //返回桌面
  back();
  sleep(1000);
  //重新启动应用
  launchApp();
}

function main() {
  //滚动50次
  for (let index = 0; index < 100; index++) {
    var c1 = className(scrollClassName).depth(20).findOne(5000);
    console.log("c1", c1);
    if (c1) {
      c1.scrollForward();
    } else {
      //退出重进
      reLaunchApp();
    }
    sleep(2000);
    for (var author of authors) {
      console.log("author", author);
      var t1 = textContains(author).depth(25).findOne(1000);
      console.log("t1", t1);
      if (t1) {
        var p1 = t1.parent();
        while (p1) {
          if (p1.clickable) {
            p1.click();
            //等待5秒
            sleep(random(5000, 6000));
            //点赞/收藏
            var realLike = like(author);
            //截图保存
            if (realLike) {
              //等待5秒
              sleep(random(5000, 6000));
              //返回主页
              back();
              //等待5秒
              sleep(random(5000, 6000));
              catpureScreen(author);
            } else {
              //返回主页
              back();
            }
            break;
          }
          p1 = p1.parent();
        }
        sleep(random(2000, 3000));
      }
    }
  }
}

function like(author) {
  if (database[author] && database[author] >= maxLikeNum) {
    console.log("达到最大点赞次数", author, database[author]);
    return false;
  }

  sleep(1000);

  var buttonParent = className(buttonParentClassName).depth(9).find();
  if (!buttonParent || buttonParent.length == 0) {
    toast("未找到按钮父节点");
    return false;
  }

  //3个按钮，对应点赞、收藏、评论
  var buttons = buttonParent[0].find(className(buttonClasName));
  if (!buttons || buttons.length !== 3) {
    toast("未找到点赞收藏评论按钮");
    return false;
  }

  toast("开始浏览点赞收藏");
  var realLike = true;

  var w = device.width;
  var h = device.height;

  for (let i = 1; i <= 12; i++) {
    swipe(
      (w * random(40, 60)) / 100,
      (h * random(70, 80)) / 100,
      (w * random(40, 60)) / 100,
      (h * random(30, 40)) / 100,
      random(1000, 3000)
    );
  }

  //判断点赞、收藏
  console.log(buttons[0].clickable());
  var currentLikeNum = Number(
    buttons[0].find(className(textClassName))[0].text()
  );
  console.log("currentLikeNum", currentLikeNum);
  buttons[0].click();
  buttons[1].click();
  sleep(2000);
  var nextLikeNum = Number(buttons[0].find(className(textClassName))[0].text());
  console.log("nextLikeNum", nextLikeNum);
  if (nextLikeNum < currentLikeNum) {
    buttons[0].click();
    buttons[1].click();
    realLike = false;
    sleep(2000);
  }
  //记录真实点赞次数
  if (realLike) {
    if (!database[author]) {
      database[author] = 0;
    }
    database[author]++;
  }

  toast("结束浏览点赞收藏");

  return realLike;
}

function catpureScreen(author) {
  var screen = captureScreen();
  files.ensureDir(baseSaveDir);
  var path = baseSaveDir + author + database[author] + ".jpg";
  images.save(screen, path);
  toast("截图已保存：" + path);
}

console.log(database);

toast("结束");
