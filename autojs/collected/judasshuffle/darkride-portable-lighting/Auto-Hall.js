function SweepEntity(config, movers, blinders, Entities) {
        var timer=null,config=config,id=null,lastHeartbeat=0,movers=movers,blinders=blinders;
        var channel="darkride.shufflizer.music.v1",lastTick=0,lastArrival=0,received=0;
        var session="",sequence=-1,beatId=0,epoch=-1,packet=null,mix=0,pulse=0,level=0,width=0,hue=0.5,speed=1;
        var excitement=0,colourBeat=0,colourStep=0,colourBand=1;
        var crescendo=0,lastCrescendo=-1,lastCrescendoEdit=0;
        var midiChannel="darkride.dancehall.midi.v1",midiArrival=0,midiSequence=-1,midiSession="",midiCount=0;
        var controls=[null,null,null,null,null,null,null,null],weights=[0,0,0,0,0,0,0,0],values=[1,1,0,0.5,0.5,1,0.5,1];
        var pad=null,padLevel=0,padColor={red:255,green:222,blue:180},lastPadColor="",lastHaze=280,lastHazeEdit=0,lastZoneCrescendo=-1;
        var palette=[{red:255,green:98,blue:0},{red:238,green:12,blue:72},
            {red:110,green:12,blue:235},{red:0,green:150,blue:132}];
        function V(x,y,z){return {x:x,y:y,z:z};}
        function clamp(x,a,b){return Math.max(a,Math.min(b,x));}
        function number(x,a,b){return typeof x==="number"&&isFinite(x)&&x>=a&&x<=b;}
        function approach(a,b,dt,seconds){return a+(b-a)*(1-Math.exp(-dt/seconds));}
        function blend(a,b,t){return {red:Math.round(a.red+(b.red-a.red)*t),green:Math.round(a.green+(b.green-a.green)*t),blue:Math.round(a.blue+(b.blue-a.blue)*t)};}
        function hueShift(c,turn){
            var r=c.red/255,g=c.green/255,b=c.blue/255,hi=Math.max(r,g,b),lo=Math.min(r,g,b),d=hi-lo,h=0;
            if(d)h=(hi===r?(g-b)/d+(g<b?6:0):hi===g?(b-r)/d+2:(r-g)/d+4)/6;
            h=((h+turn)%1+1)%1;
            var s=hi?d/hi:0,i=Math.floor(h*6),f=h*6-i,p=hi*(1-s),q=hi*(1-f*s),t=hi*(1-(1-f)*s);
            var a=[[hi,t,p],[q,hi,p],[p,hi,t],[p,q,hi],[t,p,hi],[hi,p,q]][i%6];
            return {red:Math.round(a[0]*255),green:Math.round(a[1]*255),blue:Math.round(a[2]*255)};
        }
        function manual(i,automatic,chosen){return automatic+(chosen-automatic)*weights[i];}
        function midiMessage(c,raw,sender,localOnly){
            if(c!==midiChannel||localOnly||!config.midiPublisher||String(sender)!==config.midiPublisher||typeof raw!=="string"||raw.length>600)return;
            var p;try{p=JSON.parse(raw);}catch(e){return;}
            if(!p||p.v!==1||p.controller!==id||typeof p.session!=="string"||!p.session||p.session.length>64||
                !number(p.seq,0,1e12)||p.seq%1||!Array.isArray(p.knobs)||p.knobs.length!==8||
                p.knobs.some(function(x){return x!==null&&!number(x,0,1);}))return;
            if(p.pad!==null&&(!p.pad||!number(p.pad.note,0,127)||p.pad.note%1||!number(p.pad.level,0,1)))return;
            var now=Date.now();
            if(p.session===midiSession&&p.seq<=midiSequence||midiArrival&&now-midiArrival<70)return;
            controls=p.knobs.slice();pad=p.pad;midiArrival=now;midiSequence=p.seq;midiSession=p.session;midiCount++;
        }
        function message(c,raw,sender,localOnly){
            // Only the installer's selected viewer and Web entity can drive this
            // rig. Packet fields never choose light IDs or arbitrary properties.
            if(!config.music||c!==channel||!localOnly||String(sender)!==String(MyAvatar.sessionUUID)||typeof raw!=="string"||raw.length>1400)return;
            var p;try{p=JSON.parse(raw);}catch(error){return;}
            if(!p||p.type!=="shufflizer.music"||p.v!==1||p.sourceEntity!==config.music.source||p.sourceSession!==String(MyAvatar.sessionUUID)||
                typeof p.session!=="string"||!p.session||p.session.length>64||!number(p.seq,0,1e12)||p.seq%1||
                !number(p.epoch,0,1e12)||p.epoch%1||!number(p.t,0,1e12)||
                ["playing","paused","buffering","suspended"].indexOf(p.state)<0)return;
            var f=p.f;if(!f||!number(f.energy,0,1)||!number(f.bass,0,1)||!number(f.mid,0,1)||!number(f.treble,0,1)||
                !number(f.brightness,0,1)||!number(f.onset,0,1)||!number(f.flatness,0,1)||!number(f.trend,-1,1)||
                !number(f.beatId,0,1e12)||f.beatId%1||typeof f.silent!=="boolean"||
                !number(f.tempoConfidence,0,1)||!number(f.pitchConfidence,0,1)||
                (f.bpm!==null&&!number(f.bpm,70,180))||(f.pitchHz!==null&&!number(f.pitchHz,60,1100))||
                (f.beatTime!==null&&(!number(f.beatTime,0,1e12)||f.beatTime>p.t+0.1)))return;
            if(f.stereo!==null&&(!f.stereo||!number(f.stereo.balance,-1,1)))return;
            var now=Date.now();
            if(p.session===session&&p.seq<=sequence)return;
            if(lastArrival&&now-lastArrival<40)return;
            var freshSession=p.session!==session||p.epoch!==epoch;
            if(freshSession)colourBeat=0;
            if(!freshSession&&p.state==="playing"&&!f.silent&&f.beatId>beatId&&f.beatTime!==null&&p.t-f.beatTime<0.5){
                pulse=Math.max(pulse,(0.5+0.3*f.energy+0.2*f.bass)*(1-0.4*f.flatness));
                // Count accepted beat events, not the raw counter difference:
                // missed packets cannot trigger a burst of palette changes.
                colourBeat+=1+3*excitement;
                if(colourBeat>=8){colourBeat-=8;colourStep=(colourStep+1)%4;}
            }
            session=p.session;epoch=p.epoch;sequence=p.seq;beatId=f.beatId;
            packet=p;lastArrival=now;received++;
        }
        function tick() {
            var now=Date.now(),t=now/1000,dt=lastTick?clamp((now-lastTick)/1000,0,0.25):0.05;lastTick=now;
            var portable=config.portable,definition=portable&&portable.definition,state=portable&&portable.state||{};
            var fresh=packet&&(!definition||definition.music)&&now-lastArrival<2500&&packet.state==="playing"&&!packet.f.silent;
            var f=fresh?packet.f:null;
            var midiFresh=midiArrival&&now-midiArrival<3000;
            for(var k=0;k<8;k++){
                var active=midiFresh&&controls[k]!==null;
                weights[k]=approach(weights[k],active?1:0,dt,active?0.25:0.5);
                if(!active&&weights[k]<0.001)weights[k]=0;
                if(active)values[k]=approach(values[k],controls[k],dt,0.2);
            }
            // Expanded power is opt-in MIDI only; Auto keeps the approved look.
            var master=manual(0,1,4*values[0]),wallMaster=manual(5,1,values[5]);
            mix=approach(mix,fresh?1:0,dt,fresh?0.4:0.8);
            if(!fresh&&mix<0.001)mix=0;
            var response=mix;
            pulse*=Math.exp(-dt/0.25);
            level=approach(level,f?f.energy:0,dt,f&&f.energy>level?0.08:0.3);
            width=approach(width,f?0.65*f.energy+0.35*f.bass:0,dt,0.3);
            var colour=f?f.brightness:0.5;
            if(f&&f.pitchHz!==null&&f.pitchConfidence>0.85)
                colour=0.75*colour+0.25*clamp(Math.log(f.pitchHz/70)/Math.log(1000/70),0,1);
            hue=approach(hue,clamp(0.5+(colour-0.5)*2.3,0,1),dt,0.35);
            var bandPosition=hue*4;
            if(bandPosition>colourBand+1.15||bandPosition<colourBand-0.15)
                colourBand=clamp(Math.floor(bandPosition),0,3);
            // Only reliably fast AND loud passages get the energetic movement.
            var fast=f&&f.bpm!==null&&f.tempoConfidence>0.65?clamp((f.bpm-115)/50,0,1):0;
            excitement=approach(excitement,fast*clamp((level-0.6)/0.35,0,1),dt,0.8);
            var targetSpeed=1;
            if(f){
                targetSpeed=1+0.15*(f.energy-0.5)+0.1*f.trend;
                if(f.bpm!==null&&f.tempoConfidence>0.65)targetSpeed=46/clamp(64*60/f.bpm,28,55);
            }
            speed=approach(speed,manual(4,1+(clamp(targetSpeed+1.6*excitement,0.75,3.25)-1)*response,8*values[4]*values[4]),dt,1);
            // NOT a beat flash or strobe: sustained very loud music slowly raises
            // a warm audience wash and a small zone lift (2s rise / 3s fall).
            var peakTarget=f?clamp((level-0.85)/0.13,0,1)*response:0;
            crescendo=approach(crescendo,peakTarget,dt,peakTarget>crescendo?2:3);
            if(peakTarget===0&&crescendo<0.001)crescendo=0;
            var portablePad=state.pad&&now-state.pad.at<12000?state.pad:null;
            var padTarget=portablePad?portablePad.level:midiFresh&&pad?pad.level:0;
            padLevel=approach(padLevel,padTarget,dt,padTarget>padLevel?0.6:1.8);
            if(!padTarget&&padLevel<0.001)padLevel=0;
            if(portablePad||midiFresh&&pad){
                var chosen=hueShift({red:255,green:24,blue:12},portablePad?portablePad.hue:(pad.note*0.61803398875)%1);
                ["red","green","blue"].forEach(function(key){padColor[key]=approach(padColor[key],chosen[key],dt,0.6);});
            }
            // Extra moving-spot headroom must not quadruple the audience blinder.
            var wash=Math.max(crescendo,padLevel)*Math.min(1,master);
            var washColor=blend({red:255,green:222,blue:180},padColor,padLevel>0?padLevel/Math.max(padLevel,crescendo,0.001):0);
            var colorKey=JSON.stringify(washColor);
            if(now-lastCrescendoEdit>=200&&(Math.abs(wash-lastCrescendo)>0.002||wash===0&&lastCrescendo!==0||colorKey!==lastPadColor||Math.abs(crescendo-lastZoneCrescendo)>0.002||crescendo===0&&lastZoneCrescendo!==0)){
                lastCrescendoEdit=now;lastCrescendo=wash;lastPadColor=colorKey;lastZoneCrescendo=crescendo;
                blinders.forEach(function(b){Entities.editEntity(b.light,{type:"Light",intensity:b.power*wash,color:washColor});});
                Entities.editEntity(config.zoneID,{type:"Zone",ambientLight:{ambientIntensity:0.08+0.08*crescendo},
                    keyLight:{intensity:0.08+0.1*crescendo}});
            }
            // Smaller haze range means denser fog; retain the approved 280m in Auto.
            var hazeRange=manual(6,280,600-540*values[6]);
            if(now-lastHazeEdit>=200&&(Math.abs(hazeRange-lastHaze)>0.5||weights[6]===0&&lastHaze!==280)){
                lastHaze=hazeRange;lastHazeEdit=now;Entities.editEntity(config.zoneID,{type:"Zone",haze:{hazeRange:hazeRange}});
            }
            movers.forEach(function(m) {
                if(typeof m.motion!=="number")m.motion=2*Math.PI*t/m.period+m.phase;
                else {
                    var ri=m.kind==='wall'?1:0,control=definition&&definition.controls[ri],rate=control&&control[4]!==null?120*control[4]*control[4]/(360/m.period):1;
                    m.motion+=state.paused?0:2*Math.PI*dt*speed*rate/m.period;
                }
                var a=m.motion;
                var dir;
                if(m.kind==="wall"){
                    // Counter-sweeping 220-degree fans follow the measured upper
                    // side/rear walls. No full rotations through the stage.
                    var spread=definition&&definition.controls[1][7],heading=(spread!==null&&spread!==undefined?180*spread:manual(7,110,160*values[7]))*Math.PI/180*Math.sin(a);
                    dir=Vec3.normalize(V(Math.sin(heading),-0.16,Math.cos(heading)));
                }else{
                    // Auto retains measured floor bounds. Manual spread may paint
                    // aisles/walls intentionally, without moving the ceiling mount.
                    var spread=definition&&definition.controls[0][7],factor=spread!==null&&spread!==undefined?spread*2:1;
                    var dx=factor*m.radiusX*Math.sin(a),dz=factor*m.radiusZ*Math.sin(a*0.8+m.phase);
                    var x=manual(7,clamp(m.base.x+dx,-3.8,2.8),m.base.x+3*values[7]*dx);
                    var z=manual(7,clamp(m.base.z+dz,-3.3,7.5),m.base.z+3*values[7]*dz);
                    dir=Vec3.normalize(Vec3.subtract(V(x,m.base.y,z),m.source));
                }
                // Knob 4 is tilt, not angular velocity: ceiling positions stay fixed.
                // Full manual floor-to-ceiling arc: left down, centre horizontal,
                // right up. Walls/balconies/nearby ceiling trim can intercept it.
                var horizontal=Math.sqrt(dir.x*dir.x+dir.z*dir.z);
                var tilt=manual(3,Math.atan2(-dir.y,horizontal),(90-180*values[3])*Math.PI/180);
                if(horizontal>0.000001)dir=V(dir.x/horizontal*Math.cos(tilt),-Math.sin(tilt),dir.z/horizontal*Math.cos(tilt));
                var balance=f&&f.stereo?f.stereo.balance:0,side=m.source.x<-0.5?-1:1;
                var activeScale=clamp(0.25+0.45*level+0.1*(f?f.bass:0)+0.25*pulse+0.04*side*balance,0.25,1);
                var scale=1+(activeScale-1)*response;
                var diameter=clamp(width+0.2*pulse,0,1);
                // The shared feed arrives at <=10Hz. Ease the actual outputs at
                // 20Hz so new packets/beat attacks do not step the rendered pool.
                if(typeof m.levelOut!=="number"){m.levelOut=1;m.diameterOut=1;}
                m.levelOut=response===0?1:approach(m.levelOut,scale,dt,scale>m.levelOut?0.1:0.22);
                m.diameterOut=response===0?1:approach(m.diameterOut,diameter,dt,0.16);
                scale=m.levelOut;diameter=0.7+5.3*m.diameterOut;
                diameter=manual(1,diameter,0.7+11.3*values[1]);
                // Target the major diameter of the ellipse on the horizontal
                // floor, not a fixed angular cone width. Oblique beams otherwise
                // make much larger pools. Solve D=2*h*tan(a)/(c*c-s*s*tan(a)^2).
                var cutoff=m.angle;
                if(m.kind!=="wall"){
                    var height=m.source.y-m.base.y,c2=dir.y*dir.y,s2=1-c2;
                    var tangent=diameter*c2/(height+Math.sqrt(height*height+diameter*diameter*s2*c2));
                    var activeCutoff=Math.atan(tangent)*180/Math.PI;
                    cutoff=m.angle+(activeCutoff-m.angle)*Math.max(response,weights[1]);
                }
                // Once raised towards walls, floor-projection maths would pinch
                // the beam shut. Use an angular pool size at an 8m reference
                // distance instead; actual wall footprint depends on incidence.
                var wallCutoff=Math.atan((0.7+11.3*values[1])/16)*180/Math.PI;
                if(m.kind==="wall")cutoff=manual(1,cutoff,wallCutoff);
                else {
                    var surfaceMix=weights[3]*clamp((values[3]-0.25)*4,0,1);
                    // A horizontal/upward ray has no forward floor intersection.
                    // Keep a usable angular beam even when size stays in Auto.
                    var surfaceCutoff=manual(1,m.angle,wallCutoff);
                    cutoff+=(surfaceCutoff-cutoff)*surfaceMix;
                }
                // Hold saturated swatches, then crossfade the actual RGB values.
                // Do not average neighbouring colours continuously into pastels.
                var activeColor=hueShift(palette[(colourBand+colourStep+m.index)%4],values[2]*weights[2]);
                var baselineColor=hueShift(m.color,values[2]*weights[2]);
                if(!m.colorOut)m.colorOut={red:m.color.red,green:m.color.green,blue:m.color.blue};
                ["red","green","blue"].forEach(function(k){
                    m.colorOut[k]=approach(m.colorOut[k],activeColor[k],dt,0.55-0.2*excitement);
                });
                // ESS can know only the ID, not have the Light in its scene tree.
                // Explicit type makes native packet encoding include light-only
                // intensity/color/cutoff fields as well as generic transforms.
                Entities.editEntity(m.light,{type:"Light",localPosition:m.source,
                    localRotation:Quat.rotationBetween(V(0,0,-1),dir),angularVelocity:V(0,0,0),
                    intensity:m.power*clamp(scale,0.25,1)*master*(m.kind==="wall"?wallMaster:1),cutoff:cutoff,
                    color:blend(baselineColor,m.colorOut,response)});
            });
            if(now-lastHeartbeat>5000) {
                lastHeartbeat=now;config.heartbeat=now;
                config.musicLive={state:fresh?"active":packet?(packet.state==="playing"?packet.f.silent?"silent":"stale":packet.state):"waiting",
                    received:received,age:lastArrival?Math.min(999999,now-lastArrival):-1,energy:Math.round(level*100)/100,
                    drive:Math.round(excitement*100)/100,speed:Math.round(speed*100)/100,crescendo:Math.round(crescendo*100)/100};
                // Compact diagnostics keep entity metadata inside its packet budget.
                config.midiLive={active:!!midiFresh,received:midiCount,mask:controls.map(function(x,i){return midiFresh&&x!==null?i+1:0;}).filter(function(x){return x;}),pad:midiFresh&&pad?pad.note:null};
                Entities.editEntity(id,{userData:JSON.stringify(config)});
            }
        }
        this.setPortable=function(definition,state){config.portable={definition:definition,state:state};};
        this.preload=function(entityID) {
            if(config.music){Messages.messageReceived.connect(message);}
            if(config.midiPublisher){Messages.subscribe(midiChannel);Messages.messageReceived.connect(midiMessage);}
            id=entityID;timer=Script.setInterval(tick,50);tick();
        };
        this.unload=function(){
            if(timer)Script.clearInterval(timer);
            if(config.music){Messages.messageReceived.disconnect(message);}
            if(config.midiPublisher){Messages.messageReceived.disconnect(midiMessage);Messages.unsubscribe(midiChannel);}
            blinders.forEach(function(b){Entities.editEntity(b.light,{type:"Light",intensity:0});});
            Entities.editEntity(config.zoneID,{type:"Zone",ambientLight:{ambientIntensity:0.08},keyLight:{intensity:0.08},haze:{hazeRange:280}});
        };
    }
