-- 调度服务数据库初始化脚本
CREATE DATABASE IF NOT EXISTS `bigdata_scheduler` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `bigdata_scheduler`;

-- 任务表
DROP TABLE IF EXISTS `t_job`;
CREATE TABLE `t_job` (
    `id`              BIGINT       NOT NULL COMMENT '主键ID',
    `job_name`        VARCHAR(100) NOT NULL COMMENT '任务名称',
    `job_group`       VARCHAR(100) DEFAULT 'DEFAULT' COMMENT '任务组',
    `job_type`        VARCHAR(50)  NOT NULL COMMENT '任务类型：SQL, PYTHON, SHELL, FLINK, SPARK',
    `executor`        VARCHAR(100) DEFAULT NULL COMMENT '执行器',
    `cron_expression` VARCHAR(100) DEFAULT NULL COMMENT 'Cron表达式',
    `job_params`      TEXT         DEFAULT NULL COMMENT '执行参数（JSON）',
    `status`          TINYINT      DEFAULT 0 COMMENT '状态：0停止，1运行，2暂停',
    `remark`          VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `deleted`         TINYINT      DEFAULT 0,
    `create_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    `update_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `create_by`       BIGINT       DEFAULT NULL,
    `update_by`       BIGINT       DEFAULT NULL,
    `version`         INT          DEFAULT 0,
    PRIMARY KEY (`id`),
    KEY `idx_job_group` (`job_group`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务表';

-- 任务执行日志表
DROP TABLE IF EXISTS `t_job_log`;
CREATE TABLE `t_job_log` (
    `id`          BIGINT       NOT NULL COMMENT '主键ID',
    `job_id`      BIGINT       NOT NULL COMMENT '任务ID',
    `job_name`    VARCHAR(100) NOT NULL COMMENT '任务名称',
    `start_time`  DATETIME     DEFAULT NULL COMMENT '开始时间',
    `end_time`    DATETIME     DEFAULT NULL COMMENT '结束时间',
    `duration`    BIGINT       DEFAULT 0 COMMENT '耗时（毫秒）',
    `status`      TINYINT      DEFAULT 0 COMMENT '状态：0失败，1成功',
    `result`      TEXT         DEFAULT NULL COMMENT '执行结果',
    `error_msg`   TEXT         DEFAULT NULL COMMENT '错误信息',
    `deleted`     TINYINT      DEFAULT 0,
    `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `create_by`   BIGINT       DEFAULT NULL,
    `update_by`   BIGINT       DEFAULT NULL,
    `version`     INT          DEFAULT 0,
    PRIMARY KEY (`id`),
    KEY `idx_job_id` (`job_id`),
    KEY `idx_start_time` (`start_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务执行日志表';

-- 初始化示例任务
INSERT INTO `t_job` (`id`, `job_name`, `job_group`, `job_type`, `cron_expression`, `status`, `remark`) VALUES
(1, '数据同步任务', 'DATA_SYNC', 'SQL', '0 0 2 * * ?', 0, '每天凌晨2点执行数据同步'),
(2, '数据质量检查', 'QUALITY', 'SQL', '0 0 6 * * ?', 0, '每天早上6点执行数据质量检查'),
(3, '日志清理任务', 'MAINTENANCE', 'SHELL', '0 0 3 * * ?', 0, '每天凌晨3点执行日志清理');
