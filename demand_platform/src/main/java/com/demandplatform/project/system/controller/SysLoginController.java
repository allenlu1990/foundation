package com.demandplatform.project.system.controller;

import java.util.*;
import java.util.stream.Collectors;

import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.project.system.domain.SysRole;
import com.demandplatform.project.system.domain.SysRoleMenu;
import com.demandplatform.project.system.domain.vo.RouterVo;
import com.demandplatform.project.system.mapper.SysRoleMenuMapper;
import com.demandplatform.project.system.service.ISysRoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.demandplatform.common.constant.Constants;
import com.demandplatform.common.utils.ServletUtils;
import com.demandplatform.framework.security.LoginBody;
import com.demandplatform.framework.security.LoginUser;
import com.demandplatform.framework.security.service.SysLoginService;
import com.demandplatform.framework.security.service.SysPermissionService;
import com.demandplatform.framework.security.service.TokenService;
import com.demandplatform.framework.web.domain.AjaxResult;
import com.demandplatform.project.system.domain.SysMenu;
import com.demandplatform.project.system.domain.SysUser;
import com.demandplatform.project.system.service.ISysMenuService;

import static com.demandplatform.framework.aspectj.DataScopeAspect.*;

/**
 * 登录验证
 *
 * @author ruoyi
 */
@RestController
public class SysLoginController {
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    ISysRoleMenuService sysRoleMenuService;


    /**
     * 登录方法
     *
     * @param username 用户名
     * @param password 密码
     * @param captcha  验证码
     * @param uuid     唯一标识
     * @return 结果
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid());
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo() {
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        SysUser user = loginUser.getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        // 菜单集合
        List<SysMenu> menus = menuService.selectMenuTreeByUser(user);
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        ajax.put("sysMenus", menus);
        return ajax;
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters() {
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        // 用户信息
        SysUser user = loginUser.getUser();
        List<SysMenu> menus = menuService.selectMenuTreeByUser(user);
        List<RouterVo> routerVos = menuService.buildMenus(menus);
        return AjaxResult.success(routerVos);
    }
}
