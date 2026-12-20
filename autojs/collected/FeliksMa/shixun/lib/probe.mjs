export function analyzeReport(r) {
 if(!r||r.schema!==1||!['autojs6','demo'].includes(r.source)||typeof r.chat!=='string'||r.chat.length>80||typeof r.run!=='string'||!/^[A-Z0-9]{2,12}$/.test(r.run)||!Number.isInteger(r.expected)||r.expected<1||r.expected>200||typeof r.stopReason!=='string'||r.stopReason.length>500||!Array.isArray(r.screens)||r.screens.length>10)throw Error('报告格式不正确。请导入本测试脚本生成的 JSON。');
 const counts=new Map();const regex=new RegExp('WXTEST-'+r.run+'-(\\d{3})(?!\\d)','g');
 for(const s of r.screens){if(!s||!Array.isArray(s.texts)||s.texts.length>1000)throw Error('界面片段格式不正确。');for(const t of s.texts){if(typeof t!=='string'||t.length>4000)throw Error('文字节点格式不正确。');for(const m of t.matchAll(regex)){const n=Number(m[1]);if(n>=1&&n<=r.expected)counts.set(n,(counts.get(n)||0)+1)}}}
 const found=[...counts.keys()].sort((a,b)=>a-b),missing=Array.from({length:r.expected},(_,i)=>i+1).filter(n=>!counts.has(n));return {found,missing,repeats:[...counts.values()].reduce((s,n)=>s+n-1,0),coverage:'unknown'};
}
export function demoReport(){return {schema:1,source:'demo',chat:'示例项目群',run:'A01',expected:5,stopReason:'达到屏数上限（模拟）',screens:[{texts:['WXTEST-A01-003 明天下午交初稿','WXTEST-A01-004 时间改为周五']},{texts:['WXTEST-A01-001 请确认安排','WXTEST-A01-003 明天下午交初稿']}]}}
