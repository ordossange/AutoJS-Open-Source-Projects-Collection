
const $ = id => document.getElementById(id)
function esc(str) { return String(str ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c])) }
const shapes = {
  plus:'M12 5v14M5 12h14', close:'M6 6l12 12M6 18L18 6', down:'M6 9l6 6 6-6',
  help:'M22 12a10 10 0 1 1-20 0 10 10 0 0 1 20 0M9 9a3 3 0 1 1 4 3q-1 .5-1 2M12 17h.01',
  file:'M14 3H5v18h14V8zM14 3v6h5M9 13h6M9 17h5',
  folder:'M3 5h7l2 3h9v12H3z',copy:'M9 9h11v12H9zM5 16H3V3h11v2',
  play:'M6 4l13 8-13 8z', search:'M17 10a7 7 0 1 1-14 0 7 7 0 0 1 14 0M15 15l6 6',
  bars:'M5 19v-4M12 19V9M19 19V4',code:'M7 7l-5 5 5 5M17 7l5 5-5 5M14 4l-4 16',
  branch:'M6 6v12M18 6v2q0 5-6 5T6 18M8 4a2 2 0 1 1-4 0 2 2 0 1 1 4 0M8 20a2 2 0 1 1-4 0 2 2 0 1 1 4 0M20 4a2 2 0 1 1-4 0 2 2 0 1 1 4 0',
  check:'M4 12l5 5L20 6', pause:'M8 5v14M16 5v14'
}
const icon = (name,size=16) => `<svg width="${size}" height="${size}" viewBox="0 0 24 24" fill="${name==='play'?'currentColor':'none'}" stroke="currentColor" stroke-width="${name==='bars'?3:1.8}" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="${shapes[name]}"/></svg>`
const folderArt = `<svg class="folder" viewBox="0 0 112 96" aria-hidden="true">
<defs><linearGradient id="front" x1="0" y1="0" x2=".8" y2="1"><stop stop-color="#4ed4ad"/><stop offset="1" stop-color="#0aa47c"/></linearGradient></defs>
<g transform="rotate(-7 56 48)"><path fill="#04785d" d="M8 22Q8 15 15 15H40L50 25H96Q102 25 102 32V76Q102 83 95 83H15Q8 83 8 76Z"/>
<rect x="19" y="22" width="72" height="55" rx="5" fill="#b2f3d7" transform="rotate(-6 55 49)"/>
<rect x="20" y="24" width="74" height="53" rx="5" fill="#fff" transform="rotate(6 55 49)"/>
<path d="M8 37H100Q106 37 105 44L101 78Q100 84 93 84H16Q10 84 10 78L5 43Q4 37 8 37Z" fill="url(#front)" stroke="#55d6ab"/>
<path d="M47 54l-8 7 8 7M63 54l8 7-8 7M58 51l-6 20" fill="none" stroke="white" stroke-width="3" stroke-linecap="round" stroke-linejoin="round"/></g></svg>`
const names={ready:'待开始',queued:'排队中',opening:'启动中',checking:'检查中',running:'执行中',trust:'等待信任',input:'等待操作',done:'已结束',error:'异常',review:'待核实'}
const statusOf = s => ['trust','input','review','error'].includes(s)?'attention':['opening','checking','running'].includes(s)?'active':s
const pad = n => String(n).padStart(2,'0')
const groups = () => [...new Set(batch.cards.map(c=>c.group))]
const tag = (name,index) => `<span class="tag ${index%2?'alt':''}">${icon(index%2?'branch':'code',13)}${esc(name)}</span>`
const status = card => `<span class="state ${card.state}">${names[card.state]}</span>`
const copy = (value,label='复制') => `<button class="plain" data-copy="${esc(value)}" title="${label}" aria-label="${label}">${icon('copy',15)}</button>`
const modal=$('modal'), confirm=$('confirm')
let state, batch, group='', detailId, visible=[], selected=new Set(), toastTimer, busy=false, revision=0
$('help').innerHTML=icon('help',20)
$('import').insertAdjacentHTML('afterbegin',icon('plus',17))
$('search').insertAdjacentHTML('afterbegin',icon('search',17))

