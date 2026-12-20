// ONE entry point, local or Git-hosted. Relative siblings are deliberately used.
// Persistent named rigs; visitor-local audio; one desk for rings and the hall.
(function () {
    "use strict";
    Script.include(Script.resolvePath("Portable-Core.js"));
    Script.include(Script.resolvePath("Portable-Controller.js"));
    Script.include(Script.resolvePath("Auto-Package.js"));
    Script.include(Script.resolvePath("Portable-Auto.js"));
    var P=PortableRig,KEY="darkride/portable-lighting/v1",LOCAL="darkride.portable-rig.local.v1";
    var publisher=String(MyAvatar.sessionUUID),token=Date.now().toString(36)+"-"+Math.random().toString(36).slice(2,10);
    var definition=P.defaults(),anchor=null,selected=null,rigs=[],presets=[],devices=[],deviceName="",deviceOccurrence=0,device=-1;
    var markers=[],previewing=false,previewDirty=false,markerBorn=0,previewRefresh=0,busy=false,ended=false,pendingRollback=null;
    var timer=null,panel=null,tablet=null,button=null,tabletMode=false,panelOpen=false,panelUrl="",notice="Choose your layout, then Preview or Build.",activationTimers=[];
    var currentManifest=null,manifestLoading=false,fixtureIndex=0,lastRefresh=0,saveDue=0,lastSaved="",domainSignal=null;
    var sequence=0,lastSend=0,lastUI=0,dirty=true,blackout=false,paused=false,target="both",pickup=[P.empty(),P.empty()],physical=P.empty();
    var lastInput=0,held=[],lastMusic=0,music=null,midiAvailable=typeof PortableEntityDesk==='undefined'&&typeof Midi!=="undefined"&&Midi.midiMessage&&Midi.listMidiDevices;
    function zero(){return {x:0,y:0,z:0};}
    function identity(){return {x:0,y:0,z:0,w:1};}
    function valid(id){return id&&String(id)!=="{00000000-0000-0000-0000-000000000000}";}
    function meta(p){try{return JSON.parse(p.userData||"{}");}catch(e){return {};}}
    function ours(p,rig,role){var m=meta(p);return m.tag===P.TAG&&(!rig||m.rig===rig)&&(!role||m.role===role);}
    function props(id){var p=Entities.getEntityProperties(id);p.id=id;return p;}
    function status(s){notice=s;print("PRIG "+s);publish();}
    function error(e){status("ERROR: "+String(e.message||e));}
    function here(){
        var yaw=Quat.safeEulerAngles(MyAvatar.orientation).y;
        return {position:P.copy(MyAvatar.position),rotation:Quat.fromPitchYawRollDegrees(0,yaw,0)};
    }
    function validAnchor(a){return a&&a.position&&a.rotation&&["x","y","z"].every(function(k){return P.number(a.position[k],-1e7,1e7);})&&
        ["x","y","z","w"].every(function(k){return P.number(a.rotation[k],-1,1);})&&Math.abs(Math.sqrt(a.rotation.x*a.rotation.x+a.rotation.y*a.rotation.y+a.rotation.z*a.rotation.z+a.rotation.w*a.rotation.w)-1)<0.01;}
    function persist(){Settings.setValue(KEY,JSON.stringify({v:1,presets:presets,deviceName:deviceName,deviceOccurrence:deviceOccurrence,last:selected?selected.id:null}));}
    function load(){
        var saved;try{saved=JSON.parse(Settings.getValue(KEY,"{}"));}catch(e){saved={};}
        for(var i=0;i<10;i++){
            var p=saved.presets&&saved.presets[i];
            try{presets.push(p&&validAnchor(p.anchor)?{definition:P.validate(p.definition),anchor:p.anchor}:null);}catch(e){presets.push(null);}
        }
        deviceName=typeof saved.deviceName==="string"?saved.deviceName:"Launchkey Mini";
        deviceOccurrence=P.number(saved.deviceOccurrence,0,100)?saved.deviceOccurrence:0;
        if(typeof saved.last==="string"){
            var old=props(saved.last);if(ours(old,null,"root"))rigs.push({id:old.id,name:old.name});selected={id:old.id,rig:meta(old).rig};
        }
    }
    function scan(){
        devices=midiAvailable?Midi.listMidiDevices(false):[];device=-1;var n=0;
        devices.forEach(function(name,i){if(name===deviceName){if(n===deviceOccurrence)device=i;n++;}});
    }
    function refresh(){
        var known={};rigs.forEach(function(r){known[r.id]=true;});
        (Entities.findEntities(MyAvatar.position,150)||[]).forEach(function(id){var p=props(id);if(ours(p,null,"root")){known[id]=true;}});
        rigs=Object.keys(known).map(function(id){var p=props(id);return ours(p,null,"root")?{id:id,name:p.name}:null;}).filter(Boolean);
        publish();
    }
    function removePreview(){markers.forEach(function(id){var p=props(id),m=meta(p);if(m.tag===P.TAG&&m.role==="preview"&&m.instance===token)Entities.deleteEntity(id);});markers=[];previewing=false;previewDirty=false;}
    function marker(p){
        p.collisionless=true;p.dynamic=false;p.ignorePickIntersection=true;p.canCastShadow=false;p.lifetime=15;
        p.userData=JSON.stringify({tag:P.TAG,role:"preview",instance:token});
        var id=Entities.addEntity(p,"local");if(!valid(id))throw Error("Could not create local preview.");markers.push(id);return id;
    }
    function preview(){
        removePreview();if(!anchor)anchor=here();markerBorn=Date.now();
        try{
            var parent=marker({type:"Box",name:"Portable rig · preview anchor",visible:false,position:anchor.position,rotation:anchor.rotation,dimensions:{x:.01,y:.01,z:.01}});
            definition.rings.forEach(function(r,ri){
                var color=P.color(r.color,0);
                P.positions(r).forEach(function(p,i){
                    var color=P.color(P.paletteColor(definition,ri,i,0),0);
                    var name="Preview Ring "+(ri+1)+" Light "+("0"+(i+1)).slice(-2);
                    marker({type:"Shape",shape:"Sphere",name:name,parentID:parent,localPosition:p,dimensions:{x:.12,y:.12,z:.12},color:color,alpha:.8});
                    var pan=Math.atan2(-p.x,-p.z)*180/Math.PI+r.pan,dir=P.direction(pan,r.tilt);
                    marker({type:"Shape",shape:"Cone",name:name+" Aim",parentID:parent,localPosition:{x:p.x+dir.x*.24,y:p.y+dir.y*.24,z:p.z+dir.z*.24},
                        localRotation:Quat.rotationBetween({x:0,y:1,z:0},dir),dimensions:{x:.08,y:.22,z:.08},color:color,alpha:.7});
                    marker({type:"Text",name:name+" Number",parentID:parent,localPosition:{x:p.x,y:p.y+.22,z:p.z},text:(ri+1)+"."+(i+1),
                        dimensions:{x:.65,y:.18,z:.01},lineHeight:.13,textColor:color,backgroundAlpha:0,billboardMode:"full",unlit:true});
                });
                if(r.enabled){var points=[],widths=[],normals=[];for(var i=0;i<=96;i++){var a=i*Math.PI*2/96;points.push({x:r.rx*Math.cos(a),y:r.height,z:r.rz*Math.sin(a)});widths.push(.018);normals.push({x:0,y:1,z:0});}
                    marker({type:"PolyLine",name:"Preview Ring "+(ri+1)+" Outline",parentID:parent,localPosition:zero(),linePoints:points,strokeWidths:widths,normals:normals,color:color,isUVModeStretch:true});}
            });previewing=true;previewDirty=false;status("Preview only: "+P.total(definition)+" lights. No domain lights placed yet.");
        }catch(e){removePreview();throw e;}
    }
    function descendants(root){var result=[],seen={};function visit(id){if(seen[id])return;seen[id]=true;(Entities.getChildrenIDs(id)||[]).forEach(function(child){var p=props(child);if((p.localEntity===true||p.entityHostType==='local')&&meta(p).autoRig===String(root))return;result.push(p);visit(child);});}visit(root);return result;}
    function binding(){
        if(!selected)return null;var p=props(selected.id),m=meta(p);
        return ours(p,selected.rig,"root")&&(m.auto||m.publisher===publisher)?{id:p.id,rig:m.rig}:null;
    }
    function send(){
        var b=binding();if(!b)return;
        var m=meta(props(b.id));
        if(!m.auto)return;
        var state={blackout:blackout,paused:paused};
        var p=held.length?held[held.length-1]:null;
        if(p)state.pad={level:p.level,hue:p.hue,at:p.at};
        // Save only live controls/palette here. Geometry is an explicit Build;
        // don't silently commit an unbuilt ring layout while moving a slider.
        var saved=P.unpack(m.definition);saved.controls=P.copy(definition.controls);saved.palette=P.copy(definition.palette);
        var key=JSON.stringify([saved,state]);
        if(key!==lastSaved){
            try{PortableAuto.save(b.id,saved,state);lastSaved=key;}
            catch(e){error(e);}
        }
        dirty=false;lastSend=Date.now();
    }
    function build(){
        if(busy)throw Error("An installation is already in progress.");
        var d=P.validate(definition);if(P.total(d)===0)throw Error("Enable at least one group.");
        if(!anchor)anchor=here();
        busy=true;status("Uploading persistent rig settings and automatic runtime…");
        try{PortableAuto.install({root:selected&&selected.id,definition:d,anchor:anchor,
            manifest:currentManifest&&currentManifest.kind==='hall'?currentManifest:null,
            screen:currentManifest?currentManifest.screen:Settings.getValue('darkride/shufflizer/musicPublisherEntity','')},function(e,result){
                busy=false;if(ended)return;
                if(e){error(e);return;}
                selected={id:result.id,rig:result.rig};currentManifest=result.manifest;definition=d;lastSaved='';
                removePreview();refresh();persist();dirty=true;
                status("Installed "+result.manifest.fixtures.length+" automatic lights. Settings are stored in the domain; no login binding required.");
            });
        }catch(e){busy=false;throw e;}
    }
    function choose(id){
        var p=props(id),m=meta(p);if(!ours(p,null,"root"))throw Error("That is not a portable lighting rig.");
        removePreview();definition=P.unpack(m.definition);selected={id:String(id),rig:m.rig};anchor={position:p.position,rotation:p.rotation};
        blackout=!!(m.live&&m.live.blackout);paused=!!(m.live&&m.live.paused);
        pickup=definition.controls.map(function(a){return a.map(function(v){return v!==null;});});persist();
        currentManifest=null;lastSaved='';fixtureIndex=0;
        if(m.auto){
            manifestLoading=true;var expected=String(id);
            PortableAuto.download(m.auto.manifest,function(e,value){
                if(ended||!selected||selected.id!==expected)return;manifestLoading=false;
                if(e){error(e);return;}currentManifest=value;publish();
            });
        }
        blackout=!!(m.state&&m.state.blackout);paused=!!(m.state&&m.state.paused);
        status(m.auto?"Connected to saved rig. Live controls persist automatically; Build stores layout changes.":"Legacy rig selected. Update installs automatic arrival.");
    }
    function removeRig(){
        if(!selected)throw Error("Select a built rig first.");var root=props(selected.id),rig=selected.rig;
        if(!ours(root,rig,"root")||root.locked)throw Error("Selected root is missing or locked.");
        if(meta(root).auto&&meta(root).auto.kind==='hall')throw Error("Use Undo installation to restore the hall; its established fixtures are preserved.");
        var all=descendants(root.id);
        all.forEach(function(p){if(!ours(p,rig,"light")||p.type!=="Light"||p.locked)throw Error("Refusing cleanup: rig contains locked or unmanaged descendants.");});
        Entities.editEntity(root.id,{script:"",serverScripts:""});
        all.reverse().forEach(function(p){if(ours(props(p.id),rig,"light"))Entities.deleteEntity(p.id);});
        Entities.deleteEntity(root.id);selected=null;removePreview();refresh();persist();status("Removed this rig's "+all.length+" lights and controller. Saved presets kept.");
    }
    function targets(){return target==="both"?[0,1]:[target==="ring1"?0:1];}
    function setControl(index,value,hardware){
        targets().forEach(function(ri){
            var prior=physical[index];
            if(hardware&&pickup[ri][index]&&definition.controls[ri][index]!==null){
                var goal=definition.controls[ri][index];
                if(Math.abs(value-goal)>0.035&&(prior===null||(prior-goal)*(value-goal)>0))return;
            }
            definition.controls[ri][index]=value;pickup[ri][index]=!hardware&&value!==null;
        });physical[index]=value;dirty=true;
    }
    function receive(e){
        if(ended||!e||device<0||e.device!==device||!P.number(e.note,0,127)||e.note%1||!P.number(e.velocity,0,127)||e.velocity%1)return;
        lastInput=Date.now();
        if(e.type===11&&e.channel===1&&e.note>=21&&e.note<=28)setControl(e.note-21,e.velocity/127,true);
        if(e.channel===10&&(e.type===8||e.type===9)){
            held=held.filter(function(p){return p.note!==e.note;});
            if(e.type===9&&e.velocity>0)held.push({note:e.note,level:e.velocity/127,hue:(e.note*.61803398875)%1,at:Date.now()});dirty=true;
        }
    }
    function shared(c,raw,sender,localOnly){
        if(String(sender)!==publisher||!localOnly||typeof raw!=="string")return;
        if(c===LOCAL&&raw.length<200){var p;try{p=JSON.parse(raw);}catch(e){return;}if(p.action==="replace"&&p.token!==token){cleanup();if(typeof PortableEntityDesk==='undefined'&&typeof PortableManagedDesk==='undefined')Script.stop();}return;}
        if(c!=="darkride.shufflizer.music.v1"||raw.length>3000)return;
        var p;try{p=JSON.parse(raw);}catch(e){return;}
        var source=currentManifest?currentManifest.screen:Settings.getValue("darkride/shufflizer/musicPublisherEntity","");
        if(!source||!p||p.type!=="shufflizer.music"||p.sourceEntity!==String(source)||p.state!=="playing"||!p.f||p.f.silent||
            !P.number(p.f.energy,0,1)||!P.number(p.f.bass,0,1)||!P.number(p.f.brightness,0,1))return;
        music={energy:p.f.energy,bass:p.f.bass,hue:p.f.brightness};lastMusic=Date.now();dirty=true;
    }
    function snapshot(){
        var b=binding(),data=selected?meta(props(selected.id)):{},live=data.live||null;
        var heartbeatAge=typeof data.heartbeat==="number"?Date.now()-data.heartbeat:-1;
        var autoStatus=null;try{autoStatus=selected?JSON.parse(Settings.getValue('darkride/portable-auto/status/'+selected.id,'null')):null;}catch(e){}
        if(data.auto){heartbeatAge=autoStatus?Date.now()-autoStatus.at:-1;live=autoStatus;}
        return {automatic:!!data.auto,kind:currentManifest?currentManifest.kind:"rings",fixtures:currentManifest?currentManifest.fixtures:[],fixtureIndex:fixtureIndex,editable:!Entities.canRez||Entities.canRez(),definition:definition,anchor:anchor,selected:selected,rigs:rigs,presets:presets.map(function(p){return p?{name:p.definition.name}:null;}),
            busy:busy,preview:previewing,bound:!!b,blackout:blackout,paused:paused,target:target,devices:devices,device:device,
            inputAge:lastInput?Math.floor((Date.now()-lastInput)/1000):-1,musicAge:lastMusic?Math.floor((Date.now()-lastMusic)/1000):-1,
            live:live,healthy:!!b&&heartbeatAge>=0&&heartbeatAge<15000,heartbeatAge:heartbeatAge,notice:notice,midiAvailable:!!midiAvailable};
    }
    function publish(){
        if(ended)return;var raw=JSON.stringify({type:"portable.desk",action:"state",state:snapshot()});
        if(panel)panel.emitScriptEvent(raw);else if(tabletMode)tablet.emitScriptEvent(raw);lastUI=Date.now();
    }
    function event(raw){
        if(ended||typeof raw!=="string"||raw.length>24000)return;
        var p;try{p=JSON.parse(raw);}catch(e){return;}if(!p||p.type!=="portable.desk"||typeof p.action!=="string")return;
        if(p.action==="ready"){publish();return;}if(busy){status("Please wait for the current installation.");return;}
        try{
            if(p.action==="layout"){definition=P.validate(p.definition);if(previewing)previewDirty=true;dirty=true;status("Layout ready. Preview / Build applies geometry changes.");}
            else if(p.action==="palette"){definition.palette=P.validatePalette(p.palette);if(previewing)previewDirty=true;dirty=true;status("Palette updated live. Save a preset to keep this look; Update stores the standalone rig default.");}
            else if(p.action==="here"){if(selected)throw Error("Choose New rig before capturing a different origin; use Move here for an existing rig.");anchor=here();if(previewing)previewDirty=true;status("Avatar starting position captured. This rig will not follow you.");}
            else if(p.action==="new"){removePreview();selected=null;anchor=here();blackout=false;paused=false;status("New independent rig at your current avatar position.");}
            else if(p.action==="preview")preview();
            else if(p.action==="cancel"){removePreview();status("Preview cleaned up. Built lights are unchanged.");}
            else if(p.action==="build")build();
            else if(p.action==="fixture-select"&&currentManifest&&P.number(p.index,0,currentManifest.fixtures.length-1)&&p.index%1===0){fixtureIndex=p.index;}
            else if(p.action==="fixture-save")saveFixture(p.fixture);
            else if(p.action==="go"&&selected){var dest=props(selected.id);if(dest.position)MyAvatar.goToLocation(dest.position,true,dest.rotation);}

            else if(p.action==="refresh")refresh();
            else if(p.action==="select"&&typeof p.id==="string")choose(p.id);
            else if(p.action==="move"&&p.confirm===true){if(!selected)throw Error("Select a rig first.");anchor=here();build();}
            else if(p.action==="remove"&&p.confirm===true)removeRig();
            else if(p.action==="target"&&["ring1","ring2","both"].indexOf(p.target)>=0){target=p.target;}
            else if(p.action==="control"&&P.number(p.index,0,7)&&p.index%1===0&&(p.value===null||P.number(p.value,0,1)))setControl(p.index,p.value,false);
            else if(p.action==="auto"){targets().forEach(function(i){definition.controls[i]=P.empty();pickup[i]=P.empty();});held=[];dirty=true;}
            else if(p.action==="blackout"){blackout=!blackout;dirty=true;}
            else if(p.action==="pause"){paused=!paused;dirty=true;}
            else if(p.action==="save"&&P.number(p.slot,0,9)&&p.slot%1===0&&p.confirm===true){if(!anchor)anchor=here();presets[p.slot]={definition:P.validate(definition),anchor:P.copy(anchor)};persist();status("Saved slot "+(p.slot+1)+" locally, including layout and controls.");}
            else if(p.action==="delete"&&P.number(p.slot,0,9)&&p.slot%1===0&&p.confirm===true){presets[p.slot]=null;persist();status("Preset cleared; built rigs unchanged.");}
            else if(p.action==="load"&&P.number(p.slot,0,9)&&p.slot%1===0&&presets[p.slot]){
                removePreview();selected=null;definition=P.copy(presets[p.slot].definition);anchor=p.original===true?P.copy(presets[p.slot].anchor):here();blackout=false;paused=false;preview();
            }
            else if(p.action==="export"){
                if(!anchor)anchor=here();var out=JSON.stringify({kind:P.TAG,v:1,definition:P.validate(definition),anchor:anchor},null,2);
                var reply=JSON.stringify({type:"portable.desk",action:"export",text:out});if(panel)panel.emitScriptEvent(reply);else if(tabletMode)tablet.emitScriptEvent(reply);
            }
            else if(p.action==="import"&&typeof p.text==="string"&&p.text.length<16000){
                var data=JSON.parse(p.text);if(data.kind!==P.TAG||data.v!==1||!validAnchor(data.anchor))throw Error("Not a valid portable rig export.");
                var validated=P.validate(data.definition);removePreview();selected=null;definition=validated;anchor=p.original===true?data.anchor:here();blackout=false;paused=false;preview();
            }
            else if(p.action==="device"&&P.number(p.index,-1,devices.length-1)&&p.index%1===0){
                device=p.index;deviceName=device<0?"":devices[device];deviceOccurrence=0;
                for(var i=0;i<device;i++)if(devices[i]===deviceName)deviceOccurrence++;
                held=[];physical=P.empty();lastInput=0;persist();status(device<0?"MIDI off; on-screen controls still work.":"Selected input: "+deviceName);
            }
            else if(p.action==="scan")scan();
            publish();
        }catch(e){error(e);}
    }
    function saveFixture(value){
        if(!currentManifest||!selected||busy)throw Error("Select a loaded rig first.");
        var f=currentManifest.fixtures[fixtureIndex],p=f.properties;
        if(!value||typeof value.name!=='string'||!value.name.trim()||!/^#[0-9a-f]{6}$/i.test(value.color)||
            !P.number(value.intensity,0,512)||!P.number(value.cutoff,.1,90)||!P.number(value.falloffRadius,.01,100)||
            !value.position||!['x','y','z'].every(function(k){return P.number(value.position[k],-100,100);})||
            typeof value.cookie!=='string'||value.cookie.length>240||(value.cookie&&!/^(https?:\/\/|atp:)/i.test(value.cookie)))throw Error("Invalid fixture settings.");
        f.custom=true;f.name=value.name.trim().slice(0,80);p.localPosition=P.copy(value.position);p.intensity=value.intensity;p.color=P.color(value.color,0);
        p.cutoff=value.cutoff;p.falloffRadius=value.falloffRadius;f.cookie=value.cookie;
        if(f.sweep){f.sweep.source=P.copy(p.localPosition);f.sweep.power=p.intensity;f.sweep.color=P.copy(p.color);f.sweep.angle=p.cutoff;}
        // Commit a new immutable manifest; fixture/domain IDs never change.
        busy=true;PortableAuto.upload(JSON.stringify(currentManifest),'.json',function(e,url){
            busy=false;if(ended)return;if(e){error(e);return;}
            var root=props(selected.id),m=meta(root);if(!m.auto){error('Rig changed while saving');return;}
            m.auto.manifest=url;Entities.editEntity(root.id,{type:'Box',userData:JSON.stringify(m)});
            status('Saved fixture '+f.name+' in the domain. Visitors refresh automatically.');
        });
    }
    function domainExit(){cleanup();if(typeof PortableEntityDesk==='undefined'&&typeof PortableManagedDesk==='undefined')Script.stop();}
    function visible(){panelOpen=panel?!!panel.visible:panelOpen;if(button)button.editProperties({isActive:panelOpen});}
    function screen(type,url){panelOpen=String(url||"").split(/[?#]/)[0]===panelUrl;visible();}
    function toggle(){if(panel){panel.setVisible(!panel.visible);visible();if(panelOpen)publish();}else if(tabletMode){if(panelOpen)tablet.gotoHomeScreen();else tablet.gotoWebScreen(panelUrl);}}
    function setup(){
        panelUrl=typeof PortableAssets!=="undefined"&&PortableAssets.desk?PortableAssets.desk:P.webAsset(Script.resolvePath("Portable-Desk.html"));
        if(typeof Tablet!=="undefined"){tablet=Tablet.getTablet("com.highfidelity.interface.tablet.system");button=tablet.addButton({text:"RIGS",icon:P.webAsset(Script.resolvePath("Portable-Desk.svg")),activeIcon:P.webAsset(Script.resolvePath("Portable-Desk.svg")),sortOrder:17});button.clicked.connect(toggle);}
        if(typeof OverlayWebWindow!=="undefined"){
            panel=new OverlayWebWindow({title:"DarkRide · Portable lighting",source:panelUrl.indexOf('data:')===0?'about:blank':panelUrl,width:540,height:860,visible:false});
            if(panelUrl.indexOf('data:')===0)panel.setURL(panelUrl);
            panel.webEventReceived.connect(event);if(panel.visibleChanged)panel.visibleChanged.connect(visible);toggle();
        }else if(tablet&&tablet.webEventReceived&&tablet.emitScriptEvent){tabletMode=true;tablet.webEventReceived.connect(event);tablet.screenChanged.connect(screen);tablet.gotoWebScreen(panelUrl);}
        else throw Error("This viewer has no supported lighting-desk Web bridge.");
    }
    function tick(){
        var now=Date.now();if(now-lastRefresh>=5000){lastRefresh=now;refresh();}
        if(previewDirty&&!busy){try{preview();}catch(e){error(e);}}
        if(previewing&&now-previewRefresh>=1000){previewRefresh=now;markers.forEach(function(id){Entities.editEntity(id,{lifetime:(now-markerBorn)/1000+15});});}
        var before=held.length;held=held.filter(function(p){return now-p.at<12000;});if(before!==held.length)dirty=true;
        if(now-lastSend>=200&&(dirty||now-lastSend>=1000))send();
        if(panelOpen&&now-lastUI>=500)publish();
    }
    function cleanup(){
        if(ended)return;ended=true;Script.scriptEnding.disconnect(cleanup);if(domainSignal)domainSignal.disconnect(domainExit);activationTimers.forEach(function(t){Script.clearTimeout(t);});activationTimers=[];removePreview();if(pendingRollback)pendingRollback("Tool closed before upload completed.");if(timer!==null)Script.clearInterval(timer);
        if(midiAvailable)Midi.midiMessage.disconnect(receive);Messages.messageReceived.disconnect(shared);Messages.unsubscribe(LOCAL);Messages.unsubscribe("darkride.shufflizer.music.v1");
        if(panel){panel.webEventReceived.disconnect(event);if(panel.visibleChanged)panel.visibleChanged.disconnect(visible);panel.close();}
        if(tabletMode){tablet.webEventReceived.disconnect(event);tablet.screenChanged.disconnect(screen);if(panelOpen)tablet.gotoHomeScreen();}
        if(button){button.clicked.disconnect(toggle);tablet.removeButton(button);}
        print("PRIG Tool closed; preview cleaned. Automatic rig settings remain in the domain.");
    }
    try{
        load();scan();anchor=here();refresh();if(selected)choose(selected.id);Messages.subscribe(LOCAL);Messages.subscribe("darkride.shufflizer.music.v1");Messages.messageReceived.connect(shared);
        Messages.sendLocalMessage(LOCAL,JSON.stringify({action:"replace",token:token}));
        if(typeof Window!=="undefined"&&Window.domainChanged&&typeof Window.domainChanged.connect==='function'){domainSignal=Window.domainChanged;domainSignal.connect(domainExit);}
        if(midiAvailable)Midi.midiMessage.connect(receive);Script.scriptEnding.connect(cleanup);timer=Script.setInterval(tick,100);setup();
        print("PRIG READY · automatic named-rig desk; saved controls reconnect across logins.");
    }catch(e){error(e);cleanup();if(typeof PortableEntityDesk==='undefined'&&typeof PortableManagedDesk==='undefined')Script.stop();}
    return cleanup;
}());
