package org.zyh.codecheckzyh.util;

import org.zyh.codecheckzyh.constant.ResponseCodeEnum;
import org.zyh.codecheckzyh.dto.ResponseEntity;

public class ResponseUtil {
//    private static AppServiceEnum appService = AppServiceEnum.SO_616;

    public static <T> ResponseEntity<T> successWithData(T data) {
        return new ResponseEntity<>(200,  "ok", data);
    }

    public static  ResponseEntity<Object> successWithoutData() {
        return new ResponseEntity<>(200,  "ok", (Object) null);
    }

    public static ResponseEntity<Object> failWith500(String errorMsg) {
        return new ResponseEntity<>(500, "error", errorMsg);
    }

    public static ResponseEntity<Object> failWith500WithoutData() {
        return new ResponseEntity<>(500, "error", (Object) null);
    }

    private static ResponseEntity<Object> composeErrorCode(Integer code, String msg) {
        return new ResponseEntity<>(code, msg, (Object) null);
    }

}
