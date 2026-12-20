// T05-002 dblclick() 鼠标双击
// 期望: dblClicked=true
const div = document.createElement('div');
div.style.cssText = 'position:fixed;left:200px;top:300px;width:100px;height:40px;background:#eee';
document.body.appendChild(div);

let dblClicked = false;
div.addEventListener('dblclick', () => { dblClicked = true; });

await new Promise(r => setTimeout(r, 100));
const rect = div.getBoundingClientRect();
await dblclick(rect.left + rect.width / 2, rect.top + rect.height / 2);
await new Promise(r => setTimeout(r, 200));

document.body.removeChild(div);

if (!dblClicked) throw new Error('ASSERT: element was not double-clicked');
return { dblClicked };
