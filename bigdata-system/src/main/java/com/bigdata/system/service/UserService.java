package com.bigdata.system.service;

import com.bigdata.common.core.domain.PageRequest;
import com.bigdata.common.core.result.PageResult;
import com.bigdata.system.dto.request.LoginDTO;
import com.bigdata.system.dto.request.UserCreateDTO;
import com.bigdata.system.dto.request.UserPageQuery;
import com.bigdata.system.dto.request.UserUpdateDTO;
import com.bigdata.system.dto.response.LoginVO;
import com.bigdata.system.dto.response.UserVO;

/**
 * 用户服务接口
 *
 * @author bigdata
 * @since 1.0.0
 */
public interface UserService {

    /**
     * 用户登录
     *
     * @param dto 登录请求
     * @return 登录响应
     */
    LoginVO login(LoginDTO dto);

    /**
     * 用户登出
     */
    void logout();

    /**
     * 根据ID查询用户
     *
     * @param id 用户ID
     * @return 用户信息
     */
    UserVO getById(Long id);

    /**
     * 根据用户名查询用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    UserVO getByUsername(String username);

    /**
     * 分页查询用户
     *
     * @param query 查询条件
     * @return 分页结果
     */
    PageResult<UserVO> page(UserPageQuery query);

    /**
     * 创建用户
     *
     * @param dto 用户创建请求
     * @return 用户ID
     */
    Long create(UserCreateDTO dto);

    /**
     * 更新用户
     *
     * @param dto 用户更新请求
     */
    void update(UserUpdateDTO dto);

    /**
     * 删除用户
     *
     * @param id 用户ID
     */
    void delete(Long id);

    /**
     * 批量删除用户
     *
     * @param ids 用户ID列表
     */
    void deleteBatch(java.util.List<Long> ids);

    /**
     * 重置密码
     *
     * @param id      用户ID
     * @param的新密码
     */
    void resetPassword(Long id, String newPassword);

    /**
     * 修改密码
     *
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     */
    void updatePassword(String oldPassword, String newPassword);
}
