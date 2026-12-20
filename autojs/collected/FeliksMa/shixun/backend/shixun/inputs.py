"""File/API messages and raw phone reports are distinct input contracts."""
import json,re
from pathlib import Path

def load_messages(path):
    file=Path(path)
    if file.stat().st_size>2_000_000:raise ValueError('input exceeds 2 MB')
    value=json.loads(file.read_text(encoding='utf-8'))
    if not isinstance(value,dict) or value.get('schema')!=1 or not isinstance(value.get('messages'),list):raise ValueError('expected schema 1 message envelope')
    return value['messages']

def valid_report(r):
    if not isinstance(r,dict) or r.get('schema')!=1 or r.get('source')!='autojs6':return False
    if not isinstance(r.get('chat'),str) or not 0<len(r['chat'])<=80:return False
    if not isinstance(r.get('run'),str) or not re.fullmatch('[A-Z0-9]{2,12}',r['run']):return False
    if type(r.get('expected')) is not int or not 1<=r['expected']<=200:return False
    if not isinstance(r.get('stopReason'),str) or len(r['stopReason'])>500:return False
    screens=r.get('screens')
    return isinstance(screens,list) and len(screens)<=10 and all(isinstance(s,dict) and isinstance(s.get('texts'),list) and len(s['texts'])<=1000 and all(isinstance(t,str) and len(t)<=4000 for t in s['texts']) for s in screens)