async function api(url,data) {
  const res=await fetch('/api/'+url,{
    headers:{'X-Trae-Board':'1','Content-Type':'application/json'},
    method:data?'POST':'GET',body:data?JSON.stringify(data):undefined
  })
  const json=await res.json()
  if(!res.ok)throw Error(json.error||'请求失败')
  return json
}
function toast(text) {
  const el=$('toast')
  const parent=confirm.open?confirm:modal.open?modal:document.body
  parent.append(el)
  el.hidden=false
  el.textContent=text
  clearTimeout(toastTimer)
  toastTimer=setTimeout(()=>el.hidden=true,2800)
}
function reset(){
  selected.clear()
  group=''
  $('query').value=''
  $('status').value='all'
}
function update(next,id=batch?.id) {
  state=next
  $('limit').value=String(state.concurrency)
  batch=state.batches.find(b=>b.id===id)||state.batches[0]
  if(!batch){
    $('summary').innerHTML=`<div class="empty">${folderArt}<h2>从一个项目派发题卡</h2><p>准备原始项目和包含编号题目的 Markdown 文件。</p><button class="primary" data-act="import">${icon('plus')}导入项目</button></div>`
    return
  }
  $('work').hidden=false
  for(const id of selected)if(batch.cards.find(c=>c.id===id)?.state!=='ready')selected.delete(id)
  summary()
  renderQueue()
  draw()
  if(detailId && modal.open)details(detailId)
}
async function poll() {
  const ticket=revision
  try {
    const next=await api('state?v='+(state?.version||''))
    if(ticket!==revision)return
    $('online').className='online ok'
    $('online').textContent='本地服务在线'
    if(next)update(next)
  } catch {
    $('online').textContent='服务已断开'
    $('online').className='online off'
  } finally {setTimeout(poll,1300)}
}

function summary(){
  const counts={ready:0,active:0,queued:0,done:0,attention:0}
  for(const c of batch.cards) counts[statusOf(c.state)]++
  const projectFile=(key,name)=>`<button class="file" title="${esc(batch[key])} · 点击复制" data-copy="${esc(batch[key])}">${icon(name,15)}<span class="ell">${esc(key==='file'?batch[key].split('/').pop():batch[key])}</span>${icon('copy',13)}</button>`
  $('summary').innerHTML=`<div class="project">${folderArt}<div class="info">
    <div class="switch"><h1 class="ell">${esc(batch.name)}</h1>${icon('down',19)}
    <select id="projects" aria-label="切换项目批次">${state.batches.map(b=>`<option value="${b.id}" ${b.id===batch.id?'selected':''}>${esc(b.name)} · ${new Date(b.created).toLocaleString()} · ${b.cards.length} 题</option>`).join('')}</select></div>
    ${projectFile('source','folder')}${projectFile('file','file')}</div>
    <div class="meter"><div class="meterHead">做题进度<div class="num">${counts.done}<small> / ${batch.cards.length}</small></div></div>
    <div class="segments">${batch.cards.map(c=>`<button class="${c.state}" data-id="${c.id}" title="${esc('#'+pad(c.id)+' '+c.title+' · '+names[c.state])}"></button>`).join('')}</div>
    <div class="legend">${[['ready','待开始'],['active','执行中'],['queued','排队中'],['done','已结束'],['attention','需处理']].map(([key,label])=>`<button data-filter="${key}" class="${key}"><i></i>${label} <b>${counts[key]}</b></button>`).join('')}</div></div></div>`
  $('projects').onchange=e=>{reset();update(state,e.target.value)}
}

