package com.demandplatform.framework.aspectj;

import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.framework.aspectj.lang.annotation.AvoidRepeatRequest;
import com.demandplatform.framework.web.domain.AjaxResult;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/**
 * 重复提交监听
 *
 * @author shancf
 * @date 2022-10-12
 **/
@Aspect
@Component
public class RepeatRequestAspect {

    // 令牌自定义标识
    @Value("${token.header}")
    private String header;

    @Autowired
    public RedisTemplate redisTemplate;

    private static final String SUFFIX = "repeat:REQUEST_";

    private static final Logger log = LoggerFactory.getLogger(RepeatRequestAspect.class);

    /**
     * 定义 注解 类型的切点
     */
    @Pointcut("@annotation(com.demandplatform.framework.aspectj.lang.annotation.AvoidRepeatRequest)")
    public void requestPointcut() {}

    @Around("requestPointcut()")
    public Object handleRequest(ProceedingJoinPoint joinPoint) {
        // 获取 redis key，由 session ID 和 请求URI 构成
        HttpServletRequest request = ((ServletRequestAttributes)RequestContextHolder.currentRequestAttributes())
                                        .getRequest();
        String token = request.getHeader(header);
        if (StringUtils.isNotEmpty(token)) {
            String key = SUFFIX + token + "_" + request.getRequestURI();
            // 获取方法的 AvoidRepeatRequest 注解
            Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
            AvoidRepeatRequest arr = method.getAnnotation(AvoidRepeatRequest.class);

            // 判断是否是重复的请求
            if (!redisTemplate.opsForValue().setIfAbsent(key, 1, arr.intervalTime(), TimeUnit.SECONDS)) {
                // 已发起过请求
                log.warn("请求重复：" + key);
                return AjaxResult.error(arr.msg());
            }
        }

        try {
            return joinPoint.proceed();
        } catch (Throwable throwable) {
            throwable.printStackTrace();
            return AjaxResult.error("操作失败");
        }
    }

}