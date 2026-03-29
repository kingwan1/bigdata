package com.bigdata.common.log.aspect;

import com.bigdata.common.log.annotation.Log;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 操作日志切面
 *
 * @author bigdata
 * @since 1.0.0
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class LogAspect {

    private final ObjectMapper objectMapper;

    @Around("@annotation(logAnnotation)")
    public Object around(ProceedingJoinPoint point, Log logAnnotation) throws Throwable {
        long startTime = System.currentTimeMillis();
        String traceId = String.valueOf(System.nanoTime());

        // 获取请求信息
        HttpServletRequest request = getHttpServletRequest();
        String method = "";
        String url = "";
        String ip = "";
        if (request != null) {
            method = request.getMethod();
            url = request.getRequestURL().toString();
            ip = getClientIp(request);
        }

        // 获取方法信息
        MethodSignature signature = (MethodSignature) point.getSignature();
        String className = point.getTarget().getClass().getSimpleName();
        String methodName = signature.getName();

        // 请求参数
        Object[] args = point.getArgs();
        String params = formatParams(args);

        log.info("========== 操作日志开始 ==========");
        log.info("TraceId: {}", traceId);
        log.info("模块: {}", logAnnotation.module());
        log.info("操作: {}", logAnnotation.value());
        log.info("请求路径: {} {}", method, url);
        log.info("请求IP: {}", ip);
        log.info("类名: {}", className);
        log.info("方法: {}", methodName);
        log.info("参数: {}", params);

        Object result = null;
        Exception exception = null;
        try {
            result = point.proceed();
            return result;
        } catch (Exception e) {
            exception = e;
            throw e;
        } finally {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            if (exception != null) {
                log.error("异常: {}", exception.getMessage());
            }
            log.info("耗时: {}ms", duration);
            log.info("========== 操作日志结束 ==========");
        }
    }

    private HttpServletRequest getHttpServletRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }

    private String formatParams(Object[] args) {
        try {
            Map<String, Object> map = new HashMap<>();
            if (args != null) {
                for (int i = 0; i < args.length; i++) {
                    map.put("arg" + i, args[i]);
                }
            }
            return objectMapper.writeValueAsString(map);
        } catch (Exception e) {
            return "参数序列化失败";
        }
    }
}
