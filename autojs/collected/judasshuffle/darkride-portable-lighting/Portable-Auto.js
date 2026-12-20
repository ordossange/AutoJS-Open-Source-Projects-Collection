// Installation and persistent rig editing. Domain edits use native permissions;
// network messages never grant edit access or carry arbitrary entity commands.
(function(root){
    "use strict";
    var A={},P=PortableRig;
    A.HUB='darkride-lighting-registry-v2';
    A.read=function(id){var p=Entities.getEntityProperties(id);p.id=String(id);return p;};
    A.meta=function(p){try{return JSON.parse(p.userData||'{}');}catch(e){return {};}};
    A.isRoot=function(p){var m=A.meta(p);return m.tag===P.TAG&&m.role==='root';};
    A.check=function(){if(Entities.canRez&&!Entities.canRez())throw Error('Domain edit/rez permission is required.');};
    A.upload=function(text,ext,callback){
        Assets.uploadData(text,function(url,hash){if(!url||!hash){callback(Error('ATP upload failed'));return;}
            var path='/portable-lighting/v2/'+hash+ext;
            Assets.setMapping(path,hash,function(e){callback(e?Error(String(e)):null,'atp:'+hash,'atp:'+path);});
        });
    };
    A.download=function(url,cb){Assets.downloadData(url,function(raw,e){try{if(e&&e.errorMessage)throw Error(e.errorMessage);cb(null,JSON.parse(raw));}catch(error){cb(error);}});};
    A.metadata=function(m,d,state){
        var out=P.copy(m);delete out.publisher;delete out.heartbeat;delete out.live;
        out.definition=P.pack(P.validate(d));out.state=state||m.state||{blackout:false,paused:false};
        if(P.bytes(JSON.stringify(out))>1380)throw Error('Rig settings exceed the domain packet budget; shorten custom URLs/name.');
        return out;
    };
    A.save=function(id,d,state){
        A.check();var p=A.read(id),m=A.meta(p);
        if(!A.isRoot(p)||p.locked||!m.auto)throw Error('Rig is unavailable, locked or needs automatic installation.');
        var out=A.metadata(m,d,state);Entities.editEntity(id,{type:'Box',name:'Portable Rig · '+d.name,userData:JSON.stringify(out)});
        return out;
    };
    A.fields=['type','parentID','localPosition','localRotation','dimensions','registrationPoint','isSpotlight','color','intensity','falloffRadius','exponent','cutoff','visible','canCastShadow','renderWithZones','renderLayer','billboardMode'];
    A.fixture=function(p){var out={};A.fields.forEach(function(k){if(p[k]!==undefined)out[k]=P.copy(p[k]);});return out;};
    A.children=function(id){var all=[],seen={},owner=String(id);function visit(id){if(seen[id])throw Error('Cyclic rig hierarchy');seen[id]=true;
        (Entities.getChildrenIDs(id)||[]).forEach(function(child){var p=A.read(child);
            if((p.localEntity===true||p.entityHostType==='local')&&A.meta(p).autoRig===owner)return;
            all.push(p);visit(child);});}visit(id);return all;};
    A.install=function(options,done){
        A.check();var root=options.root||null,old=root?A.read(root):null,m=old?A.meta(old):{},d=P.validate(options.definition),created=[],finished=false;
        if(old&&old.locked)throw Error('Rig is locked.');
        var rig=m.tag===P.TAG?m.rig:'auto-'+Date.now().toString(36)+'-'+Math.random().toString(36).slice(2,9);
        var manifest=options.manifest?P.copy(options.manifest):{v:2,kind:'rings',screen:options.screen||'',fixtures:[]},before=[];
        var committing=false;
        function fail(error){if(finished)return;finished=true;
            if(!committing)created.slice().reverse().forEach(function(id){if(!(Entities.getChildrenIDs(id)||[]).length)Entities.deleteEntity(id);});
            done(error);
        }
        function capture(p){var patch={type:p.type,name:p.name,script:p.script||'',serverScripts:p.serverScripts||'',userData:p.userData||'',dimensions:p.dimensions,visible:p.visible};
            if(p.type==='Light'){patch.intensity=p.intensity;patch.visible=p.visible!==false;}
            before.push({id:p.id,patch:patch});}
        if(old)capture(old);
        try{
            if(!root){
                root=Entities.addEntity({type:'Box',name:'Portable Rig · '+d.name,position:options.anchor.position,rotation:options.anchor.rotation,
                    dimensions:{x:.02,y:.02,z:.02},visible:false,collisionless:true,dynamic:false,ignorePickIntersection:true,
                    userData:JSON.stringify({tag:P.TAG,rig:rig,role:'root'})},'domain');
                if(!root||String(root)==='{00000000-0000-0000-0000-000000000000}')throw Error('Could not create rig anchor');created.push(root);
            }
            root=String(root);manifest.root=root;manifest.v=2;
            if(manifest.kind==='rings'){
                var existing={};(old?A.children(root):[]).forEach(function(p){var data=A.meta(p);
                    if(p.type!=='Light'||data.tag!==P.TAG||data.rig!==rig||data.role!=='light'||p.locked||(Entities.getChildrenIDs(p.id)||[]).length)throw Error('Rig contains locked or unmanaged descendants');
                    capture(p);existing[data.ring+':'+data.index]=p;
                });
                manifest.fixtures=[];
                d.rings.forEach(function(r,ri){P.positions(r).forEach(function(source,index){
                    var prior=existing[ri+':'+index],dir=P.direction(Math.atan2(-source.x,-source.z)*180/Math.PI+r.pan,r.tilt);
                    var p={type:'Light',parentID:root,localPosition:source,localRotation:Quat.rotationBetween({x:0,y:0,z:-1},dir),dimensions:{x:80,y:80,z:80},
                        isSpotlight:true,color:P.color(P.paletteColor(d,ri,index,0),0),intensity:r.power,falloffRadius:prior?prior.falloffRadius:2,exponent:2,cutoff:P.cutoff(r.diameter),visible:true,canCastShadow:false};
                    var id=prior&&prior.id,name=d.name+' · Ring '+(ri+1)+' Light '+('0'+(index+1)).slice(-2);
                    if(!id){var initial=P.copy(p);initial.intensity=0;initial.visible=false;initial.name=name;
                        initial.collisionless=true;initial.ignorePickIntersection=true;
                        initial.userData=JSON.stringify({tag:P.TAG,rig:rig,role:'light',ring:ri,index:index,cookie:r.cookie});
                        id=Entities.addEntity(initial,'domain');if(!id)throw Error('Could not create fixture');created.push(id);}
                    // This engine reads cookie from fixture metadata.
                    p.userData=JSON.stringify({cookie:r.cookie});
                    manifest.fixtures.push({id:String(id),name:name,ring:ri,index:index,properties:p,cookie:r.cookie});
                });});
            }else{
                manifest.fixtures.forEach(function(f){var p=A.read(f.id);if(p.type!=='Light'||p.locked)throw Error('Fixture unavailable/locked: '+f.name);capture(p);});
            }
            // The first undo journal remains immutable across updates.
            var journal={v:2,root:root,created:created,before:before,extra:options.extraBefore||[],at:new Date().toISOString()};
            function proceed(undo){
                A.upload(JSON.stringify(manifest),'.json',function(e,url){if(e){fail(e);return;}
                    var cfg={root:root},source=PortableAssets.client.replace('"__RIG_CONFIG__"',JSON.stringify(JSON.stringify(cfg)));
                    A.upload(source,'.js',function(e,raw,client){if(e){fail(e);return;}
                        var data={tag:P.TAG,role:'root',rig:rig,version:P.VERSION,auto:{manifest:url,undo:undo,kind:manifest.kind,active:true},definition:P.pack(d),state:m.state||{blackout:false,paused:false}};
                        try{data=A.metadata(data,d,data.state);}catch(e){fail(e);return;}
                        // Stop shared animation first. Do not turn on local copies
                        // until every original's mute is observed in the viewer.
                        committing=true;Entities.editEntity(root,{type:'Box',serverScripts:''});
                        Script.setTimeout(function(){
                            before.forEach(function(row){if(row.patch.type==='Light')Entities.editEntity(row.id,{type:'Light',visible:false,intensity:0});});
                            manifest.fixtures.forEach(function(f){Entities.editEntity(f.id,{type:'Light',visible:false,intensity:0});});
                            var patch={type:'Box',name:'Portable Rig · '+d.name,script:client,serverScripts:'',userData:JSON.stringify(data),dimensions:{x:32768,y:32768,z:32768}};
                            if(options.anchor&&manifest.kind==='rings'){patch.position=options.anchor.position;patch.rotation=options.anchor.rotation;}
                            if(options.screenPatch)Entities.editEntity(options.screenPatch.id,options.screenPatch.patch);
                            Entities.editEntity(root,patch);
                            var checks=0,watch=Script.setInterval(function(){
                                var live=A.read(root),md=A.meta(live);
                                if(live.script===client&&!live.serverScripts&&md.auto&&md.auto.manifest===url&&manifest.fixtures.every(function(f){var p=A.read(f.id);return p.type==='Light'&&p.visible===false&&p.intensity===0;})){
                                    Script.clearInterval(watch);finished=true;done(null,{id:root,rig:rig,manifest:manifest,metadata:data,client:client,undo:undo,created:created});
                                }else if(++checks>=12){Script.clearInterval(watch);fail(Error('Installation edits not confirmed; run Auto-Undo.js to restore the saved journal.'));}
                            },1000);
                        },1600);
                    });
                });
            }
            if(m.auto&&m.auto.undo)proceed(m.auto.undo);
            else A.upload(JSON.stringify(journal),'.json',function(e,url){if(e)fail(e);else proceed(url);});
        }catch(e){fail(e);}
    };
    root.PortableAuto=A;
}(this));
