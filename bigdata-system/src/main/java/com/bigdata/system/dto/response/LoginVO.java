package com.bigdata.system.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 登录响应VO
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@Schema(description = "登录响应")
public class LoginVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "访问令牌")
    private String accessToken;

    @Schema(description = "令牌类型")
    private String tokenType = "Bearer";

    @Schema(description = "过期时间（秒）")
    private Long expiresIn;

    @Schema(description = "用户信息")
    private UserVO userInfo;

    public static LoginVO of(String accessToken, Long expiresIn, UserVO userInfo) {
        LoginVO vo = new LoginVO();
        vo.setAccessToken(accessToken);
        vo.setExpiresIn(expiresIn);
        vo.setUserInfo(userInfo);
        return vo;
    }
}
