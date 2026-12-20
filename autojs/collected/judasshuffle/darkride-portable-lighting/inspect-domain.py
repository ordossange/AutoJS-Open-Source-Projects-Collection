"""Read-only deployment inventory, safe to run over SSH stdin."""
import gzip, json, pathlib, subprocess, hashlib, urllib.request

detail = json.loads(subprocess.check_output(['/usr/local/bin/docker','inspect','darkride-synology']))[0]
mount = next(m for m in detail['Mounts'] if m['Destination']=='/data')
root = pathlib.Path(mount['Source'])
world = json.load(gzip.open(root/'entities/models.json.gz','rt'))
selected = []
for e in world['Entities']:
    raw=e.get('userData','')
    if 'darkride-portable-rig' in raw or 'darkride-lighting-registry' in raw or 'dance-hall-static' in raw or '/dr-screen' in e.get('sourceUrl',''):
        selected.append(e)
print(json.dumps({'dataRoot':str(root),'entities':selected},indent=2))
maps=json.loads((root/'assets/map.json').read_text())
print('MAPPINGS',json.dumps({k:v for k,v in maps.items() if 'portable' in k or 'shufflizer-lights' in k}))
for name in ['dr-screen.js','dr-screen-entity.js','music-features.js','music-telemetry.js']:
    data=urllib.request.urlopen('http://192.168.68.81:8001/'+name,timeout=10).read()
    print('WEB',name,hashlib.sha256(data).hexdigest())
