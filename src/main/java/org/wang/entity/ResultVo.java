package org.wang.entity;


import java.io.Serializable;

public class ResultVo<T> implements Serializable {
    private Integer status;

    private String message;

    private T data;

    public ResultVo() {
    }

    public ResultVo(Integer status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static <T> ResultVo<T> fail(String message) {
        return new ResultVo<>(0, message, null);
    }

    public static <T> ResultVo<T> success() {
        return success(null);
    }

    public static <T> ResultVo<T> success( T data) {
        return new ResultVo<>(1, "ok", data);
    }
    public static <T> ResultVo<T> success(String message, T data) {
        return new ResultVo<>(1, message, data);
    }

    public Boolean isSuccess(){
        return this.status == 1;
    }
}
