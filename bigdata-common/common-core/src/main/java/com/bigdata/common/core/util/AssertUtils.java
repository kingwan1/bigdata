package com.bigdata.common.core.util;

import com.bigdata.common.core.exception.BusinessException;

import java.util.Collection;
import java.util.Objects;

/**
 * 断言工具类
 *
 * @author bigdata
 * @since 1.0.0
 */
public final class AssertUtils {

    private AssertUtils() {
    }

    /**
     * 断言表达式为真
     */
    public static void isTrue(Boolean expression, String message) {
        if (!Boolean.TRUE.equals(expression)) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言表达式为假
     */
    public static void isFalse(Boolean expression, String message) {
        if (!Boolean.FALSE.equals(expression)) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言对象不为空
     */
    public static void notNull(Object object, String message) {
        if (Objects.isNull(object)) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言对象为空
     */
    public static void isNull(Object object, String message) {
        if (Objects.nonNull(object)) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言字符串不为空
     */
    public static void notEmpty(String str, String message) {
        if (str == null || str.isEmpty()) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言字符串不为空白
     */
    public static void notBlank(String str, String message) {
        if (str == null || str.isBlank()) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言集合不为空
     */
    public static void notEmpty(Collection<?> collection, String message) {
        if (collection == null || collection.isEmpty()) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言数组不为空
     */
    public static void notEmpty(Object[] array, String message) {
        if (array == null || array.length == 0) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言两个对象相等
     */
    public static void equals(Object obj1, Object obj2, String message) {
        if (!Objects.equals(obj1, obj2)) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言两个对象不相等
     */
    public static void notEquals(Object obj1, Object obj2, String message) {
        if (Objects.equals(obj1, obj2)) {
            throw new BusinessException(message);
        }
    }
}
