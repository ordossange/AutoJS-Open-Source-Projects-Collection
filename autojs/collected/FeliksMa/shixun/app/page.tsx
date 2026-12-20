"use client";
import { useState, useEffect, useRef } from "react";
import { flushSync } from "react-dom";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { analyzeReport, demoReport } from "@/lib/probe.mjs";
export default function Home() {
 const [chat,setChat]=useState("采集测试群"),[run,setRun]=useState("A01"),[expected,setExpected]=useState("10");
 const [report,setReport]=useState<any>(null),[error,setError]=useState(""),[busy,setBusy]=useState(false);
 const result=report?analyzeReport(report):null;
 const currentReport=useRef(report);currentReport.current=report;
 useEffect(()=>{const mc=(document as any).modelContext;if(!mc?.registerTool)return;const controller=new AbortController();const add=(t:any)=>{try{Promise.resolve(mc.registerTool(t,{signal:controller.signal})).catch(()=>{})}catch{}};
 add({name:'read_capture_report_summary',description:'读取当前导入报告的测试编号覆盖情况。',inputSchema:{type:'object',properties:{},additionalProperties:false},annotations:{readOnlyHint:true,untrustedContentHint:true},execute:()=>currentReport.current?{source:currentReport.current.source,...analyzeReport(currentReport.current)}:{status:'no_report'}});
 add({name:'import_capture_report',description:'把采集报告载入本页内存并显示测试编号检查结果，不上传数据。',inputSchema:{type:'object',properties:{report:{type:'object'}},required:['report'],additionalProperties:false},annotations:{readOnlyHint:false,untrustedContentHint:true},execute:(input:any)=>{if(!input||Object.keys(input).some(k=>k!=='report')||JSON.stringify(input).length>2000000)throw Error('输入不正确');const summary=analyzeReport(input.report);flushSync(()=>setReport(input.report));return summary;}});
 return()=>controller.abort();},[]);
 async function downloadScript(){setError("");setBusy(true);try{
  if(!chat.trim()||chat.length>80||!/^[A-Z0-9]{2,12}$/.test(run)||!/^\d+$/.test(expected)||+expected<1||+expected>200)throw Error("请填写聊天名、2–12 位大写字母或数字的批次，以及 1–200 条测试消息。");
  const response=await fetch('/collector-template.js');if(!response.ok)throw Error('下载失败，请重试。');
  saveFile('wechat-probe-'+run+'.js',(await response.text()).replace('/*__CONFIG__*/ {}',JSON.stringify({chat:chat.trim(),run,expected:+expected,pages:6})), 'text/javascript');
 }catch(e:any){setError(e.message)}finally{setBusy(false)}}
 async function importReport(file?:File){if(!file)return;try{if(file.size>2000000)throw Error('报告不能超过 2 MB。');const parsed=JSON.parse(await file.text());analyzeReport(parsed);setReport(parsed);setError('')}catch(e:any){setError('未导入：'+e.message)}}
 return <main><header><a className="brand" href="/">拾讯 <span>采集实验台</span></a><span className="pill">实验版 · 未连接微信</span></header>
 <section className="intro"><div><p className="eyebrow">ANDROID CAPTURE LAB / 01</p><h1>先确认，消息有没有漏。</h1><p>手机自动读取一个指定聊天，生成报告后在这里检查。网页不会直接访问微信。</p></div><div className="boundary">免打扰群 · 自动翻页 · 有限范围<br/><strong>完整历史覆盖：尚未验证</strong></div></section>
 <div className="workspace"><section className="panel setup"><div className="section-title"><span className="number">01</span><h2>准备手机实验</h2></div><p>先选择只含测试内容的群或私聊。打开聊天可能改变未读状态，脚本运行时会占用微信界面。</p>
 <label htmlFor="chat">聊天显示名称</label><Input id="chat" value={chat} onChange={e=>setChat(e.target.value)} maxLength={80}/><div className="form-row"><div><label htmlFor="run">测试批次</label><Input id="run" value={run} onChange={e=>setRun(e.target.value.toUpperCase())} maxLength={12}/></div><div><label htmlFor="expected">预期测试消息数</label><Input id="expected" type="number" min={1} max={200} value={expected} onChange={e=>setExpected(e.target.value)}/></div></div>
 <div className="sample">测试消息格式<code>WXTEST-{run||'A01'}-001 明天下午交初稿</code><small>每条一个编号，依次到 {expected.padStart(3,'0')}。使用自己控制的测试账号或测试会话准备样本。</small></div>
 <Button className="primary-action" onClick={downloadScript} disabled={busy}>{busy?'正在生成…':'下载本次手机采集脚本'}</Button>
 <ol className="steps"><li>从 <a href="https://github.com/SuperMonster003/AutoJs6/releases" target="_blank" rel="noreferrer">AutoJs6 官方发行页 ↗</a> 安装运行工具，启用无障碍服务。</li><li>导入下载的脚本，解锁手机后运行。它尝试打开指定聊天；找不到就停止。</li><li>最多读取 6 屏。按音量上键请求停止；切到其他应用后也会停止。</li><li>把自动生成的报告文件导入右侧。无需逐条复制消息。</li></ol><a href="/wechat-probe-kit.zip" download>下载完整测试包与说明 ↓</a>
 </section><section className="panel results"><div className="section-title"><span className="number">02</span><h2>检查采集结果</h2></div><div className="actions"><label className="file-button">导入手机报告<input aria-label="导入手机报告" type="file" accept=".json,application/json" onChange={e=>{void importReport(e.target.files?.[0]);e.target.value=''}}/></label><Button variant="outline" onClick={()=>{setReport(demoReport());setError('')}}>查看模拟示例</Button>{report&&<Button variant="ghost" onClick={()=>setReport(null)}>清除</Button>}</div>
 <p className="privacy">报告仅在当前页面内存中分析，不上传、不自动保存；刷新后清除。网站登录与托管请求不包含报告正文。</p>{error&&<p role="alert" className="error">{error}</p>}
 {!result?<div className="empty"><span className="empty-glyph">↳</span><h3>等待第一份报告</h3><p>导入后显示测试编号、缺失项和原始界面片段。<br/>缺少报告不等于没有新消息。</p></div>:<><div className={report.source==='demo'?'notice demo':'notice'}>{report.source==='demo'?'模拟示例 · 不代表手机已采集成功':'手机报告 · 来源由文件声明，未做设备认证'}</div><div className="stats"><div><strong>{result.found.length}<em> / {report.expected}</em></strong><span>测试编号已找到</span></div><div><strong>{result.missing.length}</strong><span>测试编号未找到</span></div><div><strong>{report.screens.length}</strong><span>界面快照</span></div></div>
 <div className="coverage"><b>{result.missing.length?'本次测试存在缺口':'测试编号齐全，完整聊天仍未验证'}</b><p>批次 {report.run} · {report.chat} · 停止原因：{report.stopReason}</p><p>未找到：{result.missing.length?result.missing.map((x:number)=>String(x).padStart(3,'0')).join('、'):'无'}。相同编号再次出现 {result.repeats} 次，仅按测试编号去重。</p></div><h3>原始界面片段</h3><p>可能混有按钮、时间和昵称；尚未可靠识别发送人、消息 ID 和时间，不计算真实消息去重率。</p><div className="snapshots">{report.screens.map((s:any,i:number)=><details key={i}><summary>第 {i+1} 屏 · {s.texts.length} 个文字节点</summary><div>{s.texts.map((t:string,j:number)=><p key={j}>{t}</p>)}</div></details>)}</div><Button variant="outline" onClick={()=>saveFile('probe-analysis.json',JSON.stringify({run:report.run,source:report.source,scope:'test-markers-only',...result},null,2),'application/json')}>导出检查结果</Button></>}
 </section></div><footer>先测采集，再接模型。当前不包含锁屏定时采集、完整消息解析或生产云同步。</footer></main>
}
function saveFile(name:string,content:string,type:string){const url=URL.createObjectURL(new Blob([content],{type}));const a=document.createElement('a');a.href=url;a.download=name;a.click();setTimeout(()=>URL.revokeObjectURL(url),1000)}
