// T06-002 press() 按键（Tab 键触发 focus 转移）
// 验证 CDP 键盘命令成功发出，不强校验焦点效果
await press('Tab');
await press('Enter');
return { pressed: true };
