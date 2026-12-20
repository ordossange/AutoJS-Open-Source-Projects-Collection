(function () {
    "use strict";
    var bridge=null,state=null,ready=false,confirmAction=null,previousFocus=null;
    var names=["Brightness","Beam size","Palette position","Tilt","Speed","Pan offset","Tilt swing","Pan spread"];
    var accents=["#77edd2","#9dbbff","#f58bc3","#b8a0ff","#ffc878","#f5a5a1","#80d6f0","#b6de8a"];
    var endpoints=[["OFF","32×"],["0.5 m","16 m"],["FIRST","WRAP"],["DOWN","UP"],["STOP","FAST"],["−180°","+180°"],["FIXED","60°"],["FIXED","180°"]];
    var fields=[
        ["count","Lights",1,16,1],["rx","Width radius (m)",.5,30,.1],["rz","Depth radius (m)",.5,30,.1],
        ["height","Height offset (m)",-10,30,.1],["offset","Ring stagger (°)",0,360,1],["pan","Pan offset (°)",-180,180,1],
        ["tilt","Base tilt (°)",-90,90,1],["speed","Speed (°/s)",-60,60,1],["spread","Sweep half-span (°)",0,180,1],
        ["spin","Cookie rotation (°/s)",-180,180,1],["tiltSpread","Tilt swing (°)",0,60,1],["power","Base intensity",0,16,.1],["diameter","Beam at 6 m (m)",.5,16,.1]
    ];
    function $(id){return document.getElementById(id);}
    function send(action,extra){if(!bridge)return;var p={type:"portable.desk",action:action};Object.keys(extra||{}).forEach(function(k){p[k]=extra[k];});bridge.emitWebEvent(JSON.stringify(p));}
    function tab(name){document.querySelectorAll(".tab").forEach(function(b){b.classList.toggle("active",b.dataset.tab===name);});document.querySelectorAll(".page").forEach(function(p){p.classList.toggle("active",p.id===name);});}
    function setValue(id,value){if(document.activeElement!==$(id))$(id).value=value;}
    for(var pi=0;pi<8;pi++){
        var swatch=document.createElement("div");swatch.className="palette-swatch";swatch.id="palette-slot-"+pi;
        swatch.innerHTML='<label for="palette-on-'+pi+'"><input id="palette-on-'+pi+'" type="checkbox" disabled> Colour '+(pi+1)+'</label><input id="palette-color-'+pi+'" type="color" aria-label="Palette colour '+(pi+1)+'" disabled>';
        $("palette-swatches").appendChild(swatch);
    }
    function paletteChange(){
        if(!state||!$("palette-period").checkValidity()||!$("palette-fade").checkValidity())return;
        var p={enabled:$("palette-enabled").checked,distribution:$("palette-distribution").value,cycle:$("palette-cycle").checked,
            period:Number($("palette-period").value),fade:Number($("palette-fade").value),slots:[]};
        for(var i=0;i<8;i++)p.slots.push({enabled:$("palette-on-"+i).checked,color:$("palette-color-"+i).value});
        send("palette",{palette:p});
    }
    $("palette-swatches").addEventListener("change",paletteChange);
    ["palette-enabled","palette-distribution","palette-cycle","palette-period","palette-fade"].forEach(function(id){$(id).addEventListener("change",paletteChange);});
    $("palette-preset").addEventListener("change",function(){if(this.value!=="custom")send("palette",{palette:PortableRig.paletteDefault(this.value)});});
    for(var ri=0;ri<2;ri++){
        var card=document.createElement("div");card.className="card ring-card";
        var html='<div class="ring-heading"><h3>Ring 0'+(ri+1)+'</h3><label class="checkbox"><input type="checkbox" id="r'+ri+'-enabled" disabled> Enabled</label></div><div class="fields">';
        fields.forEach(function(f){html+='<label>'+f[1]+'<input type="number" id="r'+ri+'-'+f[0]+'" min="'+f[2]+'" max="'+f[3]+'" step="'+f[4]+'" disabled></label>';});
        html+='<label class="span2">Cookie / gobo<select id="r'+ri+'-cookie-preset"><option value="">None</option><option value="cookie_barndoor_rect.png">Barn doors</option><option value="cookie_breakup_smoke.png">Smoke breakup</option><option value="cookie_dots_scatter.png">Scattered dots</option><option value="cookie_flashlight_real.png">Flashlight</option><option value="cookie_kaleidoscope.png">Kaleidoscope</option><option value="cookie_lines_slits.png">Lines and slits</option><option value="cookie_spotlight_real.png">Spotlight</option><option value="cookie_starburst_rays.png">Starburst</option><option value="custom">Custom URL</option></select></label><label class="span2">Custom cookie URL (https or atp)<input type="text" id="r'+ri+'-cookie" maxlength="240" placeholder="https://… or atp:…"></label>';
        html+='<label class="span2">Movement<select id="r'+ri+'-mode" disabled><option value="original">Original · measured hall paths</option><option value="sweep">Sweep · adjustable span</option><option value="orbit">Orbit · continuous 360°</option><option value="static">Static aim</option></select></label><label>Colour<input type="color" id="r'+ri+'-color" disabled></label></div>';
        card.innerHTML=html;$("rings").appendChild(card);
    }
    names.forEach(function(name,i){
        var card=document.createElement("div");card.className="control";card.style.setProperty("--accent",accents[i]);
        card.innerHTML='<div class="control-top"><label class="knob-label" for="slider-'+i+'"><small>0'+(i+1)+'</small>'+name+'</label><button id="auto-'+i+'" class="auto-button" disabled>Auto</button></div><div class="knob-body"><div class="ring" id="ring-'+i+'"><div class="ring-inner">'+(i+1)+'</div></div><div class="readout"><span id="value-'+i+'">Auto</span><small>SELECTED RING / BOTH</small></div></div><input id="slider-'+i+'" type="range" min="0" max="1" step="0.001" value="0.5" disabled><div class="endpoints"><span>'+endpoints[i][0]+'</span><span>'+endpoints[i][1]+'</span></div>';
        $("controls").appendChild(card);
        $("slider-"+i).addEventListener("input",function(){send("control",{index:i,value:Number(this.value)});});
        $("auto-"+i).addEventListener("click",function(){send("control",{index:i,value:null});});
    });
    for(var slot=0;slot<10;slot++){
        var card=document.createElement("div");card.className="preset empty";card.id="slot-"+slot;
        card.innerHTML='<div class="slot">SLOT '+("0"+(slot+1)).slice(-2)+'</div><strong id="slot-name-'+slot+'">Empty slot</strong><div class="swatch"></div><div class="actions"><button data-action="load" data-slot="'+slot+'" disabled>Load</button><button data-action="save" data-slot="'+slot+'" disabled>Save</button><button data-action="delete" data-slot="'+slot+'" aria-label="Clear slot '+(slot+1)+'" disabled>×</button></div>';
        $("presets").appendChild(card);
    }
    var cookieBase="https://raw.githubusercontent.com/judasshuffle/darkride-portable-lighting/main/Cookies%20gobos/";
    function layout(event){
        if(!state)return;var d=JSON.parse(JSON.stringify(state.definition));d.name=$("rig-name").value;d.music=$("music").checked;
        for(var i=0;i<2;i++){
            var r=d.rings[i],picker=$("r"+i+"-cookie-preset"),cookie=$("r"+i+"-cookie");
            if(event&&event.target===picker){if(picker.value!=="custom")cookie.value=picker.value?cookieBase+picker.value:"";}
            r.cookie=cookie.value.trim();r.enabled=$("r"+i+"-enabled").checked;r.mode=$("r"+i+"-mode").value;r.color=$("r"+i+"-color").value;
            for(var j=0;j<fields.length;j++){var f=fields[j],input=$("r"+i+"-"+f[0]);if(!input.checkValidity()||input.value==="")return;r[f[0]]=Number(input.value);}
        }send("layout",{definition:d});
    }
    $("rings").addEventListener("change",layout);$("rig-name").addEventListener("change",layout);$("music").addEventListener("change",layout);
    function readout(i,v){
        if(v===null)return "Auto";
        if(i===0)return (32*v*v).toFixed(2)+"×";
        if(i===1)return (.5+15.5*v).toFixed(1)+" m";
        if(i===2){var p=state&&state.definition.palette,n=p&&p.enabled?p.slots.filter(function(s){return s.enabled;}).length:0;return n?"Shift +"+(Math.floor(v*n)%n):Math.round(v*360)+"° hue";}
        if(i===3)return Math.round(-90+180*v)+"°";
        if(i===4)return (120*v*v).toFixed(1)+"°/s";
        if(i===5)return Math.round(-180+360*v)+"°";
        return Math.round(v*(i===6?60:180))+"°";
    }
    function render(s){
        state=s;ready=true;var disabled=s.busy;
        $("status").textContent=s.busy?"SAVING":s.healthy?"RIG RUNNING":s.bound?"SAVED RIG":s.preview?"PREVIEW":"LAYOUT";
        $("led").classList.toggle("on",s.healthy);$("summary").textContent=(s.fixtures&&s.fixtures.length||s.definition.rings.reduce(function(n,r){return n+(r.enabled?r.count:0);},0))+" LIGHTS";
        $("notice").textContent=s.notice;
        document.querySelectorAll("button,input,select").forEach(function(e){if(!e.closest("#modal")&&!e.classList.contains("tab")&&e.id!=="original")e.disabled=disabled;});
        $("move").disabled=disabled||!s.selected;$("remove").disabled=disabled||!s.selected;$("capture").disabled=disabled||!!s.selected;$("cancel-preview").disabled=disabled||!s.preview;
        var options=JSON.stringify([s.rigs,s.selected&&s.selected.id]);
        if($("rig-select").dataset.options!==options){
            $("rig-select").textContent="";var initial=document.createElement("option");initial.value="";initial.textContent="Choose a built rig…";$("rig-select").appendChild(initial);
            s.rigs.forEach(function(r){var o=document.createElement("option");o.value=r.id;o.textContent=r.name;$("rig-select").appendChild(o);});
            $("rig-select").value=s.selected?s.selected.id:"";$("rig-select").dataset.options=options;
        }
        setValue("rig-name",s.definition.name);$("music").checked=s.definition.music;
        var palette=s.definition.palette||PortableRig.paletteDefault("disco");
        if(!s.definition.palette)palette.enabled=false;
        $("palette-enabled").checked=palette.enabled;$("palette-cycle").checked=palette.cycle;
        setValue("palette-distribution",palette.distribution);setValue("palette-period",palette.period);setValue("palette-fade",palette.fade);
        var preset="custom";["disco","neon","theatre"].forEach(function(name){if(JSON.stringify(PortableRig.paletteDefault(name).slots)===JSON.stringify(palette.slots))preset=name;});setValue("palette-preset",preset);
        palette.slots.forEach(function(slot,i){$("palette-on-"+i).checked=slot.enabled;setValue("palette-color-"+i,slot.color);$("palette-slot-"+i).classList.toggle("off",!slot.enabled);});
        $("anchor").textContent=s.anchor?"Captured origin: "+[s.anchor.position.x,s.anchor.position.y,s.anchor.position.z].map(function(n){return n.toFixed(2);}).join(", ")+" · lights stay put when you move.":"Capture your avatar starting position.";
        for(var i=0;i<2;i++){
            var r=s.definition.rings[i];$("r"+i+"-enabled").checked=r.enabled;
            fields.forEach(function(f){setValue("r"+i+"-"+f[0],r[f[0]]);});setValue("r"+i+"-mode",r.mode);setValue("r"+i+"-color",r.color);setValue("r"+i+"-cookie",r.cookie);
            var filename=r.cookie.indexOf(cookieBase)===0?r.cookie.slice(cookieBase.length):"",select=$("r"+i+"-cookie-preset");
            setValue(select.id,!r.cookie?"":filename&&Array.prototype.some.call(select.options,function(o){return o.value===filename;})?filename:"custom");
        }
        setValue("target",s.target);
        var index=s.target==="ring2"?1:0;
        for(var k=0;k<8;k++){
            var v=s.definition.controls[index][k],mixed=s.target==="both"&&s.definition.controls[0][k]!==s.definition.controls[1][k];
            $("value-"+k).textContent=mixed?"Mixed":readout(k,v);setValue("slider-"+k,v===null ? .5 : v);$("ring-"+k).style.setProperty("--turn",(v===null?30:270*v)+"deg");
            $("ring-"+k).style.opacity=v===null?".35":"1";
            $("auto-"+k).disabled=disabled;$("slider-"+k).disabled=disabled;
        }
        $("blackout").disabled=disabled||!s.bound;$("pause").disabled=disabled||!s.bound;
        $("blackout").textContent=s.blackout?"Restore light":"Blackout";$("pause").textContent=s.paused?"Resume motion":"Pause motion";
        $("connection").textContent=!s.selected?"NO RIG SELECTED":s.automatic?s.healthy?"AUTOMATIC · "+s.live.lights+" LOCAL LIGHTS":"SAVED IN DOMAIN · RUNTIME ON ARRIVAL":!s.bound?"UPDATE LEGACY RIG":"CONNECTED";
        var fixtures=s.fixtures||[];$("fixture-editor").hidden=!fixtures.length;
        var fixtureKey=JSON.stringify(fixtures.map(function(f){return [f.id,f.name];}));
        if($("fixture-select").dataset.options!==fixtureKey){$("fixture-select").textContent='';fixtures.forEach(function(f,i){var o=document.createElement('option');o.value=i;o.textContent=f.name;$("fixture-select").appendChild(o);});$("fixture-select").dataset.options=fixtureKey;}
        if(fixtures.length){
            setValue('fixture-select',s.fixtureIndex||0);var fixture=fixtures[s.fixtureIndex||0],p=fixture.properties,c=p.color;
            setValue('fixture-name',fixture.name);['x','y','z'].forEach(function(k){setValue('fixture-'+k,p.localPosition[k]);});
            setValue('fixture-intensity',p.intensity);setValue('fixture-cutoff',p.cutoff);setValue('fixture-falloff',p.falloffRadius);
            setValue('fixture-color','#'+['red','green','blue'].map(function(k){return ('0'+Math.round(c[k]).toString(16)).slice(-2);}).join(''));setValue('fixture-cookie',fixture.cookie||'');
        }
        var hall=s.kind==='hall';
        document.querySelectorAll('.ring-heading h3').forEach(function(h,i){h.textContent=hall?(i?'Wall sweeps':'Floor movers'):'Ring 0'+(i+1);});
        for(var ri=0;ri<2;ri++)['count','rx','rz','height','offset'].forEach(function(k){$('r'+ri+'-'+k).disabled=disabled||hall;});
        $('move').disabled=disabled||!s.selected||hall;$('remove').disabled=disabled||!s.selected||hall;$('preview').disabled=disabled||hall;
        s.presets.forEach(function(p,i){$("slot-"+i).classList.toggle("empty",!p);$("slot-name-"+i).textContent=p?p.name:"Empty slot";
            $("slot-"+i).querySelectorAll("button").forEach(function(b){b.disabled=disabled||(b.dataset.action!=="save"&&!p);});});
        var inputOptions=JSON.stringify([s.devices,s.device]);
        if($("device").dataset.options!==inputOptions){$("device").textContent="";var off=document.createElement("option");off.value=-1;off.textContent="On-screen only / MIDI off";$("device").appendChild(off);
            s.devices.forEach(function(name,i){var o=document.createElement("option");o.value=i;o.textContent=name+" · input "+(i+1);$("device").appendChild(o);});$("device").value=s.device;$("device").dataset.options=inputOptions;}
        $("device").disabled=disabled||!s.midiAvailable;
        $("input-health").textContent=s.inputAge<0?"No hardware messages yet":s.inputAge===0?"● Receiving MIDI":s.inputAge+"s since last hardware input";
        $("music-health").textContent=s.musicAge<0?"No selected Shufflizer feed received.":s.musicAge<3?"● Receiving music features":s.musicAge+"s since last music data; standalone fallback.";
    }
    function close(){confirmAction=null;$("modal").hidden=true;if(previousFocus)previousFocus.focus();}
    function confirm(title,copy,action){previousFocus=document.activeElement;confirmAction=action;$("dialog-title").textContent=title;$("dialog-copy").textContent=copy;$("modal").hidden=false;$("dismiss").focus();}
    $("dismiss").addEventListener("click",close);$("confirm-form").addEventListener("submit",function(e){e.preventDefault();var action=confirmAction;close();if(action)action();});
    document.addEventListener("keydown",function(e){if($("modal").hidden)return;if(e.key==="Escape"){e.preventDefault();close();}if(e.key==="Tab"){e.preventDefault();(document.activeElement===$("dismiss")?$("confirm"):$("dismiss")).focus();}});
    document.querySelectorAll(".tab").forEach(function(b){b.addEventListener("click",function(){tab(b.dataset.tab);});});
    ["new","preview","build","refresh","auto","blackout","pause","scan","export"].forEach(function(id){$(id).addEventListener("click",function(){send(id);});});
    $("capture").addEventListener("click",function(){send("here");});$("cancel-preview").addEventListener("click",function(){send("cancel");});
    $("rig-select").addEventListener("change",function(){if(this.value)send("select",{id:this.value});});
    $('fixture-select').addEventListener('change',function(){send('fixture-select',{index:Number(this.value)});});
    $('fixture-save').addEventListener('click',function(){send('fixture-save',{fixture:{name:$('fixture-name').value,position:{x:Number($('fixture-x').value),y:Number($('fixture-y').value),z:Number($('fixture-z').value)},intensity:Number($('fixture-intensity').value),cutoff:Number($('fixture-cutoff').value),falloffRadius:Number($('fixture-falloff').value),color:$('fixture-color').value,cookie:$('fixture-cookie').value.trim()}});});
    $("target").addEventListener("change",function(){send("target",{target:this.value});});$("device").addEventListener("change",function(){send("device",{index:Number(this.value)});});
    $("remove").addEventListener("click",function(){confirm("Remove this rig?","Only this selected rig's tagged lights and controller will be removed. Saved presets and the dance hall rig stay untouched.",function(){send("remove",{confirm:true});});});
    $("move").addEventListener("click",function(){confirm("Move the complete rig?","Move the selected rig to your current avatar position and facing, using the draft layout. This updates the world for everyone.",function(){send("move",{confirm:true});});});
    $("import").addEventListener("click",function(){send("import",{text:$("transfer").value,original:$("original").checked});});
    $("presets").addEventListener("click",function(e){var b=e.target.closest("button[data-action]");if(!b||b.disabled||!state)return;var slot=Number(b.dataset.slot),action=b.dataset.action;
        if(action==="load")send(action,{slot:slot,original:$("original").checked});
        else confirm(action==="save"?"Save rig to slot "+(slot+1)+"?":"Clear slot "+(slot+1)+"?",action==="save"?"Save both ring layouts, the captured origin and current controls. Existing contents of this slot will be replaced.":"Clear the saved preset only. Built rigs stay in the world.",function(){send(action,{slot:slot,confirm:true});});
    });
    function connect(b){if(bridge)return;bridge=b;bridge.scriptEventReceived.connect(function(raw){try{var p=JSON.parse(raw);if(p.type!=="portable.desk")return;if(p.action==="state")render(p.state);else if(p.action==="export"){$("transfer").value=p.text;tab("saved");$("transfer").focus();$("transfer").select();}}catch(e){console.error(e);}});send("ready");}
    var trying=false,tries=0,retry=setInterval(function(){tries++;if(window.EventBridge&&window.EventBridge.emitWebEvent)connect(window.EventBridge);
        else if(!trying&&typeof QWebChannel!=="undefined"&&window.qt&&qt.webChannelTransport){trying=true;new QWebChannel(qt.webChannelTransport,function(c){connect(c.objects.eventBridge);});}
        if(bridge)clearInterval(retry);else if(tries===30)$("notice").textContent="Load Portable-Lights.js in DarkRide to connect this desk.";
    },100);
}());
