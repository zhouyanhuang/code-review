package org.zyh.codecheckzyh.constant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Getter
public enum ResponseCodeEnum {
    SUCCESS(200, "success"),

    TOKEN_INVALID(1001401, "token不合法"),

    FAIL(1001401, "非法操作或没有权限"),

    EXCEPTION(1001500, "服务器内部错误"),

    PARAM_ERROR(1001400, "参数错误"),

    NOT_SUPPOORT(1001406, "不支持的请求"),

    REPEAT_REQUEST(1001406, "重复的请求"),

    OVER_RATE_LIMIT(1001429, "超过频率控制"),

    LOGIN_FILE(29999, "登陆验证错误"),

    TIME_OUT(1001408,"超时");

    ResponseCodeEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private final String msg;
    private final int code;

}