function renderQueue(){
  const q=$('queue')
  q.hidden=!state.paused&&!state.queue.length&&!state.active.length
  if(q.hidden)return
  const jobs=state.active.map(key=>{
    const [bid,id]=key.split('/')
    const live=state.batches.find(b=>b.id===bid)
    const card=live.cards.find(c=>c.id===Number(id))
    return `<button class="job" data-live="${key}">${esc(live.name)} #${pad(id)} ${status(card)}</button>`
  })
  q.innerHTML=`<div class="queuebar"><strong>${state.paused?'暂停补位':'并发执行'}</strong>
    <span>已占用 ${jobs.length} / ${state.concurrency} · 排队 ${state.queue.length} 题</span><div class="grow"></div>
    ${state.queue.length?'<button class="plain" data-act="clear">清空等待</button>':''}
    <button class="outline" data-act="${state.paused?'resume':'pause'}">${state.paused?'恢复队列':'暂停排队'}</button></div>
    ${jobs.length?`<div class="queuebar jobs">${jobs.join('')}</div>`:''}
    ${state.paused?'<p class="hint">已运行的任务继续执行，恢复队列后才会自动开始下一题。</p>':''}`
}
function elapsed(start,end){
  const sec=Math.max(0,Math.floor(((end?Date.parse(end):Date.now())-Date.parse(start))/1000))
  return (sec>=3600?pad(Math.floor(sec/3600))+':':'')+pad(Math.floor(sec/60)%60)+':'+pad(sec%60)
}
setInterval(()=>{
  for(const el of document.querySelectorAll('[data-clock]'))el.textContent=elapsed(el.dataset.clock)
},1000)
function milestones(c,expanded=false){
  const pos=state.queue.indexOf(batch.id+'/'+c.id)
  const idle=['ready','queued'].includes(c.state)
  const stage=idle?0:c.stage||0
  const active=state.active.includes(batch.id+'/'+c.id)
  const activity=pos>=0?`排队第 ${pos+1} 位${state.paused?' · 已暂停':''}`:c.activity
  const clock=c.startedAt&&!idle?`<time ${active?`data-clock="${c.startedAt}"`:''}>${elapsed(c.startedAt,c.endedAt)}</time>`:''
  return `<div class="progress ${c.state}">
    <div class="steps" aria-label="题卡阶段">${['开窗','提交','执行','收尾'].map((s,i)=>{
      const passed=stage>i+1
      return `<span class="${passed?'passed':stage===i+1?'now':''}">${passed?icon('check',12):''}${s}</span>`
    }).join('')}</div>
    ${activity?`<div class="activity"><span class="${expanded?'':'ell'}" title="${esc(activity)}">${esc(activity)}</span>${c.tools&&!idle?`<small>工具 ${c.tools} 次</small>`:''}${clock}</div>`:''}
    ${expanded&&c.windowId?`<div class="hint">独立窗口 · ${esc(c.windowId.slice(0,8))}${copy(c.windowId,'复制窗口标识')}</div>`:''}
  </div>`
}

