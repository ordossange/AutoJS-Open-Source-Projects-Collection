// Browser-only mock of the native EventBridge. Never used by the real launcher.
(function(){
    "use strict";
    var frame=document.getElementById("desk"),report=document.getElementById("report");
    frame.addEventListener("load",function(){
        var w=frame.contentWindow,d=w.document,receiver=null,events=[];
        var ring={enabled:true,count:6,rx:4,rz:4,height:3,offset:0,mode:"sweep",pan:0,tilt:-45,speed:12,spread:180,tiltSpread:0,power:3,diameter:3,cookie:"",spin:0,color:"#77edd2"};
        var state={definition:{v:1,name:"My portable rig",music:false,rings:[ring,Object.assign({},ring,{height:5,color:"#f58bc3",mode:"orbit"})],controls:[Array(8).fill(null),Array(8).fill(null)]},
            anchor:{position:{x:100,y:20,z:300},rotation:{x:0,y:0,z:0,w:1}},selected:null,rigs:[],presets:Array(10).fill(null),busy:false,preview:false,bound:false,
            blackout:false,paused:false,target:"both",devices:["Launchkey Mini","MIDIIN2 (Launchkey Mini)"],device:0,inputAge:-1,musicAge:-1,live:null,
            notice:"Preview a layout before placing domain lights.",midiAvailable:true};
        function render(){if(receiver)receiver(JSON.stringify({type:"portable.desk",action:"state",state:state}));}
        w.EventBridge={scriptEventReceived:{connect:function(f){receiver=f;}},emitWebEvent:function(raw){
            var p=JSON.parse(raw);events.push(p);
            if(p.action==="layout")state.definition=p.definition;
            if(p.action==="palette")state.definition.palette=p.palette;
            if(p.action==="preview")state.preview=true;
            if(p.action==="target")state.target=p.target;
            if(p.action==="control"){(state.target==="both"?[0,1]:[state.target==="ring1"?0:1]).forEach(function(i){state.definition.controls[i][p.index]=p.value;});}
            if(p.action==="save")state.presets[p.slot]={name:state.definition.name};
            if(p.action==="delete")state.presets[p.slot]=null;
            if(p.action==="fixture-select")state.fixtureIndex=p.index;
            if(p.action==="export")receiver(JSON.stringify({type:"portable.desk",action:"export",text:JSON.stringify({kind:"darkride-portable-rig-v1",v:1,definition:state.definition,anchor:state.anchor})}));
            render();
        }};
        function check(ok,label){if(!ok)throw Error(label);}
        function change(id,value){var e=d.getElementById(id);e.value=value;e.dispatchEvent(new w.Event("change",{bubbles:true}));}
        function click(id){d.getElementById(id).click();}
        function tab(name){d.querySelector('[data-tab="'+name+'"]').click();}
        setTimeout(function(){try{
            check(receiver,"Web bridge not connected");check(d.querySelectorAll('.control').length===8,"eight controls");check(d.querySelectorAll('.preset').length===10,"ten slots");
            check(!d.getElementById('build').disabled,"connected buttons enabled");
            change('r0-rz',6);check(events[events.length-1].definition.rings[0].rz===6,"ellipse edit reaches host");
            change('r0-cookie-preset','cookie_dots_scatter.png');check(state.definition.rings[0].cookie.indexOf('cookie_dots_scatter.png')>0,'cookie preset');
            change('r0-spin',25);check(state.definition.rings[0].spin===25,'cookie rotation');
            click('preview');check(state.preview,"preview action");
            tab('live');change('target','ring2');var slider=d.getElementById('slider-3');slider.value=.8;slider.dispatchEvent(new w.Event('input',{bubbles:true}));
            check(state.definition.controls[1][3]===.8&&state.definition.controls[0][3]===null,"ring routing");
            click('auto-3');check(state.definition.controls[1][3]===null,"per-control Auto");
            tab('palette');check(d.querySelectorAll('.palette-swatch').length===8,'eight palette swatches');change('palette-preset','disco');check(state.definition.palette.slots.filter(function(s){return s.enabled;}).length===7,'disco preset');
            change('palette-distribution','alternate');check(state.definition.palette.distribution==='alternate','distribution message');
            var cycling=d.getElementById('palette-cycle');cycling.checked=true;cycling.dispatchEvent(new w.Event('change',{bubbles:true}));check(state.definition.palette.cycle,'palette cycle');
            d.querySelectorAll('.palette-swatch').forEach(function(c){check(c.scrollWidth<=c.clientWidth+1,'palette swatch clipping');});
            tab('saved');d.querySelector('[data-action="save"][data-slot="0"]').click();check(!d.getElementById('modal').hidden,"save confirmation shown");
            click('confirm');check(state.presets[0]&&d.getElementById('slot-name-0').textContent==='My portable rig',"save rendered");
            click('export');check(JSON.parse(d.getElementById('transfer').value).kind==='darkride-portable-rig-v1',"export text populated");
            tab('midi');check(d.getElementById('device').options.length===3,"device choices");
            // No page-level horizontal overflow at the narrow viewport either.
            check(d.documentElement.scrollWidth<=w.innerWidth+1,"horizontal page overflow");
            tab('live');d.querySelectorAll('.control').forEach(function(c){check(c.scrollWidth<=c.clientWidth+1,"control clipping");});
            state.kind='hall';state.automatic=true;state.selected={id:'hall',rig:'hall'};state.fixtures=Array.from({length:39},function(_,i){return {id:'fixture-'+i,name:'Hall fixture '+i,cookie:'',properties:{localPosition:{x:i/10,y:3,z:0},intensity:4.2,cutoff:12,falloffRadius:2,color:{red:255,green:0,blue:0}}};});render();tab('layout');
            check(d.getElementById('summary').textContent==='39 LIGHTS','hall fixture count');check(!d.getElementById('fixture-editor').hidden,'fixture editor missing');
            check(d.getElementById('r0-count').disabled,'hall geometry must be protected');
            change('fixture-select',5);check(d.getElementById('fixture-name').value==='Hall fixture 5','fixture selection by name');
            change('fixture-intensity',7);click('fixture-save');check(events[events.length-1].action==='fixture-save'&&events[events.length-1].fixture.intensity===7,'fixture save fields');
            tab('palette');w.scrollTo(0,0);report.textContent='PASS: UI EventBridge; two-ring edits; eight controls; ring routing; Auto; ten slots; confirmation; export; MIDI; palette; 39 named hall fixtures; fixture save; responsive layout.';
            document.documentElement.dataset.result='pass';
        }catch(e){report.textContent='FAIL: '+e.message;document.documentElement.dataset.result='fail';}},1500);
    });
}());
