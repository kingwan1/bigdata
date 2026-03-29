package com.bigdata.scheduler.dto;

import com.bigdata.common.core.domain.PageRequest;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务分页查询DTO
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "任务分页查询")
public class JobPageQuery extends PageRequest {

    private static final long serialVersionUID = 1L;

    @Schema(description = "任务名称")
    private String jobName;

    @Schema(description = "任务组")
    private String jobGroup;

    @Schema(description = "任务类型")
    private String jobType;

    @Schema(description = "任务状态")
    private Integer status;
}
