// T12-001 grepSource() 源码搜索
// 注意: 需要在有同源 JS 资源的页面上运行（如 SPA 或有 script 标签的页面）
// 期望: 搜索 'function' 有匹配结果
const results = await grepSource('function', { caseSensitive: false });
if (!Array.isArray(results)) throw new Error('ASSERT: grepSource should return array');
return { matchCount: results.length, hasMatches: results.length > 0, sample: results.slice(0,2).map(r => ({ url: r.url.slice(-60), count: r.matchCount })) };
