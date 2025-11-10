package com.demandplatform.project.system.service.impl;

import com.demandplatform.project.system.domain.SysRoleMenu;
import com.demandplatform.project.system.mapper.SysRoleMenuMapper;
import com.demandplatform.project.system.service.ISysRoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author allen
 * @date 2022年03月01日 10:42
 */
@Service
public class SysRoleMenuServiceImpl implements ISysRoleMenuService {
    @Autowired
    SysRoleMenuMapper sysRoleMenuMapper;

    @Override
    public List<SysRoleMenu> getRoleMenuByRoleId(Long roleId) {
        return sysRoleMenuMapper.selectRoleMenuByRoleId(roleId);
    }
}
