package com.bigdata.common.core.domain;

import com.bigdata.common.core.result.Result;
import lombok.Data;

import java.io.Serializable;

/**
 * 响应实体（兼容旧接口）
 *
 * @param <T> 数据类型
 * @author bigdata
 * @since 1.0.0
 */
@Data
public class R<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 状态码
     */
    private Integer code;

    /**
     * 消息
     */
    private String msg;

    /**
     * 数据
     */
    private T data;

    public static <T> R<T> ok(T data) {
        R<T> r = new R<>();
        r.setCode(200);
        r.setMsg("success");
        r.setData(data);
        return r;
    }

    public static <T> R<T> ok() {
        return ok(null);
    }

    public static <T> R<T> fail(String msg) {
        R<T> r = new R<>();
        r.setCode(500);
        r.setMsg(msg);
        return r;
    }

    public static <T> R<T> fail(Integer code, String msg) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setMsg(msg);
        return r;
    }

    /**
     * 转换为 Result
     */
    public Result<T> toResult() {
        return new Result<>(this.code, this.msg, this.data);
    }
}
