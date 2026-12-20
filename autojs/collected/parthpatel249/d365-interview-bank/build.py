import glob, os, subprocess, json, sys

ROOT = os.path.dirname(os.path.abspath(__file__))
PRELUDE = ('var TOPICS=[],QS=[];function T(meta,rows){meta.qs=[];rows.forEach(function(r,i){'
           'var rest=r.slice(2),s=rest.indexOf("S")>-1,a=rest.filter(function(x){return x!=="S"});'
           'if(a.length!==1)throw new Error("Bad row "+meta.code+" #"+(i+1));'
           'var o={id:meta.code+"-"+(i<9?"0":"")+(i+1),t:meta.id,d:r[0],q:r[1],a:a[0],s:s};'
           'meta.qs.push(o);QS.push(o)});TOPICS.push(meta)}\n')

data = PRELUDE + "\n".join(open(f, encoding="utf-8").read() for f in sorted(glob.glob(os.path.join(ROOT, "data", "*.js"))))
css = open(os.path.join(ROOT, "src", "styles.css"), encoding="utf-8").read() + "\n" + open(os.path.join(ROOT, "src", "scenes.css"), encoding="utf-8").read()
app = open(os.path.join(ROOT, "src", "app.js"), encoding="utf-8").read()
scenes = open(os.path.join(ROOT, "src", "audio.js"), encoding="utf-8").read() + "\n" + \
    open(os.path.join(ROOT, "src", "scenes.js"), encoding="utf-8").read() + "\n" + \
    open(os.path.join(ROOT, "src", "autoscene.js"), encoding="utf-8").read() + "\n" + "\n".join(
    open(f, encoding="utf-8").read() for f in sorted(glob.glob(os.path.join(ROOT, "data", "scenes", "*.js"))))
open(os.path.join(ROOT, "dist", "scenes.js"), "w", encoding="utf-8").write(scenes) if os.path.isdir(os.path.join(ROOT, "dist")) else None
tpl = open(os.path.join(ROOT, "src", "template.html"), encoding="utf-8").read()

os.makedirs(os.path.join(ROOT, "dist"), exist_ok=True)
open(os.path.join(ROOT, "dist", "data.js"), "w", encoding="utf-8").write(data)
open(os.path.join(ROOT, "dist", "app.js"), "w", encoding="utf-8").write(app)

# Validate data with node and print counts
check = data + r'''
var bad=[];QS.forEach(function(q){
  if(["E","M","H"].indexOf(q.d)<0)bad.push(q.id+" diff");
  if(typeof q.a!=="string"||q.a.length<80)bad.push(q.id+" answer");
  if(typeof q.q!=="string"||q.q.length<15)bad.push(q.id+" question");
  if(q.a.indexOf("${")>-1)bad.push(q.id+" template");
});
var ids={};TOPICS.forEach(function(t){if(ids[t.id])bad.push("dup topic "+t.id);ids[t.id]=1});
var by={E:0,M:0,H:0},s=0;QS.forEach(function(q){by[q.d]++;if(q.s)s++});
console.log(JSON.stringify({total:QS.length,topics:TOPICS.length,by:by,scenarios:s,
  perTopic:TOPICS.map(function(t){return t.code+":"+t.qs.length}),bad:bad}));
'''
open(os.path.join(ROOT, "dist", "check.js"), "w", encoding="utf-8").write(check)
r = subprocess.run(["node", os.path.join(ROOT, "dist", "check.js")], capture_output=True, text=True)
print(r.stdout or r.stderr)
for name in ("app.js", "scenes.js"):
    open(os.path.join(ROOT, "dist", name), "w", encoding="utf-8").write(app if name == "app.js" else scenes)
    r2 = subprocess.run(["node", "--check", os.path.join(ROOT, "dist", name)], capture_output=True, text=True)
    print(name, "syntax:", "OK" if r2.returncode == 0 else r2.stderr)

# scene sanity: every key referenced by an action exists in the scene markup
probe = r'''
global.window={};global.document={addEventListener:function(){}};global.localStorage={getItem:function(){return null},setItem:function(){}};
''' + data + "\nwindow.TOPICS=TOPICS;window.QS=QS;\n" + scenes + r'''
var bad=[];Object.keys(window.SCENES).forEach(function(id){var s=window.SCENES[id];if(s.build)s.build();var h=s.html();
  s.actions.forEach(function(a){var k=a[2];if(a[1]==="sfx"||a[1]==="say"||typeof k!=="string")return;
    if(h.indexOf('data-k="'+k+'"')<0)bad.push(id+" missing key "+k+" @"+a[0])});
  var N=s.narration||[],V=s.voice&&s.voice.segs||[];if(N.length&&V.length!==N.length)bad.push(id+" voice clips "+V.length+" != lines "+N.length);
  console.log(id,"actions",s.actions.length,"chapters",s.chapters.length,"authored dur",s.dur,"voice clips",V.length)});
console.log("scene problems:",JSON.stringify(bad));
'''
open(os.path.join(ROOT, "dist", "probe.js"), "w", encoding="utf-8").write(probe)
r3 = subprocess.run(["node", os.path.join(ROOT, "dist", "probe.js")], capture_output=True, text=True)
print(r3.stdout or r3.stderr)

html = tpl.replace("/*__CSS__*/", css).replace("/*__DATA__*/", data).replace("/*__SCENES__*/", scenes).replace("/*__APP__*/", app)
out = os.path.join(ROOT, "dist", "d365-interview-bank.html")
open(out, "w", encoding="utf-8").write(html)
print("wrote", out, len(html.encode("utf-8")), "bytes")

# Standalone page for static hosting (GitHub Pages etc.): a full document with its own head and base reset.
cut = html.index('<header class="bar">')
head, body = html[:cut], html[cut:]
head = head.replace('<meta name="claude:viewport-fit-sides" content="cover">\n', "")
icon = ("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 32 32'%3E%3Crect width='32' height='32' rx='7' fill='%230E6A5E'/%3E"
        "%3Cpath d='M6 9h7l5 7-5 7H6l5-7z' fill='white'/%3E%3Cpath d='M16 9h6l5 7-5 7h-6l5-7z' fill='white' opacity='.55'/%3E%3C/svg%3E")
standalone = (
    '<!doctype html>\n<html lang="en">\n<head>\n<meta charset="utf-8">\n'
    '<meta name="viewport" content="width=device-width, initial-scale=1, viewport-fit=cover">\n'
    '<meta property="og:title" content="D365 CRM Interview Bank">\n'
    '<meta property="og:description" content="305 Dynamics 365 CRM Functional and Lead Functional Consultant interview questions with model answers, easy to hard, plus animated answers with voice-over.">\n'
    '<meta property="og:type" content="website">\n<meta name="theme-color" content="#0E6A5E">\n'
    '<link rel="icon" href="' + icon + '">\n'
    '<style>:root{color-scheme:light;padding-top:env(safe-area-inset-top,0px);padding-bottom:env(safe-area-inset-bottom,0px)}'
    'body{margin:0;font:14px/1.4 system-ui,-apple-system,"Segoe UI",Roboto,sans-serif}img{max-width:100%}[hidden]{display:none!important}</style>\n'
    + head + '</head>\n<body>\n' + body + '\n</body>\n</html>\n')
site = os.path.join(ROOT, "index.html")
open(site, "w", encoding="utf-8").write(standalone)
print("wrote", site, len(standalone.encode("utf-8")), "bytes (standalone for static hosting)")
