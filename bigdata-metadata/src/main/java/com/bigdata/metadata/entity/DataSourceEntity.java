package com.bigdata.metadata.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bigdata.common.mybatis.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据源实体
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_data_source")
@Schema(description = "数据源实体")
public class DataSourceEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 数据源名称
     */
    @Schema(description = "数据源名称")
    private String name;

    /**
     * 数据源类型：MYSQL, POSTGRESQL, ORACLE, MONGODB, KAFKA, HDFS等
     */
    @Schema(description = "数据源类型")
    private String type;

    /**
     * 主机地址
     */
    @Schema(description = "主机地址")
    private String host;

    /**
     * 端口
     */
    @Schema(description = "端口")
    private Integer port;

    /**
     * 数据库名/Schema
     */
    @Schema(description = "数据库名")
    private String databaseName;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String username;

    /**
     * 密码（加密存储）
     */
    @Schema(description = "密码")
    private String password;

    /**
     * 连接参数（JSON格式）
     */
    @Schema(description = "连接参数")
    private String params;

    /**
     * 状态：0禁用，1启用
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;
}
