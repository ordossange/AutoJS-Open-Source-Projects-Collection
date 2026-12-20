// One-time installer/update. No player reload, second stream or zone changes.
(function(){
    'use strict';
    Script.include(Script.resolvePath('Portable-Core.js'));
    Script.include(Script.resolvePath('Auto-Package.js'));
    Script.include(Script.resolvePath('Portable-Auto.js'));
    var P=PortableRig,A=PortableAuto,queue=[],results=[],index=0,targetIndex=0,screenSource=Settings.getValue('darkride/shufflizer/musicPublisherEntity','');
    var at=P.copy(MyAvatar.position),facing=P.copy(MyAvatar.orientation),targets=typeof PortableInstallTargets==='undefined'?[]:PortableInstallTargets;
    function log(s){print('PAUTO INSTALL '+s);}
    function finish(error){
        if(error){log('ERROR '+error);return;}
        MyAvatar.goToLocation(at,true,facing);
        installHub(function(e,id){if(e){log('HUB ERROR '+e);return;}
            log('OK '+JSON.stringify({hub:id,rigs:results.map(function(r){return {id:r.id,client:r.client,undo:r.undo,lights:r.manifest.fixtures.length};})}));
            Script.stop();
        });
    }
    function installHub(done){
        A.upload(PortableAssets.launcher,'.js',function(e,raw,launcher){if(e){done(e);return;}
            var source=PortableAssets.hub.replace('"__LAUNCHER__"',JSON.stringify(launcher));
            A.upload(source,'.js',function(e,raw,client){if(e){done(e);return;}
                var ids=Entities.findEntities(MyAvatar.position,40000)||[],existing=ids.filter(function(id){return A.meta(A.read(id)).tag===A.HUB;});
                if(existing.length>1){done(Error('Multiple lighting registries found'));return;}
                var data={tag:A.HUB,v:2,roots:results.map(function(r){return r.id;}),launcher:launcher};
                var properties={type:'Box',name:'DarkRide Lighting Registry',position:at,dimensions:{x:32768,y:32768,z:32768},
                    visible:false,collisionless:true,dynamic:false,ignorePickIntersection:true,script:client,userData:JSON.stringify(data)};
                var id=existing[0];if(id)Entities.editEntity(id,properties);else id=Entities.addEntity(properties,'domain');
                var personal=PortableAssets.personal.replace('"__PERSONAL_CONFIG__"',JSON.stringify(JSON.stringify({hub:String(id),script:client})));
                A.upload(personal,'.js',function(e,raw,url){
                    if(e){done(e);return;}
                    if(typeof ScriptDiscoveryService==='undefined'){done(Error('Personal script installation API is unavailable; automatic lights remain installed'));return;}
                    var key='darkride/portable-auto/personalDesk',previous=Settings.getValue(key,'');
                    if(previous&&previous!==url)ScriptDiscoveryService.stopScript(previous);
                    Settings.setValue(key,url);ScriptDiscoveryService.loadOneScript(url);done(null,id);
                });
            });
        });
    }
    function hall(p,done){
        var data=A.meta(p),all=(Entities.findEntities(MyAvatar.position,200)||[]).map(A.read).filter(function(f){return f.type==='Light'&&A.meta(f).rig===data.rig&&f.parentID===p.parentID;});
        if(!data.shufflizerLights||!data.shufflizerLights.journal){done(Error('Install the proven hall auto lights before adopting its choreography'));return;}
        A.download(data.shufflizerLights.journal,function(e,journal){if(e){done(e);return;}
            var originals={};journal.fixtures.forEach(function(f){originals[f.id]=f;});
            var d=P.defaults();d.name='Dance Hall';d.music=true;d.palette.enabled=false;
            d.rings.forEach(function(r,i){r.count=i?2:8;r.mode='original';r.power=1;r.spin=0;r.cookie='';});
            var screen=data.music.source,sp=A.read(screen);
            if(sp.type!=='Web'){done(Error('Playing hall Web screen is unavailable'));return;}
            var manifest={v:2,kind:'hall',screen:screen,fixtures:all.map(function(f){
                var original=originals[f.id],md=A.meta(f),sweep=original?original.sweep:md.sweep,properties=original?P.copy(original.properties):A.fixture(f);
                var floor=data.lightIDs.indexOf(f.id),wall=data.wallIDs.indexOf(f.id),audience=data.blinderIDs.indexOf(f.id)>=0;
                if(audience)properties.intensity=42;
                return {id:f.id,name:f.name,ring:floor>=0?0:wall>=0?1:null,index:floor>=0?floor:wall>=0?wall:0,properties:properties,sweep:sweep||null,audience:audience,cookie:''};
            })};
            if(manifest.fixtures.length!==39){done(Error('Expected 39 established hall fixtures; found '+manifest.fixtures.length));return;}
            A.upload(PortableAssets.bridge,'.js',function(e,raw,bridge){if(e){done(e);return;}
                A.install({root:p.id,definition:d,manifest:manifest,extraBefore:[{id:screen,patch:{type:'Web',script:sp.script||''}}],screenPatch:{id:screen,patch:{type:'Web',script:bridge}}},done);
            });
        });
    }
    function scan(){
        var found=Entities.findEntities(MyAvatar.position,40000)||[];
        found.forEach(function(id){var p=A.read(id),m=A.meta(p);
            if(p.type==='Web'&&/\/dr-screen(?:[?#]|$)/.test(p.sourceUrl||''))screenSource=p.id;
            if((A.isRoot(p)||m.fixture==='Rig Controller'&&m.rig==='dance-hall-static-v2')&&!queue.some(function(q){return q.id===p.id;}))queue.push(p);
        });
    }
    function next(){
        if(index>=queue.length){
            if(targetIndex<targets.length){var target=targets[targetIndex++];MyAvatar.goToLocation(target.position,true,target.rotation);Script.setTimeout(function(){scan();next();},7000);return;}
            finish();return;
        }
        var p=queue[index++],m=A.meta(p);log('UPDATING '+p.name+' '+p.id);
        if(p.position&&Vec3.distance(p.position,MyAvatar.position)>150){
            MyAvatar.goToLocation(p.position,true,p.rotation);index--;Script.setTimeout(function(){queue[index]=A.read(p.id);next();},7000);return;
        }
        function done(e,r){if(e){finish(e);return;}results.push(r);log('RIG OK '+r.id+' lights='+r.manifest.fixtures.length+' undo='+r.undo);next();}
        if(m.rig==='dance-hall-static-v2'){hall(p,done);return;}
        var d=P.unpack(m.definition);d.music=true;
        if(m.auto){A.download(m.auto.manifest,function(e,manifest){if(e){done(e);return;}A.install({root:p.id,definition:d,manifest:manifest,screen:manifest.screen},done);});}
        else A.install({root:p.id,definition:d,anchor:{position:p.position,rotation:p.rotation},screen:screenSource},done);
    }
    // Saved-world positions let the initial migration visit old distant roots
    // automatically. Each is processed while its original fixtures are loaded.
    try{A.check();scan();next();}catch(e){finish(e);}
})();
