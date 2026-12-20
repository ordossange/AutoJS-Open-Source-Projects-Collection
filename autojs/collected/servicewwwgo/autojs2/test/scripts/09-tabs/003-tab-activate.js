// T09-003 tabActivate() 激活指定标签页
// 期望: 激活成功不抛异常
const tabs = await tabList();
if (tabs.length < 1) throw new Error('ASSERT: need at least 1 tab');
await tabActivate(tabs[0].tabId);
return { activated: tabs[0].tabId };
