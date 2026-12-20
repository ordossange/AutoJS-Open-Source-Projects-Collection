auto();

var _input =id("com.tencent.mobileqq:id/input");
var _send = id("com.tencent.mobileqq:id/send_btn");

toast("开始自动刷屏");
for (var i = 1; i < 30; i++) {
    _input.setText(i.toString());
    sleep(20 + random(-10, 50));
    _send.click();
    sleep(80 + random(-50, 50));
}
toast("结束自动刷屏");
