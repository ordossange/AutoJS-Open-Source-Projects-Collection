// Restore pre-convergence settings. Run in the installed domain with edit rights.
(function(){
    'use strict';
    Script.include(Script.resolvePath('Portable-Core.js'));
    Script.include(Script.resolvePath('Portable-Auto.js'));
    var A=PortableAuto,P=PortableRig,at=P.copy(MyAvatar.position),rotation=P.copy(MyAvatar.orientation);
    var roots=(Entities.findEntities(at,40000)||[]).filter(function(id){var p=A.read(id);return A.isRoot(p)&&A.meta(p).auto;});
    function next(){
        if(!roots.length){
            var key='darkride/portable-auto/personalDesk',personal=Settings.getValue(key,'');
            if(personal&&typeof ScriptDiscoveryService!=='undefined')ScriptDiscoveryService.stopScript(personal);Settings.setValue(key,'');
            (Entities.findEntities(MyAvatar.position,40000)||[]).forEach(function(id){var p=A.read(id);if(A.meta(p).tag===A.HUB&&!(Entities.getChildrenIDs(id)||[]).length){Entities.editEntity(id,{script:''});Entities.deleteEntity(id);}});
            MyAvatar.goToLocation(at,true,rotation);print('PAUTO UNDO OK');Script.stop();return;
        }
        var id=roots.shift(),p=A.read(id),m=A.meta(p);
        MyAvatar.goToLocation(p.position,true,p.rotation);
        Script.setTimeout(function(){A.download(m.auto.undo,function(e,j){
            if(e||j.root!==id){print('PAUTO UNDO ERROR '+(e||'Journal mismatch'));return;}
            // Stop local rendering before restoring shared illumination.
            Entities.editEntity(id,{type:'Box',script:'',serverScripts:''});
            Script.setTimeout(function(){
                var originalIDs=j.before.map(function(row){return row.id;});
                var additions=A.children(id).filter(function(p){var d=A.meta(p);return d.tag===P.TAG&&d.rig===m.rig&&d.role==='light'&&originalIDs.indexOf(p.id)<0;});
                additions.forEach(function(p){if(!p.locked&&!(Entities.getChildrenIDs(p.id)||[]).length)Entities.deleteEntity(p.id);});
                j.before.filter(function(row){return row.id!==id;}).forEach(function(row){Entities.editEntity(row.id,row.patch);});
                (j.extra||[]).forEach(function(row){Entities.editEntity(row.id,row.patch);});
                j.before.filter(function(row){return row.id===id;}).forEach(function(row){Entities.editEntity(row.id,row.patch);});
                // Only additions explicitly recorded by the journal can be removed.
                (j.created||[]).slice().reverse().forEach(function(created){var p=A.read(created),data=A.meta(p);if(data.tag===P.TAG&&!(Entities.getChildrenIDs(created)||[]).length)Entities.deleteEntity(created);});
                print('PAUTO UNDO restored '+id+' journal='+m.auto.undo);next();
            },1500);
        });},6000);
    }
    try{A.check();next();}catch(e){print('PAUTO UNDO ERROR '+e);}
})();
