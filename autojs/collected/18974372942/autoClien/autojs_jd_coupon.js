// 京东微信群自动领券 Auto.js 6 脚本
// 监听通知栏消息，自动识别所有京东券链接格式并请求API

// 监听通知栏消息
events.observeNotification();
toast("京东自动领券助手已启动");

events.on("notification", function(n) {
    var text = n.getText();
    if (!text) return;
    // 匹配所有京东券链接（支持key/roleId和linkKey两种格式）
    var match = text.match(/https?:\/\/coupon\.m\.jd\.com\/coupons\/show\.action\?[^\s]+/);
    if (match) {
        var url = match[0];
        toast("检测到京东券链接，自动请求API");
        // 你的电脑IP和端口
        var api = "http://192.168.18.239:5000/auto_coupon?url=" + encodeURIComponent(url);
        // 发起GET请求
        threads.start(function(){
            try {
                var r = http.get(api);
                toast("API返回: " + r.statusCode);
            } catch(e) {
                toast("API请求失败: " + e);
            }
        });
    }
}); 