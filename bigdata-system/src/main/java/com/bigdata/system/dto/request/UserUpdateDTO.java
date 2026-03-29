package com.bigdata.system.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户更新请求DTO
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@Schema(description = "用户更新请求")
public class UserUpdateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "用户ID不能为空")
    @Schema(description = "用户ID")
    private Long id;

    @Size(max = 50, message = "昵称最多50个字符")
    @Schema(description = "昵称")
    private String nickname;

    @Email(message = "邮箱格式不正确")
    @Schema(description = "邮箱")
    private String email;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "头像URL")
    private String avatar;

    @Schema(description = "性别：0未知，1男，2女")
    private Integer gender;

    @Schema(description = "状态：0禁用，1启用")
    private Integer status;

    @Schema(description = "部门ID")
    private Long deptId;

    @Schema(description = "备注")
    private String remark;
}
