package com.demandplatform.framework.aspectj;

import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.framework.aspectj.lang.annotation.Map2Bean;
import com.google.gson.Gson;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * List<Map> 转为 List<Object>
 *@author allen
 *@date 2022/5/11/011 14:25
 *
 */
@Aspect
@Component
public class Map2BeanAspect {
    protected Logger logger = LoggerFactory.getLogger(getClass());

    @Pointcut("@annotation(com.demandplatform.framework.aspectj.lang.annotation.Map2Bean)"
            + "|| @within(com.demandplatform.framework.aspectj.lang.annotation.Map2Bean)")
    public void dsPointCut() {

    }


    @Around("dsPointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        Map2Bean dataSource = getTargetClass(point);
        List<Map> result = (List<Map>)point.proceed();
        return result.stream().map(d -> {
            Gson gson = new Gson();
            String jsonStr = gson.toJson(d);
            return gson.fromJson(jsonStr, dataSource.value());
        }).collect(Collectors.toList());
    }

    /**
     * 获取需要转换对象
     */
    public Map2Bean getTargetClass(ProceedingJoinPoint point) {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Class<? extends Object> targetClass = point.getTarget().getClass();
        Map2Bean target = targetClass.getAnnotation(Map2Bean.class);
        if (StringUtils.isNotNull(target)) {
            return target;
        } else {
            Method method = signature.getMethod();
            Map2Bean bean = method.getAnnotation(Map2Bean.class);
            return bean;
        }
    }

}
