package com.bigdata.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bigdata.common.mybatis.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 菜单实体
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_menu")
@Schema(description = "菜单实体")
public class MenuEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 父菜单ID
     */
    @Schema(description = "父菜单ID")
    private Long parentId;

    /**
     * 菜单名称
     */
    @Schema(description = "菜单名称")
    private String menuName;

    /**
     * 菜单类型：1目录，2菜单，3按钮
     */
    @Schema(description = "菜单类型：1目录，2菜单，3按钮")
    private Integer menuType;

    /**
     * 路由地址
     */
    @Schema(description = "路由地址")
    private String path;

    /**
     * 组件路径
     */
    @Schema(description = "组件路径")
    private String component;

    /**
     * 权限标识
     */
    @Schema(description = "权限标识")
    private String permission;

    /**
     * 菜单图标
     */
    @Schema(description = "菜单图标")
    private String icon;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 是否可见：0隐藏，1显示
     */
    @Schema(description = "是否可见：0隐藏，1显示")
    private Integer visible;

    /**
     * 状态：0禁用，1启用
     */
    @Schema(description = "状态：0禁用，1启用")
    private Integer status;
}
