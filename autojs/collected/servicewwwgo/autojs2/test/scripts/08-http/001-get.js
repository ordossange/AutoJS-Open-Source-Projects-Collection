// T08-001 httpFetch GET 请求
// 期望: status=200, body 包含 'httpbin'
const r = await httpFetch('https://httpbin.org/get');
if (r.status !== 200) throw new Error('ASSERT: expected status 200, got ' + r.status);
if (!r.body || !r.body.includes('httpbin')) throw new Error('ASSERT: body should contain httpbin');
return { status: r.status, ok: true };