function draw(){
  const list=groups()
  const query=$('query').value.trim().toLowerCase()
  const filter=$('status').value
  visible=batch.cards.filter(c=>(!group||group===c.group)&&(filter==='all'||statusOf(c.state)===filter)&&
    ('#'+pad(c.id)+' '+c.title+' '+c.prompt+' '+c.difficulty).toLowerCase().includes(query))
  $('groups').innerHTML=['',...list].map(g=>`<button class="${g===group?'chosen':''}" data-group="${esc(g)}">${esc(g||'全部题卡')}<span>${batch.cards.filter(c=>!g||c.group===g).length}</span></button>`).join('')
  $('cards').innerHTML=visible.map(c=>`<article data-id="${c.id}" class="card ${selected.has(c.id)?'selected':''}">
    <div class="cardtop"><input type="checkbox" aria-label="选择第 ${c.id} 题" data-pick="${c.id}" ${selected.has(c.id)?'checked':''} ${c.state!=='ready'?'disabled':''}>
    <span class="code">#${pad(c.id)}</span>${tag(c.group,list.indexOf(c.group))}<div class="grow"></div>${status(c)}</div>
    <h3><button class="ell">${esc(c.title)}</button></h3>
    <div class="desc">${esc(c.prompt)}</div>
    ${milestones(c)}
    <div class="foot">${c.difficulty?`<span class="meta hard">${icon('bars',14)}${esc(c.difficulty)}</span>`:''}
    <span class="meta">${c.prompt.length} 字</span><div class="grow"></div>
    <button class="plain" data-id="${c.id}">查看详情</button>
    ${c.state==='ready'?`<button class="soft" data-start="${c.id}">${icon('play',13)}开始做题</button>`:`<button class="soft" data-id="${c.id}">${c.state==='done'?'查看结果':'查看日志'}</button>`}</div>
  </article>`).join('')||'<div class="empty"><h3>没有匹配的题卡</h3><button class="outline" data-act="reset">清除筛选</button></div>'
  selection()
}
function candidates(){return visible.filter(c=>c.state==='ready').map(c=>c.id)}
function selection(){
  const ids=candidates(),count=ids.filter(id=>selected.has(id)).length
  $('all').disabled=!ids.length
  $('all').checked=count>0&&count===ids.length
  $('all').indeterminate=count>0&&count<ids.length
  $('count').textContent=selected.size?`已选 ${selected.size} 题`:`共 ${visible.length} 题`
  $('clear').hidden=!selected.size
  $('start').disabled=!selected.size&&!ids.length
  $('start').innerHTML=icon('play',15)+(selected.size?`开始所选 (${selected.size})`:visible.length===batch.cards.length?'全部开始':'开始当前分组')
}
function head(title){return `<div class="dialoghead"><h2>${esc(title)}</h2><button class="plain" aria-label="关闭" data-close>${icon('close',20)}</button></div>`}
function show(html,drawer=false){
  document.body.append($('toast'))
  const y=modal.open?modal.scrollTop:0
  modal.className=drawer?'drawer':''
  modal.innerHTML=html
  if(!modal.open)modal.showModal()
  modal.scrollTop=y
}
function explain(e){
  const labels={run:'开始做题',watch:'重新监听',doctor:'检查 TRAE 环境',opening:'打开独立副本',listening:'启动监听',connected:'已连接 TRAE',submitted:'已提交提示词',finished:'收到结束信号',idle_unverified:'已空闲，未收到结束信号。请核对 TRAE 结果和 Hooks 开关。',detached:'已停止监听，TRAE 可能仍在运行',needs_input:'需要操作，请查看 TRAE',ready:e.trusted?'已信任，请在设置中确认项目 Hooks 已启用':'请在 TRAE 核对副本后信任工作区'}
  if(e.event==='hook')return [e.name,e.type,e.tool,e.toolError?'工具报错':''].filter(Boolean).join(' · ')
  return e.message||labels[e.event]||e.status||e.event
}
function details(id){
  detailId=id
  const c=batch.cards.find(c=>c.id===id)
  const active=state.active.includes(batch.id+'/'+id)
  const full=state.active.length>=state.concurrency
  const last=c.events.at(-1)
  show(head('#'+pad(c.id)+'  '+c.title)+`<div class="content">
    <div class="row">${tag(c.group,groups().indexOf(c.group))}原题 ${c.number} <div class="grow"></div>${status(c)}</div>
    ${milestones(c,true)}
    <h3 class="row">完整提示词 ${copy(c.prompt)}</h3><div class="bodytext">${esc(c.prompt)}</div>
    <h3 class="row">项目副本 ${copy(c.dir)}</h3><div class="path">${esc(c.dir)}</div>
    ${c.state==='ready'||c.state==='trust'?'<p class="hint">首次使用可先打开副本，确认工作区信任后，在 TRAE 设置 → Hooks → 项目中启用已配置的 Hooks，以便接收最终回复。</p>':''}
    ${c.sessionId?`<h3 class="row">会话 ID ${copy(c.sessionId)}</h3><div class="path">${esc(c.sessionId)}</div>`:''}
    ${c.state==='done'?`<h3 class="row">最终回复 ${c.reply?copy(c.reply):''}</h3><div class="bodytext">${esc(c.reply||'已收到结束通知，未取得回复文本。')}</div>`:''}
    <h3>运行日志</h3>${last?c.events.slice().reverse().map(e=>`<div class="event"><time>${new Date(e.time).toLocaleTimeString('zh-CN',{hour12:false})}</time><span>${esc(explain(e))}</span></div>`).join(''):'<p>该题还未启动。</p>'}</div>
    <div class="actions">${c.state==='ready'?`<button class="outline" data-op="doctor" ${full?'disabled':''}>在 TRAE 中打开</button><button class="primary" data-start="${id}">${icon('play',14)}开始做题</button>`:''}
    ${active?'<button class="outline" data-op="detach">停止监听并暂停队列</button>':''}
    ${['review','error'].includes(c.state)&&!full?`${c.sessionId?'<button class="outline" data-op="watch">继续监听</button>':''}<button class="primary" data-op="retry">重新提交</button>`:''}
    ${['done','queued'].includes(c.state)||(!active&&full&&c.state!=='ready')?'<button class="outline" data-close>关闭</button>':''}</div>`,true)
}
function ask(title,text,button,callback){
  confirm.innerHTML=head(title)+`<div class="content"><p>${esc(text)}</p></div><div class="actions"><button class="outline" data-close>取消</button><button class="primary" id="accept">${button}</button></div>`
  confirm.showModal()
  $('accept').onclick=()=>{confirm.close();callback()}
}
async function action(op,ids,batchId=batch.id,concurrency){
  if(busy)return
  busy=true
  revision++
  try {
    const next=await api('action',{op,batchId,ids,concurrency})
    revision++
    update(next)
    if(op==='configure')toast('已保存并发上限，每次最多运行 '+next.concurrency+' 题')
  }catch(error){toast(error.message)}
  finally{busy=false}
}
function run(ids){
  const batchId=batch.id
  const label=ids.length===1?'第 '+pad(ids[0])+' 题':ids.length+' 道题'
  ask('开始做题 · '+label,`${batch.name} 的${label}将${state.paused?'在恢复队列后':''}按当前配置执行，最多同时运行 ${state.concurrency} 题。每题新开一个 TRAE 窗口，仅发送对应正文，使用当前模型额度和权限。首次使用请在 TRAE 确认工作区信任并启用项目 Hooks。`,state.paused?'加入队列':'确认开始',async()=>{
    await action('run',ids,batchId)
    if(!modal.open&&ids.length===1&&batch.id===batchId)details(ids[0])
  })
}
function importProject(){
  detailId=null
  show(head('导入项目')+`<div class="content"><label>原始项目路径<input id="source" spellcheck="false" placeholder="/Users/…/origin-project/jdk-029" value="${esc(batch?.source||'')}"></label>
    <label>提示词文件路径<input id="file" spellcheck="false" placeholder="/Users/…/jdk-029_提示词_1123.md" value="${esc(batch?.file||'')}"></label>
    <p class="hint">支持 Markdown 编号列表，使用加粗行或标题分组。派发时每题生成一个独立副本，原项目保持不变。</p>
    <div id="result"></div></div>
    <div class="actions"><button class="outline" id="parse">解析预览</button><button class="primary" id="dispatch" disabled>派发题卡</button></div>`)
  let parsed,request=0
  function invalidate(){parsed=null;request++;$('result').innerHTML='';$('dispatch').disabled=true}
  $('source').oninput=$('file').oninput=invalidate
  $('parse').onclick=async()=>{
    invalidate()
    const nonce=request
    const result=$('result')
    try {
      const data=await api('preview',{source:$('source').value.trim(),file:$('file').value.trim()})
      if(request!==nonce||!result.isConnected)return
      parsed=data
      const list=[...new Set(data.cards.map(c=>c.group))]
      result.innerHTML=`<h3>${list.length} 个分组 · ${data.cards.length} 道题</h3><div class="preview">${data.cards.map(c=>`<div class="ell">#${pad(c.id)} ${tag(c.group,list.indexOf(c.group))}${esc(c.prompt)}</div>`).join('')}</div>`
      $('dispatch').disabled=false
    }catch(error){result.innerHTML=`<p class="errorText">${esc(error.message)}</p>`}
  }
  $('dispatch').onclick=async()=>{
    const data=parsed
    if(!data)return
    const controls=modal.querySelectorAll('button,input')
    controls.forEach(el=>el.disabled=true)
    modal.oncancel=e=>e.preventDefault()
    $('dispatch').textContent='正在创建副本…'
    try{
      const {id}=await api('dispatch',{source:data.source,file:data.file,confirm:JSON.stringify(data.cards)})
      reset()
      revision++
      update(await api('state'),id)
      modal.close()
      toast(`已派发 ${data.cards.length} 张题卡`)
    }catch(error){$('result').textContent=error.message}
    finally{controls.forEach(el=>el.disabled=false);modal.oncancel=null;if($('dispatch'))$('dispatch').textContent='派发题卡'}
  }
}
function help(){
  show(head('使用指南')+`<div class="content"><h3>导入并派发</h3><p>填写两个本机绝对路径，先解析再派发。每次派发都会新建一批副本，点击项目名称可切换批次。</p>
  ${batch?`<h3 class="row">本批副本目录 ${copy(batch.output)}</h3><div class="path">${esc(batch.output)}</div>`:''}
  <h3>首次打开副本</h3><p>在题卡详情中选择「在 TRAE 中打开」，核对目录，只信任你确认的项目。在 TRAE 设置 → Hooks → 项目中启用已配置的 Hooks，保留沙箱运行。</p>
  <h3>启动和验收</h3><p>支持单题、勾选多题或全部开始，并发数会自动保存。调高上限会立即补位，调低不会打断执行中的题目。每题单独新开窗口。开窗、提交、执行和收尾按实际事件显示，计时从开始启动到监听结束。点击进度条任意一格可查看对应题目。遇到审批请切回 TRAE。超时或结果无法确认时暂停队列，请核实后再恢复。停止监听不会取消 TRAE 任务。已结束仅代表对话结束，仍需检查代码和测试。</p></div>`)
}
$('limit').innerHTML=Array.from({length:200},(_,i)=>'<option value="'+(i+1)+'">'+(i+1)+' 题</option>').join('')
$('limit').onchange=async e=>{
  const n=Number(e.target.value)
  $('limit').disabled=true
  try{await action('configure',undefined,batch.id,n)}
  finally{$('limit').value=String(state.concurrency);$('limit').disabled=false}
}
$('import').onclick=importProject
$('help').onclick=help
$('query').oninput=$('status').onchange=draw
$('clear').onclick=()=>{selected.clear();draw()}
$('all').onchange=e=>{for(const id of candidates())e.target.checked?selected.add(id):selected.delete(id);draw()}
$('start').onclick=()=>run(selected.size?[...selected].sort((a,b)=>a-b):candidates())
$('cards').onchange=e=>{
  const id=Number(e.target.dataset.pick)
  e.target.checked?selected.add(id):selected.delete(id)
  e.target.closest('.card').classList.toggle('selected',e.target.checked)
  selection()
}
modal.onclose=()=>{detailId=null}
for(const d of [modal,confirm])d.addEventListener('close',()=>{if(d.contains($('toast')))document.body.append($('toast'))})
document.addEventListener('click',async e=>{
  const el=e.target.closest('button,article,input')
  if(!el||el.tagName==='INPUT')return
  const d=el.dataset
  if('close'in d)return el.closest('dialog').close()
  if('copy'in d){
    try {await navigator.clipboard.writeText(d.copy);toast('已复制')}
    catch {toast('复制失败，请手动选择文字')}
    return
  }
  if(d.start)return run([Number(d.start)])
  if(d.id||el.closest('article'))return details(Number(d.id||el.closest('article').dataset.id))
  if('group'in d){group=d.group;draw()}
  if(d.filter){group='';$('query').value='';$('status').value=d.filter;draw()}
  if(d.live){
    const [id,num]=d.live.split('/')
    reset();update(state,id);details(Number(num))
  }
  if(d.act==='import')importProject()
  if(d.act==='reset'){reset();draw()}
  if(d.act==='pause'||d.act==='resume')action(d.act)
  if(d.act==='clear')ask('清空等待队列','所有批次尚未启动的排队题卡将恢复为待开始。当前执行中的任务会继续。','清空等待',()=>action('clear'))
  if(d.op==='doctor'||d.op==='watch')action(d.op,[detailId])
  if(d.op==='retry')ask('重新提交','请先确认原任务已停止。将使用现有副本再次提交，保留之前的文件修改，可能重复消耗额度。','确认重新提交',()=>action('retry',[detailId]))
  if(d.op==='detach')ask('停止监听','已发给 TRAE 的任务仍可能运行。如需取消任务，请在 TRAE 内停止。','停止监听',()=>action('detach',[detailId]))
})
poll()

