package org.zyh.codecheckzyh.dto;

import lombok.Data;

@Data
public class ResponseEntity<T> {
    private Integer errcode;
    private String errmsg;
    private T data;

    public ResponseEntity(Integer errcode, String errmsg,  T data) {
        this.errcode = errcode;
        this.errmsg = errmsg;
        this.data = data;
    }

}
