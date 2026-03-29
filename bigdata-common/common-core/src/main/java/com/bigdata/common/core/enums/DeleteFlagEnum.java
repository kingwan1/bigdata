package com.bigdata.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 删除标记枚举
 *
 * @author bigdata
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum DeleteFlagEnum {

    /**
     * 未删除
     */
    NOT_DELETED(0, "未删除"),

    /**
     * 已删除
     */
    DELETED(1, "已删除");

    @EnumValue
    @JsonValue
    private final Integer code;
    private final String desc;

    public static DeleteFlagEnum of(Integer code) {
        for (DeleteFlagEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return NOT_DELETED;
    }
}
