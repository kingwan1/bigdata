package com.bigdata.metadata.mapper;

import com.bigdata.common.mybatis.base.BaseMapperX;
import com.bigdata.metadata.entity.TableEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据表元数据 Mapper
 *
 * @author bigdata
 * @since 1.0.0
 */
@Mapper
public interface TableMapper extends BaseMapperX<TableEntity> {

}
