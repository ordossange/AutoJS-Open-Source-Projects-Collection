"""Test-only authenticated report receiver; standard library, Python 3.10+.
Default loopback HTTP. For phone/cloud access, place behind HTTPS reverse proxy.
No model, no outbound messaging, no public listing of reports.
"""
import argparse
import hashlib
import hmac
import json
import os
from pathlib import Path
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

MAX_BYTES = 2_000_000
def valid_report(r):
    if not isinstance(r, dict) or r.get('schema') != 1 or r.get('source') != 'autojs6': return False
    if not isinstance(r.get('chat'), str) or not 0 < len(r['chat']) <= 80: return False
    import re
    if not isinstance(r.get('run'), str) or not re.fullmatch('[A-Z0-9]{2,12}', r['run']): return False
    if type(r.get('expected')) is not int or not 1 <= r['expected'] <= 200: return False
    if not isinstance(r.get('stopReason'), str) or len(r['stopReason']) > 500: return False
    screens = r.get('screens')
    if not isinstance(screens, list) or len(screens) > 10: return False
    return all(isinstance(s,dict) and isinstance(s.get('texts'),list) and len(s['texts'])<=1000 and all(isinstance(t,str) and len(t)<=4000 for t in s['texts']) for s in screens)

def make_handler(directory, token):
    class Handler(BaseHTTPRequestHandler):
        def setup(self):
            super().setup()
            self.connection.settimeout(10)
        def log_message(self, *args): pass
        def reply(self, code, body):
            data = json.dumps(body).encode()
            self.send_response(code)
            self.send_header('Content-Type', 'application/json')
            self.send_header('Cache-Control', 'no-store')
            self.send_header('Content-Length', str(len(data)))
            self.end_headers()
            self.wfile.write(data)
        def do_POST(self):
            if self.path != '/reports': return self.reply(404, {'error':'not_found'})
            if not hmac.compare_digest(self.headers.get('Authorization','').encode(), ('Bearer '+token).encode()): return self.reply(401, {'error':'unauthorized'})
            if self.headers.get_content_type() != 'application/json': return self.reply(415, {'error':'json_required'})
            try: length = int(self.headers.get('Content-Length','0'))
            except ValueError: return self.reply(400, {'error':'bad_length'})
            if not 0 < length <= MAX_BYTES: return self.reply(413, {'error':'bad_size'})
            raw = self.rfile.read(length)
            if len(raw) != length: return self.reply(400, {'error':'incomplete_body'})
            try: report = json.loads(raw)
            except (ValueError,UnicodeError): return self.reply(400, {'error':'invalid_json'})
            if not valid_report(report): return self.reply(400, {'error':'invalid_report'})
            digest = hashlib.sha256(raw).hexdigest()
            directory.mkdir(parents=True,exist_ok=True)
            # One receiver token represents one test owner. IDs are content hashes.
            dest = directory / (digest+'.json')
            existed = dest.exists()
            if not existed:
                import tempfile
                fd,tmp = tempfile.mkstemp(dir=directory,suffix='.tmp')
                try:
                    with os.fdopen(fd,'wb') as f: f.write(raw);f.flush();os.fsync(f.fileno())
                    os.replace(tmp,dest)
                finally:
                    if os.path.exists(tmp): os.unlink(tmp)
            self.reply(200 if existed else 201, {'accepted':True,'report_id':digest})
    return Handler

if __name__ == '__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--bind',default='127.0.0.1')
    parser.add_argument('--port',type=int,default=8765)
    parser.add_argument('--data',type=Path,default=Path('private-reports'))
    args=parser.parse_args()
    token=os.environ.get('WECHAT_PROBE_TOKEN','')
    if len(token)<32: parser.error('Set WECHAT_PROBE_TOKEN to a random secret of at least 32 characters.')
    server=ThreadingHTTPServer((args.bind,args.port),make_handler(args.data,token))
    print('Test receiver ready. Phone access requires an HTTPS reverse proxy. No report listing endpoint.')
    try: server.serve_forever()
    except KeyboardInterrupt: server.server_close()
