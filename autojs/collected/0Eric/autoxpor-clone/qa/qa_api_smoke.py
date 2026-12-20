# -*- coding: utf-8 -*-
"""
QA API smoke + edge/error path tests for autoxpor-clone M1 backend.
Run:  python qa_api_smoke.py [--host http://127.0.0.1:8080] [--cleanup]
Only stdlib (urllib) is used. Reports PASS/FAIL list, returns nonzero if failures.
"""
import argparse
import json
import os
import random
import string
import subprocess
import sys
import time
import urllib.error
import urllib.parse
import urllib.request

PASS = []
FAIL = []


def log(msg):
    print(msg, flush=True)


def rand_suffix(n=6):
    return "".join(random.choices(string.ascii_lowercase + string.digits, k=n))


def no_proxy_opener():
    opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))
    return opener


OPENER = no_proxy_opener()


def http(method, url, body=None, token=None, timeout=12):
    data = None
    headers = {"Content-Type": "application/json", "Accept": "application/json"}
    if token:
        headers["Authorization"] = "Bearer " + token
    if body is not None:
        data = json.dumps(body).encode("utf-8")
    req = urllib.request.Request(url, data=data, headers=headers, method=method)
    try:
        with OPENER.open(req, timeout=timeout) as resp:
            raw = resp.read().decode("utf-8", "replace")
            code = resp.status
            try:
                parsed = json.loads(raw)
            except Exception:
                parsed = {"raw": raw[:500]}
            return code, parsed
    except urllib.error.HTTPError as e:
        raw = e.read().decode("utf-8", "replace")
        try:
            parsed = json.loads(raw)
        except Exception:
            parsed = {"raw": raw[:500]}
        return e.code, parsed
    except urllib.error.URLError as e:
        return 0, {"error": str(e.reason)}


def api(host, method, path, body=None, token=None, timeout=12):
    return http(method, host + path, body=body, token=token, timeout=timeout)


def check(name, ok, detail=""):
    status = "PASS" if ok else "FAIL"
    (PASS if ok else FAIL).append((name, detail))
    print("[%s] %s %s" % (status, name, (" | " + detail) if detail else ""), flush=True)


