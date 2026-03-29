-- 大数据平台数据库初始化脚本
-- Database: bigdata_system

CREATE DATABASE IF NOT EXISTS `bigdata_system` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `bigdata_system`;

-- --------------------------------------------------------
-- 用户表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `username`      VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`      VARCHAR(100) NOT NULL COMMENT '密码',
    `nickname`      VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    `email`         VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `phone`         VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    `avatar`        VARCHAR(255) DEFAULT NULL COMMENT '头像',
    `gender`        TINYINT      DEFAULT 0 COMMENT '性别：0未知，1男，2女',
    `status`        TINYINT      DEFAULT 1 COMMENT '状态：0禁用，1启用',
    `dept_id`       BIGINT       DEFAULT NULL COMMENT '部门ID',
    `last_login_time` DATETIME   DEFAULT NULL COMMENT '最后登录时间',
    `last_login_ip` VARCHAR(50)  DEFAULT NULL COMMENT '最后登录IP',
    `remark`        VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `deleted`       TINYINT      DEFAULT 0 COMMENT '删除标记：0未删除，1已删除',
    `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_by`     BIGINT       DEFAULT NULL COMMENT '创建人',
    `update_by`     BIGINT       DEFAULT NULL COMMENT '更新人',
    `version`       INT          DEFAULT 0 COMMENT '版本号',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_dept_id` (`dept_id`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- --------------------------------------------------------
-- 部门表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `t_dept`;
CREATE TABLE `t_dept` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `parent_id`     BIGINT       DEFAULT 0 COMMENT '父部门ID',
    `dept_name`     VARCHAR(50)  NOT NULL COMMENT '部门名称',
    `dept_code`     VARCHAR(50)  DEFAULT NULL COMMENT '部门编码',
    `leader`        VARCHAR(50)  DEFAULT NULL COMMENT '负责人',
    `phone`         VARCHAR(20)  DEFAULT NULL COMMENT '联系电话',
    `email`         VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `sort`          INT          DEFAULT 0 COMMENT '排序',
    `status`        TINYINT      DEFAULT 1 COMMENT '状态：0禁用，1启用',
    `deleted`       TINYINT      DEFAULT 0 COMMENT '删除标记：0未删除，1已删除',
    `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_by`     BIGINT       DEFAULT NULL COMMENT '创建人',
    `update_by`     BIGINT       DEFAULT NULL COMMENT '更新人',
    `version`       INT          DEFAULT 0 COMMENT '版本号',
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='部门表';

-- --------------------------------------------------------
-- 角色表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `t_role`;
CREATE TABLE `t_role` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `role_name`     VARCHAR(50)  NOT NULL COMMENT '角色名称',
    `role_code`     VARCHAR(50)  NOT NULL COMMENT '角色编码',
    `sort`          INT          DEFAULT 0 COMMENT '排序',
    `status`        TINYINT      DEFAULT 1 COMMENT '状态：0禁用，1启用',
    `remark`        VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `deleted`       TINYINT      DEFAULT 0 COMMENT '删除标记：0未删除，1已删除',
    `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_by`     BIGINT       DEFAULT NULL COMMENT '创建人',
    `update_by`     BIGINT       DEFAULT NULL COMMENT '更新人',
    `version`       INT          DEFAULT 0 COMMENT '版本号',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- --------------------------------------------------------
-- 菜单表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `t_menu`;
CREATE TABLE `t_menu` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `parent_id`     BIGINT       DEFAULT 0 COMMENT '父菜单ID',
    `menu_name`     VARCHAR(50)  NOT NULL COMMENT '菜单名称',
    `menu_type`     TINYINT      NOT NULL COMMENT '菜单类型：1目录，2菜单，3按钮',
    `path`          VARCHAR(200) DEFAULT NULL COMMENT '路由地址',
    `component`     VARCHAR(200) DEFAULT NULL COMMENT '组件路径',
    `permission`    VARCHAR(100) DEFAULT NULL COMMENT '权限标识',
    `icon`          VARCHAR(100) DEFAULT NULL COMMENT '菜单图标',
    `sort`          INT          DEFAULT 0 COMMENT '排序',
    `visible`       TINYINT      DEFAULT 1 COMMENT '是否可见：0隐藏，1显示',
    `status`        TINYINT      DEFAULT 1 COMMENT '状态：0禁用，1启用',
    `deleted`       TINYINT      DEFAULT 0 COMMENT '删除标记：0未删除，1已删除',
    `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_by`     BIGINT       DEFAULT NULL COMMENT '创建人',
    `update_by`     BIGINT       DEFAULT NULL COMMENT '更新人',
    `version`       INT          DEFAULT 0 COMMENT '版本号',
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='菜单表';

-- --------------------------------------------------------
-- 用户角色关联表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `t_user_role`;
CREATE TABLE `t_user_role` (
    `id`            BIGINT   NOT NULL COMMENT '主键ID',
    `user_id`       BIGINT   NOT NULL COMMENT '用户ID',
    `role_id`       BIGINT   NOT NULL COMMENT '角色ID',
    `create_time`   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';

-- --------------------------------------------------------
-- 角色菜单关联表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `t_role_menu`;
CREATE TABLE `t_role_menu` (
    `id`            BIGINT   NOT NULL COMMENT '主键ID',
    `role_id`       BIGINT   NOT NULL COMMENT '角色ID',
    `menu_id`       BIGINT   NOT NULL COMMENT '菜单ID',
    `create_time`   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_role_id` (`role_id`),
    KEY `idx_menu_id` (`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色菜单关联表';

-- --------------------------------------------------------
-- 初始化数据
-- --------------------------------------------------------

-- 初始化部门
INSERT INTO `t_dept` (`id`, `parent_id`, `dept_name`, `dept_code`, `leader`, `sort`, `status`) VALUES
(1, 0, '大数据公司', 'BIGDATA', 'CEO', 1, 1),
(2, 1, '研发部', 'DEV', '研发总监', 1, 1),
(3, 1, '产品部', 'PRODUCT', '产品总监', 2, 1),
(4, 1, '运维部', 'OPS', '运维总监', 3, 1),
(5, 2, '大数据组', 'BIGDATA_TEAM', '组长', 1, 1),
(6, 2, '后端组', 'BACKEND_TEAM', '组长', 2, 1);

-- 初始化角色
INSERT INTO `t_role` (`id`, `role_name`, `role_code`, `sort`, `status`) VALUES
(1, '超级管理员', 'SUPER_ADMIN', 1, 1),
(2, '管理员', 'ADMIN', 2, 1),
(3, '普通用户', 'USER', 3, 1);

-- 初始化用户（密码：Admin@123）
INSERT INTO `t_user` (`id`, `username`, `password`, `nickname`, `email`, `phone`, `gender`, `status`, `dept_id`) VALUES
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '超级管理员', 'admin@bigdata.com', '13800138000', 1, 1, 1);

-- 初始化用户角色
INSERT INTO `t_user_role` (`id`, `user_id`, `role_id`) VALUES
(1, 1, 1);

-- 初始化菜单
INSERT INTO `t_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `permission`, `icon`, `sort`) VALUES
(1, 0, '系统管理', 1, '/system', 'Layout', NULL, 'setting', 1),
(2, 1, '用户管理', 2, '/system/user', 'system/user/index', 'system:user:list', 'user', 1),
(3, 1, '角色管理', 2, '/system/role', 'system/role/index', 'system:role:list', 'peoples', 2),
(4, 1, '菜单管理', 2, '/system/menu', 'system/menu/index', 'system:menu:list', 'tree-table', 3),
(5, 1, '部门管理', 2, '/system/dept', 'system/dept/index', 'system:dept:list', 'tree', 4),
(6, 0, '数据开发', 1, '/development', 'Layout', NULL, 'code', 2),
(7, 6, '数据源管理', 2, '/development/datasource', 'development/datasource/index', 'dev:datasource:list', 'database', 1),
(8, 6, '任务开发', 2, '/development/task', 'development/task/index', 'dev:task:list', 'edit', 2),
(9, 0, '数据治理', 1, '/governance', 'Layout', NULL, 'data-analysis', 3),
(10, 9, '元数据管理', 2, '/governance/metadata', 'governance/metadata/index', 'gov:metadata:list', 'table', 1),
(11, 9, '数据质量', 2, '/governance/quality', 'governance/quality/index', 'gov:quality:list', 'validate', 2),
(12, 0, '运维中心', 1, '/ops', 'Layout', NULL, 'monitor', 4),
(13, 12, '任务调度', 2, '/ops/scheduler', 'ops/scheduler/index', 'ops:scheduler:list', 'time', 1),
(14, 12, '监控告警', 2, '/ops/monitor', 'ops/monitor/index', 'ops:monitor:list', 'dashboard', 2);
