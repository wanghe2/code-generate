package org.wang.entity;


import lombok.Data;

import java.io.Serializable;

@Data
public class ResultsVo<T> implements Serializable {
    private Integer status;

    private String message;

    private T data;

    public ResultsVo() {
    }

    public ResultsVo(Integer status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static <T> ResultsVo<T> fail(String message) {
        return new ResultsVo<>(0, message, null);
    }

    public static <T> ResultsVo<T> success() {
        return success(null);
    }

    public static <T> ResultsVo<T> success(T data) {
        return new ResultsVo<>(1, "ok", data);
    }
    public static <T> ResultsVo<T> success(String message, T data) {
        return new ResultsVo<>(1, message, data);
    }

    public Boolean isSuccess(){
        return this.status == 1;
    }
}