class Api:
    def __init__(self, host):
        self.host = host

    def get(self, path, token=None):
        return api(self.host, "GET", path, token=token)

    def post(self, path, body=None, token=None):
        return api(self.host, "POST", path, body=body, token=token)

    def put(self, path, body=None, token=None):
        return api(self.host, "PUT", path, body=body, token=token)

    def delete(self, path, token=None):
        return api(self.host, "DELETE", path, token=token)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--host", default="http://127.0.0.1:8080")
    args = ap.parse_args()
    host = args.host.rstrip("/")
    a = Api(host)

    # ---------------------------------------------------------------
    log("== 1. Health & public catalogue basics ==")
    st, body = a.get("/actuator/health")
    check("actuator health UP", st == 200 and body.get("status") == "UP", "status=%s body=%s" % (st, body))

    st, body = a.get("/api/v1/catalogue/vehicles?pageNum=1&pageSize=50")
    total = body.get("data", {}).get("total")
    records = body.get("data", {}).get("records") or []
    check("catalogue total == 12 (seed published)", st == 200 and total == 12, "total=%s" % total)
    no_vin = all(("vin" not in r) for r in records)
    no_dealer = all(("dealerPriceAed" not in r) for r in records)
    check("card VO has no vin", no_vin, "")
    check("card VO has no dealerPriceAed", no_dealer, "")
    all_published = all(r.get("status") == "published" for r in records)
    check("catalogue only published", all_published, "")
    check("cards carry priceAed int cents", all(isinstance(r.get("priceAed"), int) and r["priceAed"] % 100 == 0 for r in records), "")

    # pagination
    st, body = a.get("/api/v1/catalogue/vehicles?pageNum=1&pageSize=5")
    recs = body.get("data", {}).get("records") or []
    check("pagination pageSize=5 -> 5 records, total 12",
          st == 200 and len(recs) == 5 and body["data"]["total"] == 12,
          "len=%s total=%s" % (len(recs), (body.get("data") or {}).get("total")))
    st, body = a.get("/api/v1/catalogue/vehicles?pageNum=3&pageSize=5")
    recs3 = body.get("data", {}).get("records") or []
    check("pagination pageNum=3 (last page) -> 2 records",
          st == 200 and len(recs3) == 2, "len=%s" % len(recs3))

    # featured
    st, body = a.get("/api/v1/catalogue/vehicles/featured?limit=10")
    feat = body.get("data") or []
    check("featured returns 5 (seed)", st == 200 and len(feat) == 5, "n=%s" % len(feat))
    check("featured all isFeatured published",
          all(r.get("isFeatured") is True and r.get("status") == "published" for r in feat), "")
    check("featured no vin", all("vin" not in r for r in feat), "")

    # detail
    st, body = a.get("/api/v1/catalogue/vehicles/1")
    d = body.get("data") or {}
    check("detail id=1 ok", st == 200 and body.get("code") == 0 and d.get("make") == "Toyota", "")
    check("detail id=1 priceAed=17900000 (179000 AED in cents)", d.get("priceAed") == 17900000,
          "priceAed=%s" % d.get("priceAed"))
    check("detail hides vin", "vin" not in d, "keys has vin? " + str("vin" in d))
    if "dealerPriceAed" in d:
        log("    NOTE detail VO includes key dealerPriceAed=%r (public endpoint)" % d.get("dealerPriceAed"))
    check("detail has images", isinstance(d.get("images"), list) and len(d.get("images")) > 0, "")

    # sold/booked semantic detail (only reachable via DB state) - check 404 for draft id 999999
    st, body = a.get("/api/v1/catalogue/vehicles/999999")
    check("unknown vehicle detail -> 40400", body.get("code") == 40400, "code=%s http=%s" % (body.get("code"), st))

    # ---------------------------------------------------------------
    log("== 2. Filters & sorting ==")
    def filt(query):
        _, b = a.get("/api/v1/catalogue/vehicles?" + query)
        d = b.get("data") or {}
        return d.get("total"), d.get("records") or []

    t, r = filt("make=Toyota")
    check("filter make=Toyota -> 3", t == 3, "total=%s" % t)
    t, r = filt("make=Toyota&model=Land%20Cruiser")
    check("filter make+model cascade (model exact)", t == 1, "total=%s makes=%s" % (t, [x["model"] for x in r]))
    t, r = filt("make=Nissan")
    check("filter make=Nissan -> 2", t == 2, "total=%s" % t)
    t, r = filt("fuelType=petrol")
    check("filter fuelType=petrol -> 12", t == 12, "total=%s" % t)
    t, r = filt("transmission=automatic")
    check("filter transmission=automatic -> 12", t == 12, "total=%s" % t)
    t, r = filt("minYear=2021&maxYear=2022")
    yrs = [x["year"] for x in r]
    check("filter year 2021-2022 all within", t > 0 and all(2021 <= y <= 2022 for y in yrs), "total=%s" % t)
    t, r = filt("maxMileage=50000")
    check("filter maxMileage<=50000", t > 0 and all(x["mileage"] <= 50000 for x in r), "total=%s" % t)
    t, r = filt("minPriceAed=10000000")
    check("filter minPriceAed>=AED100k (10 of 12, 8.9m & 9.4m excluded)", t == 10, "total=%s" % t)
    t, r = filt("maxPriceAed=10000000")
    ids = sorted(x["id"] for x in r)
    check("filter maxPriceAed<=AED100k -> ids 8,9", t == 2 and ids == [8, 9], "total=%s ids=%s" % (t, ids))
    t, r = filt("featuredOnly=true")
    check("filter featuredOnly -> 5", t == 5, "total=%s" % t)
    t, r = filt("make=Toyota&sortBy=price_asc")
    check("sort price_asc first cheapest Camry(9.4m)", t == 3 and r and r[0]["id"] == 9,
          "first=%s" % (r[0] if r else None))
    t, r = filt("sortBy=price_asc")
    check("price_asc global first X-Trail(8.9m)", t == 12 and r and r[0]["id"] == 8, "first=%s" % (r[0] if r else None))
    t, r = filt("sortBy=price_desc")
    check("price_desc global first G500(26.9m)", t == 12 and r and r[0]["id"] == 5, "first=%s" % (r[0] if r else None))
    t, r = filt("sortBy=newest")
    check("sort newest first id=1 (published 1d ago)", t == 12 and r and r[0]["id"] == 1, "first=%s" % (r[0] if r else None))
    t, r = filt("")
    # empty filter param is harmless

    # brands cascade
    st, body = a.get("/api/v1/catalogue/brands?withModels=true")
    brands = body.get("data") or []
    toyota = next((b for b in brands if b.get("name") == "Toyota"), None)
    check("brands withModels has 6 brands", st == 200 and len(brands) == 6, "n=%s" % len(brands))
    check("brands Toyota cascade models>=5", toyota is not None and len(toyota.get("models") or []) >= 5,
          "models=%s" % (len(toyota.get("models") or []) if toyota else None))

    # dicts
    st, body = a.get("/api/v1/dicts/vehicleStatus")
    vals = [x["value"] for x in (body.get("data") or [])]
    check("dicts vehicleStatus covers enum",
          set(vals) == {"draft", "pending_approval", "published", "reserved", "sold", "rejected"},
          "vals=%s" % vals)
    st, body = a.get("/api/v1/dicts/shippingSteps")
    check("dicts shippingSteps has 7 steps", len(body.get("data") or []) == 7, "n=%s" % len(body.get("data") or []))

    # lead public
    qa_email = "qa-lead-%s@test.com" % rand_suffix()
    st, body = a.post("/api/v1/leads", {"name": "QA Lead", "email": qa_email, "subject": "quote", "message": "Interested in vehicle 1", "source": "form"})
    lead_ok = st == 200 and body.get("code") == 0 and body.get("data", {}).get("status") == "new"
    check("public lead submit -> new", lead_ok, "body=%s" % body)
    st, body = a.post("/api/v1/leads", {"name": "", "email": "bad", "message": ""})
    check("lead validation missing name/email -> 40000", body.get("code") == 40000, "code=%s" % body.get("code"))

    # ---------------------------------------------------------------
    log("== 3. Auth ==")
    # login all seed users
    seed = [
        ("admin@autoxpor.com", "admin"), ("supplier@autoxpor.com", "supplier"),
        ("manager@autoxpor.com", "supply_manager"), ("customer@autoxpor.com", "customer"),
        ("closer@autoxpor.com", "closer"), ("inspector@autoxpor.com", "inspection"),
        ("delivery@autoxpor.com", "delivery_agent"), ("accountant@autoxpor.com", "accountant"),
    ]
    tokens = {}
    for email, role in seed:
        st, body = a.post("/api/v1/auth/login", {"email": email, "password": "password123"})
        d = body.get("data") or {}
        roles = (d.get("user") or {}).get("roles") or []
        ok = st == 200 and body.get("code") == 0 and role in roles and bool(d.get("accessToken")) and bool(d.get("refreshToken"))
        tokens[role] = {"access": d.get("accessToken"), "refresh": d.get("refreshToken"), "user": d.get("user") or {}}
        check("login %s" % email, ok, "roles=%s" % roles)

    tok_cust = tokens["customer"]["access"]
    tok_sup = tokens["supplier"]["access"]
    tok_mgr = tokens["supply_manager"]["access"]
    tok_admin = tokens["admin"]["access"]

    st, body = a.get("/api/v1/auth/me", token=tok_cust)
    check("GET /auth/me with customer token", st == 200 and body.get("code") == 0 and "customer" in (body.get("data", {}).get("roles") or []),
          "body=%s" % body)

    # error paths
    st, body = a.post("/api/v1/auth/login", {"email": "customer@autoxpor.com", "password": "wrongpass1"})
    check("login wrong password -> 40100", body.get("code") == 40100, "code=%s http=%s msg=%s" % (body.get("code"), st, body.get("message")))
    st, body = a.post("/api/v1/auth/login", {"email": "ghost@autoxpor.com", "password": "password123"})
    check("login nonexistent user -> 40100", body.get("code") == 40100, "code=%s msg=%s" % (body.get("code"), body.get("message")))

    # /auth/me without token and with bad token
    st, body = a.get("/api/v1/auth/me")
    log("    /auth/me no token -> http=%s code=%s body=%s" % (st, body.get("code"), json.dumps(body)[:160]))
    check("auth/me no token -> 401/40100 semantic", st == 401 or body.get("code") == 40100,
          "actual http=%s code=%s" % (st, body.get("code")))
    st, body = a.get("/api/v1/auth/me", token="abc.def.ghi")
    log("    /auth/me bad token -> http=%s code=%s body=%s" % (st, body.get("code"), json.dumps(body)[:160]))
    check("auth/me bad token -> 401/40100 semantic", st == 401 or body.get("code") == 40100,
          "actual http=%s code=%s" % (st, body.get("code")))
    # refresh token used as access token (type mismatch -> treated as invalid)
    st, body = a.get("/api/v1/auth/me", token=tokens["customer"]["refresh"])
    log("    /auth/me refresh-token-as-access -> http=%s code=%s body=%s" % (st, body.get("code"), json.dumps(body)[:160]))
    check("auth/me refresh-as-access rejected 401/40100", st == 401 or body.get("code") == 40100,
          "actual http=%s code=%s" % (st, body.get("code")))

    # refresh valid
    st, body = a.post("/api/v1/auth/refresh", {"refreshToken": tokens["customer"]["refresh"]})
    d = body.get("data") or {}
    check("refresh valid -> new tokens", st == 200 and body.get("code") == 0 and bool(d.get("accessToken")), "")
    new_access = d.get("accessToken")
    st2, b2 = a.get("/api/v1/auth/me", token=new_access)
    check("new access works after refresh", st2 == 200 and b2.get("code") == 0, "")
    st, body = a.post("/api/v1/auth/refresh", {"refreshToken": "garbage.token.value"})
    check("refresh garbage -> 40100", body.get("code") == 40100, "code=%s" % body.get("code"))
    st, body = a.post("/api/v1/auth/refresh", {"refreshToken": tok_cust})
    check("refresh with access token (wrong type) -> 40100", body.get("code") == 40100, "code=%s msg=%s" % (body.get("code"), body.get("message")))

    # register
    reg_email = "qa-user-%s@test.com" % rand_suffix()
    st, body = a.post("/api/v1/auth/register", {"email": reg_email, "password": "password123", "firstName": "QA", "lastName": "Tester", "country": "GB", "phone": "+440000"})
    d = body.get("data") or {}
    roles = (d.get("user") or {}).get("roles") or []
    check("register new -> customer role + tokens", st == 200 and body.get("code") == 0 and roles == ["customer"] and bool(d.get("accessToken")), "roles=%s" % roles)
    st, body = a.post("/api/v1/auth/register", {"email": reg_email, "password": "password123", "firstName": "QA", "lastName": "Again"})
    check("duplicate register -> 409 conflict", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))
    st, body = a.post("/api/v1/auth/register", {"email": "qa-short-%s@test.com" % rand_suffix(), "password": "123", "firstName": "QA"})
    check("register short password -> 40000", body.get("code") == 40000, "code=%s" % body.get("code"))

    # ---------------------------------------------------------------
    log("== 4. Favorites ==")
    st, body = a.post("/api/v1/customers/favorites", {"vehicleId": 1}, token=tok_cust)
    check("favorite add vehicle1", st == 200 and body.get("code") == 0, "body=%s" % body)
    st, body = a.post("/api/v1/customers/favorites", {"vehicleId": 1}, token=tok_cust)
    check("favorite duplicate add idempotent ok", body.get("code") == 0, "code=%s msg=%s" % (body.get("code"), body.get("message")))
    st, body = a.get("/api/v1/customers/favorites", token=tok_cust)
    favs = body.get("data") or []
    check("favorite list has vehicle1", st == 200 and body.get("code") == 0 and any(x.get("id") == 1 for x in favs), "n=%s" % len(favs))
    st, body = a.get("/api/v1/customers/favorites/ids", token=tok_cust)
    check("favorite ids contains 1", 1 in (body.get("data") or []), "ids=%s" % (body.get("data") or []))
    st, body = a.post("/api/v1/customers/favorites", {"vehicleId": 999999}, token=tok_cust)
    check("favorite unknown vehicle -> 40400", body.get("code") == 40400, "code=%s" % body.get("code"))

    # unauth + role-denied
    st, body = a.get("/api/v1/customers/favorites")
    log("    favorites no token -> http=%s code=%s body=%s" % (st, body.get("code"), json.dumps(body)[:160]))
    check("favorites no token -> 401/40100 semantic", st == 401 or body.get("code") == 40100,
          "actual http=%s code=%s" % (st, body.get("code")))
    st, body = a.get("/api/v1/customers/favorites", token=tok_sup)
    check("supplier on customer favorites -> 40300 role", body.get("code") == 40300,
          "code=%s http=%s" % (body.get("code"), st))

    # customer B isolation
    reg2_email = "qa-user2-%s@test.com" % rand_suffix()
    st, body = a.post("/api/v1/auth/register", {"email": reg2_email, "password": "password123", "firstName": "QA", "lastName": "Two"})
    tok_b = (body.get("data") or {}).get("accessToken")
    st, body = a.get("/api/v1/customers/favorites", token=tok_b)
    check("customer B favorites list empty (isolation)", (body.get("data") or []) == [], "data=%s" % (body.get("data") or []))

    # remove
    st, body = a.delete("/api/v1/customers/favorites/1", token=tok_cust)
    check("favorite remove ok", st == 200 and body.get("code") == 0, "")
    st, body = a.get("/api/v1/customers/favorites/ids", token=tok_cust)
    check("favorite ids empty after remove", 1 not in (body.get("data") or []), "ids=%s" % (body.get("data") or []))

    # ---------------------------------------------------------------
    log("== 5. Supplier vehicle lifecycle ==")
    st, body = a.get("/api/v1/suppliers/vehicles", token=tok_sup)
    check("supplier list own vehicles ok", st == 200 and body.get("code") == 0, "")
    st, body = a.post("/api/v1/suppliers/vehicles", {}, token=tok_cust)
    check("customer create supplier vehicle -> 40300", body.get("code") == 40300, "code=%s" % body.get("code"))

    base_payload = {
        "make": "QA-Test", "model": "M1-Probe", "year": 2021, "mileage": 1234,
        "vin": "QAQAQAQAQA0000001", "fuelType": "petrol", "transmission": "automatic",
        "engineCapacity": "2.0L", "color": "Silver", "interiorColor": "Black", "doors": 5,
        "steeringSide": "left", "quantity": 1, "dealerPriceAed": 900000,
        "priceAed": 1234500, "currency": "AED", "descriptionEn": "QA probe car", "isFeatured": False,
        "images": ["https://picsum.photos/seed/qa/900/600"],
    }
    st, body = a.post("/api/v1/suppliers/vehicles", base_payload, token=tok_sup)
    d = body.get("data") or {}
    vid = d.get("id")
    check("supplier create draft ok (status draft, vin present)", st == 200 and body.get("code") == 0 and d.get("status") == "draft" and d.get("vin") == "QAQAQAQAQA0000001", "body=%s" % body)
    check("create stores priceAed cents 1234500 (=12345 AED)", d.get("priceAed") == 1234500, "priceAed=%s" % d.get("priceAed"))

    st, body = a.post("/api/v1/suppliers/vehicles", {k: v for k, v in base_payload.items() if k != "priceAed"}, token=tok_sup)
    check("create missing priceAed -> 40000", body.get("code") == 40000, "code=%s" % body.get("code"))

    # update draft
    up = dict(base_payload); up["mileage"] = 2000; up["model"] = "M1-Probe-Edit"
    st, body = a.put("/api/v1/suppliers/vehicles/%s" % vid, up, token=tok_sup)
    check("supplier update draft ok", st == 200 and body.get("code") == 0 and (body.get("data") or {}).get("mileage") == 2000, "body=%s" % body)

    # owner/row scope: manager/customer cannot update supplier vehicle
    st, body = a.put("/api/v1/suppliers/vehicles/%s" % vid, up, token=tok_cust)
    check("customer update supplier vehicle -> 40300", body.get("code") == 40300, "code=%s http=%s" % (body.get("code"), st))
    st, body = a.get("/api/v1/suppliers/vehicles/%s" % vid, token=tok_mgr)
    check("manager GET supplier vehicle -> 40300 (not owner & no role)", body.get("code") == 40300, "code=%s" % body.get("code"))

    # submit
    st, body = a.post("/api/v1/suppliers/vehicles/%s/submit" % vid, token=tok_sup)
    d = body.get("data") or {}
    check("supplier submit draft -> pending_approval", body.get("code") == 0 and d.get("status") == "pending_approval", "body=%s" % body)
    st, body = a.post("/api/v1/suppliers/vehicles/%s/submit" % vid, token=tok_sup)
    check("double submit rejected 40900", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))

    # customer approve -> 40300; manager approve
    st, body = a.post("/api/v1/supply/approvals/%s/approve" % vid, token=tok_cust)
    check("customer approve vehicle -> 40300 role", body.get("code") == 40300, "code=%s" % body.get("code"))
    st, body = a.get("/api/v1/supply/approvals?status=pending&pageSize=50", token=tok_mgr)
    pend = (body.get("data") or {}).get("records") or []
    check("manager approval queue contains vehicle", body.get("code") == 0 and any(x.get("vehicleId") == vid for x in pend),
          "n=%s" % len(pend))
    st, body = a.post("/api/v1/supply/approvals/%s/approve" % vid, body={"note": "QA ok"}, token=tok_mgr)
    d = body.get("data") or {}
    check("manager approve -> published", body.get("code") == 0 and d.get("status") == "published", "body=%s" % body)

    # appears in public catalogue
    _, b = a.get("/api/v1/catalogue/vehicles?make=QA-Test&pageSize=50")
    check("approved QA vehicle appears in public catalogue", any(x.get("id") == vid for x in (b.get("data") or {}).get("records") or []), "")
    # public card must not show vin
    qa_pub = next((x for x in (b.get("data") or {}).get("records") or [] if x.get("id") == vid), {})
    check("public card of approved vehicle hides vin", "vin" not in qa_pub and "dealerPriceAed" not in qa_pub, "")

    # supplier cannot edit published
    st, body = a.put("/api/v1/suppliers/vehicles/%s" % vid, up, token=tok_sup)
    check("supplier edit published -> 40900", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))

    # approve a draft directly (illegal transition)
    st, body = a.post("/api/v1/suppliers/vehicles", base_payload, token=tok_sup)
    vid2 = (body.get("data") or {}).get("id")
    st, body = a.post("/api/v1/supply/approvals/%s/approve" % vid2, token=tok_mgr)
    check("approve draft directly -> 40900 illegal transition", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))
    # reject requires pending: draft reject -> 40900
    st, body = a.post("/api/v1/supply/approvals/%s/reject" % vid2, body={"reason": "nope"}, token=tok_mgr)
    check("reject draft directly -> 40900 illegal transition", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))

    # reject flow with reason and resubmit
    st, body = a.post("/api/v1/suppliers/vehicles/%s/submit" % vid2, token=tok_sup)
    d = body.get("data") or {}
    check("submit second draft -> pending_approval", body.get("code") == 0 and d.get("status") == "pending_approval", "")
    st, body = a.post("/api/v1/supply/approvals/%s/reject" % vid2, body={"reason": "price too low"}, token=tok_mgr)
    d = body.get("data") or {}
    check("manager reject -> rejected + reason shown", body.get("code") == 0 and d.get("status") == "rejected" and d.get("reviewReason") == "price too low",
          "body=%s" % body)
    st, body = a.post("/api/v1/supply/approvals/%s/reject" % vid2, body={"reason": "x"}, token=tok_mgr)
    check("reject rejected vehicle again -> 40900", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))
    st, body = a.get("/api/v1/suppliers/vehicles/%s" % vid2, token=tok_sup)
    check("supplier sees reviewReason on rejected", (body.get("data") or {}).get("reviewReason") == "price too low", "")
    # update rejected then resubmit then approve
    up2 = dict(base_payload); up2["priceAed"] = 2000000
    st, body = a.put("/api/v1/suppliers/vehicles/%s" % vid2, up2, token=tok_sup)
    check("supplier update rejected vehicle ok", body.get("code") == 0, "code=%s" % body.get("code"))
    st, body = a.post("/api/v1/suppliers/vehicles/%s/submit" % vid2, token=tok_sup)
    check("resubmit rejected vehicle -> pending_approval", (body.get("data") or {}).get("status") == "pending_approval", "body=%s" % body)
    st, body = a.post("/api/v1/supply/approvals/%s/approve" % vid2, token=tok_mgr)
    check("manager approve resubmitted -> published", (body.get("data") or {}).get("status") == "published", "body=%s" % body)

    # non-owner row scope: insert vehicle owned by other supplier (8888) via DB; supplier@ must not access
    vid3 = insert_other_supplier_vehicle()
    if vid3:
        st, body = a.get("/api/v1/suppliers/vehicles/%s" % vid3, token=tok_sup)
        check("supplier cannot read other supplier's vehicle -> 40300", body.get("code") == 40300, "code=%s msg=%s" % (body.get("code"), body.get("message")))
        st, body = a.put("/api/v1/suppliers/vehicles/%s" % vid3, base_payload, token=tok_sup)
        check("supplier cannot update other supplier's vehicle -> 40300", body.get("code") == 40300, "code=%s" % body.get("code"))
        st, body = a.post("/api/v1/suppliers/vehicles/%s/submit" % vid3, token=tok_sup)
        check("supplier cannot submit other supplier's vehicle -> 40300", body.get("code") == 40300, "code=%s" % body.get("code"))
        st, body = a.delete("/api/v1/suppliers/vehicles/%s" % vid3, token=tok_sup)
        check("supplier cannot delete other supplier's vehicle -> 40300", body.get("code") == 40300, "code=%s" % body.get("code"))
    else:
        check("setup: insert other-supplier vehicle", False, "insert failed")

    # management list
    st, body = a.get("/api/v1/supply/vehicles?status=published&pageSize=50", token=tok_mgr)
    pub_ids = [x.get("id") for x in (body.get("data") or {}).get("records") or []]
    check("manager management list contains approved QA vehicles", vid in pub_ids and vid2 in pub_ids, "found1=%s found2=%s" % (vid in pub_ids, vid2 in pub_ids))
    st, body = a.get("/api/v1/supply/vehicles", token=tok_cust)
    check("customer cannot read management list -> 40300", body.get("code") == 40300, "code=%s" % body.get("code"))

    # ---------------------------------------------------------------
    log("== 6. Misc security/consistency ==")
    # public catalogue endpoints are anonymous; brand/detail/dicts reachable w/o token
    st, body = a.get("/api/v1/catalogue/vehicles/1")
    check("vehicle detail anonymous ok", st == 200 and body.get("code") == 0, "")
    # non existent path -> must not be 200 (currently 403 when unauthenticated; info only)
    st, body = a.get("/api/v1/nonexistent")
    log("    unknown route -> http=%s code=%s body=%s" % (st, body.get("code"), json.dumps(body)[:160]))
    check("unknown route is not 200", st >= 400, "http=%s" % st)

    # admin token on supplier endpoints should be allowed (RequireRole anyMatch supplier? no - supplier only)
    st, body = a.get("/api/v1/suppliers/vehicles", token=tok_admin)
    check("admin cannot use supplier-only endpoint -> 40300", body.get("code") == 40300, "code=%s" % body.get("code"))
    st, body = a.get("/api/v1/supply/approvals", token=tok_admin)
    check("admin allowed on supply approvals (admin role)", st == 200 and body.get("code") == 0, "code=%s" % body.get("code"))
    st, body = a.post("/api/v1/supply/approvals/%s/approve" % vid, token=tok_admin)
    check("double approve (already published) -> 40900 illegal transition", body.get("code") == 40900, "code=%s msg=%s" % (body.get("code"), body.get("message")))

    # profile update
    st, body = a.put("/api/v1/users/me", {"firstName": "QA-Updated"}, token=tok_cust)
    check("PUT /users/me update profile", body.get("code") == 0 and (body.get("data") or {}).get("firstName") == "QA-Updated", "body=%s" % body)
    st, body = a.get("/api/v1/users/me/supplier-profile", token=tok_sup)
    check("supplier reads own supplier profile", st == 200 and body.get("code") == 0 and (body.get("data") or {}).get("companyName") == "Dubai Motors Trading LLC",
          "body=%s" % body)
    st, body = a.get("/api/v1/users/me/supplier-profile", token=tok_cust)
    check("customer supplier-profile -> 40300 (role) or 40400", body.get("code") in (40300, 40400), "code=%s" % body.get("code"))

    # cleanup DB rows created during this run (idempotent by caller psql too)
    created_vehicles = [x for x in (vid, vid2, vid3) if x]
    log("== cleanup hints: vehicles=%s lead_email=%s users=%s/%s ==" % (created_vehicles, qa_email, reg_email, reg2_email))

    # summary
    log("\n==== SUMMARY ====")
    log("PASS=%d FAIL=%d" % (len(PASS), len(FAIL)))
    for name, detail in FAIL:
        log("FAIL: %s | %s" % (name, detail))
    return 1 if FAIL else 0


def insert_other_supplier_vehicle():
    """Insert a vehicle owned by supplier 8888 (not the seed supplier 2). Return new id or None."""
    psql = ["C:/Program Files/PostgreSQL/16/bin/psql.exe", "-q", "-h", "127.0.0.1", "-U", "postgres", "-d", "autoxpor", "-tA", "-c"]
    sql = ("INSERT INTO vehicles (supplier_id, make, model, year, mileage, vin, fuel_type, transmission, price_aed, status) "
           "VALUES (8888, 'QA-Other', 'SupplierCar', 2020, 100, 'VINOTHER0001', 'petrol', 'automatic', 1000000, 'draft') "
           "RETURNING id;")
    env = dict(os.environ)
    env["PGPASSWORD"] = "postgres"
    try:
        out = subprocess.run(psql + [sql], capture_output=True, text=True, env=env, timeout=20)
        val = (out.stdout or "").strip().splitlines()[0].strip() if (out.stdout or "").strip() else ""
        return int(val) if val.isdigit() else None
    except Exception as e:  # noqa
        print("insert_other_supplier_vehicle error:", e)
        return None


if __name__ == "__main__":
    sys.exit(main())
