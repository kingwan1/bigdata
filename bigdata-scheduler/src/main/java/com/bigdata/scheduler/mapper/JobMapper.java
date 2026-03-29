package com.bigdata.scheduler.mapper;

import com.bigdata.common.mybatis.base.BaseMapperX;
import com.bigdata.scheduler.entity.JobEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 任务 Mapper
 *
 * @author bigdata
 * @since 1.0.0
 */
@Mapper
public interface JobMapper extends BaseMapperX<JobEntity> {

}
