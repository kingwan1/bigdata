package com.bigdata.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bigdata.common.mybatis.base.BaseMapperX;
import com.bigdata.system.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper
 *
 * @author bigdata
 * @since 1.0.0
 */
@Mapper
public interface UserMapper extends BaseMapperX<UserEntity> {

    /**
     * 根据用户名查询
     */
    default UserEntity selectByUsername(String username) {
        return selectOne(new LambdaQueryWrapper<UserEntity>()
                .eq(UserEntity::getUsername, username));
    }
}
