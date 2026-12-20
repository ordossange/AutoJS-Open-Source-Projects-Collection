// T01-002 params 参数访问
// 期望: result.received 与下发的 params 一致
if (params.foo !== 'bar') throw new Error('ASSERT: params.foo should be bar, got ' + params.foo);
return { received: params };
