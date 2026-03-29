-- 元数据服务数据库初始化脚本
CREATE DATABASE IF NOT EXISTS `bigdata_metadata` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `bigdata_metadata`;

-- 数据源表
DROP TABLE IF EXISTS `t_data_source`;
CREATE TABLE `t_data_source` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `name`          VARCHAR(100) NOT NULL COMMENT '数据源名称',
    `type`          VARCHAR(50)  NOT NULL COMMENT '数据源类型：MYSQL, POSTGRESQL, ORACLE, MONGODB, KAFKA, HDFS',
    `host`          VARCHAR(100) NOT NULL COMMENT '主机地址',
    `port`          INT          NOT NULL COMMENT '端口',
    `database_name` VARCHAR(100) DEFAULT NULL COMMENT '数据库名',
    `username`      VARCHAR(100) DEFAULT NULL COMMENT '用户名',
    `password`      VARCHAR(255) DEFAULT NULL COMMENT '密码（加密）',
    `params`        TEXT         DEFAULT NULL COMMENT '连接参数（JSON）',
    `status`        TINYINT      DEFAULT 1 COMMENT '状态：0禁用，1启用',
    `remark`        VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `deleted`       TINYINT      DEFAULT 0,
    `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP,
    `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `create_by`     BIGINT       DEFAULT NULL,
    `update_by`     BIGINT       DEFAULT NULL,
    `version`       INT          DEFAULT 0,
    PRIMARY KEY (`id`),
    KEY `idx_type` (`type`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据源表';

-- 数据表元数据
DROP TABLE IF EXISTS `t_metadata_table`;
CREATE TABLE `t_metadata_table` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `data_source_id` BIGINT      NOT NULL COMMENT '数据源ID',
    `database_name` VARCHAR(100) NOT NULL COMMENT '数据库名',
    `table_name`    VARCHAR(100) NOT NULL COMMENT '表名',
    `table_comment` VARCHAR(500) DEFAULT NULL COMMENT '表注释',
    `table_type`    VARCHAR(20)  DEFAULT 'TABLE' COMMENT '表类型：TABLE, VIEW',
    `engine`        VARCHAR(50)  DEFAULT NULL COMMENT '表引擎',
    `row_count`     BIGINT       DEFAULT 0 COMMENT '行数',
    `data_size`     BIGINT       DEFAULT 0 COMMENT '数据大小（字节）',
    `sync_time`     DATETIME     DEFAULT NULL COMMENT '最后同步时间',
    `deleted`       TINYINT      DEFAULT 0,
    `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP,
    `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `create_by`     BIGINT       DEFAULT NULL,
    `update_by`     BIGINT       DEFAULT NULL,
    `version`       INT          DEFAULT 0,
    PRIMARY KEY (`id`),
    KEY `idx_datasource` (`data_source_id`),
    KEY `idx_database_table` (`database_name`, `table_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据表元数据';

-- 数据列元数据
DROP TABLE IF EXISTS `t_metadata_column`;
CREATE TABLE `t_metadata_column` (
    `id`               BIGINT       NOT NULL COMMENT '主键ID',
    `table_id`         BIGINT       NOT NULL COMMENT '表ID',
    `column_name`      VARCHAR(100) NOT NULL COMMENT '列名',
    `column_type`      VARCHAR(100) NOT NULL COMMENT '列类型',
    `column_comment`   VARCHAR(500) DEFAULT NULL COMMENT '列注释',
    `is_nullable`      VARCHAR(10)  DEFAULT 'YES' COMMENT '是否可空',
    `is_primary_key`   VARCHAR(10)  DEFAULT 'NO' COMMENT '是否主键',
    `default_value`    VARCHAR(255) DEFAULT NULL COMMENT '默认值',
    `ordinal_position` INT          DEFAULT 0 COMMENT '排序位置',
    `deleted`          TINYINT      DEFAULT 0,
    `create_time`      DATETIME     DEFAULT CURRENT_TIMESTAMP,
    `update_time`      DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `create_by`        BIGINT       DEFAULT NULL,
    `update_by`        BIGINT       DEFAULT NULL,
    `version`          INT          DEFAULT 0,
    PRIMARY KEY (`id`),
    KEY `idx_table_id` (`table_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据列元数据';
