package com.demandplatform.framework.aspectj;

import com.demandplatform.common.utils.ServletUtils;
import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.common.utils.spring.SpringUtils;
import com.demandplatform.framework.aspectj.lang.annotation.DataScope;
import com.demandplatform.framework.security.LoginUser;
import com.demandplatform.framework.security.service.TokenService;
import com.demandplatform.framework.web.domain.BaseEntity;
import com.demandplatform.project.base.domain.FactoryInfo;
import com.demandplatform.project.base.mapper.FactoryInfoMapper;
import com.demandplatform.project.system.domain.SysDept;
import com.demandplatform.project.system.domain.SysRole;
import com.demandplatform.project.system.domain.SysUser;
import com.demandplatform.project.system.mapper.SysDeptMapper;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.List;

/**
 * 数据过滤处理
 *
 * @author ruoyi
 */
@Aspect
@Component
public class DataScopeAspect {
    /**
     * 全部数据权限
     */
    public static final String DATA_SCOPE_ALL = "1";

    /**
     * 自定数据权限
     */
    public static final String DATA_SCOPE_CUSTOM = "2";

    /**
     * 本工厂数据权限
     */
    public static final String DATA_SCOPE_FACTORY = "3";

    // 配置织入点
    @Pointcut("@annotation(com.demandplatform.framework.aspectj.lang.annotation.DataScope)")
    public void dataScopePointCut() {
    }

    @Before("dataScopePointCut()")
    public void doBefore(JoinPoint point) throws Throwable {
        handleDataScope(point);
    }

    protected void handleDataScope(final JoinPoint joinPoint) {
        // 获得注解
        DataScope controllerDataScope = getAnnotationLog(joinPoint);
        if (controllerDataScope == null) {
            return;
        }
        // 获取当前的用户
        LoginUser loginUser = SpringUtils.getBean(TokenService.class).getLoginUser(ServletUtils.getRequest());
        SysUser currentUser = loginUser.getUser();
        if (currentUser != null) {
            // 如果是超级管理员，则不过滤数据
            if (!currentUser.isAdmin()) {
                dataScopeFilter(joinPoint, currentUser, controllerDataScope.factoryAlias(),
                        controllerDataScope.userAlias());
            }
        }
    }

    /**
     * 数据范围过滤
     *
     * @param joinPoint 切点
     * @param user      用户
     * @param userAlias     别名
     */
    public static void dataScopeFilter(JoinPoint joinPoint, SysUser user, String deptAlias, String userAlias) {
        StringBuilder sqlString = new StringBuilder();
// TODO 添加工厂权限
        for (SysRole role : user.getRoles()) {
            String dataScope = role.getDataScope();
            if (DATA_SCOPE_ALL.equals(dataScope)) {
                sqlString = new StringBuilder();
                break;
            } else if (DATA_SCOPE_CUSTOM.equals(dataScope)) {
                sqlString.append(
                        StringUtils.format(" OR {}.factory_id IN ( SELECT factory_id FROM sys_role_factory WHERE role_id = {} ) ",
                                deptAlias, role.getRoleId()));
            } else if (DATA_SCOPE_FACTORY.equals(dataScope)) {
                SysDept sysDept = SpringUtils.getBean(SysDeptMapper.class).selectById(user.getDeptId());
                List<FactoryInfo> factoryInfos = SpringUtils.getBean(FactoryInfoMapper.class).selectFactoryInfoList(new FactoryInfo());
                for (FactoryInfo factoryInfo : factoryInfos) {
                    if (sysDept.getAncestors().contains(factoryInfo.getDeptId().toString())) {
                        sqlString.append(StringUtils.format(" OR {}.factory_id = {} ", deptAlias, factoryInfo.getFactoryId()));
                        break;
                    }
                }
            }
        }

        if (StringUtils.isNotBlank(sqlString.toString())) {
            BaseEntity baseEntity = (BaseEntity) joinPoint.getArgs()[0];
            baseEntity.setDataScope(" AND (" + sqlString.substring(4) + ")");
        }
    }

    /**
     * 是否存在注解，如果存在就获取
     */
    private DataScope getAnnotationLog(JoinPoint joinPoint) {
        Signature signature = joinPoint.getSignature();
        MethodSignature methodSignature = (MethodSignature) signature;
        Method method = methodSignature.getMethod();

        if (method != null) {
            return method.getAnnotation(DataScope.class);
        }
        return null;
    }
}
