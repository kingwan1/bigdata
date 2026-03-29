package com.bigdata.system.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bigdata.common.core.constant.RedisConstants;
import com.bigdata.common.core.domain.PageRequest;
import com.bigdata.common.core.exception.BusinessException;
import com.bigdata.common.core.result.PageResult;
import com.bigdata.common.redis.util.RedisUtils;
import com.bigdata.system.dto.request.LoginDTO;
import com.bigdata.system.dto.request.UserCreateDTO;
import com.bigdata.system.dto.request.UserPageQuery;
import com.bigdata.system.dto.request.UserUpdateDTO;
import com.bigdata.system.dto.response.LoginVO;
import com.bigdata.system.dto.response.UserVO;
import com.bigdata.system.entity.UserEntity;
import com.bigdata.system.mapper.UserMapper;
import com.bigdata.system.mapper.UserMapper;
import com.bigdata.system.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 用户服务实现
 *
 * @author bigdata
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final RedisUtils redisUtils;

    @Override
    public LoginVO login(LoginDTO dto) {
        log.info("用户登录开始, username={}", dto.getUsername());

        // 查询用户
        UserEntity user = userMapper.selectByUsername(dto.getUsername());
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        // 验证密码
        if (!BCrypt.checkpw(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        // 检查状态
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }

        // Sa-Token 登录
        StpUtil.login(user.getId());
        String token = StpUtil.getTokenValue();

        // 更新最后登录信息
        UserEntity updateUser = new UserEntity();
        updateUser.setId(user.getId());
        updateUser.setLastLoginTime(LocalDateTime.now());
        // 实际项目中从请求获取IP
        updateUser.setLastLoginIp("127.0.0.1");
        userMapper.updateById(updateUser);

        // 缓存用户信息
        String tokenKey = RedisConstants.LOGIN_TOKEN_KEY + token;
        redisUtils.set(tokenKey, user.getId(), RedisConstants.TOKEN_EXPIRE, TimeUnit.SECONDS);

        // 构建响应
        UserVO userVO = toVO(user);

        log.info("用户登录成功, username={}, userId={}", dto.getUsername(), user.getId());

        return LoginVO.of(token, RedisConstants.TOKEN_EXPIRE, userVO);
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }

    @Override
    public UserVO getById(Long id) {
        UserEntity entity = userMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("用户不存在");
        }
        return toVO(entity);
    }

    @Override
    public UserVO getByUsername(String username) {
        UserEntity entity = userMapper.selectByUsername(username);
        return entity != null ? toVO(entity) : null;
    }

    @Override
    public PageResult<UserVO> page(UserPageQuery query) {
        Page<UserEntity> page = query.toPage();

        LambdaQueryWrapper<UserEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getUsername() != null, UserEntity::getUsername, query.getUsername())
                .like(query.getNickname() != null, UserEntity::getNickname, query.getNickname())
                .like(query.getPhone() != null, UserEntity::getPhone, query.getPhone())
                .eq(query.getStatus() != null, UserEntity::getStatus, query.getStatus())
                .eq(query.getDeptId() != null, UserEntity::getDeptId, query.getDeptId())
                .orderByDesc(UserEntity::getCreateTime);

        Page<UserEntity> result = userMapper.selectPage(page, wrapper);

        List<UserVO> voList = result.getRecords().stream()
                .map(this::toVO)
                .toList();

        return PageResult.of(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(UserCreateDTO dto) {
        log.info("创建用户开始, username={}", dto.getUsername());

        // 检查用户名是否存在
        if (userMapper.selectByUsername(dto.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }

        UserEntity entity = new UserEntity();
        entity.setUsername(dto.getUsername());
        entity.setPassword(BCrypt.hashpw(dto.getPassword()));
        entity.setNickname(dto.getNickname() != null ? dto.getNickname() : dto.getUsername());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setAvatar(dto.getAvatar());
        entity.setGender(dto.getGender() != null ? dto.getGender() : 0);
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity.setDeptId(dto.getDeptId());
        entity.setRemark(dto.getRemark());

        userMapper.insert(entity);

        log.info("创建用户成功, userId={}", entity.getId());
        return entity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(UserUpdateDTO dto) {
        log.info("更新用户开始, userId={}", dto.getId());

        UserEntity entity = userMapper.selectById(dto.getId());
        if (entity == null) {
            throw new BusinessException("用户不存在");
        }

        UserEntity updateEntity = new UserEntity();
        updateEntity.setId(dto.getId());
        updateEntity.setNickname(dto.getNickname());
        updateEntity.setEmail(dto.getEmail());
        updateEntity.setPhone(dto.getPhone());
        updateEntity.setAvatar(dto.getAvatar());
        updateEntity.setGender(dto.getGender());
        updateEntity.setStatus(dto.getStatus());
        updateEntity.setDeptId(dto.getDeptId());
        updateEntity.setRemark(dto.getRemark());

        userMapper.updateById(updateEntity);

        log.info("更新用户成功, userId={}", dto.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除用户开始, userId={}", id);

        UserEntity entity = userMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("用户不存在");
        }

        userMapper.deleteById(id);

        log.info("删除用户成功, userId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        log.info("批量删除用户开始, ids={}", ids);

        if (ids == null || ids.isEmpty()) {
            return;
        }

        userMapper.deleteBatchIds(ids);

        log.info("批量删除用户成功, count={}", ids.size());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void resetPassword(Long id, String newPassword) {
        log.info("重置密码开始, userId={}", id);

        UserEntity entity = userMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("用户不存在");
        }

        UserEntity updateEntity = new UserEntity();
        updateEntity.setId(id);
        updateEntity.setPassword(BCrypt.hashpw(newPassword));

        userMapper.updateById(updateEntity);

        log.info("重置密码成功, userId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePassword(String oldPassword, String newPassword) {
        Long userId = StpUtil.getLoginIdAsLong();

        UserEntity entity = userMapper.selectById(userId);
        if (entity == null) {
            throw new BusinessException("用户不存在");
        }

        // 验证旧密码
        if (!BCrypt.checkpw(oldPassword, entity.getPassword())) {
            throw new BusinessException("旧密码错误");
        }

        UserEntity updateEntity = new UserEntity();
        updateEntity.setId(userId);
        updateEntity.setPassword(BCrypt.hashpw(newPassword));

        userMapper.updateById(updateEntity);
    }

    /**
     * 转换为VO
     */
    private UserVO toVO(UserEntity entity) {
        UserVO vo = new UserVO();
        vo.setId(entity.getId());
        vo.setUsername(entity.getUsername());
        vo.setNickname(entity.getNickname());
        vo.setEmail(entity.getEmail());
        vo.setPhone(entity.getPhone());
        vo.setAvatar(entity.getAvatar());
        vo.setGender(entity.getGender());
        vo.setStatus(entity.getStatus());
        vo.setDeptId(entity.getDeptId());
        vo.setLastLoginTime(entity.getLastLoginTime());
        vo.setLastLoginIp(entity.getLastLoginIp());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }
}
