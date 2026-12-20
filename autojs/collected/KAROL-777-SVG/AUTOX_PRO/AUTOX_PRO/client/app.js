const $ = (s, root=document) => root.querySelector(s);
const $$ = (s, root=document) => [...root.querySelectorAll(s)];
const state = { cars:[], selected:null, tab:"paint", options:{paint:"Mineral White",wheels:"M Performance",exterior:"Factory Sport",interior:"Black leather"}, user:null, authMode:"login", imageCache:new Map() };
const fallbackImage = "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?auto=format&fit=crop&w=1000&q=80";
const paintOptions = [{name:"Mineral White",color:"#e7e6df"},{name:"Black Sapphire",color:"#202321"},{name:"Brooklyn Grey",color:"#858a88"},{name:"Portimao Blue",color:"#345c86"},{name:"Toronto Red",color:"#a52d2d"},{name:"Isle of Man Green",color:"#3d604e"},{name:"Frozen Grey",color:"#a7aaa4"},{name:"Individual Gold",color:"#b39b70"}];
const optionSets = {
 paint:paintOptions,
 wheels:["M Performance","Double-spoke 826M","Y-spoke 1000M","Star-spoke 827M","Forged multi-spoke","Classic five-spoke"],
 exterior:["Factory Sport","M Performance Package","Carbon Fibre Package","Black Shadow Line","Track Aero Package","Luxury Chrome"],
 interior:["Black leather","Cognac leather","Ivory leather","Merino red leather","Alcantara / Carbon","Individual two-tone"]
};
function esc(s){return String(s).replace(/[&<>"']/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));}
function toast(message){const el=$("#toast");el.textContent=message;el.classList.add("show");setTimeout(()=>el.classList.remove("show"),2600);}
function photoUrl(query){return `https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?auto=format&fit=crop&w=1000&q=80`;}
async function commonsImage(query){
 if(state.imageCache.has(query)) return state.imageCache.get(query);
 try{
  const u=`https://commons.wikimedia.org/w/api.php?action=query&generator=search&gsrsearch=${encodeURIComponent("filetype:bitmap "+query)}&gsrnamespace=6&gsrlimit=8&prop=imageinfo&iiprop=url&iiurlwidth=900&format=json&origin=*`;
  const r=await fetch(u); const j=await r.json();
  const pages=Object.values(j.query?.pages||{});
  const best=pages.find(p=>p.imageinfo?.[0]?.thumburl && /\.(jpg|jpeg|png|webp)/i.test(p.imageinfo[0].thumburl));
  const image=best?.imageinfo?.[0]?.thumburl || fallbackImage;
  state.imageCache.set(query,image);return image;
 }catch{return fallbackImage;}
}
function setImage(el,url){el.src=url;el.onerror=()=>{el.src=fallbackImage;};}
async function loadCatalog(){
 try{
  const r=await fetch("/api/cars");state.cars=await r.json();
  const brands=[...new Set(state.cars.map(c=>c.brand))].sort();
  const types=[...new Set(state.cars.map(c=>c.type))].sort();
  $("#brandFilter").innerHTML='<option value="">Barcha brendlar</option>'+brands.map(x=>`<option>${esc(x)}</option>`).join("");
  $("#typeFilter").innerHTML='<option value="">Barcha turlar</option>'+types.map(x=>`<option>${esc(x)}</option>`).join("");
  renderCars();
 }catch{$("#carGrid").innerHTML='<div class="loading">Serverga ulanib bo‘lmadi. Sahifani qayta yuklang.</div>';}
}
function filteredCars(){
 const q=$("#searchInput").value.trim().toLowerCase(),brand=$("#brandFilter").value,type=$("#typeFilter").value;
 return state.cars.filter(c=>(!brand||c.brand===brand)&&(!type||c.type===type)&&(!q||`${c.brand} ${c.model} ${c.type} ${c.tag}`.toLowerCase().includes(q)));
}
async function renderCars(){
 const cars=filteredCars();$("#resultCount").textContent=`${cars.length} ta avtomobil topildi`;
 if(!cars.length){$("#carGrid").innerHTML='<div class="loading">Bu so‘rov bo‘yicha avtomobil topilmadi. Boshqa nom bilan qidiring.</div>';return;}
 $("#carGrid").innerHTML=cars.map((c,i)=>`<article class="car-card" data-index="${state.cars.indexOf(c)}"><div class="car-photo"><img data-query="${esc(c.imageQuery)}" src="${fallbackImage}" alt="${esc(c.brand+" "+c.model)}" loading="lazy"><span class="car-tag">${esc(c.tag)}</span></div><div class="car-info"><div class="car-brand">${esc(c.brand)}</div><h3 class="car-name">${esc(c.model)} <span class="car-arrow">↗</span></h3><div class="car-meta"><span>${esc(c.type)}</span><span>${esc(c.power)}</span></div></div></article>`).join("");
 $$(".car-card").forEach(card=>card.addEventListener("click",()=>selectCar(state.cars[Number(card.dataset.index)])));
 const imgs=$$("img[data-query]");
 for(const img of imgs){commonsImage(img.dataset.query).then(url=>{if(img.isConnected)setImage(img,url);});}
}
function selectCar(car){
 state.selected=car;$("#configTitle").textContent=`${car.brand} ${car.model}`;$("#selectedLabel").textContent=`${car.brand} ${car.model}`;$("#summaryModel").textContent=`${car.brand} ${car.model}`;
 commonsImage(car.imageQuery).then(url=>$("#atelierPhoto").style.backgroundImage=`url("${url}")`);
 renderOptions();document.querySelector("#atelier").scrollIntoView({behavior:"smooth"});
}
function renderOptions(){
 $$("#configTabs .tab").forEach(t=>t.classList.toggle("active",t.dataset.tab===state.tab));
 const options=optionSets[state.tab];
 $("#configOptions").innerHTML=options.map(item=>{
  const name=typeof item==="string"?item:item.name, color=typeof item==="string"?null:item.color;
  return `<button class="option ${state.options[state.tab]===name?"active":""}" data-value="${esc(name)}">${color?`<span class="swatch" style="background:${color}"></span>`:"<span class='option-mark'>◇</span>"}${esc(name)}</button>`;
 }).join("");
 $$("#configOptions .option").forEach(b=>b.addEventListener("click",()=>{state.options[state.tab]=b.dataset.value;renderOptions();}));
}
function openAuth(mode="login"){state.authMode=mode;$("#authModal").classList.add("open");$("#authModal").setAttribute("aria-hidden","false");setAuthMode(mode);}
function closeAuth(){$("#authModal").classList.remove("open");$("#authModal").setAttribute("aria-hidden","true");}
function setAuthMode(mode){
 state.authMode=mode;
 $$(".auth-mode").forEach(b=>b.classList.toggle("active",b.dataset.mode===mode));
 $("#nameField").classList.toggle("hidden",mode!=="register");
 $("#authTitle").textContent=mode==="login"?"Xush kelibsiz.":"AUTOX hisobini yarating.";
 $("#authSub").textContent=mode==="login"?"Shaxsiy garajingizga kirish uchun hisobingizga kiring.":"Konfiguratsiyalaringizni saqlash uchun ro‘yxatdan o‘ting.";
 $("#authSubmit").innerHTML=mode==="login"?"Hisobga kirish <span>↗</span>":"Hisob yaratish <span>↗</span>";
 $("#authError").textContent="";
}
async function authSubmit(e){
 e.preventDefault();const form=new FormData(e.currentTarget),body=Object.fromEntries(form.entries());
 $("#authSubmit").disabled=true;$("#authError").textContent="";
 try{
  const r=await fetch(`/api/auth/${state.authMode==="login"?"login":"register"}`,{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(body)});
  const data=await r.json();if(!r.ok)throw new Error(data.error||"Xatolik yuz berdi.");
  state.user=data.user;closeAuth();toast(`Xush kelibsiz, ${state.user.name}!`);await openGarage();
 }catch(err){$("#authError").textContent=err.message;}finally{$("#authSubmit").disabled=false;}
}
async function checkSession(){
 try{const r=await fetch("/api/auth/me");if(r.ok){const d=await r.json();state.user=d.user;}else{openAuth("login");}}catch{openAuth("login");}
}
async function saveBuild(){
 if(!state.selected){toast("Avval katalogdan avtomobil tanlang.");return;}
 if(!state.user){openAuth("login");toast("Saqlash uchun hisobingizga kiring.");return;}
 const r=await fetch("/api/builds",{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify({brand:state.selected.brand,model:state.selected.model,options:state.options})});
 const d=await r.json();if(!r.ok){toast(d.error||"Saqlashda xatolik.");return;}toast("Konfiguratsiya shaxsiy garajga saqlandi.");
}
async function openGarage(){
 $("#garageDrawer").classList.add("open");$("#garageUser").textContent=state.user?`${state.user.name} · ${state.user.email}`:"Garajni ko‘rish uchun tizimga kiring.";
 $("#logoutBtn").classList.toggle("hidden",!state.user);$("#garageList").innerHTML="";
 if(!state.user){$("#garageList").innerHTML='<button class="btn btn-dark btn-full" id="drawerLogin">Kirish / Ro‘yxatdan o‘tish ↗</button>';$("#drawerLogin").onclick=()=>{ $("#garageDrawer").classList.remove("open");openAuth();};return;}
 const r=await fetch("/api/builds");const builds=await r.json();
 if(!r.ok){$("#garageList").textContent=builds.error||"Ma’lumot yuklanmadi.";return;}
 if(!builds.length){$("#garageList").innerHTML='<p class="loading">Hozircha saqlangan konfiguratsiya yo‘q.</p>';return;}
 $("#garageList").innerHTML=builds.map(b=>`<div class="garage-item"><div><strong>${esc(b.brand)} ${esc(b.model)}</strong><small>${esc(b.options?.paint||"")} · ${new Date(b.createdAt).toLocaleDateString("uz-UZ")}</small></div><button class="delete-build" data-id="${b.id}" title="O‘chirish">×</button></div>`).join("");
 $$(".delete-build").forEach(b=>b.onclick=async()=>{await fetch(`/api/builds/${b.dataset.id}`,{method:"DELETE"});openGarage();});
}
async function logout(){await fetch("/api/auth/logout",{method:"POST"});state.user=null;$("#garageDrawer").classList.remove("open");toast("Hisobdan chiqdingiz.");}
$("#searchInput").addEventListener("input",renderCars);$("#searchInput").addEventListener("keydown",e=>{if(e.key==="Enter")renderCars();});
$("#brandFilter").addEventListener("change",renderCars);$("#typeFilter").addEventListener("change",renderCars);
$("#clearFilters").onclick=()=>{$("#searchInput").value="";$("#brandFilter").value="";$("#typeFilter").value="";renderCars();};
$("#configTabs").onclick=e=>{const b=e.target.closest("[data-tab]");if(b){state.tab=b.dataset.tab;renderOptions();}};
$("#saveBuild").onclick=saveBuild;$("#authOpen").onclick=()=>openAuth();$("#authClose").onclick=()=>{if(state.user)closeAuth();};
$("#authModal").onclick=e=>{if(e.target.id==="authModal"&&state.user)closeAuth();};
$("#authForm").onsubmit=authSubmit;$$(".auth-mode").forEach(b=>b.onclick=()=>setAuthMode(b.dataset.mode));
$("#garageBtn").onclick=openGarage;$("#garageClose").onclick=()=>$("#garageDrawer").classList.remove("open");$("#garageDrawer").onclick=e=>{if(e.target.id==="garageDrawer")$("#garageDrawer").classList.remove("open");};
$("#logoutBtn").onclick=logout;$("#menuBtn").onclick=()=>$(".nav").classList.toggle("open");
checkSession().then(loadCatalog);renderOptions();
