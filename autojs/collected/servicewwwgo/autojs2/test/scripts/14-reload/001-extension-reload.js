// T14-001 extension_reload（此文件仅作注释记录，实际通过 task_cancel/reload 消息发送）
// 实际测试：通过 control_send 发送 { type:'extension_reload', data:{} } + no_wait:true
// 期望: _meta.no_wait=true，扩展重载后自动重连
// 此文件不作为 taskScript 使用
