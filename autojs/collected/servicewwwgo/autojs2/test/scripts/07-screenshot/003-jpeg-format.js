// T07-003 JPEG 格式截图
// 期望: data 非空（JPEG 质量 50）
const data = await screenshot({ format: 'jpeg', quality: 50 });
if (!data || typeof data !== 'string' || data.length < 100) {
  throw new Error('ASSERT: jpeg screenshot data invalid');
}
return { ok: true, format: 'jpeg', dataLength: data.length };
