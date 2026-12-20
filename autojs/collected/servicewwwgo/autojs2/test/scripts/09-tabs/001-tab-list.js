// T09-001 tabList() 获取标签页列表
// 期望: count >= 1, 每条含 tabId/url/title
const tabs = await tabList();
if (!Array.isArray(tabs) || tabs.length < 1) throw new Error('ASSERT: expected at least 1 tab');
if (typeof tabs[0].tabId !== 'number') throw new Error('ASSERT: tabId should be number');
return { count: tabs.length, firstUrl: tabs[0].url };
