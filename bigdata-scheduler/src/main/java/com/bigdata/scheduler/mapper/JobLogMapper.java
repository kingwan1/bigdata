package com.bigdata.scheduler.mapper;

import com.bigdata.common.mybatis.base.BaseMapperX;
import com.bigdata.scheduler.entity.JobLogEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 任务日志 Mapper
 *
 * @author bigdata
 * @since 1.0.0
 */
@Mapper
public interface JobLogMapper extends BaseMapperX<JobLogEntity> {

}
