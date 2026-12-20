"""Configured destinations only. Do not accept callback URLs from messages."""
import json
from urllib.parse import urlsplit
from urllib.request import Request, build_opener, HTTPRedirectHandler

class NoRedirect(HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl): return None

def post_json(url, body, headers=None, allow_loopback=False):
    parsed=urlsplit(url)
    local=allow_loopback and parsed.scheme=='http' and parsed.hostname in ('127.0.0.1','localhost','::1')
    if (parsed.scheme!='https' and not local) or not parsed.hostname or parsed.username or parsed.password:
        raise ValueError('destination requires HTTPS (loopback HTTP is test-only)')
    req=Request(url,data=json.dumps(body,ensure_ascii=False).encode(),headers={'Content-Type':'application/json',**(headers or {})})
    with build_opener(NoRedirect).open(req,timeout=10) as response:
        raw=response.read(2_000_001)
        if len(raw)>2_000_000:raise ValueError('response too large')
        return json.loads(raw) if raw else {}
