/* SEC-06 · Column-level security, as an animated walkthrough on recreated screens. */
(function(){
var i=window.DXI;
function bar(url){return '<div class="dx-br"><span class="dx-dots"><i></i><i></i><i></i></span><span class="dx-url">'+i("lock")+url+'</span></div>'}
function f(label,val,o){o=o||{};return '<div class="dx-f"'+(o.k?' data-k="'+o.k+'"':'')+'><label>'+label+(o.req?'<em>*</em>':'')+'</label><div class="dx-v'+(o.vc?" "+o.vc:"")+'">'+val+'</div></div>'}
function card(title,body,k){return '<div class="dx-card"'+(k?' data-k="'+k+'"':'')+'><div class="dx-ch">'+title+'</div>'+body+'</div>'}
function ni(ic,label,on,chev){return '<span class="dx-ni'+(on?" on":"")+'">'+i(ic)+label+(chev?i("chev","dx-nc"):"")+'</span>'}
function c(ic,label){return '<span class="dx-c">'+i(ic)+(label||"")+'</span>'}
function tl(ic,who,title,text,when){return '<div class="dx-te"><span class="dx-ti">'+i(ic)+'</span><div><small><span>'+who+'</span><span>'+when+'</span></small><b>'+title+'</b><p>'+text+'</p></div></div>'}
function inp(label,val,o){o=o||{};return '<div class="dx-in"><label>'+label+(o.req?'<em>*</em>':'')+'</label><div class="dx-ib'+(o.cls?" "+o.cls:"")+'"'+(o.k?' data-k="'+o.k+'"':'')+'>'+val+'</div></div>'}
function chk(label,on,k){return '<span class="dx-chk'+(on?" is-on":"")+'"'+(k?' data-k="'+k+'"':'')+'><span class="dx-box">'+i("check")+'</span>'+label+'</span>'}
function row(cells,k){return '<div class="dx-tr"'+(k?' data-k="'+k+'"':'')+'>'+cells.map(function(x){return '<span>'+x+'</span>'}).join("")+'</div>'}
function pill(k){return '<span class="dx-pill" data-k="'+k+'"><i class="no">Not allowed</i><i class="yes">'+i("check")+'Allowed</i></span>'}
function opt(name,type,k){return '<div class="dx-opt"'+(k?' data-k="'+k+'"':'')+'><span class="dx-box">'+i("check")+'</span>'+i("users")+'<b>'+name+'</b><small>'+type+'</small></div>'}
function pt(n,t,s){return '<div class="dx-spt" data-k="sp'+n+'" data-on="0"><span class="dx-sn">'+n+'</span><div><b>'+t+'</b><small>'+s+'</small></div></div>'}

function form(){return '<section class="dx-scr" data-s="form" data-k="form" data-persona="rep" data-secured="0" data-edit="0">'+
  bar("brightwell.crm11.dynamics.com/main.aspx?appid=…&amp;pagetype=entityrecord&amp;etn=account")+
  '<header class="dx-top">'+i("waffle")+'<b class="dx-app">Sales Hub</b><span class="dx-gs">'+i("search")+'Search</span>'+
   '<span class="dx-hi">'+i("plus")+i("bulb")+i("gear")+i("help")+'</span>'+
   '<span class="dx-me" data-k="me"><span class="dx-av p-rep">PS</span><span class="dx-av av-am p-fin">AM</span>'+
   '<span class="dx-mt"><b class="p-rep">Priya Shah</b><b class="p-fin">Arjun Mehta</b><small class="p-rep">Sales Rep</small><small class="p-fin">Finance</small></span></span></header>'+
  '<div class="dx-body"><nav class="dx-side"><span class="dx-ham">'+i("menu")+'</span>'+
   ni("home","Home")+ni("clock","Recent",0,1)+ni("pin","Pinned",0,1)+
   '<h6>My Work</h6>'+ni("flow","Sales accelerator")+ni("chart","Dashboards")+ni("list","Activities")+
   '<h6>Customers</h6>'+ni("building","Accounts",1)+ni("person","Contacts")+
   '<h6>Sales</h6>'+ni("target","Leads")+ni("trophy","Opportunities")+ni("shield","Competitors")+
   '<h6>Collateral</h6>'+ni("doc","Quotes")+ni("box","Products")+
   '<span class="dx-area"><b>S</b>Sales'+i("chev","dx-nc")+'</span></nav>'+
  '<main class="dx-main"><div class="dx-cmd">'+c("back")+c("save","Save")+c("save","Save &amp; Close")+c("plus","New")+c("ban","Deactivate")+c("users","Connect")+c("person","Assign")+c("users","Share")+c("mail","Email a Link")+c("flow","Flow")+c("more")+'</div>'+
   '<div class="dx-fh"><span class="dx-rav">HL</span><div class="dx-ft"><h3>Halden Logistics Ltd</h3><small>Account · Account'+i("chev")+'</small></div>'+
    '<div class="dx-hfs"><div><b>£4,200,000.00</b><small>Annual Revenue</small></div><div><b>320</b><small>Number of Employees</small></div><div><b class="dx-lnk">Priya Shah</b><small>Owner</small></div></div></div>'+
   '<div class="dx-tabs"><span class="on">Summary</span><span>Details</span><span>Files</span><span>Related'+i("chev")+'</span></div>'+
   '<div class="dx-g3"><div class="dx-col">'+
     card("Account information",f("Account Name","Halden Logistics Ltd",{req:1})+f("Phone","+44 161 496 0321")+f("Website",'<span class="dx-lnk">halden-logistics.example</span>')+
       f("Parent Account","---",{vc:"dx-mute"})+f("Industry","Transportation")+f("Relationship Type","Customer"))+
     card("Address",f("Street","14 Quay Road")+f("City","Manchester")+f("Country/Region","United Kingdom"))+
    '</div><div class="dx-col"><div class="dx-card dx-tl"><div class="dx-ch">Timeline<span>'+i("plus")+i("more")+'</span></div>'+
     '<div class="dx-tls">'+i("search")+'Search timeline</div><div class="dx-note">Enter a note…</div>'+
     tl("phone","Phone Call from: Priya Shah","Renewal discussion","Agreed next year’s volumes. Updated rates to follow.","2 days ago")+
     tl("mail","Email from: Priya Shah","Updated rate card","Rate card for Q1 attached for review.","4 days ago")+
     tl("note","Note by: Arjun Mehta","Annual credit review","Credit limit reviewed against the latest accounts.","1 week ago")+
     tl("task","Task","Quarterly business review","Due 14 Nov · Owner Priya Shah","2 weeks ago")+
    '</div></div><div class="dx-col">'+
     '<div class="dx-card" data-k="billing"><div class="dx-ch">Billing</div>'+f("Currency",'<span class="dx-lnk">Pound Sterling</span>')+
      '<div class="dx-f" data-k="credit"><label>Credit Limit</label><div class="dx-v" data-k="clv"><span class="cl-val">£<span data-k="clnum">250,000.00</span></span>'+
      '<span class="cl-mask">'+i("lock")+'********</span></div></div>'+f("Credit Hold","No")+f("Payment Terms","Net 30")+'</div>'+
     card("Primary contact",'<div class="dx-pc"><span class="dx-av av-lo">LO</span><div><span class="dx-lnk">Lena Okafor</span><small>Operations Director</small><small>lena.okafor@halden.example</small><small>+44 161 496 0874</small></div></div>')+
   '</div></div></main></div></section>'}

function maker(){
  var rows=[["Account Name","name","Single line of text","Business required","—"],["Account Number","accountnumber","Single line of text","Optional","—"],
    ["Annual Revenue","revenue","Currency","Optional","—"],["Credit Hold","creditonhold","Yes/no","Optional","—"],["Credit Limit","creditlimit","Currency","Optional","—"],
    ["Industry","industrycode","Choice","Optional","—"],["Number of Employees","numberofemployees","Whole number","Optional","—"],
    ["Payment Terms","paymenttermscode","Choice","Optional","—"],["Primary Contact","primarycontactid","Lookup","Optional","—"],["Website","websiteurl","URL","Optional","—"]];
  return '<section class="dx-scr" data-s="maker" data-k="maker" data-row="0" data-panel="0" data-adv="0" data-sec="0" data-toast="0">'+
  bar("make.powerapps.com/environments/…/entities/account/fields")+
  '<header class="dx-top dx-top-mk">'+i("waffle")+'<b class="dx-app">Power Apps</b><span class="dx-gs">'+i("search")+'Search</span>'+
   '<span class="dx-env"><small>Environment</small><b>Sales Prod</b></span><span class="dx-hi">'+i("bell")+i("gear")+i("help")+'</span><span class="dx-av av-nr">NR</span></header>'+
  '<div class="dx-body"><nav class="dx-side dx-side-mk"><span class="dx-ham">'+i("menu")+'</span>'+ni("home","Home")+ni("plus","Create")+ni("book","Learn")+ni("apps","Apps")+
   ni("table","Tables",1)+ni("flow","Flows")+ni("doc","Solutions")+ni("more","More")+'<hr>'+ni("shield","Power Platform")+'</nav>'+
  '<main class="dx-main"><div class="dx-crumb">Tables<i>›</i>Account<i>›</i><b>Columns</b></div>'+
   '<div class="dx-cmd dx-cmd-mk">'+c("plus","New column")+c("edit","Edit column")+c("refresh","Refresh")+'<span class="dx-sp"></span><span class="dx-gs dx-gs-in">'+i("search")+'Search</span></div>'+
   '<div class="dx-tbl">'+row(["Display name ↑","Name","Data type","Required","Custom"]).replace('dx-tr"','dx-tr dx-th"')+
   rows.map(function(r){return row(r,r[1]==="creditlimit"?"row":"")}).join("")+'</div></main></div>'+
  '<aside class="dx-pane" data-k="pane"><div class="dx-ph"><b>Edit column</b>'+i("x")+'</div><div class="dx-pb">'+
   inp("Display name","Credit Limit",{req:1})+
   inp("Description","Type the credit limit of the account. This is useful when you address invoice and accounting issues.",{cls:"dx-ta"})+
   inp("Data type",i("money")+"Currency"+i("chev","dx-r"))+inp("Required","Optional"+i("chev","dx-r"))+chk("Searchable",1)+
   '<div class="dx-advh" data-k="adv">'+i("chev","dx-advc")+'Advanced options</div>'+
   '<div class="dx-adv">'+inp("Schema name","creditlimit",{cls:"dx-dis"})+chk("Enable column security",0,"secchk")+chk("Enable auditing",1)+chk("Appears in dashboard’s global filter",0)+'</div>'+
  '</div><div class="dx-pf" data-k="pfoot"><span class="dx-pbtn" data-k="msave">Save</span><span class="dx-sbtn">Cancel</span></div></aside>'+
  '<div class="dx-toast">'+i("check")+'Column Credit Limit saved</div></section>'}

function admin(){return '<section class="dx-scr" data-s="admin" data-k="admin" data-view="list" data-pane="0" data-tab="perm" data-read="0" data-upd="0" data-cre="0" data-picker="0" data-pick="0" data-team="0">'+
  bar("admin.powerplatform.microsoft.com/environments/…/settings/columnsecurityprofiles")+
  '<header class="dx-top dx-top-pp">'+i("waffle")+'<b class="dx-app">Power Platform admin center</b><span class="dx-gs">'+i("search")+'Search</span>'+
   '<span class="dx-hi">'+i("bell")+i("gear")+i("help")+'</span><span class="dx-av av-nr">NR</span></header>'+
  '<div class="dx-body"><nav class="dx-side dx-side-pp"><span class="dx-ham">'+i("menu")+'</span>'+ni("home","Home")+ni("apps","Manage",1)+ni("shield","Security")+ni("chart","Monitor")+
   ni("flow","Deployment")+ni("doc","Licensing")+ni("help","Support")+'</nav>'+
  '<main class="dx-main dx-ppm"><div class="dx-crumb">Environments<i>›</i>Sales Prod<i>›</i>Settings<i>›</i>Users + permissions<i>›</i><b>Column security profiles</b></div>'+
   '<div class="dx-vl"><div class="dx-cmd dx-cmd-mk"><span class="dx-c" data-k="newbtn">'+i("plus")+'New profile</span>'+c("refresh","Refresh")+'</div>'+
    '<div class="dx-tbl dx-tbl-pp">'+row(["Name","Description","Modified on"]).replace('dx-tr"','dx-tr dx-th"')+
     row(['<span class="dx-lnk">System Administrator</span>',"Full access to all secured columns","12/03/2025"])+'</div></div>'+
   '<div class="dx-vd"><h2 class="dx-h2">Finance – Credit</h2><p class="dx-desc">Finance can read and update credit limits</p>'+
    '<div class="dx-tabs dx-tabs-pp"><span class="t-perm">Column permissions</span><span class="t-mem" data-k="tabmem">Members</span></div>'+
    '<div class="dx-tp"><div class="dx-tbl dx-tbl-perm" data-k="permtable">'+row(["Table","Column","Read","Update","Create"]).replace('dx-tr"','dx-tr dx-th"')+
     '<div class="dx-tr" data-k="permrow"><span>Account</span><span>Credit Limit</span>'+pill("pread")+pill("pupd")+pill("pcre")+'</div></div>'+
     '<p class="dx-hint">Columns appear here once column security is enabled on them.</p></div>'+
    '<div class="dx-tm" data-k="members"><div class="dx-sec"><div class="dx-sh"><b>Teams</b><span class="dx-c" data-k="addteams">'+i("plus")+'Add teams</span></div>'+
     '<div class="dx-tbl dx-tbl-mem">'+row(["Name","Team type","Business unit"]).replace('dx-tr"','dx-tr dx-th"')+
      '<div class="dx-tr dx-empty dx-empty-t"><span>No teams added yet</span></div>'+
      '<div class="dx-tr dx-teamrow" data-k="teamrow"><span class="dx-lnk">'+i("users")+'Finance</span><span>Microsoft Entra ID security group</span><span>Brightwell</span></div></div></div>'+
     '<div class="dx-sec"><div class="dx-sh"><b>Users</b>'+c("plus","Add users")+'</div><div class="dx-tbl dx-tbl-mem">'+row(["Name","Business unit",""]).replace('dx-tr"','dx-tr dx-th"')+
      '<div class="dx-tr dx-empty"><span>No users added directly</span></div></div></div></div>'+
   '</div></main></div>'+
  '<aside class="dx-pane" data-k="ppane"><div class="dx-ph"><b>New column security profile</b>'+i("x")+'</div><div class="dx-pb">'+
   inp("Name",'<span data-k="pname"></span>',{req:1,k:"pnamebox"})+inp("Description",'<span data-k="pdesc"></span>',{cls:"dx-ta",k:"pdescbox"})+
  '</div><div class="dx-pf" data-k="ppfoot"><span class="dx-pbtn" data-k="psave">Save</span><span class="dx-sbtn">Cancel</span></div></aside>'+
  '<div class="dx-modal"><div class="dx-dlg" data-k="picker"><div class="dx-ph"><b>Add teams</b>'+i("x")+'</div><div class="dx-gs dx-gs-in">'+i("search")+'Search teams</div>'+
   opt("Collections","Owner team")+opt("Customer Service","Owner team")+opt("Finance","Microsoft Entra ID security group","pickfin")+opt("Sales UK","Microsoft Entra ID security group")+
   '<div class="dx-pf"><span class="dx-pbtn" data-k="addok">Add</span><span class="dx-sbtn">Cancel</span></div></div></div></section>'}

function summary(){return '<div class="dx-sum" data-k="sum" data-show="0"><div class="dx-sc">'+
  '<span class="dx-se">SEC-06 · Your interview answer</span><h2>Column-level security</h2>'+
  '<p class="dx-sl">Restricts <b>Read</b>, <b>Create</b> and <b>Update</b> on individual columns, whatever access the user has to the row.</p>'+
  '<div class="dx-sg">'+pt(1,"Enable it on the column","Maker portal › Table › Column › Advanced options")+pt(2,"Create a security profile","Allow Read, Update and Create as needed")+
   pt(3,"Add users or teams","Entra ID group teams scale best")+pt(4,"Enforced everywhere","Forms, views, exports, reports and the API")+'</div>'+
  '<p class="dx-sf" data-k="sp5" data-on="0">'+i("shield")+'System Administrators always keep full access · Turn on auditing for sensitive columns</p></div></div>'}

window.SCENES["SEC-06"]={
  title:"Column-level security, step by step",
  start:"form",
  dur:76000,
  html:function(){return form()+maker()+admin()+summary()},
  chapters:[
    {t:0,title:"The requirement",text:"Finance wants credit limits hidden from sales reps. Reps still need to open and update the account, so a security role on the whole table can’t do this. It needs column-level security."},
    {t:7400,title:"Turn on column security",text:"In the Power Apps maker portal, open Tables › Account › Columns › Credit Limit. Expand Advanced options, tick Enable column security and save."},
    {t:19200,title:"Create a security profile",text:"In the Power Platform admin center, create a column security profile called Finance – Credit, then allow Read, Update and Create on Credit Limit."},
    {t:35200,title:"Add the Finance team",text:"On the Members tab, add the Finance team. Because it’s a Microsoft Entra ID group team, IT controls who is in it, so joiners and leavers are handled automatically."},
    {t:45800,title:"What a sales rep sees",text:"Priya is a sales rep and isn’t in the profile. She can still open and edit the account, but Credit Limit is masked. The same protection applies in views, exports, reports and the API."},
    {t:55400,title:"What Finance sees",text:"Arjun is in Finance, so the profile gives him Read and Update. He sees the credit limit and can change it."},
    {t:66400,title:"Say it in the interview",text:"“Column security restricts Read, Create and Update on individual columns, regardless of the user’s access to the row.” Add that System Administrators always keep full access, and that sensitive columns should be audited."}
  ],
  /* Voice-over: [anchor ms, line, hold ms]. The anchor is when the line starts. If a line runs longer than the gap
     to the next anchor, the engine adds time at the hold point (default: the next anchor), so visuals wait for the voice. */
  narration:[
    [300,"Here's the requirement. Finance wants credit limits hidden from sales reps."],
    [2500,"Right now, every user can see this value. Reps still need to work on the account, and a security role can't hide a single field. So we use column-level security.",6800],
    [7400,"Step one. In the Power Apps maker portal, open the Account table, and select the Credit Limit column."],
    [10100,"Expand Advanced options,"],
    [12000,"and tick, Enable column security.",16200],
    [16400,"Then save the column."],
    [19200,"Step two. In the Power Platform admin center, create a new column security profile."],
    [21900,"Give it a clear name, like Finance Credit, and a short description."],
    [26100,"Save it."],
    [28000,"Now set the permissions. Allow Read, Update, and Create, on Credit Limit.",34600],
    [35200,"Step three. Open the Members tab, and add a team."],
    [38400,"Pick the Finance team. It's a Microsoft Entra ID group,"],
    [41700,"so IT manages who's in it, and joiners and leavers are handled automatically.",45200],
    [45800,"Now let's test it. Priya is a sales rep, and she isn't in the profile.",49400],
    [49600,"She can still open the account, but the credit limit is masked. The same applies in views, exports, reports, and the API.",54800],
    [55400,"Next, Arjun from Finance signs in.",59000],
    [59200,"His team is in the profile, so he can see the credit limit, and update it.",65800],
    [66400,"So, in your interview, say this."],
    [67500,"Column security restricts read, create, and update on individual columns, regardless of the user's access to the row."],
    [70500,"And remember: system administrators always keep full access, and sensitive columns should be audited."]
  ],
  actions:[
    /* sound cues beyond the automatic click / typing / camera / callout sounds */
    [17500,"sfx","chime"],[27200,"sfx","success"],[40900,"sfx","success"],[45800,"sfx","swap"],[56100,"sfx","swap"],
    [66400,"sfx","reveal"],[67500,"sfx","blip"],[68200,"sfx","blip"],[68900,"sfx","blip"],[69600,"sfx","blip"],[70500,"sfx","blip"],
    /* 1 · The requirement */
    [0,"screen","form"],
    [900,"cur","clv",{x:.55}],
    [1700,"cam","billing",{z:2.2}],
    [2500,"ring","credit"],
    [2900,"call","credit","Every user can see this today","b"],
    [6800,"call",null],[6800,"ring",null],
    /* 2 · Turn on column security */
    [7400,"hide"],[7400,"screen","maker"],
    [8100,"cur","row",{x:.1}],[8800,"click","row"],[8900,"set","maker","row","1"],[9200,"set","maker","panel","1"],
    [10100,"cam","pane",{fit:"w",z:1.7,y:.22,pad:24}],
    [10500,"cur","adv",{x:.3}],[11100,"click","adv"],[11200,"set","maker","adv","1"],
    [12000,"cam","secchk",{z:2.6,pad:70}],
    [12400,"cur","secchk",{x:.05}],[13100,"click","secchk"],[13200,"set","maker","sec","1"],
    [13500,"ring","secchk",{pad:7}],[13800,"call","secchk","Column security: on","t"],
    [16200,"call",null],[16200,"ring",null],
    [16400,"cam","pfoot",{z:1.8}],[16700,"cur","msave"],[17300,"click","msave"],
    [17500,"set","maker","panel","0"],[17500,"set","maker","toast","1"],[17500,"cam",null],
    /* 3 · Create a security profile */
    [19200,"hide"],[19200,"screen","admin"],
    [20000,"cur","newbtn"],[20600,"click","newbtn"],[20700,"set","admin","pane","1"],
    [21500,"cam","ppane",{fit:"w",z:1.7,y:.2,pad:24}],
    [21900,"cur","pnamebox",{x:.12}],[22500,"click","pnamebox"],
    [22600,"type","pname","Finance – Credit",1000],
    [23900,"cur","pdescbox",{x:.12,y:.35}],[24400,"click","pdescbox"],
    [24500,"type","pdesc","Finance can read and update credit limits",1300],
    [26100,"cam","ppfoot",{z:1.8}],[26400,"cur","psave"],[27000,"click","psave"],
    [27200,"set","admin","pane","0"],[27200,"set","admin","view","detail"],[27200,"cam",null],
    [28000,"cam","permtable",{z:2}],
    [28400,"cur","pread"],[28900,"click","pread"],[29000,"set","admin","read","1"],
    [29500,"cur","pupd"],[30000,"click","pupd"],[30100,"set","admin","upd","1"],
    [30600,"cur","pcre"],[31100,"click","pcre"],[31200,"set","admin","cre","1"],
    [31700,"ring","permrow"],[32000,"call","permrow","Finance gets Read, Update and Create","b"],
    [34600,"call",null],[34600,"ring",null],
    /* 4 · Add the Finance team */
    [35200,"cam",null],
    [35600,"cur","tabmem"],[36200,"click","tabmem"],[36300,"set","admin","tab","mem"],
    [37000,"cur","addteams"],[37600,"click","addteams"],[37700,"set","admin","picker","1"],
    [38400,"cam","picker",{z:1.9}],
    [38700,"cur","pickfin",{x:.05}],[39300,"click","pickfin"],[39400,"set","admin","pick","1"],
    [40100,"cur","addok"],[40700,"click","addok"],
    [40900,"set","admin","picker","0"],[40900,"set","admin","team","1"],[40900,"cam","members",{z:1.8}],
    [41700,"ring","teamrow"],[42000,"call","teamrow","IT manages who is in this group","b"],
    [45200,"call",null],[45200,"ring",null],[45200,"hide"],
    /* 5 · What a sales rep sees */
    [45800,"set","form","secured","1"],[45800,"set","form","persona","rep"],[45800,"screen","form"],
    [46600,"cam","me",{z:2.4}],[47000,"ring","me"],[47200,"call","me","Signed in as Priya, Sales Rep","b"],
    [49400,"call",null],[49400,"ring",null],
    [49600,"cam","billing",{z:2.2}],
    [50400,"ring","credit"],[50700,"call","credit","No read access, so the value is masked","b"],
    [54800,"call",null],[54800,"ring",null],
    /* 6 · What Finance sees */
    [55400,"cam",null],
    [56100,"set","form","persona","fin"],[56100,"fx","me","dx-flash"],
    [56500,"cam","me",{z:2.4}],[56900,"ring","me"],[57100,"call","me","Signed in as Arjun, Finance","b"],
    [59000,"call",null],[59000,"ring",null],
    [59200,"cam","billing",{z:2.2}],
    [59900,"cur","clv",{x:.72}],[60500,"click","clv"],[60600,"set","form","edit","1"],
    [60800,"type","clnum","300,000.00",1100],
    [62300,"ring","credit"],[62600,"call","credit","Read and Update allowed","b"],
    [65800,"call",null],[65800,"ring",null],[65800,"hide"],
    /* 7 · Say it in the interview */
    [66400,"cam",null],[66400,"set","sum","show","1"],
    [67500,"set","sp1","on","1"],[68200,"set","sp2","on","1"],[68900,"set","sp3","on","1"],[69600,"set","sp4","on","1"],[70500,"set","sp5","on","1"]
  ]
};
})();
