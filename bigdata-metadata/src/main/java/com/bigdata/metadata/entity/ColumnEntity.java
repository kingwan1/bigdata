package com.bigdata.metadata.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bigdata.common.mybatis.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据列元数据实体
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_metadata_column")
@Schema(description = "数据列元数据")
public class ColumnEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 表ID
     */
    @Schema(description = "表ID")
    private Long tableId;

    /**
     * 列名
     */
    @Schema(description = "列名")
    private String columnName;

    /**
     * 列类型
     */
    @Schema(description = "列类型")
    private String columnType;

    /**
     * 列注释
     */
    @Schema(description = "列注释")
    private String columnComment;

    /**
     * 是否可空：YES, NO
     */
    @Schema(description = "是否可空")
    private String isNullable;

    /**
     * 是否主键：YES, NO
     */
    @Schema(description = "是否主键")
    private String isPrimaryKey;

    /**
     * 默认值
     */
    @Schema(description = "默认值")
    private String defaultValue;

    /**
     * 排序位置
     */
    @Schema(description = "排序位置")
    private Integer ordinalPosition;
}
