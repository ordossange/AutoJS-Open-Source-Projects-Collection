// T08-002 httpFetch POST 请求
// 期望: status=200, body 包含 'test-payload'
const r = await httpFetch('https://httpbin.org/post', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ payload: 'test-payload' }),
});
if (r.status !== 200) throw new Error('ASSERT: expected status 200, got ' + r.status);
if (!r.body || !r.body.includes('test-payload')) throw new Error('ASSERT: body should echo test-payload');
return { status: r.status, ok: true };
