// ================================================================
// 发起端（AutoJs6 WebView 注册脚本）取码/填码 参考片段
// 从实测脚本抽取（x.ai 注册 WebView 流程），变量名保持原样便于对照。
// RUNID = 本轮唯一标识（String(Date.now())），三个握手文件都靠它隔离。
// ================================================================

var REG = "/storage/emulated/0/Auto js6/域名邮箱注册";   // 握手目录（按你的部署改）
var RUNID = String(Date.now());

// ---- 1) 发起：告诉取码端"这一轮要收哪个邮箱的码" ----
// 提交邮箱表单后立刻写（先写再等，避免"信到了但没人认领"）
function askCode(email) {
    files.ensureDir(REG + "/log/");
    files.write(REG + "/log/otp_want.txt", email + "|" + RUNID);
}

// ---- 2) 等待：轮询本轮的码文件 ----
// 100ms 一跳（文件在本地，比网络轮询便宜得多）；上限 5 分钟，超了当本轮失败
function codeFromFile() {
    var f = REG + "/log/grok_otp_" + RUNID + ".txt";
    var w0 = Date.now();
    while (Date.now() - w0 < 300000) {
        try { if (files.exists(f)) { var c = String(files.read(f)).trim(); if (c) return c; } } catch (e) {}
        sleep(100);
    }
    return null;
}

// ---- 3) 回填：把码写进页面（关键：绕过框架的受控输入） ----
// 实测踩过的点：
//   a. 码原形是 12A-34B / 123-456 这种带分隔符的，先拍平成 12A34B
//   b. 页面有两种形态：六格分开的输入框（maxLength=1）或一个大输入框 —— 都要支持
//   c. 直接 el.value=x 不触发框架（React 受控组件会吞掉）：
//      必须 Object.getOwnPropertyDescriptor(el.__proto__,'value').set.call(el,x)
//      + el.dispatchEvent(new Event('input',{bubbles:true}))
function fillCode(code) {
    var flat = code.replace(/-/g, "");
    return runJsSync("(function(code){try{var ins=document.querySelectorAll('input');" +
        "var vis=[];for(var i=0;i<ins.length;i++){var t=(ins[i].type||'').toLowerCase();" +
        "if(t==='email'||t==='password'||t==='hidden'||t==='checkbox')continue;" +
        "var r=ins[i].getBoundingClientRect();if(r.width<=0||r.height<=0)continue;vis.push(ins[i]);}" +
        "if(vis.length===0)return 'NOBOX';var d;" +
        "var one=vis.filter(function(e){return String(e.maxLength)==='1'||e.getAttribute('maxlength')==='1';});" +
        "if(one.length>=4){for(var k=0;k<one.length&&k<code.length;k++){" +
        "d=Object.getOwnPropertyDescriptor(one[k].__proto__,'value');d.set.call(one[k],code.charAt(k));" +
        "one[k].dispatchEvent(new Event('input',{bubbles:true}));}return 'FILLED_BOXES_'+one.length;}" +
        "d=Object.getOwnPropertyDescriptor(vis[0].__proto__,'value');d.set.call(vis[0],code);" +
        "vis[0].dispatchEvent(new Event('input',{bubbles:true}));return 'FILLED_ONE';}" +
        "catch(e){return 'E:'+e;}})('" + flat + "')");
}

// ---- 4) 状态（可选）：把取码端状态注到 WebView 顶层状态条 ----
// 取码端把状态行写进 watch 日志；按【当前 runid】过滤再往后取，避免上一轮的超时
// 污染本轮显示。状态词表：等待接收验证码 / 提取验证码 / 提取成功 / 写入验证码 / 超时未收到
// 状态条要挂 WebView 顶层（frame 最后一个子节点），页面跳转/cookie 弹层都盖不住它。
