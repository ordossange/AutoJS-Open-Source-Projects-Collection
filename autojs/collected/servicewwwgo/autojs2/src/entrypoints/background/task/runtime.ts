import { IS_DEBUG_MODE } from '../../../consts';
import type { TaskContext } from '../../../types';

/**
 * 内部变量名映射。
 * 生产模式下每次注入随机生成，调试模式下使用可读名称。
 */
interface VarNames {
    logs: string;
    result: string;
    stb: string;   // _sendToBackground
    rp: string;    // _resolvePos
}

function rid(): string {
    return '_' + Math.random().toString(36).slice(2, 8);
}

function genNames(): VarNames {
    if (IS_DEBUG_MODE) {
        return { logs: '__logs__', result: '__result__', stb: '_sendToBackground', rp: '_resolvePos' };
    }
    return { logs: rid(), result: rid(), stb: rid(), rp: rid() };
}

/** 生成滚动相关辅助函数代码。 */
function buildScrollCode(): string[] {
    return [
        // _nsaY: 找最近的纵向可滚动祖先；如果找到的祖先滚动后元素没动，则继续向上找
        `function _nsaY(el){let p=el;const all=[];while(p&&p!==document.documentElement){const cs=getComputedStyle(p);` +
        `if(p.scrollHeight>p.clientHeight+1&&(cs.overflowY==='auto'||cs.overflowY==='scroll'||cs.overflowY==='overlay'))all.push(p);` +
        `p=p.parentElement}return all.length?all[0]:null}`,

        // _nsaYAll: 返回所有纵向可滚动祖先（从内到外），stuck 时可逐层尝试
        `function _nsaYAll(el){let p=el;const all=[];while(p&&p!==document.documentElement){const cs=getComputedStyle(p);` +
        `if(p.scrollHeight>p.clientHeight+1&&(cs.overflowY==='auto'||cs.overflowY==='scroll'||cs.overflowY==='overlay'))all.push(p);` +
        `p=p.parentElement}return all}`,

        `function _nsaX(el){let p=el;while(p&&p!==document.documentElement){const cs=getComputedStyle(p);` +
        `if(p.scrollWidth>p.clientWidth+1&&(cs.overflowX==='auto'||cs.overflowX==='scroll'||cs.overflowX==='overlay'))return p;` +
        `p=p.parentElement}return null}`,

        // _wxy: 接受可选的 scrollTarget 参数，指定 hover 到哪个滚动容器上
        `function _wxy(el,mg,dx,dy,scrollTarget){const vh=window.innerHeight,vw=window.innerWidth,mi=typeof mg==='number'?mg:5,` +
        `clip=(rr)=>{const t=Math.max(mi,rr.top),b=Math.min(vh-mi,rr.bottom),l=Math.max(mi,rr.left),rt=Math.min(vw-mi,rr.right);if(b<=t||rt<=l)return null;return{left:l,top:t,right:rt,bottom:b}};` +
        `const useY=Math.abs(dy)>=Math.abs(dx);` +
        `let a=scrollTarget||(useY?_nsaY(el)||_nsaX(el):_nsaX(el)||_nsaY(el)),rr=a?a.getBoundingClientRect():el.getBoundingClientRect(),c=clip(rr);` +
        `if(!c){rr=el.getBoundingClientRect();c=clip(rr)}` +
        `if(!c)return{x:vw/2,y:vh/2};return{x:(c.left+c.right)/2,y:(c.top+c.bottom)/2}}`,

        `async function scrollIntoViewByHumanWheel(el,o={}){` +
        `if(!(el instanceof Element))throw new Error('scrollIntoViewByHumanWheel: element required');` +
        `const maxIter=o.maxIterations??80,chunkY=o.chunkDeltaY??400,chunkX=o.chunkDeltaX??chunkY,` +
        `margin=o.margin??5,timeoutMs=o.timeoutMs??0,hov=o.hover??{},deadline=timeoutMs>0?Date.now()+timeoutMs:0;` +
        // 收集所有可滚动祖先，stuck 时逐层升级
        `const ancestors=_nsaYAll(el);let ancestorIdx=0;let curTarget=ancestors[0]||null;` +
        // 无可滚动祖先时，在视口内多个位置尝试发 wheel（偏右主内容区优先）
        `const _fb=[[0.65,0.5],[0.5,0.5],[0.35,0.5],[0.75,0.4],[0.5,0.35]];let _fbIdx=0;` +
        `let stuckBoost=1;let stuckCount=0;` +
        `for(let iter=0;iter<maxIter;iter++){` +
        `if(deadline&&Date.now()>deadline)throw new Error('scrollIntoViewByHumanWheel: timeout');` +
        // 可见性判断：用 elementFromPoint 检测元素中心是否真的未被遮挡
        `const r=el.getBoundingClientRect(),vh=window.innerHeight,vw=window.innerWidth;` +
        `const inView=r.bottom>margin&&r.top<vh-margin&&r.right>margin&&r.left<vw-margin;` +
        `if(inView){` +
        // 额外检查：元素中心点是否被 fixed/sticky 元素遮挡
        `const cx=r.left+r.width/2,cy=r.top+r.height/2;` +
        `if(cx>=0&&cx<vw&&cy>=0&&cy<vh){` +
        `const hit=document.elementFromPoint(cx,cy);` +
        `if(hit&&(el.contains(hit)||el===hit||hit.contains(el)))return{iterations:iter,visible:true};` +
        // 如果命中元素不是目标且命中元素是 fixed/sticky，说明被遮挡，继续滚
        `const hitCs=hit?getComputedStyle(hit):null;` +
        `if(!hitCs||hitCs.position!=='fixed'&&hitCs.position!=='sticky')return{iterations:iter,visible:true};` +
        // 被 fixed/sticky 遮挡，需要继续滚动让元素露出
        `}else{return{iterations:iter,visible:true}}}` +
        `let dx=0,dy=0;` +
        `if(r.top>=vh-margin)dy=Math.min(chunkY,Math.max(40,r.top-vh*0.45));` +
        `else if(r.bottom<=margin)dy=-Math.min(chunkY,Math.max(40,margin-r.bottom));` +
        `else if(r.top<margin)dy=-Math.min(chunkY,Math.max(40,margin-r.top));` +
        `else if(r.bottom>vh-margin)dy=Math.min(chunkY,Math.max(40,r.bottom-vh+margin));` +
        `else if(r.left>=vw-margin)dx=Math.min(chunkX,Math.max(40,r.left-vw*0.45));` +
        `else if(r.right<=margin)dx=-Math.min(chunkX,Math.max(40,margin-r.right));` +
        `else if(r.left<margin)dx=-Math.min(chunkX,Math.max(40,margin-r.left));` +
        `else if(r.right>vw-margin)dx=Math.min(chunkX,Math.max(40,r.right-vw+margin));` +
        `else{dy=chunkY*0.25*((r.top+r.height/2<vh/2)?-1:1);}` +
        `if(dx===0&&dy===0)dy=chunkY;` +
        `dx*=stuckBoost;dy*=stuckBoost;` +
        `const t0=r.top,l0=r.left,b0=r.bottom;` +
        // 有可滚动祖先时 hover 到容器上滚；否则在视口内 fallback 位置滚动页面
        `let ax;if(curTarget){ax=_wxy(el,margin,dx,dy,curTarget)}else{const f=_fb[_fbIdx%_fb.length];ax={x:vw*f[0],y:vh*f[1]}}` +
        `const hw={};if(dx!==0)hw.deltaX=dx;if(dy!==0)hw.deltaY=dy;` +
        `await hover(ax.x,ax.y,hov);await humanWheel(ax.x,ax.y,hw);` +
        `const r1=el.getBoundingClientRect();` +
        `if(Math.abs(r1.top-t0)<0.75&&Math.abs(r1.left-l0)<0.75&&Math.abs(r1.bottom-b0)<0.75){` +
        `stuckCount++;stuckBoost=Math.min(2.8,stuckBoost*1.35);` +
        // 连续 stuck 3 次后：有祖先则升级到下一层容器，无祖先则切换 fallback 位置
        `if(stuckCount>=3){if(ancestorIdx<ancestors.length-1){ancestorIdx++;curTarget=ancestors[ancestorIdx]}else if(!ancestors.length){_fbIdx++}stuckBoost=1;stuckCount=0}` +
        `}else{stuckBoost=1;stuckCount=0;` +
        // 如果成功滚动了，回退到最内层容器（下次优先用最近的）
        `if(ancestorIdx>0){ancestorIdx=0;curTarget=ancestors[0]||null}}` +
        `}return{iterations:maxIter,visible:false};}`,
    ];
}

