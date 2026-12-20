"""Small authenticated test API. Put behind HTTPS for remote use."""
import hmac,json
from http.server import BaseHTTPRequestHandler,ThreadingHTTPServer

def make_server(pipeline,token,raw_account,bind='127.0.0.1',port=8765):
    if len(token)<32:raise ValueError('API token must have at least 32 characters')
    class Handler(BaseHTTPRequestHandler):
        def setup(self):super().setup();self.connection.settimeout(10)
        def log_message(self,*args):pass
        def reply(self,code,value):
            raw=json.dumps(value,ensure_ascii=False).encode();self.send_response(code)
            self.send_header('Content-Type','application/json; charset=utf-8');self.send_header('Content-Length',str(len(raw)));self.send_header('Cache-Control','no-store');self.end_headers();self.wfile.write(raw)
        def auth(self):return hmac.compare_digest(self.headers.get('Authorization','').encode(),('Bearer '+token).encode())
        def do_GET(self):
            if not self.auth():return self.reply(401,{'error':'unauthorized'})
            if self.path=='/v1/state':return self.reply(200,pipeline.state())
            self.reply(404,{'error':'not_found'})
        def do_POST(self):
            if not self.auth():return self.reply(401,{'error':'unauthorized'})
            if self.path not in ('/v1/messages','/reports'):return self.reply(404,{'error':'not_found'})
            if self.headers.get_content_type()!='application/json':return self.reply(415,{'error':'json_required'})
            try:length=int(self.headers.get('Content-Length','0'))
            except ValueError:return self.reply(400,{'error':'bad_length'})
            if not 0<length<=2_000_000:return self.reply(413,{'error':'bad_size'})
            try:
                raw=self.rfile.read(length)
                if len(raw)!=length:raise ValueError('incomplete body')
                if self.path=='/reports':result=pipeline.ingest_raw_report(raw,raw_account)
                else:
                    body=json.loads(raw)
                    if not isinstance(body,dict) or body.get('schema')!=1:raise ValueError('invalid schema')
                    result=pipeline.ingest(body.get('messages'))
            except PermissionError:return self.reply(403,{'error':'scope_denied'})
            except (ValueError,TypeError,UnicodeError):return self.reply(400,{'error':'invalid_input'})
            self.reply(200,result)
    return ThreadingHTTPServer((bind,port),Handler)
