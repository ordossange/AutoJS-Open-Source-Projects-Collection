"auto";

auto.waitFor();

function tap(x, y, delayMs) {
  click(x, y);
  sleep(delayMs || 1000);
}

function run() {
  // 启动后先等待一段时间
  sleep(3000);

  // 第1步：进入工作台
  tap(450, 2195, 3000);

  // 第2步：点击 D盾
  tap(138, 839, 3000);

  // 第3步：点击 复制动态码
  tap(540, 1582, 100);

  tap(81, 206, 100);
  // 立即返回主页面
  home();
  exit();
}

run();
