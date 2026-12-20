// A trusted personal script installed by the one-time installer. DarkRide
// intentionally denies MIDI hardware access to world/entity scripts.
// This script waits for the exact installed registry in its matching domain.
(function(){
    /*__DESK__*/
    var config=JSON.parse("__PERSONAL_CONFIG__"),cleanup=null,timer=null;
    function leave(){if(cleanup)cleanup();cleanup=null;}
    function tick(){
        var p=Entities.getEntityProperties(config.hub,['script']);
        if(p.script!==config.script||!Entities.canRez()){leave();return;}
        if(!cleanup){cleanup=makeDesk();print('PAUTO PERSONAL DESK READY '+config.hub);}
    }
    timer=Script.setInterval(tick,2000);
    Script.scriptEnding.connect(function(){leave();if(timer!==null)Script.clearInterval(timer);timer=null;});
    if(typeof Window!=='undefined'&&Window.domainChanged&&Window.domainChanged.connect)Window.domainChanged.connect(leave);
    tick();
})();
