// T10-001 网络日志全流程：init → 触发请求 → get → close
// 期望: 收到至少 1 条网络日志
await networkLogsInit();
await new Promise(r => setTimeout(r, 200));

// 触发一个真实网络请求
await fetch('https://httpbin.org/get').catch(() => {});
await new Promise(r => setTimeout(r, 500));

const logs = await networkLogsGet();
await networkLogsClose(true);

if (!Array.isArray(logs)) throw new Error('ASSERT: networkLogsGet should return array');
return { logCount: logs.length, hasLogs: logs.length > 0 };
