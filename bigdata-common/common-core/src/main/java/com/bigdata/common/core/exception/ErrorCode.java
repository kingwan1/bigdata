package com.bigdata.common.core.exception;

/**
 * 错误码接口
 *
 * @author bigdata
 * @since 1.0.0
 */
public interface ErrorCode {

    /**
     * 获取错误码
     *
     * @return 错误码
     */
    Integer getCode();

    /**
     * 获取错误消息
     *
     * @return 错误消息
     */
    String getMessage();
}
