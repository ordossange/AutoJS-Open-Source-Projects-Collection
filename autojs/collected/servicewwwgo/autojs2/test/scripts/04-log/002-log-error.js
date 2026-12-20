// T04-002 logError 错误日志（含实时上报，最终 logs 也含该条目）
// 期望: result.ok=true, logs 含 1 条 error 条目
await logError('test error message from T04-002');
const logsSnapshot = [...__logs__];
const errLog = logsSnapshot.find(l => l.level === 'error' && l.message.includes('T04-002'));
if (!errLog) throw new Error('ASSERT: error log entry not found in __logs__');
return { ok: true, errorLogFound: true };
