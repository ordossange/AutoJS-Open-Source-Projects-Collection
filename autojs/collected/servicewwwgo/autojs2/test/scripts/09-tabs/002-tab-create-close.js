// T09-002 tabCreate() + tabClose() 创建并关闭标签页
// 期望: 创建成功返回 tabId, 关闭后标签页消失
const { tabId } = await tabCreate('about:blank');
if (!tabId || typeof tabId !== 'number') throw new Error('ASSERT: tabCreate should return numeric tabId');

await new Promise(r => setTimeout(r, 500));

// 确认创建成功
const tabsBefore = await tabList();
const created = tabsBefore.find(t => t.tabId === tabId);
if (!created) throw new Error('ASSERT: created tab not found in tabList');

// 关闭
await tabClose(tabId);
await new Promise(r => setTimeout(r, 500));

// 确认关闭
const tabsAfter = await tabList();
const stillExists = tabsAfter.find(t => t.tabId === tabId);
if (stillExists) throw new Error('ASSERT: tab should be closed but still exists');

return { createdTabId: tabId, closed: true };
