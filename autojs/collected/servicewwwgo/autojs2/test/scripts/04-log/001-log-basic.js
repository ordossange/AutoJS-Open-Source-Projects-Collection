// T04-001 普通日志收集
// 期望: result.ok=true, logs 含 2 条 info 条目
log('step1: starting');
await new Promise(r => setTimeout(r, 10));
log('step2: done');
const logsSnapshot = [...__logs__];
if (logsSnapshot.length < 2) throw new Error('ASSERT: expected 2 log entries, got ' + logsSnapshot.length);
if (logsSnapshot[0].level !== 'info') throw new Error('ASSERT: log level should be info');
return { ok: true, logCount: logsSnapshot.length };
