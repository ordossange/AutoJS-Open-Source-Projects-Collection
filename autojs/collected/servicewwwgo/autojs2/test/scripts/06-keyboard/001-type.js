// T06-001 type() 键盘输入文本
// 期望: input.value === 'hello autojs2'
const input = document.createElement('input');
input.type = 'text';
input.style.cssText = 'position:fixed;left:200px;top:200px;width:200px';
document.body.appendChild(input);

await new Promise(r => setTimeout(r, 100));
const rect = input.getBoundingClientRect();
await click(rect.left + rect.width / 2, rect.top + rect.height / 2);
await new Promise(r => setTimeout(r, 100));
await type('hello autojs2');
await new Promise(r => setTimeout(r, 100));

const val = input.value;
document.body.removeChild(input);

if (val !== 'hello autojs2') throw new Error('ASSERT: expected "hello autojs2", got "' + val + '"');
return { value: val };
