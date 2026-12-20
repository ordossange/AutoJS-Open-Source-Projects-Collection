// Persistent entity client. Never edits a domain fixture or opens audio.
(function () {
    "use strict";
    var holder={};
    /*__CORE__*/
    var P=holder.PortableRig;
    /*__CONTROLLER__*/
    /*__HALL__*/
    var config=JSON.parse("__RIG_CONFIG__"),root=null,manifest=null,show=null,timer=null,ids=[],records={},stopped=true;
    var registry='',token='',lastMusic=0,music=null,session='',sequence=-1,lastReport=0,lastMeta='',definition=null,state={};
    var signals=[],loading=false,generation=0,clock=0,lastTick=0,lastLease=0;
    function meta(p){try{return JSON.parse(p&&p.userData||'{}');}catch(e){return {};}}
    function local(p){return !!p&&(p.localEntity===true||p.entityHostType==='local');}
    function log(s){print('PAUTO '+root+' '+s);}
    function distance(p){var a=MyAvatar.position;return Math.sqrt(Math.pow(p.x-a.x,2)+Math.pow(p.y-a.y,2)+Math.pow(p.z-a.z,2));}
    function clear(){
        if(show){try{show.unload();}catch(e){log('UNLOAD '+e);}show=null;}
        ids.forEach(function(id){var p=Entities.getEntityProperties(id,['localEntity','entityHostType','userData']);if(local(p)&&meta(p).autoRig===root)Entities.deleteEntity(id);});
        ids=[];records={};
        var r;try{r=JSON.parse(Settings.getValue(registry,'{}'));}catch(e){r={};}
        if(r.token===token)Settings.setValue(registry,'');
    }
    function stop(){
        if(stopped)return;stopped=true;generation++;
        if(timer!==null)Script.clearInterval(timer);timer=null;clear();
        Messages.messageReceived.disconnect(message);
        signals.forEach(function(s){s.disconnect(stop);});signals=[];
        log('CLEANUP lights=0 timers=0 subscriptions=0');
    }
    function message(c,raw,sender,localOnly){
        if(c!=='darkride.shufflizer.music.v1'||!localOnly||String(sender)!==String(MyAvatar.sessionUUID)||typeof raw!=='string'||raw.length>3000)return;
        var p;try{p=JSON.parse(raw);}catch(e){return;}
        if(!manifest||!p||p.v!==1||p.type!=='shufflizer.music'||p.sourceEntity!==manifest.screen||p.sourceSession!==String(MyAvatar.sessionUUID)||
            typeof p.session!=='string'||!p.session||!P.number(p.seq,0,1e12)||p.seq%1||!P.number(p.t,0,1e12)||!P.number(p.epoch,0,1e12)||
            ['playing','paused','buffering','suspended'].indexOf(p.state)<0||!p.f||typeof p.f.silent!=='boolean'||
            !P.number(p.f.energy,0,1)||!P.number(p.f.bass,0,1)||!P.number(p.f.brightness,0,1))return;
        if(p.session===session&&p.seq<=sequence)return;
        session=p.session;sequence=p.seq;lastMusic=Date.now();
        music=p.state==='playing'&&!p.f.silent?{energy:p.f.energy,bass:p.f.bass,hue:p.f.brightness}:null;
    }
    function rotate(q,v){
        var dot=q.x*v.x+q.y*v.y+q.z*v.z,uu=q.x*q.x+q.y*q.y+q.z*q.z;
        return {x:2*dot*q.x+(q.w*q.w-uu)*v.x+2*q.w*(q.y*v.z-q.z*v.y),
            y:2*dot*q.y+(q.w*q.w-uu)*v.y+2*q.w*(q.z*v.x-q.x*v.z),
            z:2*dot*q.z+(q.w*q.w-uu)*v.z+2*q.w*(q.x*v.y-q.y*v.x)};
    }
    function hallEdit(id,patch){
        var f=records[id];if(stopped||!f)return null;
        var edit=P.copy(patch),r=f.ring===null?null:definition.rings[f.ring],a=r?definition.controls[f.ring]:null;
        var original=f.properties,now=Date.now(),enabled=!r||r.enabled;
        // Preserve measured choreography in Auto. Explicit desk overrides use
        // exactly the portable desk's eight control meanings.
        if(r){
            if(edit.intensity!==undefined)edit.intensity=a[0]===null?edit.intensity*r.power:original.intensity*32*a[0]*a[0];
            if(a[1]!==null)edit.cutoff=P.cutoff(.5+15.5*a[1]);
            if(definition.palette.enabled)edit.color=P.color(P.paletteColor(definition,f.ring,f.index,
                (a[2]===null?0:Math.floor(a[2]*definition.palette.slots.filter(function(s){return s.enabled;}).length))+
                (definition.palette.cycle?Math.floor(clock/definition.palette.period):0)),0);
            else if(a[2]!==null)edit.color=P.color('#ff0000',a[2]);
            if(edit.localRotation){
                var dir=rotate(edit.localRotation,{x:0,y:0,z:-1}),pan=Math.atan2(dir.x,dir.z)*180/Math.PI,tilt=Math.asin(P.clamp(dir.y,-1,1))*180/Math.PI;
                if(r.mode!=='original'){
                    pan=Math.atan2(-original.localPosition.x,-original.localPosition.z)*180/Math.PI+r.pan;
                    if(r.mode==='orbit')pan+=clock*r.speed;
                    if(r.mode==='sweep')pan+=r.spread*Math.sin(clock*r.speed*Math.PI/180+f.index);
                    tilt=r.tilt;
                }
                if(a[5]!==null)pan+=-180+360*a[5];
                if(a[3]!==null)tilt=-90+180*a[3];
                tilt+=(a[6]===null?r.tiltSpread:60*a[6])*Math.sin(clock*.6+f.index);
                edit.localRotation=Quat.rotationBetween({x:0,y:0,z:-1},P.direction(pan,P.clamp(tilt,-90,90)));
                if(r.spin){var q=edit.localRotation,sn=Math.sin(clock*r.spin*Math.PI/360),cs=Math.cos(clock*r.spin*Math.PI/360);
                    edit.localRotation={x:q.x*cs-q.y*sn,y:q.y*cs+q.x*sn,z:q.z*cs-q.w*sn,w:q.w*cs+q.z*sn};}
            }
        }
        if(!enabled||state.blackout)edit.intensity=0;
        if(edit.intensity!==undefined)edit.intensity=P.clamp(edit.intensity,0,512);
        return (Entities.getEntityProperties(id,['type'])||{}).type==='Light'?Entities.editEntity(id,edit):null;
    }
    function start(){
        if(stopped||show||!manifest||!definition)return;
        var cp=Entities.getEntityProperties(root,['serverScripts'])||{};if(cp.serverScripts)return;
        if(!manifest.fixtures.every(function(f){var p=Entities.getEntityProperties(f.id,['type','visible','intensity'])||{};return p.type==='Light'&&p.visible===false&&p.intensity===0;}))return;
        var previous;try{previous=JSON.parse(Settings.getValue(registry,'{}'));}catch(e){previous={};}
        (previous.ids||[]).forEach(function(id){var p=Entities.getEntityProperties(id,['localEntity','entityHostType','userData']);if(local(p)&&meta(p).autoRig===root)Entities.deleteEntity(id);});
        token=String(Date.now())+'-'+Math.random();var movers=[],blinders=[],lights=[];
        try{
            manifest.fixtures.forEach(function(f){
                var p=P.copy(f.properties);p.name='Auto local / '+f.name;p.script='';p.serverScripts='';p.locked=false;p.visible=true;p.intensity=0;
                p.lifetime=12;p.dynamic=false;p.collisionless=true;p.ignorePickIntersection=true;
                var bank=f.ring===null?null:definition.rings[f.ring];
                p.userData=JSON.stringify({autoRig:root,fixture:f.id,owner:String(MyAvatar.sessionUUID),cookie:f.cookie||(bank&&bank.cookie)||''});
                var id=Entities.addEntity(p,'local');if(!id||String(id)==='{00000000-0000-0000-0000-000000000000}')throw Error('Local Light rejected');
                ids.push(id);records[id]=f;Settings.setValue(registry,JSON.stringify({token:token,ids:ids}));
                if(manifest.kind==='hall'){
                    if(f.sweep){var m=P.copy(f.sweep);m.light=id;movers.push(m);}
                    else if(f.audience)blinders.push({light:id,power:f.properties.intensity||42});
                    else hallEdit(id,{type:'Light',intensity:f.properties.intensity,color:f.properties.color,cutoff:f.properties.cutoff});
                }else lights.push({id:id,ring:f.ring,index:f.index,source:f.properties.localPosition,overrides:f.custom?f.properties:null});
            });
            if(manifest.kind==='hall'){
                show=new SweepEntity({music:{source:manifest.screen},portable:{definition:definition,state:state}},movers,blinders,{editEntity:hallEdit});
            }else show=new PortableController({local:true,definition:definition,lights:lights,meta:{}},{editEntity:function(id,p){return !stopped&&records[id]&&(Entities.getEntityProperties(id,['type'])||{}).type==='Light'?Entities.editEntity(id,p):null;}});
            show.preload(root);log('START lights='+ids.length+' kind='+manifest.kind+' domainWrites=0');
        }catch(e){clear();log('ERROR '+e);}
    }
    function maintain(){
        if(stopped)return;var now=Date.now(),dt=lastTick?P.clamp((now-lastTick)/1000,0,1):.5;lastTick=now;
        var p=Entities.getEntityProperties(root),m=meta(p);
        if(m.tag!==P.TAG||!m.auto||m.auto.active===false){clear();return;}
        if(!p.position||distance(p.position)>200){if(show)clear();return;}
        if(!manifest||manifest.url!==m.auto.manifest){
            if(loading)return;loading=true;var g=++generation,url=m.auto.manifest;
            Assets.downloadData(url,function(raw,error){
                if(stopped||g!==generation)return;loading=false;
                try{if(error&&error.errorMessage)throw Error(error.errorMessage);var value=JSON.parse(raw);
                    if(value.v!==2||value.root!==root||!Array.isArray(value.fixtures)||value.fixtures.length>96)throw Error('Wrong rig manifest');
                    clear();manifest=value;manifest.url=url;maintain();
                }catch(e){log('MANIFEST ERROR '+e);}
            });return;
        }
        try{definition=P.unpack(m.definition);state=m.state||{};}catch(e){clear();return;}
        if(!state.paused)clock+=dt;
        var lease=now-lastLease>=2000;
        if(show&&lease&&ids.some(function(id){return (Entities.getEntityProperties(id,['type'])||{}).type!=='Light';}))clear();
        start();
        if(show){
            if(manifest.kind==='hall'){
                if(show.setPortable)show.setPortable(definition,state);
                ids.forEach(function(id){var f=records[id];if(!f.sweep&&!f.audience)hallEdit(id,{type:'Light',intensity:f.properties.intensity,color:f.properties.color,cutoff:f.properties.cutoff});});
            }else show.apply(definition,state,definition.music&&now-lastMusic<2500?music:null);
            if(lease){lastLease=now;ids.forEach(function(id){var p=Entities.getEntityProperties(id,['age'])||{};Entities.editEntity(id,{lifetime:(Number(p.age)||0)+12});});}
        }
        if(now-lastReport>=5000){lastReport=now;
            Settings.setValue('darkride/portable-auto/status/'+root,JSON.stringify({at:now,lights:ids.length,music:!!music&&now-lastMusic<2500,manifest:manifest.url}));
            log('STATUS '+JSON.stringify({lights:ids.length,music:!!music&&now-lastMusic<2500,sample:ids.slice(0,2).map(function(id){var p=Entities.getEntityProperties(id,['intensity','color','cutoff','localEntity'])||{};return {id:id,local:p.localEntity,intensity:p.intensity,color:p.color,cutoff:p.cutoff};})}));
        }
    }
    this.preload=function(id){
        stop();root=String(id);if(root!==config.root)return;
        stopped=false;manifest=null;loading=false;registry='darkride/portable-auto/local/'+root;
        Messages.messageReceived.connect(message);
        var w=typeof Window==='undefined'?{}:Window;
        [w.domainChanged,w.disconnectedFromDomain,Script.scriptEnding].forEach(function(s){if(s&&typeof s.connect==='function'){s.connect(stop);signals.push(s);}});
        timer=Script.setInterval(maintain,100);maintain();log('PRELOAD');
    };
    this.unload=stop;
})
