# -*- coding: utf-8 -*-
import urllib.request, urllib.error, json

opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))


def probe(method, url, token=None):
    req = urllib.request.Request(url, method=method)
    if token:
        req.add_header('Authorization', 'Bearer ' + token)
    try:
        with opener.open(req, timeout=8) as r:
            raw = r.read().decode('utf-8', 'replace')
            try:
                j = json.loads(raw)
            except Exception:
                j = {'raw': raw[:80]}
            return r.status, j.get('code'), list(j.keys())
    except urllib.error.HTTPError as e:
        raw = e.read().decode('utf-8', 'replace')
        try:
            j = json.loads(raw)
        except Exception:
            j = {'raw': raw[:80]}
        return e.code, j.get('code'), list(j.keys())


def login(email):
    data = json.dumps({'email': email, 'password': 'password123'}).encode()
    req = urllib.request.Request('http://127.0.0.1:8080/api/v1/auth/login', data=data,
                                 headers={'Content-Type': 'application/json'}, method='POST')
    with opener.open(req, timeout=8) as r:
        j = json.loads(r.read().decode('utf-8', 'replace'))
    return j['data']['accessToken'], j['data']['refreshToken']


ac, rc = login('customer@autoxpor.com')
print('health', probe('GET', 'http://127.0.0.1:8080/actuator/health')[0])
print('me no token', probe('GET', 'http://127.0.0.1:8080/api/v1/auth/me'))
print('me bad token', probe('GET', 'http://127.0.0.1:8080/api/v1/auth/me', 'abc.def.ghi'))
print('me refresh-as-access', probe('GET', 'http://127.0.0.1:8080/api/v1/auth/me', rc))
print('favs no token', probe('GET', 'http://127.0.0.1:8080/api/v1/customers/favorites'))
print('customer->supplier vehicles', probe('GET', 'http://127.0.0.1:8080/api/v1/suppliers/vehicles', ac))
print('me valid token', probe('GET', 'http://127.0.0.1:8080/api/v1/auth/me', ac))
print('unknown route', probe('GET', 'http://127.0.0.1:8080/api/v1/nonexistent'))
