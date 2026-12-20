// T13-001 持久化任务 + reload 重注入
// 此脚本在第一次执行时触发 location.reload()，第二次（重注入）时返回结果
// 注意: Bit 浏览器对 location.reload() 上报 transitionType='link'（非'reload'）
//       因此需设置: persistent:true, persistentOptions:{reinjectOn:'all',maxReinjects:1}
if (__isReinject__) {
  // 第二次：重注入后返回成功
  return { reinjectCount: __reinjectCount__, checkpoint: __checkpoint__, success: true };
}

// 第一次：保存检查点，然后触发 reload
await saveCheckpoint({ step: 'before-reload', ts: Date.now() });
await new Promise(r => setTimeout(r, 200));
location.reload();

// reload 后此行不会执行，任务轮询会被 NavigationMonitor 中止并等待重注入
await new Promise(r => setTimeout(r, 60000));
