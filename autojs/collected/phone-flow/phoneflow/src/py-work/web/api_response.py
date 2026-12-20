"""web/api_response — PhoneFlow HTTP API 统一返回契约

所有 REST API 一律返回 envelope：
  {"code": 1, "message": "ok", "data": {...}}

规范（接口编码规范，见 27-接口规范方案）:
  - code=1 成功，其他为异常（code 仅用于日志/监控/API 消费者区分，前端不特判）
  - 业务异常（参数/占用/失败）统一 HTTP 200 + code
  - 未捕获异常兜底 HTTP 500 + {code:9999}（Flask errorhandler）

code 枚举:
  - 1    成功
  - 1001 参数缺失/非法
  - 1002 资源不存在
  - 2001 设备被占用 device_busy
  - 2002 设备无锁需先 lock
  - 2003 未登录/登录已过期
  - 5001 业务执行失败
  - 9999 服务端内部异常（兜底）
"""
from flask import jsonify

# ── code 枚举 ──
CODE_OK = 1
CODE_PARAM = 1001        # 参数缺失/非法
CODE_NOT_FOUND = 1002    # 资源不存在
CODE_BUSY = 2001         # 设备被占用 device_busy
CODE_NO_LOCK = 2002      # 设备无锁需先 lock
CODE_AUTH = 2003         # 未登录/登录已过期
CODE_BIZ_FAIL = 5001     # 业务执行失败
CODE_INTERNAL = 9999     # 服务端内部异常（兜底）


def ok(data=None, message="ok"):
    """成功返回（HTTP 200）"""
    return jsonify({"code": CODE_OK, "message": message, "data": data}), 200


def err(code: int, message: str, data=None):
    """业务异常返回（统一 HTTP 200 + code，前端统一弹窗）"""
    return jsonify({"code": code, "message": message, "data": data}), 200
