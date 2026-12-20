// Interface du dashboard Worker (HTML/CSS/JS sans build). Même direction artistique que le dashboard Next.js.
const CSS = `
:root{--ivory:#F6F1E7;--ink:#0B0B0C;--violet:#6A2BFF;--lime:#C8FF1A;--line:#DDD6C8;--mute:#6E6A62}
*{box-sizing:border-box}html,body{margin:0;background:var(--ivory);color:var(--ink);font-family:"Inter Tight",ui-sans-serif,system-ui,-apple-system,"Helvetica Neue",Arial,sans-serif;-webkit-font-smoothing:antialiased}
a{color:inherit}.wrap{max-width:1240px;margin:0 auto;padding:28px 22px 80px}
.label{font-size:11px;letter-spacing:.16em;text-transform:uppercase;font-weight:700;color:var(--mute)}
.mega{font-weight:900;font-size:clamp(56px,11vw,150px);line-height:.86;letter-spacing:-.055em;margin:18px 0 0}
.mega em{font-style:normal;color:var(--violet)}
.row{display:flex;gap:14px;flex-wrap:wrap;align-items:center}
.btn{position:relative;display:inline-flex;align-items:center;gap:14px;border:3px solid var(--ink);border-radius:999px;padding:14px 22px;font:800 15px/1 inherit;letter-spacing:.02em;cursor:pointer;background:transparent;color:var(--ink);transition:transform .08s ease,box-shadow .08s ease;box-shadow:4px 4px 0 var(--ink)}
.btn:hover{transform:translate(-1px,-1px);box-shadow:5px 5px 0 var(--ink)}.btn:active{transform:translate(3px,3px);box-shadow:1px 1px 0 var(--ink)}
.btn.primary{background:var(--ink);color:var(--ivory);box-shadow:4px 4px 0 var(--violet)}.btn.primary:hover{box-shadow:5px 5px 0 var(--violet)}.btn.primary:active{box-shadow:1px 1px 0 var(--violet)}
.btn.lime{background:var(--lime)}.btn small{font-size:18px}
.dot{width:74px;height:74px;border-radius:50%;border:4px solid var(--ink);box-shadow:6px 6px 0 var(--ink);flex:none}
.grid{display:grid;grid-template-columns:minmax(0,1.1fr) minmax(0,.9fr);gap:56px;margin-top:56px}
@media(max-width:900px){.grid{grid-template-columns:1fr;gap:40px}}
.phone{border:4px solid var(--ink);border-radius:34px;padding:10px;background:var(--ink);box-shadow:12px 12px 0 var(--violet);max-width:340px}
.phone img{display:block;width:100%;border-radius:24px;cursor:crosshair;background:#222;min-height:300px}
hr{border:0;border-top:1px solid var(--line);margin:32px 0}
.stat{font-weight:900;font-size:clamp(36px,6vw,64px);letter-spacing:-.04em;line-height:1}
dl{display:grid;grid-template-columns:auto 1fr;gap:8px 20px;margin:12px 0 0;font-size:14px}dt{color:var(--mute)}dd{margin:0;font-weight:600}
select,input,textarea{font:600 15px inherit;border:3px solid var(--ink);border-radius:14px;padding:10px 14px;background:var(--ivory);color:var(--ink)}
textarea{width:100%;min-height:280px;font:12px/1.45 ui-monospace,Menlo,monospace}
.logs{font:12px/1.5 ui-monospace,Menlo,monospace;max-height:340px;overflow:auto;border-top:1px solid var(--line)}
.logs div{padding:5px 0;border-bottom:1px solid var(--line)}.lv-WARNING{color:#9A5B00}.lv-ERROR,.lv-CRITICAL{color:#C0001A}
.machines button{all:unset;cursor:pointer;display:flex;justify-content:space-between;width:100%;padding:12px 0;border-bottom:1px solid var(--line);font-weight:700}
.machines button.on{color:var(--violet)}.bar{height:14px;border:3px solid var(--ink);border-radius:999px;overflow:hidden}.bar i{display:block;height:100%;background:var(--lime)}
`;

export function loginPage(error) {
  return `<!doctype html><html lang="fr"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Connexion — Sudoku Automate</title><link rel="preconnect" href="https://fonts.googleapis.com"><link href="https://fonts.googleapis.com/css2?family=Inter+Tight:wght@400;600;700;800;900&display=swap" rel="stylesheet"><style>${CSS}</style></head>
<body><div class="wrap" style="min-height:100vh;display:flex;flex-direction:column;justify-content:center">
<span class="label">Accès privé · Worker</span><h1 class="mega">Sudoku<br><em>automate.</em></h1>
<form method="post" action="/login" class="row" style="margin-top:48px">
<input type="password" name="password" placeholder="Mot de passe" autofocus required style="min-width:260px">
<button class="btn primary">Entrer <small>→</small></button></form>
<p style="color:#C0001A;font-weight:700">${error}</p></div></body></html>`;
}

