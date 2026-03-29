package com.bigdata.common.core.constant;

/**
 * 通用常量
 *
 * @author bigdata
 * @since 1.0.0
 */
public interface CommonConstants {

    /**
     * 成功标记
     */
    Integer SUCCESS = 200;

    /**
     * 失败标记
     */
    Integer FAIL = 500;

    /**
     * 删除标记 - 已删除
     */
    Integer DELETED = 1;

    /**
     * 删除标记 - 未删除
     */
    Integer NOT_DELETED = 0;

    /**
     * 状态 - 启用
     */
    Integer STATUS_ENABLE = 1;

    /**
     * 状态 - 禁用
     */
    Integer STATUS_DISABLE = 0;

    /**
     * 默认页码
     */
    Integer DEFAULT_PAGE_NUM = 1;

    /**
     * 默认每页大小
     */
    Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * 默认最大每页大小
     */
    Integer MAX_PAGE_SIZE = 100;

    /**
     * 日期格式
     */
    String DATE_FORMAT = "yyyy-MM-dd";

    /**
     * 时间格式
     */
    String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /**
     * 时间格式（无分隔符）
     */
    String DATETIME_FORMAT_COMPACT = "yyyyMMddHHmmss";

    /**
     * UTF-8 编码
     */
    String UTF8 = "UTF-8";

    /**
     * 成功消息
     */
    String SUCCESS_MSG = "操作成功";

    /**
     * 失败消息
     */
    String FAIL_MSG = "操作失败";
}
