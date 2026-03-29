package com.bigdata.metadata.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bigdata.common.mybatis.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据表元数据实体
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_metadata_table")
@Schema(description = "数据表元数据")
public class TableEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 数据源ID
     */
    @Schema(description = "数据源ID")
    private Long dataSourceId;

    /**
     * 数据库名
     */
    @Schema(description = "数据库名")
    private String databaseName;

    /**
     * 表名
     */
    @Schema(description = "表名")
    private String tableName;

    /**
     * 表注释
     */
    @Schema(description = "表注释")
    private String tableComment;

    /**
     * 表类型：TABLE, VIEW
     */
    @Schema(description = "表类型")
    private String tableType;

    /**
     * 表引擎
     */
    @Schema(description = "表引擎")
    private String engine;

    /**
     * 行数
     */
    @Schema(description = "行数")
    private Long rowCount;

    /**
     * 数据大小（字节）
     */
    @Schema(description = "数据大小")
    private Long dataSize;

    /**
     * 最后同步时间
     */
    @Schema(description = "最后同步时间")
    private java.time.LocalDateTime syncTime;
}
