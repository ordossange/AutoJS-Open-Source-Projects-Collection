// Shared, dependency-free ES5 geometry and validation. No world changes here.
(function (root) {
    "use strict";
    var P={}, TAU=Math.PI*2;
    P.TAG="darkride-portable-rig-v1";
    P.CHANNEL="darkride.portable-rig.control.v1";
    P.VERSION="portable-v2-auto";
    // Raw JS can be loaded by Script, but raw HTML is text/plain in Chromium.
    // Route this repository's menu/icon to its matching GitHub Pages site.
    P.webAsset=function(url){return String(url).replace(/^https:\/\/raw\.githubusercontent\.com\/judasshuffle\/darkride-portable-lighting\/(?:refs\/heads\/)?main\/(Portable-Desk\.(?:html|svg))$/, "https://judasshuffle.github.io/darkride-portable-lighting/$1");};
    P.copy=function(x){return JSON.parse(JSON.stringify(x));};
    P.clamp=function(x,a,b){return Math.max(a,Math.min(b,x));};
    P.number=function(x,a,b){return typeof x==="number"&&isFinite(x)&&x>=a&&x<=b;};
    P.empty=function(){return [null,null,null,null,null,null,null,null];};
    P.bytes=function(s){var n=0;for(var i=0;i<s.length;i++){var c=s.charCodeAt(i);if(c<128)n++;else if(c<2048)n+=2;else if(c>=55296&&c<=56319&&i+1<s.length&&s.charCodeAt(i+1)>=56320&&s.charCodeAt(i+1)<=57343){n+=4;i++;}else n+=3;}return n;};
    P.paletteDefault=function(name){
        var sets={disco:["#7c00ff","#ff008c","#004cff","#00ddff","#00ff60","#ff9900","#ff1600","#ffffff"],
            neon:["#ff008c","#00ffff","#7300ff","#00ff60","#ff008c","#00ffff","#7300ff","#ffffff"],
            theatre:["#ff7900","#ffb347","#ff3300","#c01050","#ff7900","#ffb347","#ff3300","#ffffff"]};
        var colors=sets[name]||sets.disco;
        return {enabled:true,distribution:"both",cycle:false,period:6,fade:.7,slots:colors.map(function(c,i){return {color:c,enabled:i<7};})};
    };
    P.validatePalette=function(p){
        if(!p||typeof p.enabled!=="boolean"||["ring","alternate","both"].indexOf(p.distribution)<0||typeof p.cycle!=="boolean"||
            !P.number(p.period,2,120)||!P.number(p.fade,.2,10)||p.fade>p.period*.8||!Array.isArray(p.slots)||p.slots.length!==8)throw Error("Invalid palette: eight slots, at least one enabled; fade must be no more than 80% of hold time.");
        var slots=p.slots.map(function(s){if(!s||typeof s.enabled!=="boolean"||typeof s.color!=="string"||!/^#[0-9a-f]{6}$/i.test(s.color))throw Error("Invalid palette swatch.");return {color:s.color.toLowerCase(),enabled:s.enabled};});
        if(!slots.some(function(s){return s.enabled;}))throw Error("Keep at least one palette colour enabled.");
        return {enabled:p.enabled,distribution:p.distribution,cycle:p.cycle,period:Math.round(p.period*1000)/1000,fade:Math.round(p.fade*1000)/1000,slots:slots};
    };
    P.defaults=function(){return {v:1,name:"My portable rig",music:true,rings:[
        {enabled:true,count:6,rx:4,rz:4,height:3,offset:0,mode:"sweep",pan:0,tilt:-45,speed:12,spread:180,tiltSpread:0,power:3,diameter:3,cookie:"",spin:0,color:"#77edd2"},
        {enabled:true,count:6,rx:3,rz:3,height:5,offset:30,mode:"orbit",pan:0,tilt:-55,speed:-8,spread:180,tiltSpread:0,power:3,diameter:3,cookie:"",spin:0,color:"#f58bc3"}
    ],controls:[P.empty(),P.empty()],palette:P.paletteDefault("disco")};};
    P.validate=function(d){
        if(!d||d.v!==1||typeof d.name!=="string"||typeof d.music!=="boolean"||!Array.isArray(d.rings)||d.rings.length!==2)throw Error("Invalid rig preset (version 1 required).");
        var legacy=P.paletteDefault("disco");legacy.enabled=false;
        var out={v:1,name:d.name.trim().slice(0,40)||"Portable rig",music:d.music,rings:[],controls:[],palette:P.validatePalette(d.palette===undefined||d.palette===null?legacy:d.palette)};
        var limits={count:[1,16],rx:[0.5,30],rz:[0.5,30],height:[-10,30],offset:[0,360],pan:[-180,180],tilt:[-90,90],speed:[-60,60],spread:[0,180],tiltSpread:[0,60],power:[0,16],diameter:[0.5,16]};
        d.rings.forEach(function(r,i){
            if(!r||typeof r.enabled!=="boolean"||["static","sweep","orbit","original"].indexOf(r.mode)<0||typeof r.color!=="string"||!/^#[0-9a-f]{6}$/i.test(r.color))throw Error("Invalid ring "+(i+1));
            var cookie=r.cookie===undefined?"":r.cookie,spin=r.spin===undefined?0:r.spin;
            if(typeof cookie!=="string"||cookie.length>240||(cookie&&!/^(https?:\/\/|atp:)/i.test(cookie))||!P.number(spin,-180,180))throw Error("Invalid cookie URL or rotation speed.");
            var n={enabled:r.enabled,mode:r.mode,color:r.color.toLowerCase(),cookie:cookie,spin:spin};
            Object.keys(limits).forEach(function(k){var b=limits[k];if(!P.number(r[k],b[0],b[1])||(k==="count"&&r[k]%1))throw Error("Ring "+(i+1)+": invalid "+k);n[k]=Math.round(r[k]*1000)/1000;});
            out.rings.push(n);
            var a=d.controls&&d.controls[i]||P.empty();
            if(!Array.isArray(a)||a.length!==8||a.some(function(v){return v!==null&&!P.number(v,0,1);}))throw Error("Invalid control values.");
            out.controls.push(a.map(function(v){return v===null?null:Math.round(v*10000)/10000;}));
        });return out;
    };
    P.pack=function(d){var a=d.palette;return {n:d.name,m:d.music,r:d.rings.map(function(r){return [r.enabled?1:0,r.count,r.rx,r.rz,r.height,r.offset,r.mode,r.pan,r.tilt,r.speed,r.spread,r.tiltSpread,r.power,r.diameter,r.color,r.cookie,r.spin];}),c:d.controls,p:a?[a.enabled,a.distribution,a.cycle,a.period,a.fade,a.slots.map(function(s){return [s.color,s.enabled];})]:null};};
    P.unpack=function(p){var a=p.p;return P.validate({v:1,name:p.n,music:p.m,rings:p.r.map(function(a){return {enabled:!!a[0],count:a[1],rx:a[2],rz:a[3],height:a[4],offset:a[5],mode:a[6],pan:a[7],tilt:a[8],speed:a[9],spread:a[10],tiltSpread:a[11],power:a[12],diameter:a[13],color:a[14],cookie:a[15],spin:a[16]};}),controls:p.c,palette:a?{enabled:a[0],distribution:a[1],cycle:a[2],period:a[3],fade:a[4],slots:a[5].map(function(s){return {color:s[0],enabled:s[1]};})}:null});};
    P.paletteColor=function(d,ri,index,shift){
        var p=d.palette;if(!p||!p.enabled)return d.rings[ri].color;
        var colors=p.slots.filter(function(s){return s.enabled;}).map(function(s){return s.color;});
        var before=ri&&d.rings[0].enabled?d.rings[0].count:0,total=P.total(d);
        var slot=p.distribution==="ring"?ri:p.distribution==="alternate"?index+ri:Math.floor((before+index)*colors.length/Math.max(1,total));
        return colors[((slot+(shift||0))%colors.length+colors.length)%colors.length];
    };
    // Equal ARC-LENGTH spacing, not equal parameter angles on a stretched ellipse.
    // Built only on layout changes; no sampling in the animation loop.
    P.positions=function(r){
        if(!r.enabled)return [];
        var samples=720,points=[],total=0,offset=r.offset*Math.PI/180;
        for(var j=0;j<=samples;j++){
            var a=offset+TAU*j/samples,p={x:r.rx*Math.cos(a),y:r.height,z:r.rz*Math.sin(a)};
            if(j){var prev=points[j-1];total+=Math.sqrt(Math.pow(p.x-prev.x,2)+Math.pow(p.z-prev.z,2));}
            p.distance=total;points.push(p);
        }
        var result=[],cursor=1;
        for(var i=0;i<r.count;i++){
            var distance=total*i/r.count;
            while(cursor<samples&&points[cursor].distance<distance)cursor++;
            var a=points[cursor-1],b=points[cursor],t=(distance-a.distance)/(b.distance-a.distance);
            result.push({x:a.x+(b.x-a.x)*t,y:r.height,z:a.z+(b.z-a.z)*t});
        }return result;
    };
    P.color=function(hex,turn){
        var r=parseInt(hex.slice(1,3),16)/255,g=parseInt(hex.slice(3,5),16)/255,b=parseInt(hex.slice(5,7),16)/255;
        var hi=Math.max(r,g,b),lo=Math.min(r,g,b),d=hi-lo,h=0;
        if(d)h=(hi===r?(g-b)/d+(g<b?6:0):hi===g?(b-r)/d+2:(r-g)/d+4)/6;
        h=((h+(turn||0))%1+1)%1;var s=hi?d/hi:0,i=Math.floor(h*6),f=h*6-i,p=hi*(1-s),q=hi*(1-f*s),t=hi*(1-(1-f)*s);
        var a=[[hi,t,p],[q,hi,p],[p,hi,t],[p,q,hi],[t,p,hi],[hi,p,q]][i%6];
        return {red:Math.round(a[0]*255),green:Math.round(a[1]*255),blue:Math.round(a[2]*255)};
    };
    P.direction=function(pan,tilt){var a=pan*Math.PI/180,b=tilt*Math.PI/180;return {x:Math.sin(a)*Math.cos(b),y:Math.sin(b),z:Math.cos(a)*Math.cos(b)};};
    P.cutoff=function(diameter){return Math.atan(diameter/12)*180/Math.PI;}; // diameter at 6m, not an invented floor intersection
    P.total=function(d){return d.rings.reduce(function(n,r){return n+(r.enabled?r.count:0);},0);};
    if(typeof module!=="undefined"&&module.exports)module.exports=P;else root.PortableRig=P;
}(this));
