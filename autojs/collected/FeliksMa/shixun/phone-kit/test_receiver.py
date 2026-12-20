import hashlib,json,tempfile,threading,unittest
from pathlib import Path
from http.server import ThreadingHTTPServer
from urllib.request import Request,urlopen
from urllib.error import HTTPError
from receiver import make_handler

class ReceiverTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.tmp=tempfile.TemporaryDirectory();cls.token='test-only-'+('x'*40)
        cls.server=ThreadingHTTPServer(('127.0.0.1',0),make_handler(Path(cls.tmp.name),cls.token))
        cls.thread=threading.Thread(target=cls.server.serve_forever,daemon=True);cls.thread.start()
        cls.url='http://127.0.0.1:'+str(cls.server.server_port)+'/reports'
    @classmethod
    def tearDownClass(cls):
        cls.server.shutdown();cls.server.server_close();cls.thread.join();cls.tmp.cleanup()
    def post(self,raw,token=None):
        req=Request(self.url,data=raw,headers={'Authorization':'Bearer '+(token or self.token),'Content-Type':'application/json'})
        try:
            with urlopen(req,timeout=5) as r:return r.status,json.load(r)
        except HTTPError as e:return e.code,json.load(e)
    def test_roundtrip_and_retry(self):
        raw=json.dumps({'schema':1,'source':'autojs6','chat':'test','run':'A01','expected':1,'stopReason':'test','screens':[{'texts':['WXTEST-A01-001']}]}).encode()
        code,body=self.post(raw);self.assertEqual(code,201);self.assertEqual(body['report_id'],hashlib.sha256(raw).hexdigest())
        self.assertEqual(self.post(raw)[0],200)
        self.assertEqual(len(list(Path(self.tmp.name).glob('*.json'))),1)
        self.assertEqual(next(Path(self.tmp.name).glob('*.json')).read_bytes(),raw)
    def test_unauthorized(self):self.assertEqual(self.post(b'{}','wrong')[0],401)
    def test_invalid(self):self.assertEqual(self.post(b'{')[0],400)
    def test_wrong_schema(self):self.assertEqual(self.post(b'{}')[0],400)
    def test_oversized(self):self.assertEqual(self.post(b' '*2000001)[0],413)

if __name__=='__main__':unittest.main()
