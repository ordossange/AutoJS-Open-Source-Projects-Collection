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
// AutoJs6. Retry saved reports; never deletes originals.
var dir=files.join(files.getSdcardPath(),'Download','WechatProbe');
if(!files.exists(dir)){alert('没有待重试目录');exit();}
var names=files.listDir(dir,function(n){return /^wechat-probe-[A-Z0-9]+-\d+\.json$/.test(n);});
var results=[];
for(var i=0;i<names.length && i<20;i++){var path=files.join(dir,names[i]);if(!files.exists(path+'.sent'))results.push(names[i]+': '+syncReport(path));}
alert('重试结束',results.length?results.join('\n'):'前 20 个文件无待重试报告');
exit();
