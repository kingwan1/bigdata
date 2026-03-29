package com.bigdata.common.mybatis.base;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 基础 Mapper 接口
 * 扩展 MyBatis Plus BaseMapper
 *
 * @param <T> 实体类型
 * @author bigdata
 * @since 1.0.0
 */
@Mapper
public interface BaseMapperX<T> extends BaseMapper<T> {

}
