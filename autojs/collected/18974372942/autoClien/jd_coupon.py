import requests
import re

def get_link_key(url):
    m = re.search(r'linkKey=([A-Za-z0-9_\-]+)', url)
    return m.group(1) if m else None

def send_coupon(cookie, link_key, logger=None):
    url = f"https://coupon.m.jd.com/coupons/show.action?linkKey={link_key}"
    headers = {
        "Host": "coupon.m.jd.com",
        "Connection": "keep-alive",
        "sec-ch-ua": '"Chromium";v="134", "Not:A-Brand";v="24", "Android WebView";v="134"',
        "sec-ch-ua-mobile": "?1",
        "sec-ch-ua-platform": '"Android"',
        "Upgrade-Insecure-Requests": "1",
        "User-Agent": "Mozilla/5.0 (Linux; Android 10; Redmi K30 Build/QKQ1.190825.002; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/134.0.6998.136 Mobile Safari/537.36 XWEB/1340129 MMWEBSDK/20250201 MMWEBID/3651 MicroMessenger/8.0.58.2841(0x28003A52) WeChat/arm64 Weixin NetType/WIFI Language/zh_CN ABI/arm64",
        "Accept": "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/wxpic,image/tpg,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7",
        "X-Requested-With": "com.tencent.mm",
        "Sec-Fetch-Site": "none",
        "Sec-Fetch-Mode": "navigate",
        "Cookie": cookie
    }
    try:
        resp = requests.get(url, headers=headers, timeout=10)
        print(f"[DEBUG] 状态码: {resp.status_code}, 内容: {resp.text}")
        msg = f"CK: {cookie[:20]}... 领取结果: {resp.text}"
        if logger:
            logger.info(msg)
        return resp.text
    except Exception as e:
        err_msg = f"CK: {cookie[:20]}... 领取失败: {e}"
        if logger:
            logger.error(err_msg)
        return str(e)

def send_coupon_api(cookie, full_url, link_key, logger=None):
    headers = {
        "Host": "api.m.jd.com",
        "Connection": "keep-alive",
        "sec-ch-ua-platform": '"Android"',
        "User-Agent": "Mozilla/5.0 (Linux; Android 10; Redmi K30 Build/QKQ1.190825.002; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/134.0.6998.136 Mobile Safari/537.36 XWEB/1340129 MMWEBSDK/20250201 MMWEBID/3651 MicroMessenger/8.0.58.2841(0x28003A52) WeChat/arm64 Weixin NetType/WIFI Language/zh_CN ABI/arm64",
        "sec-ch-ua": '"Chromium";v="134", "Not:A-Brand";v="24", "Android WebView";v="134"',
        "sec-ch-ua-mobile": "?1",
        "Accept": "application/json",
        "Cookie": cookie,
        "Referer": f"https://coupon.m.jd.com/coupons/show.action?linkKey={link_key}",
        "Origin": "https://coupon.m.jd.com",
        "X-Requested-With": "com.tencent.mm"
    }
    try:
        resp = requests.get(full_url, headers=headers, timeout=10)
        print(f"[DEBUG][API] 状态码: {resp.status_code}, 内容: {resp.text}")
        msg = f"CK: {cookie[:20]}... 领取API结果: {resp.text}"
        if logger:
            logger.info(msg)
        return resp.text
    except Exception as e:
        err_msg = f"CK: {cookie[:20]}... 领取API失败: {e}"
        if logger:
            logger.error(err_msg)
        return str(e) 