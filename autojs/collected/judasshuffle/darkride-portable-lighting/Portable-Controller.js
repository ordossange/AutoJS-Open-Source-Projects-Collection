// Server-side factory embedded by the launcher into an immutable domain asset.
// No dependency on siblings, a running browser, MIDI hardware or the old hall rig.
function PortableController(configuration, entityAPI) {
    "use strict";
    var cfg=configuration||JSON.parse("__CONFIG__"),id=null,timer=null,time=0,last=0,heartbeat=0,received=0;
    var channel="darkride.portable-rig.control.v1",sequence=-1,arrival=0,session="",packet=null;
    var controls=cfg.definition.controls,blackout=false,paused=false,pad=null,padMix=0,palette=cfg.definition.palette||null,paletteClock=0,paletteKey="";
    function number(v,a,b){return typeof v==="number"&&isFinite(v)&&v>=a&&v<=b;}
    function clamp(x,a,b){return Math.max(a,Math.min(b,x));}
    function ease(a,b,dt,s){return a+(b-a)*(1-Math.exp(-dt/s));}
    function validPalette(p){return p&&typeof p.enabled==="boolean"&&["ring","alternate","both"].indexOf(p.distribution)>=0&&typeof p.cycle==="boolean"&&number(p.period,2,120)&&number(p.fade,.2,10)&&p.fade<=p.period*.8&&Array.isArray(p.slots)&&p.slots.length===8&&p.slots.every(function(s){return s&&typeof s.enabled==="boolean"&&typeof s.color==="string"&&/^#[0-9a-f]{6}$/i.test(s.color);})&&p.slots.some(function(s){return s.enabled;});}
    function rgb(hex,turn,punch){
        var r=parseInt(hex.slice(1,3),16)/255,g=parseInt(hex.slice(3,5),16)/255,b=parseInt(hex.slice(5,7),16)/255;
        var hi=Math.max(r,g,b),lo=Math.min(r,g,b),d=hi-lo,h=0;
        if(d)h=(hi===r?(g-b)/d+(g<b?6:0):hi===g?(b-r)/d+2:(r-g)/d+4)/6;
        h=((h+turn)%1+1)%1;var s=hi?d/hi:0;
        // Manual colour should select saturated stage-light hues, not rotate
        // the default pastel mint/rose's large white component around the wheel.
        if(punch){s=1;hi=1;}
        var i=Math.floor(h*6),f=h*6-i,p=hi*(1-s),q=hi*(1-f*s),t=hi*(1-(1-f)*s);
        var a=[[hi,t,p],[q,hi,p],[p,hi,t],[p,q,hi],[t,p,hi],[hi,p,q]][i%6];
        return {red:a[0]*255,green:a[1]*255,blue:a[2]*255};
    }
    function message(c,raw,sender,localOnly){
        if(c!==channel||localOnly||String(sender)!==cfg.publisher||typeof raw!=="string"||raw.length>1800)return;
        var p;try{p=JSON.parse(raw);}catch(e){return;}
        if(!p||p.v!==1||p.rig!==cfg.rig||p.root!==id||typeof p.session!=="string"||!p.session||p.session.length>64||!number(p.seq,0,1e12)||p.seq%1||
            typeof p.blackout!=="boolean"||typeof p.paused!=="boolean"||!Array.isArray(p.controls)||p.controls.length!==2||
            p.controls.some(function(a){return !Array.isArray(a)||a.length!==8||a.some(function(v){return v!==null&&!number(v,0,1);});}))return;
        if(p.pad!==null&&(!p.pad||!number(p.pad.level,0,1)||!number(p.pad.hue,0,1)))return;
        if(p.music!==null&&(!p.music||!number(p.music.energy,0,1)||!number(p.music.bass,0,1)||!number(p.music.hue,0,1)))return;
        if(p.palette!==undefined&&!validPalette(p.palette))return;
        if(session===p.session&&p.seq<=sequence)return;
        var now=Date.now();if(arrival&&now-arrival<70)return;
        session=p.session;sequence=p.seq;arrival=now;packet=p;controls=p.controls;palette=p.palette||cfg.definition.palette||null;blackout=p.blackout;paused=p.paused;pad=p.pad;received++;
    }
    function tick(){
        var now=Date.now(),dt=last?clamp((now-last)/1000,0,0.25):0.05;last=now;
        var fresh=arrival&&now-arrival<3500;
        if(!fresh){controls=cfg.definition.controls;pad=null;palette=cfg.definition.palette||null;} // blackout/pause deliberately latch until explicit release
        var key=JSON.stringify(palette);if(key!==paletteKey){paletteKey=key;paletteClock=0;}else if(palette&&palette.enabled&&palette.cycle)paletteClock+=dt;
        var colors=palette&&palette.enabled?palette.slots.filter(function(s){return s.enabled;}).map(function(s){return s.color;}):[];
        var music=fresh&&cfg.definition.music&&packet.music?packet.music:null;
        if(!paused)time+=dt;
        padMix=ease(padMix,pad?pad.level:0,dt,pad&&pad.level>padMix?0.6:1.8);
        if(!pad&&padMix<0.001)padMix=0;
        cfg.lights.forEach(function(l){
            var r=cfg.definition.rings[l.ring],a=controls[l.ring];
            if(l.overrides){r=JSON.parse(JSON.stringify(r));r.power=l.overrides.intensity;r.color='#'+['red','green','blue'].map(function(k){return ('0'+Math.round(l.overrides.color[k]).toString(16)).slice(-2);}).join('');r.diameter=12*Math.tan(l.overrides.cutoff*Math.PI/180);}
            var s=l.s||(l.s={gain:1,size:r.diameter,hue:0,tilt:r.tilt,speed:r.speed,pan:r.pan,tiltSpread:r.tiltSpread,spread:r.spread,power:0,color:rgb(r.color,0),phase:l.index*0.55});
            function pick(i,automatic,manual){return a[i]===null?automatic:manual;}
            // Large manual headroom, with a squared curve for usable low levels.
            s.gain=ease(s.gain,pick(0,1,32*a[0]*a[0]),dt,0.25);
            if(a[0]===0&&s.gain<.0001)s.gain=0;
            s.size=ease(s.size,pick(1,r.diameter,0.5+15.5*a[1]),dt,0.3);
            s.hue=ease(s.hue,pick(2,0,a[2]),dt,0.4);
            s.tilt=ease(s.tilt,pick(3,r.tilt,-90+180*a[3]),dt,0.4);
            s.speed=ease(s.speed,pick(4,r.speed,(r.speed<0?-1:1)*120*a[4]*a[4]),dt,0.6);
            s.pan=ease(s.pan,pick(5,r.pan,-180+360*a[5]),dt,0.4);
            s.tiltSpread=ease(s.tiltSpread,pick(6,r.tiltSpread,60*a[6]),dt,0.4);
            s.spread=ease(s.spread,pick(7,r.spread,180*a[7]),dt,0.4);
            if(!paused)s.phase+=dt*s.speed*Math.PI/180;
            var base=Math.atan2(-l.source.x,-l.source.z)*180/Math.PI+s.pan;
            var motion=r.mode==="orbit"?s.phase*180/Math.PI:r.mode==="sweep"?s.spread*Math.sin(s.phase):0;
            var pan=base+motion,tilt=clamp(s.tilt+(r.mode==="static"?0:s.tiltSpread*Math.sin(s.phase*0.7+l.index)),-90,90);
            var angle=pan*Math.PI/180,pitch=tilt*Math.PI/180,dir={x:Math.sin(angle)*Math.cos(pitch),y:Math.sin(pitch),z:Math.cos(angle)*Math.cos(pitch)};
            var musicLevel=music&&a[0]===null?0.2+0.8*music.energy:1;
            var targetPower=clamp(r.power*s.gain*musicLevel,0,512);
            targetPower=Math.max(targetPower,padMix*r.power*s.gain);
            s.power=ease(s.power,blackout?0:clamp(targetPower,0,512),dt,0.25);
            if((blackout||targetPower===0)&&s.power<0.001)s.power=0;
            var manualColour=a[2]!==null;
            // A selected manual hue stays put; music may still drive power/size.
            var c=rgb(r.color,s.hue+(music&&!manualColour?music.hue*0.35:0),manualColour),pc=pad?rgb("#ff2410",pad.hue,true):c;
            if(colors.length){
                var before=l.ring&&cfg.definition.rings[0].enabled?cfg.definition.rings[0].count:0;
                var slot=palette.distribution==="ring"?l.ring:palette.distribution==="alternate"?l.index+l.ring:Math.floor((before+l.index)*colors.length/Math.max(1,cfg.lights.length));
                var shift=manualColour?Math.floor(a[2]*colors.length)%colors.length:0;
                var step=palette.cycle?Math.floor(paletteClock/palette.period):0;
                c=rgb(colors[(slot+shift+step)%colors.length],0,false);pc=pad?pc:c;
            }
            var color={};["red","green","blue"].forEach(function(k){s.color[k]=ease(s.color[k],c[k]+(pc[k]-c[k])*padMix,dt,colors.length?palette.fade/3:0.5);color[k]=Math.round(s.color[k]);});
            var size=s.size*(music?0.35+0.65*music.bass:1);
            var aim=Quat.rotationBetween({x:0,y:0,z:-1},dir),half=(time*r.spin*Math.PI/180)/2, sn=Math.sin(half),cs=Math.cos(half);
            // Compose a roll about the local beam axis after aiming.
            var rolled={x:aim.x*cs-aim.y*sn,y:aim.y*cs+aim.x*sn,z:aim.z*cs-aim.w*sn,w:aim.w*cs+aim.z*sn};
            var edit={type:"Light",localRotation:rolled,intensity:s.power,color:color,cutoff:Math.atan(size/12)*180/Math.PI};
            var prior=l.lastEdit,q=edit.localRotation;
            // Don't continually resend settled static lights or unchanged values.
            if(prior&&(edit.intensity!==0||prior.intensity===0)&&Math.abs(prior.intensity-edit.intensity)<.002&&Math.abs(prior.cutoff-edit.cutoff)<.005&&
                ["red","green","blue"].every(function(k){return prior.color[k]===color[k];})&&
                ["x","y","z","w"].every(function(k){return Math.abs(prior.localRotation[k]-q[k])<.00001;}))return;
            l.lastEdit=edit;(entityAPI||Entities).editEntity(l.id,edit);
        });
        if(now-heartbeat>=5000){heartbeat=now;
            var data=cfg.meta;data.heartbeat=now;data.live={received:received,linked:!!fresh,blackout:blackout,paused:paused,lights:cfg.lights.length};
            if(!cfg.local)(entityAPI||Entities).editEntity(id,{userData:JSON.stringify(data)});
        }
    }
    // Local renderers take validated persistent settings and local audio directly.
    // No network control publisher survives or needs rebinding after a login.
    this.apply=function(d,state,features){
        cfg.definition=d;controls=d.controls;palette=d.palette;blackout=!!state.blackout;paused=!!state.paused;
        pad=state.pad&&Date.now()-state.pad.at<12000?state.pad:null;
        packet={music:features};arrival=Date.now();
    };
    this.preload=function(entityID){id=entityID;if(!cfg.local){Messages.subscribe(channel);Messages.messageReceived.connect(message);}timer=Script.setInterval(tick,50);tick();};
    this.unload=function(){if(timer!==null)Script.clearInterval(timer);timer=null;if(!cfg.local){Messages.messageReceived.disconnect(message);Messages.unsubscribe(channel);}};
}
