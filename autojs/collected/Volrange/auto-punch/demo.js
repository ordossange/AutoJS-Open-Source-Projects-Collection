"auto";

var SCHEDULES = [
  { hour: 8, minute: 0 },
  { hour: 14, minute: 30 },
  { hour: 20, minute: 0 },
];

function runOnce() {
  // 给一点启动缓冲时间
  sleep(3000);

  // 第1步
  click(450, 2195);
  sleep(10000);

  // 第2步
  click(700, 500);
  sleep(10000);

  // 第3步
  click(168, 853);
  sleep(10000);

  // 第4步
  click(500, 1450);
  sleep(10000);

  // 第5步
  click(450, 2200);
  sleep(10000);

  // 第6步
  click(81, 206);
  sleep(10000);

  // 第7步
  click(81, 206);
}

function getNextRunTime(now) {
  var candidates = [];

  for (var i = 0; i < SCHEDULES.length; i++) {
    var t = SCHEDULES[i];
    var d = new Date(now.getTime());
    d.setHours(t.hour, t.minute, 0, 0);
    candidates.push(d);
  }

  candidates.sort(function (a, b) {
    return a.getTime() - b.getTime();
  });

  for (var j = 0; j < candidates.length; j++) {
    if (candidates[j].getTime() > now.getTime()) {
      return candidates[j];
    }
  }

  // 今天的时间点都过了，安排到明天第一个时间点
  var tomorrow = new Date(now.getTime() + 24 * 60 * 60 * 1000);
  tomorrow.setHours(SCHEDULES[0].hour, SCHEDULES[0].minute, 0, 0);
  return tomorrow;
}

function formatTime(date) {
  function pad(n) {
    return n < 10 ? "0" + n : "" + n;
  }
  return (
    date.getFullYear() +
    "-" +
    pad(date.getMonth() + 1) +
    "-" +
    pad(date.getDate()) +
    " " +
    pad(date.getHours()) +
    ":" +
    pad(date.getMinutes()) +
    ":" +
    pad(date.getSeconds())
  );
}

// 等待无障碍服务开启
auto.waitFor();

while (true) {
  var now = new Date();
  var nextRun = getNextRunTime(now);
  var waitMs = nextRun.getTime() - now.getTime();

  log("当前时间: " + formatTime(now));
  log("下次执行: " + formatTime(nextRun));
  log("等待毫秒: " + waitMs);

  sleep(waitMs);

  log("开始执行任务: " + formatTime(new Date()));
  runOnce();
  log("任务执行完成: " + formatTime(new Date()));
}
