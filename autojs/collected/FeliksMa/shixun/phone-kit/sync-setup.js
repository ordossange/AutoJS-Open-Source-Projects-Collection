// AutoJs6. Optional: a receiver YOU operate, behind HTTPS, /reports endpoint.
var endpoint=dialogs.rawInput('你的接收端 HTTPS 地址（以 /reports 结尾）','');
if(!endpoint)exit();
if(!/^https:\/\/[^\s?#]+\/reports$/.test(endpoint)){alert('需要有效的 HTTPS /reports 地址。');exit();}
var token=dialogs.rawInput('接收端密钥（至少 32 字符，保存在 AutoJs6 私有配置中）','');
if(!token||token.length<32)exit();
var store=storages.create('wechat_probe_sync');store.put('endpoint',endpoint);store.put('token',token);
alert('已保存','之后运行采集脚本会尝试上传报告。失败时本地文件仍保留。网页实验台地址不是接收端。');