/**
 * 生成注入到页面 Main World 的 Runtime API 代码。
 *
 * 生产模式：无注释、内部变量随机化、紧凑格式。
 * 调试模式：保留可读变量名。
 */
export function buildRuntimeCode(
    relayKeys: { req: string; resp: string },
    n: VarNames,
    taskId: string,
): string {
    const rk = JSON.stringify(relayKeys.req);
    const sk = JSON.stringify(relayKeys.resp);
    const tk = JSON.stringify(taskId);

    // 所有代码以紧凑格式生成（每行一段逻辑），调试与生产共用同一模板
    return [
        `const ${n.logs}=[];`,

        // 底层中继通信
        `async function ${n.stb}(m){return new Promise((v,j)=>{` +
        `const i=Math.random().toString(36).slice(2)+Date.now();` +
        `const h=(e)=>{if(e.source!==window)return;if(e.data?.[${sk}]!==i)return;` +
        `clearTimeout(tid);window.removeEventListener('message',h);const r=e.data.result;` +
        `if(r&&r.success===false&&r.error)j(new Error(r.error));else v(r)};` +
        `const tid=setTimeout(()=>{window.removeEventListener('message',h);` +
        `j(new Error('sendToBackground timeout: no response in 30s'))},30000);` +
        `window.addEventListener('message',h);` +
        `window.postMessage({[${rk}]:i,...m},'*')})}`,

        // 坐标解析
        `function ${n.rp}(e,y){if(e instanceof Element){const r=e.getBoundingClientRect();` +
        `return{x:r.left+r.width/2,y:r.top+r.height/2}}return{x:e,y}}`,

        // 鼠标 API（开发者函数名保持不变）
        `async function click(e,y,o={}){const p=${n.rp}(e,y);return ${n.stb}({type:'cdp_mouse_click',...p,button:o.button||'left'})}`,
        `async function dblclick(e,y){const p=${n.rp}(e,y);return ${n.stb}({type:'cdp_mouse_dblclick',...p})}`,
        `async function rightClick(e,y){const p=${n.rp}(e,y);return ${n.stb}({type:'cdp_mouse_click',...p,button:'right'})}`,
        `async function hover(e,y,o={}){const p=${n.rp}(e,y);return ${n.stb}({type:'cdp_mouse_move',...p,simulate:o.simulate??'bezier',stepDelayMs:o.stepDelayMs})}`,
        `async function humanWheel(e,y,o){const p=${n.rp}(e,y);o=o||{};` +
        `const dx=typeof o.deltaX==='number'?o.deltaX:0,dy=typeof o.deltaY==='number'?o.deltaY:0;` +
        `if((!isFinite(dx)||dx===0)&&(!isFinite(dy)||dy===0))throw new Error('humanWheel: deltaX or deltaY required');` +
        `const m={type:'cdp_mouse_wheel_sequence',x:p.x,y:p.y};if(dx!==0)m.deltaX=dx;if(dy!==0)m.deltaY=dy;` +
        `const r=await ${n.stb}(m);return r?.data??r}`,
        `async function humanWheelAtElement(el,o={}){if(!(el instanceof Element))throw new Error('humanWheelAtElement: element required');` +
        `const dx=typeof o.deltaX==='number'?o.deltaX:0,dy=typeof o.deltaY==='number'?o.deltaY:0;` +
        `if((!isFinite(dx)||dx===0)&&(!isFinite(dy)||dy===0))throw new Error('humanWheelAtElement: deltaX or deltaY required');` +
        `const h=o.hover??{};await hover(el,undefined,h);const p=${n.rp}(el,undefined);` +
        `const m={type:'cdp_mouse_wheel_sequence',x:p.x,y:p.y};if(dx!==0)m.deltaX=dx;if(dy!==0)m.deltaY=dy;` +
        `const r=await ${n.stb}(m);return r?.data??r}`,
        ...buildScrollCode(),

        // 键盘 API
        `async function type(t){return ${n.stb}({type:'cdp_keyboard_type',text:t})}`,
        `async function press(k){return ${n.stb}({type:'cdp_keyboard_press',key:k})}`,
        `async function keyDown(k){return ${n.stb}({type:'cdp_keyboard_down',key:k})}`,
        `async function keyUp(k){return ${n.stb}({type:'cdp_keyboard_up',key:k})}`,

        // 截图 API
        `async function screenshot(o={}){return ${n.stb}({type:'cdp_screenshot',...o})}`,
        `async function screenshotElement(el,o={}){const r=el.getBoundingClientRect();` +
        `return ${n.stb}({type:'cdp_screenshot_rect',x:r.left,y:r.top,width:r.width,height:r.height,...o})}`,

        // Viewport 控制 API（全页截图辅助）
        `async function setViewport(w,h,o={}){return ${n.stb}({type:'cdp_set_viewport',width:w,height:h,...o})}`,
        `async function clearViewport(){return ${n.stb}({type:'cdp_clear_viewport'})}`,

        // HTTP API
        `async function httpFetch(u,o={}){const r=await ${n.stb}({type:'http_fetch',url:u,...o});return r?.data??r}`,

        // 标签页管理 API
        `async function tabCreate(u,o={}){const r=await ${n.stb}({type:'tab_create',url:u,...o});return r?.data??r}`,
        `async function tabClose(id,delayMs){return ${n.stb}({type:'tab_close',...(id!==undefined?{tabId:id}:{}),...(delayMs!==undefined?{delayMs}:{})})}`,
        `async function tabList(){const r=await ${n.stb}({type:'tab_list'});return r?.data??r}`,
        `async function tabActivate(id){return ${n.stb}({type:'tab_activate',tabId:id})}`,
        `async function cookiesGet(u,o={}){const r=await ${n.stb}({type:'cookies_get',url:u,...o});return r?.data??r}`,

        // 网络日志 API
        `async function networkLogsInit(){return ${n.stb}({type:'cdp_network_logs_init'})}`,
        `async function networkLogsGet(o={}){const r=await ${n.stb}({type:'cdp_network_logs_get',...o});return r?.data??r}`,
        `async function networkLogsClose(c=false){return ${n.stb}({type:'cdp_network_logs_close',clear:c})}`,

        // 控制台日志 API
        `async function consoleLogsInit(){return ${n.stb}({type:'cdp_console_logs_init'})}`,
        `async function consoleLogsGet(o={}){const r=await ${n.stb}({type:'cdp_console_logs_get',...o});return r?.data??r}`,
        `async function consoleLogsClose(){return ${n.stb}({type:'cdp_console_logs_close'})}`,

        // 源码搜索 API
        `async function grepSource(q,o={}){const r=await ${n.stb}({type:'cdp_grep_source',query:q,...o});return r?.data??r}`,

        // 日志 API（普通批量 + info/error 实时上报）
        `function log(...a){${n.logs}.push({level:'info',time:Date.now(),message:a.map(String).join(' ')})}`,
        `async function logInfo(...a){const msg=a.map(String).join(' ');` +
        `${n.logs}.push({level:'info',time:Date.now(),message:msg});` +
        `try{await ${n.stb}({type:'task_log_info',taskId:${tk},level:'info',message:msg,time:Date.now()})}catch{}}`,
        `async function logError(...a){const msg=a.map(String).join(' ');` +
        `${n.logs}.push({level:'error',time:Date.now(),message:msg});` +
        `try{await ${n.stb}({type:'task_log_error',taskId:${tk},level:'error',message:msg,time:Date.now()})}catch{}}`,

        // 持久化任务：开发者可见变量（名称保留）
        `const __isReinject__=!!(params&&params.__isReinject__);`,
        `const __reinjectCount__=(params&&typeof params.__reinjectCount__==='number')?params.__reinjectCount__:0;`,
        `const __checkpoint__=(params&&'__checkpoint__' in params)?params.__checkpoint__:null;`,

        // 持久化任务：开发者可见的 __logs__ 别名
        `const __logs__=${n.logs};`,

        // 检查点 API
        `async function saveCheckpoint(d){await ${n.stb}({type:'task_save_checkpoint',taskId:${tk},checkpoint:d})}`,
    ].join('\n');
}

