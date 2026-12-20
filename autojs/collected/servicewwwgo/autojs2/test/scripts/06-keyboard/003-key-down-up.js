// T06-003 keyDown / keyUp 独立按下/释放
// 期望: both succeed
await keyDown('Shift');
await new Promise(r => setTimeout(r, 50));
await keyUp('Shift');
return { keyDownUp: true };
