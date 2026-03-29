package com.bigdata.common.mybatis.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;

import java.time.LocalDateTime;

/**
 * MyBatis Plus 元数据处理器
 * 自动填充创建时间、更新时间、创建人、更新人
 *
 * @author bigdata
 * @since 1.0.0
 */
@Slf4j
public class MyBatisMetaObjectHandler implements MetaObjectHandler {

    /**
     * 创建时间字段
     */
    private static final String CREATE_TIME = "createTime";

    /**
     * 更新时间字段
     */
    private static final String UPDATE_TIME = "updateTime";

    /**
     * 创建人字段
     */
    private static final String CREATE_BY = "createBy";

    /**
     * 更新人字段
     */
    private static final String UPDATE_BY = "updateBy";

    @Override
    public void insertFill(MetaObject metaObject) {
        log.debug("开始insert填充...");

        // 填充创建时间
        this.strictInsertFill(metaObject, CREATE_TIME, LocalDateTime.class, LocalDateTime.now());
        // 填充更新时间
        this.strictInsertFill(metaObject, UPDATE_TIME, LocalDateTime.class, LocalDateTime.now());
        // 填充创建人
        Long userId = getCurrentUserId();
        if (userId != null) {
            this.strictInsertFill(metaObject, CREATE_BY, Long.class, userId);
            this.strictInsertFill(metaObject, UPDATE_BY, Long.class, userId);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        log.debug("开始update填充...");

        // 填充更新时间
        this.strictUpdateFill(metaObject, UPDATE_TIME, LocalDateTime.class, LocalDateTime.now());
        // 填充更新人
        Long userId = getCurrentUserId();
        if (userId != null) {
            this.strictUpdateFill(metaObject, UPDATE_BY, Long.class, userId);
        }
    }

    /**
     * 获取当前用户ID
     * 子类可重写此方法实现具体的用户ID获取逻辑
     */
    protected Long getCurrentUserId() {
        // TODO: 从安全上下文获取当前用户ID
        // 示例：return SecurityUtils.getUserId();
        return null;
    }
}
