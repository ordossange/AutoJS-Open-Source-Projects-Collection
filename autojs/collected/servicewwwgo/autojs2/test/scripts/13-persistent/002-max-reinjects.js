// T13-002 maxReinjects 限制
// 下发时: persistent:true, persistentOptions:{reinjectOn:'all',maxReinjects:1}
// 注意: Bit 浏览器 location.reload() 上报 transitionType='link'，需用 reinjectOn:'all'
// 第一次：reload；第二次（达到 maxReinjects）：返回结果，不再重注入
if (__reinjectCount__ >= 1) {
  return { reinjectCount: __reinjectCount__, stoppedAtMax: true };
}
await new Promise(r => setTimeout(r, 200));
location.reload();
await new Promise(r => setTimeout(r, 30000));
