package com.demandplatform.framework.aspectj.lang.annotation;

import com.demandplatform.framework.aspectj.lang.enums.DataSourceType;

import java.lang.annotation.*;

/*
 *
 *@author allen
 *@date 2022/5/11/011 10:15
 *
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited
public @interface Map2Bean {
    /**
     * Map转为Bean
     */
    public Class value() default Object.class;
}
