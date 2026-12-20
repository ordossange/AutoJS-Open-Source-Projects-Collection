"""Read-only saved-world/ATP verification; no credentials or library access."""
import gzip, json, pathlib, subprocess, hashlib
detail=json.loads(subprocess.check_output(['/usr/local/bin/docker','inspect','darkride-synology']))[0]
root=pathlib.Path(next(m['Source'] for m in detail['Mounts'] if m['Destination']=='/data'))
world=json.load(gzip.open(root/'entities/models.json.gz','rt'));entities={e['id']:e for e in world['Entities']}
maps=json.loads((root/'assets/map.json').read_text())
def asset(url):
    key=maps[url[4:]] if url.startswith('atp:/') else url[4:]
    content=(root/'assets/files'/key).read_bytes()
    assert hashlib.sha256(content).hexdigest()==key
    return content
def data(e):
    try:return json.loads(e.get('userData','{}'))
    except ValueError:return {}
report={'dataRoot':str(root),'rigs':[],'hub':[]}
for e in entities.values():
    m=data(e)
    if m.get('tag')=='darkride-lighting-registry-v2':
        asset(e['script']);report['hub'].append({'id':e['id'],'script':e['script'],'metadata':m})
    if m.get('tag')!='darkride-portable-rig-v1' or m.get('role')!='root':continue
    assert m.get('auto') and not e.get('serverScripts'),e['id']
    asset(e['script']);manifest=json.loads(asset(m['auto']['manifest']));journal=json.loads(asset(m['auto']['undo']))
    assert manifest['root']==e['id'] and journal['root']==e['id']
    assert len(set(f['id'] for f in manifest['fixtures']))==len(manifest['fixtures'])
    for f in manifest['fixtures']:
        p=entities[f['id']];assert p['type']=='Light' and p.get('visible') is False and p.get('intensity',1)==0,f['id']
    report['rigs'].append({'id':e['id'],'name':e['name'],'script':e['script'],'manifest':m['auto']['manifest'],'undo':m['auto']['undo'],
        'kind':manifest['kind'],'screen':manifest['screen'],'count':len(manifest['fixtures']),'fixtureIDs':[f['id'] for f in manifest['fixtures']]})
assert len(report['hub'])==1
assert sorted(r['count'] for r in report['rigs'])==[8,39]
report['containers']={}
for name in ['darkride-synology','shuffle-player-player-1']:
    d=json.loads(subprocess.check_output(['/usr/local/bin/docker','inspect',name]))[0]
    report['containers'][name]={'id':d['Id'],'started':d['State']['StartedAt']}
print(json.dumps(report,indent=2));print('PASS saved ATP scripts, journals, manifests, unique original IDs and 47 muted originals; one registry')
