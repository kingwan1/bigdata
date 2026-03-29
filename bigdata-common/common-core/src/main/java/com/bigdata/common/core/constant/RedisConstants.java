package com.bigdata.common.core.constant;

/**
 * Redis Key 常量
 *
 * @author bigdata
 * @since 1.0.0
 */
public interface RedisConstants {

    /**
     * 缓存前缀
     */
    String CACHE_PREFIX = "bigdata:";

    /**
     * 用户 token 前缀
     */
    String LOGIN_TOKEN_KEY = CACHE_PREFIX + "login:token:";

    /**
     * 用户信息缓存前缀
     */
    String USER_CACHE_KEY = CACHE_PREFIX + "user:";

    /**
     * 验证码前缀
     */
    String CAPTCHA_KEY = CACHE_PREFIX + "captcha:";

    /**
     * 验证码过期时间（秒）
     */
    long CAPTCHA_EXPIRE = 300;

    /**
     * Token 过期时间（秒）- 7天
     */
    long TOKEN_EXPIRE = 7 * 24 * 60 * 60;

    /**
     * 分布式锁前缀
     */
    String LOCK_PREFIX = CACHE_PREFIX + "lock:";

    /**
     * 限流前缀
     */
    String RATE_LIMIT_PREFIX = CACHE_PREFIX + "rate:";
}
