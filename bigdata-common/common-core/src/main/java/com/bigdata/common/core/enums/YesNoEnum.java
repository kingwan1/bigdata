package com.bigdata.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 是否枚举
 *
 * @author bigdata
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum YesNoEnum {

    /**
     * 是
     */
    YES(1, "是"),

    /**
     * 否
     */
    NO(0, "否");

    @EnumValue
    @JsonValue
    private final Integer code;
    private final String desc;

    public static YesNoEnum of(Integer code) {
        for (YesNoEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

    public static boolean isYes(Integer code) {
        return YES.getCode().equals(code);
    }

    public static boolean isNo(Integer code) {
        return NO.getCode().equals(code);
    }
}
