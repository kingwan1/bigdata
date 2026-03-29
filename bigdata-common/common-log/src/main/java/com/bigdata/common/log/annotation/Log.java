package com.bigdata.common.log.annotation;

import java.lang.annotation.*;

/**
 * 操作日志注解
 *
 * @author bigdata
 * @since 1.0.0
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    /**
     * 模块名称
     */
    String module() default "";

    /**
     * 操作类型
     */
    String type() default "";

    /**
     * 操作说明
     */
    String value() default "";
}
