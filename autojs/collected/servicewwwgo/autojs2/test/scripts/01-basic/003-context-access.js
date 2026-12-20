// T01-003 ctx 上下文访问
// 期望: taskId/tabId 与下发一致，timeout 为数字或 null
if (!ctx.taskId) throw new Error('ASSERT: ctx.taskId missing');
if (typeof ctx.tabId !== 'number') throw new Error('ASSERT: ctx.tabId should be number');
return { taskId: ctx.taskId, tabId: ctx.tabId, timeout: ctx.timeout };
