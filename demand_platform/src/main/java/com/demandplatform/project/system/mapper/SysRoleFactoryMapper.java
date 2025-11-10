package com.demandplatform.project.system.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.demandplatform.project.system.domain.SysRoleFactory;

/**
 * 角色与工厂关联表 数据层
 *
 * @author ruoyi
 */
public interface SysRoleFactoryMapper extends BaseMapper<SysRoleFactory> {
    /**
     * 通过角色ID删除角色和工厂关联
     *
     * @param roleId 角色ID
     * @return 结果
     */
    public int deleteRoleFactoryByRoleId(Long roleId);

    /**
     * 批量删除角色工厂关联信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteRoleFactory(Long[] ids);

    /**
     * 查询工厂使用数量
     *
     * @param deptId 工厂ID
     * @return 结果
     */
    public int selectCountRoleFactoryByFactoryId(Long deptId);

    /**
     * 批量新增角色工厂信息
     *
     * @param roleFactoryList 角色工厂列表
     * @return 结果
     */
    public int batchRoleFactory(List<SysRoleFactory> roleFactoryList);

    List<SysRoleFactory> selectByRoleId(Long roleId);

    /**
     * 根据角色id获取对应的工厂
     *
     * @param roleId
     * @return
     */
    public List<Long> selectFactoryIdListByRoleId(Long roleId);
}
