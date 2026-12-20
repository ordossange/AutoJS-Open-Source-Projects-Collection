// T11-001 控制台日志全流程：init → console.log → get → close
// 期望: 收到含 'autojs2-test-marker' 的日志条目
await consoleLogsInit();
await new Promise(r => setTimeout(r, 200));

console.log('autojs2-test-marker-' + Date.now());
await new Promise(r => setTimeout(r, 300));

const logs = await consoleLogsGet();
await consoleLogsClose();

if (!Array.isArray(logs)) throw new Error('ASSERT: consoleLogsGet should return array');
const hasMarker = logs.some(l => (l.text || l.args || '').toString().includes('autojs2-test-marker'));
return { logCount: logs.length, hasMarker };
