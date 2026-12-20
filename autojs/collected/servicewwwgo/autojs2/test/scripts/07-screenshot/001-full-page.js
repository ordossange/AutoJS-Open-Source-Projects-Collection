// T07-001 全页截图
// 期望: data 为 base64 字符串（非空）
const data = await screenshot();
if (!data || typeof data !== 'string' || data.length < 100) {
  throw new Error('ASSERT: screenshot data invalid, length=' + (data ? data.length : 0));
}
return { ok: true, dataLength: data.length, prefix: data.slice(0, 20) };
