// T07-002 区域截图（screenshotElement）
// 期望: data 为 base64 字符串
const data = await screenshotElement(document.body);
if (!data || typeof data !== 'string' || data.length < 100) {
  throw new Error('ASSERT: screenshotElement data invalid');
}
return { ok: true, dataLength: data.length };
