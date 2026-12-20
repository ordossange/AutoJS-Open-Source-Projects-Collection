// MIT. AutoJs6 Android only. No root, no sending, no unlock, no hidden capture.
// Source: https://github.com/SuperMonster003/AutoJs6
var CONFIG = /*__CONFIG__*/ {};
if (!CONFIG.chat) {
  CONFIG = {chat: dialogs.rawInput('只读取哪个测试聊天？', '采集测试群'), run:'A01', expected:10, pages:6};
}
if (!CONFIG.chat || !/^[A-Z0-9]{2,12}$/.test(CONFIG.run)) exit();
if (!auto.service) { alert('请先在 AutoJs6 开启无障碍服务，再运行。'); exit(); }
var PKG = 'com.tencent.mm';
var stopped = false;
var report = {schema:1,source:'autojs6',chat:CONFIG.chat,run:CONFIG.run,expected:CONFIG.expected,startedAt:new Date().toISOString(),screens:[],stopReason:'尚未开始',coverage:'unknown',device:{brand:String(device.brand),model:String(device.model),sdk:Number(device.sdkInt)}};
var deadline = 0;
var chars = 0;
function locked() {return context.getSystemService('keyguard').isKeyguardLocked();}
function titleMatches() {
  var nodes = packageName(PKG).textMatches(/.+/).find();
  for(var i=0;i<nodes.size();i++) {
    var n=nodes.get(i), t=String(n.text()), b=n.bounds();
    // Some group titles include a member count. Require the whole title.
    var plain=t.replace(/[（(]\d+[)）]$/, '').trim();
    if((t===CONFIG.chat || plain===CONFIG.chat) && b.top>=0 && b.bottom<device.height*0.20 && b.width()>0)return true;
  }
  return false;
}
function chatReady() {return currentPackage()===PKG && titleMatches() && packageName(PKG).className('android.widget.EditText').exists();}
function guard() {
  if(stopped)throw Error('音量上键停止');
  if(locked())throw Error('手机已锁屏，停止');
  if(Date.now()>deadline)throw Error('达到 30 秒上限');
  if(!chatReady())throw Error('聊天标题或文字输入框无法确认，停止');
}
function openTarget() {
  if(locked())throw Error('手机锁屏，未尝试解锁');
  app.launchPackage(PKG);sleep(1500);
  if(chatReady())return;
  // Only click a unique exact-name row on the conversation-list screen.
  // No search entry, no message text entry, no coordinate guessing.
  if(packageName(PKG).className('android.widget.EditText').exists())throw Error('当前是其他聊天，请回到微信聊天列表后重试');
  if(!packageName(PKG).text('通讯录').exists() || !packageName(PKG).text('发现').exists())throw Error('无法确认微信聊天列表，请先打开目标聊天再运行一次');
  var matches=packageName(PKG).text(CONFIG.chat).find();
  if(matches.size()!==1)throw Error('聊天名称不唯一或不在当前列表；请把测试聊天置顶后重试');
  var n=matches.get(0);
  if(n.bounds().top<device.height*0.15)throw Error('聊天行位置无法确认');
  for(var j=0;j<5 && n;j++,n=n.parent()) {if(n.clickable()) {n.click();sleep(900);if(!chatReady())throw Error('打开后聊天标题无法确认');return;}}
  throw Error('聊天行不可点击，未使用坐标替代');
}
function snapshot() {
  var nodes=packageName(PKG).textMatches(/.+/).find(), texts=[];
  for(var i=0;i<nodes.size() && texts.length<200;i++) {
    var n=nodes.get(i),b=n.bounds(),t=String(n.text());
    if(b.width()>0 && b.height()>0 && b.top>device.height*0.18 && b.bottom<device.height*0.9 && t) {
      if(chars+t.length>180000)throw Error('达到报告大小上限');
      texts.push(t.slice(0,4000));chars+=t.length;
    }
  }
  return {at:new Date().toISOString(),texts:texts};
}
function historyList() {
  var nodes=packageName(PKG).scrollable(true).find(), best=null, area=0;
  for(var i=0;i<nodes.size();i++) {var n=nodes.get(i),b=n.bounds();if(b.top>=device.height*0.10 && b.bottom<=device.height*0.96 && b.height()>device.height*0.35 && b.width()*b.height()>area) {best=n;area=b.width()*b.height();}}
  return best;
}
var output='';
function syncReport(path) {
  var store=storages.create('wechat_probe_sync'),endpoint=store.get('endpoint',''),token=store.get('token','');
  if(!endpoint || !token)return '未配置上传，报告仅保存在手机';
  if(!/^https:\/\/[^\s?#]+\/reports$/.test(endpoint) || token.length<32)return '上传配置无效，报告保留';
  if(files.exists(path+'.sent'))return '之前已获接收端确认';
  var connection=null;
  try {
    var bytes=new java.lang.String(files.read(path)).getBytes('UTF-8');
    var hash=java.security.MessageDigest.getInstance('SHA-256').digest(bytes),hex='';
    for(var k=0;k<hash.length;k++)hex+=('0'+((hash[k]+256)%256).toString(16)).slice(-2);
    connection=new java.net.URL(endpoint).openConnection();
    connection.setInstanceFollowRedirects(false);
    connection.setConnectTimeout(5000);connection.setReadTimeout(5000);
    connection.setRequestMethod('POST');connection.setDoOutput(true);
    connection.setRequestProperty('Authorization','Bearer '+token);
    connection.setRequestProperty('Content-Type','application/json; charset=utf-8');
    connection.setFixedLengthStreamingMode(bytes.length);
    var stream=connection.getOutputStream();try{stream.write(bytes);}finally{stream.close();}
    var code=connection.getResponseCode();if(code!==200 && code!==201)return '接收端未确认（'+code+'），报告保留';
    var reader=new java.io.BufferedReader(new java.io.InputStreamReader(connection.getInputStream(),'UTF-8'));
    var body='',line;try{while((line=reader.readLine())!==null){body+=line;if(body.length>4096)throw Error('oversize');}}finally{reader.close();}
    var ack=JSON.parse(body);if(ack.accepted!==true || ack.report_id!==hex)return '回执不匹配，报告保留';
    files.write(path+'.sent',hex);return '接收端已确认保存（不代表已完成分析）';
  }catch(e){return '上传失败，报告保留，可运行重试脚本';}
  finally{if(connection)connection.disconnect();}
}
try {
  if(!dialogs.confirm('开始有限范围采集', '仅测试：'+CONFIG.chat+'\n会打开聊天并向上翻页，可能清除未读标记。\n最多 6 屏 / 30 秒，不发送消息。\n按音量上键请求停止。运行时请暂时不要操作手机。'))exit();
  events.observeKey();
  events.onKeyDown('volume_up',function(){stopped=true;});
  deadline=Date.now()+30000;
  openTarget();
  for(var p=0;p<Math.min(CONFIG.pages||6,6);p++) {
    guard();var s=snapshot();guard();report.screens.push(s);
    if(p===Math.min(CONFIG.pages||6,6)-1){report.stopReason='达到屏数上限';break;}
    var list=historyList();if(!list){report.stopReason='未找到可滚动聊天列表，仅保存可见片段';break;}
    guard();if(!list.scrollBackward()){report.stopReason='界面报告无法继续向前滚动，不等于历史已完整';break;}
    sleep(650);
  }
} catch(e) {report.stopReason=String(e.message||e).slice(0,500);}
finally {
  report.finishedAt=new Date().toISOString();
  events.removeAllListeners();
  var name='wechat-probe-'+CONFIG.run+'-'+Date.now()+'.json';
  try {var dir=files.join(files.getSdcardPath(),'Download','WechatProbe');files.ensureDir(dir+'/');output=files.join(dir,name);files.write(output,JSON.stringify(report,null,2));}
  catch(e) {output=files.join(files.cwd(),name);files.write(output,JSON.stringify(report,null,2));}
  var syncState=syncReport(output);
  alert('采集结束',report.stopReason+'\n保存了 '+report.screens.length+' 屏，完整覆盖仍未知。\n报告：'+output+'\n'+syncState+'\n请在实验台导入这个文件。');
}
exit();
