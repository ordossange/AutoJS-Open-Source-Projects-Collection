from flask import Flask, request
from jd_coupon import send_coupon_api, send_coupon
from urllib.parse import urlparse, parse_qs, quote
import json
import datetime

app = Flask(__name__)

# 在这里填写你的京东CK
JD_CK = "pt_key=AAJoRsQyADD1eCAZeNUVT6RIziK37jytIulIj7I6Sm_OQPCTicgTnqXJK3SSjisfQyrRXBAzSS0; pt_pin=jd_qbQdVroYTjGi;"

def write_log(msg):
    with open("jd_coupon.log", "a", encoding="utf-8") as f:
        f.write(f"{datetime.datetime.now()} {msg}\n")

def extract_key_roleid_or_linkkey(url):
    parsed = urlparse(url)
    qs = parse_qs(parsed.query)
    key = qs.get('key', [''])[0]
    roleId = qs.get('roleId', [''])[0]
    linkKey = qs.get('linkKey', [''])[0]
    return key, roleId, linkKey

def build_api_url(key, roleId):
    body_dict = {
        "contents": f"{roleId}|2001|优惠券-0-2001-undefined",
        "t": "0.9149461254771796",  # 可用随机数或时间戳
        "callback": "webmonitorbizcb",
        "referer": f"https://coupon.m.jd.com/coupons/show.action?key={key}&roleId={roleId}",
        "roleId": roleId
    }
    body_str = json.dumps(body_dict, ensure_ascii=False)
    body_enc = quote(body_str)
    url = (
        f"https://api.m.jd.com/api?functionId=pingou_webmonitor_biz&appid=jx_h5&client=jxh5&clientVersion=1.2.5"
        f"&body={body_enc}&appCode=msd95910c4"
    )
    return url

@app.route('/auto_coupon')
def auto_coupon():
    url = request.args.get('url')
    key, roleId, linkKey = extract_key_roleid_or_linkkey(url)
    if key and roleId:
        # 拼接 api.m.jd.com 领券接口
        full_url = build_api_url(key, roleId)
        result = send_coupon_api(JD_CK, full_url, key)
        write_log(f"券链接: {url} 结果: {result}")
        return result
    elif linkKey:
        # 兼容 linkKey 券，直接请求 show.action 或 sendBatchCoupon
        result = send_coupon(JD_CK, linkKey)
        write_log(f"券链接: {url} 结果: {result}")
        return result
    else:
        write_log(f"券链接: {url} 结果: 无效链接")
        return "无效链接", 400

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000) 