// ─── sourceURL 伪装池（随机选取，模拟常见第三方脚本）────────────────────

const FAKE_SOURCES = [
    'https://www.gstatic.com/og/_/js/k=og.og.en_US.qAf.O/rt=j/m=def/d=1/rs=AA2YrTs.js',
    'https://connect.facebook.net/signals/config/297547498.js',
    'https://static.cloudflareinsights.com/beacon.min.js/v8b253dfea2ab4077af8c6f58422dfbfd1689876627854',
    'https://www.googletagmanager.com/gtag/js?id=G-MEASUREMENT_ID',
    'https://cdn.jsdelivr.net/npm/core-js-bundle@3.37.1/minified.js',
];

export function randomSourceURL(): string {
    const url = FAKE_SOURCES[Math.floor(Math.random() * FAKE_SOURCES.length)];
    return `\n//# sourceURL=${url}`;
}

/**
 * 将用户任务脚本包装成完整的可执行代码字符串。
 *
 * 返回固定属性名 _r（结果）和 _l（日志），供 executeInTab 读取。
 * 参数通过 "__INJECT_PARAMS__" 占位符在注入时替换。
 */
export function wrapTaskScript(
    taskScript: string,
    ctx: TaskContext,
    relayKeys: { req: string; resp: string },
): string {
    const n = genNames();
    const runtimeCode = buildRuntimeCode(relayKeys, n, ctx.taskId);

    // 匿名函数（消除 __AutoJS2Task__ 堆栈特征）
    return [
        `(async function(params,ctx){`,
        runtimeCode,
        `const ${n.result}=await(async()=>{`,
        taskScript,
        `})();`,
        `return{_r:${n.result},_l:${n.logs}};`,
        `})("__INJECT_PARAMS__",${JSON.stringify(ctx)})`,
    ].join('\n');
}
