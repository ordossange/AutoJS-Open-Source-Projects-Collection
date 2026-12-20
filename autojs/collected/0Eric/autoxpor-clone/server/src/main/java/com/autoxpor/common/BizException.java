package com.autoxpor.common;

/**
 * Business exception carrying an HTTP-ish status code and a message.
 * Codes are grouped: 400xx validation, 401xx auth, 403xx permission,
 * 404xx not found, 409xx illegal state-machine transition, 422xx conflict, 500xx internal.
 */
public class BizException extends RuntimeException {

    private final int code;

    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BizException(String message) {
        this(40000, message);
    }

    public int getCode() {
        return code;
    }

    // ---- factory helpers ----
    public static BizException badRequest(String message) {
        return new BizException(40000, message);
    }

    public static BizException unauthorized(String message) {
        return new BizException(40100, message);
    }

    public static BizException forbidden(String message) {
        return new BizException(40300, message);
    }

    public static BizException notFound(String message) {
        return new BizException(40400, message);
    }

    public static BizException conflict(String message) {
        return new BizException(40900, message);
    }
}
