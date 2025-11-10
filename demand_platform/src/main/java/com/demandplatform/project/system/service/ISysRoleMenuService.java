package com.demandplatform.project.system.service;

import com.demandplatform.project.system.domain.SysRoleMenu;

import java.util.List;

public interface ISysRoleMenuService {
    List<SysRoleMenu> getRoleMenuByRoleId(Long roleId);

}