export function dashboardPage() {
  return `<!doctype html><html lang="fr"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Sudoku Automate</title><link rel="preconnect" href="https://fonts.googleapis.com"><link href="https://fonts.googleapis.com/css2?family=Inter+Tight:wght@400;600;700;800;900&display=swap" rel="stylesheet"><style>${CSS}</style></head>
<body><div class="wrap">
<div class="row" style="justify-content:space-between"><span class="label" id="conn">Connexion…</span><a class="label" href="/logout">Déconnexion</a></div>
<div class="row" style="justify-content:space-between;align-items:flex-end">
<h1 class="mega" id="title">Le bot<br><em>attend.</em></h1><div class="dot" id="dot" style="background:var(--ivory)"></div></div>
<p class="label" id="action" style="margin-top:22px">—</p>
<div class="row" style="margin-top:28px">
<button class="btn primary" data-cmd="ready">PRÊT <small>→</small></button>
<button class="btn" data-cmd="pause">Pause</button><button class="btn" data-cmd="resume">Reprise</button>
<select id="speed"><option value="adaptive">Adaptatif</option><option value="very_slow">Très lent</option><option value="slow">Lent</option><option value="medium">Moyen</option><option value="fast">Rapide</option><option value="very_fast">Très rapide</option></select>
</div>
<div class="grid"><div>
<span class="label">Écran en direct — touchez pour taper (bot en pause)</span>
<div class="phone" style="margin-top:16px"><img id="shot" alt="écran Android"></div>
<div class="row" style="margin-top:22px"><button class="btn" data-key="BACK">◁</button><button class="btn" data-key="HOME">○</button><button class="btn" data-key="APP_SWITCH">□</button>
<select id="interval"><option value="0">Flux coupé</option><option value="1">1 s</option><option value="2" selected>2 s</option><option value="5">5 s</option><option value="10">10 s</option></select></div>
<div class="row" style="margin-top:14px"><input id="text" placeholder="Saisie clavier"><button class="btn" id="sendText">Envoyer</button></div>
</div><div>
<span class="label">Machines</span><div class="machines" id="machines"></div>
<hr><span class="label">Progression</span><div class="stat" id="prog">0 / 0</div><div class="bar" style="margin-top:10px"><i id="progbar" style="width:0"></i></div>
<hr><div class="row" style="gap:42px"><div><span class="label">Parties</span><div class="stat" id="games">0</div></div><div><span class="label">Moy.</span><div class="stat" id="avg">—</div></div><div><span class="label">Chiffres</span><div class="stat" id="digits">0</div></div></div>
<dl id="stats"></dl><hr><span class="label">Téléphone</span><dl id="device"></dl>
</div></div>
<hr><div class="row" style="justify-content:space-between"><span class="label">Journal</span><select id="lv"><option>DEBUG</option><option selected>INFO</option><option>WARNING</option><option>ERROR</option></select></div>
<div class="logs" id="logs"></div>
<hr><span class="label">Configuration (JSON — appliquée à chaud)</span><textarea id="cfg"></textarea>
<div class="row" style="margin-top:14px"><button class="btn primary" id="applyCfg">Appliquer <small>→</small></button><span class="label" id="cfgMsg"></span></div>
</div>
<script>
const $=s=>document.querySelector(s);const LV={DEBUG:10,INFO:20,WARNING:30,ERROR:40,CRITICAL:50};
let ws,machines={},sel=null,logs=[],shots={},cfgDirty=false;
function send(type,payload){if(!sel||!ws||ws.readyState!==1)return;ws.send(JSON.stringify({type:"command",machine_id:sel,command:{type,payload:payload||{}}}))}
function fmt(s){if(s==null)return"—";s=Math.round(s);const h=Math.floor(s/3600),m=Math.floor(s%3600/60);return h?h+"h"+String(m).padStart(2,"0"):m+"m"+String(s%60).padStart(2,"0")}
function render(){const ids=Object.keys(machines);if(!sel&&ids.length)sel=ids[0];
$("#machines").innerHTML=ids.map(id=>{const m=machines[id];return '<button class="'+(id===sel?"on":"")+'" data-m="'+id+'"><span>'+id+' · '+(m.version||"?")+'</span><span>'+(m.online?"● en ligne":"○ hors ligne")+'</span></button>'}).join("")||'<p class="label">Aucune machine connectée</p>';
const m=machines[sel];if(!m)return;const st=m.status||{},s=m.stats||{},d=m.device||{};
const titles={waiting_ready:["Le bot","attend."],running:["Le bot","joue."],paused:["Le bot","se repose."],recovering:["Le bot","se rattrape."]};
const t=m.online?(titles[st.status]||["Le bot","démarre."]):["Machine","hors ligne."];$("#title").innerHTML=t[0]+"<br><em>"+t[1]+"</em>";
$("#dot").style.background=!m.online?"var(--ivory)":st.status==="running"?"var(--lime)":st.status==="waiting_ready"?"var(--violet)":"var(--ivory)";
$("#action").textContent=(st.state||"—")+" · "+(st.screen||"")+" · "+(st.action||"");
const p=st.progress||{};$("#prog").textContent=(p.filled||0)+" / "+(p.total||0);$("#progbar").style.width=(p.total?100*p.filled/p.total:0)+"%";
if(st.speed&&document.activeElement!==$("#speed"))$("#speed").value=st.speed.mode;
$("#games").textContent=s.games_completed||0;$("#avg").textContent=fmt(s.avg_game_s);$("#digits").textContent=s.digits_placed||0;
$("#stats").innerHTML=[["Uptime",fmt(s.uptime_s)],["Exécution totale",fmt(s.total_runtime_s)],["Parties lancées",s.games_started],["Échecs",s.games_failed],["Taux de correction",((s.correction_rate||0)*100).toFixed(2)+" %"],["Erreurs",s.errors],["Palier",st.speed?st.speed.label+" ("+st.speed.mode+")":"—"],["Taille de vague",st.speed?st.speed.wave_size:"—"]].map(r=>"<dt>"+r[0]+"</dt><dd>"+(r[1]??"—")+"</dd>").join("");
$("#device").innerHTML=[["Modèle",d.model],["Android",d.android],["Résolution",(d.resolution||[]).join("×")],["DPI",d.dpi],["RAM",d.ram_mb?d.ram_mb+" MB":null],["Batterie",d.battery!=null?d.battery+" %":null],["ADB",d.adb_state],["Émulateur",d.emulator_state],["Backend",d.backend||m.backend]].map(r=>"<dt>"+r[0]+"</dt><dd>"+(r[1]??"—")+"</dd>").join("");
if(m.config&&!cfgDirty)$("#cfg").value=JSON.stringify(m.config.effective,null,2);
const sh=shots[sel];if(sh)$("#shot").src="data:image/jpeg;base64,"+sh.b64;renderLogs()}
function renderLogs(){const min=LV[$("#lv").value];$("#logs").innerHTML=logs.filter(l=>l.m===sel&&LV[l.e.level]>=min).slice(-200).reverse().map(l=>'<div class="lv-'+l.e.level+'">'+new Date(l.e.ts*1000).toLocaleTimeString()+" "+l.e.level+" "+String(l.e.msg).replace(/</g,"&lt;")+"</div>").join("")}
function connect(){ws=new WebSocket((location.protocol==="https:"?"wss://":"ws://")+location.host+"/ws/ui");
ws.onopen=()=>$("#conn").textContent="Temps réel · connecté";
ws.onclose=()=>{$("#conn").textContent="Reconnexion…";setTimeout(connect,2000)};
ws.onmessage=ev=>{const msg=JSON.parse(ev.data);
if(msg.type==="snapshot")msg.machines.forEach(m=>machines[m.id]=m);
if(msg.type==="machine")machines[msg.machine.id]=msg.machine;
if(msg.type==="screenshot")shots[msg.machine_id]=msg;
if(msg.type==="log"){logs.push({m:msg.machine_id,e:msg.entry});if(logs.length>2000)logs.splice(0,500)}
if(msg.type==="ack"&&!msg.ack.ok)$("#cfgMsg").textContent="Refusé : "+(msg.ack.error||"");
render()}}
document.addEventListener("click",e=>{const b=e.target.closest("[data-cmd]");if(b)send(b.dataset.cmd);const k=e.target.closest("[data-key]");if(k)send("key",{key:k.dataset.key});const m=e.target.closest("[data-m]");if(m){sel=m.dataset.m;cfgDirty=false;render()}});
$("#speed").onchange=e=>send("set_speed",{tier:e.target.value});$("#interval").onchange=e=>send("set_screenshot_interval",{seconds:Number(e.target.value)});
$("#shot").onclick=e=>{const r=e.target.getBoundingClientRect();send("tap",{x:(e.clientX-r.left)/r.width,y:(e.clientY-r.top)/r.height})};
$("#sendText").onclick=()=>{send("text",{text:$("#text").value});$("#text").value=""};$("#lv").onchange=renderLogs;
$("#cfg").oninput=()=>cfgDirty=true;$("#applyCfg").onclick=()=>{try{send("set_config",{patch:JSON.parse($("#cfg").value)});cfgDirty=false;$("#cfgMsg").textContent="Envoyé"}catch(err){$("#cfgMsg").textContent="JSON invalide : "+err.message}};
connect();
</script></body></html>`;
}
