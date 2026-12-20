import json,tempfile,threading,unittest
from pathlib import Path
from http.server import BaseHTTPRequestHandler,ThreadingHTTPServer
from urllib.request import Request,urlopen
from urllib.error import HTTPError
from shixun.api import make_server
from shixun.pipeline import Pipeline
from shixun.analyzers import RulesAnalyzer,HttpJsonAnalyzer
from shixun.notifiers import WebhookNotifier,FileNotifier
from .test_pipeline import message,NOW

class HttpIntegrationTests(unittest.TestCase):
    def test_external_input_model_gateway_and_webhook(self):
        delivered=[];model_calls=[]
        class External(BaseHTTPRequestHandler):
            def log_message(self,*args):pass
            def do_POST(self):
                body=json.loads(self.rfile.read(int(self.headers['Content-Length'])))
                if self.path=='/analyze':
                    model_calls.append(body);result={'decisions':RulesAnalyzer().analyze(body['pending'],body['context'],body['existing_tasks'])}
                elif self.path=='/notify':
                    delivered.append((body,self.headers.get('Idempotency-Key')));result={'accepted':True}
                else:self.send_error(404);return
                raw=json.dumps(result).encode();self.send_response(200);self.send_header('Content-Length',str(len(raw)));self.end_headers();self.wfile.write(raw)
        external=ThreadingHTTPServer(('127.0.0.1',0),External);thread=threading.Thread(target=external.serve_forever,daemon=True);thread.start()
        base='http://127.0.0.1:'+str(external.server_port)
        with tempfile.TemporaryDirectory() as tmp:
            pipeline=Pipeline(Path(tmp)/'db',HttpJsonAnalyzer(base+'/analyze',allow_loopback=True),WebhookNotifier(base+'/notify',enabled=True,allow_loopback=True),{'allowed_accounts':['demo']})
            api=make_server(pipeline,'x'*40,'demo',port=0);worker=threading.Thread(target=api.serve_forever,daemon=True);worker.start()
            endpoint='http://127.0.0.1:'+str(api.server_port)
            try:
                req=Request(endpoint+'/v1/messages',data=json.dumps({'schema':1,'messages':[message()]}).encode(),headers={'Authorization':'Bearer '+'x'*40,'Content-Type':'application/json'})
                with urlopen(req,timeout=5) as r:self.assertEqual(json.load(r)['accepted'],1)
                result=pipeline.run_once(NOW);self.assertEqual(result['sent'],1)
                self.assertEqual(len(model_calls),1);self.assertEqual(len(delivered),1)
                self.assertEqual(delivered[0][0]['id'],delivered[0][1])
                self.assertEqual(delivered[0][0]['coverage'],'unknown')
                with self.assertRaises(HTTPError) as e:urlopen(endpoint+'/v1/state',timeout=5)
                self.assertEqual(e.exception.code,401)
            finally:api.shutdown();api.server_close();worker.join();pipeline.close()
        external.shutdown();external.server_close();thread.join()
    def test_live_webhook_requires_enable(self):
        with self.assertRaises(RuntimeError):WebhookNotifier('https://example.invalid').deliver({'id':'fake'})

if __name__=='__main__':unittest.main()
