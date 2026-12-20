// T05-004 rightClick() 鼠标右键
// 期望: contextMenuFired=true
const div = document.createElement('div');
div.style.cssText = 'position:fixed;left:200px;top:350px;width:100px;height:40px;background:#ddd';
document.body.appendChild(div);

let contextMenuFired = false;
div.addEventListener('contextmenu', (e) => { e.preventDefault(); contextMenuFired = true; });

await new Promise(r => setTimeout(r, 100));
const rect = div.getBoundingClientRect();
await rightClick(rect.left + rect.width / 2, rect.top + rect.height / 2);
await new Promise(r => setTimeout(r, 200));

document.body.removeChild(div);
return { contextMenuFired };
