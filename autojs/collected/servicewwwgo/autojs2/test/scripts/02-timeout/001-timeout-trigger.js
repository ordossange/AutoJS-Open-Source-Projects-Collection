// T02-001 超时触发验证
// 下发时需设置 timeout: 2000，此脚本无限等待
// 期望: timedOut: true
await new Promise(r => setTimeout(r, 99999));
return 'should not reach here';
