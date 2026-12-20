// T03-001 长耗时任务（用于被取消）
// 下发时使用 no_wait:true，再发 task_cancel 取消
// 期望: task_cancel 响应 success:true
await new Promise(r => setTimeout(r, 60000));
return 'should be cancelled before this';
