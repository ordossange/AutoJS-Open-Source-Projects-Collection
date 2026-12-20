// T01-004 tabId=-1 自动检测活跃标签页
// 期望: 能获取到 document.title（非空字符串）且 ctx.tabId > 0
if (ctx.tabId <= 0) throw new Error('ASSERT: tabId should be resolved to positive, got ' + ctx.tabId);
const title = document.title;
return { title, tabId: ctx.tabId, url: location.href };
