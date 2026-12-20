// T05-001 click() 鼠标点击（动态创建 button 元素）
// 期望: clicked=true
const btn = document.createElement('button');
btn.id = '__test_btn__';
btn.style.position = 'fixed';
btn.style.left = '200px';
btn.style.top = '200px';
btn.style.width = '100px';
btn.style.height = '40px';
document.body.appendChild(btn);

let clicked = false;
btn.addEventListener('click', () => { clicked = true; });

await new Promise(r => setTimeout(r, 100));
const rect = btn.getBoundingClientRect();
await click(rect.left + rect.width / 2, rect.top + rect.height / 2);
await new Promise(r => setTimeout(r, 100));

document.body.removeChild(btn);

if (!clicked) throw new Error('ASSERT: button was not clicked');
return { clicked };
