package com.demandplatform.project.base.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.common.constant.UserConstants;
import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.project.base.domain.FactoryInfo;
import com.demandplatform.project.base.mapper.FactoryInfoMapper;
import com.demandplatform.project.base.service.IFactoryInfoService;
import com.demandplatform.project.system.mapper.SysRoleFactoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 工厂信息 服务层
 *
 * @author shancf
 * @date 2022/03/02 09:47
 **/
@Service
public class FactoryInfoServiceImpl implements IFactoryInfoService {

    @Autowired
    private FactoryInfoMapper factoryInfoMapper;

    @Autowired
    private SysRoleFactoryMapper sysRoleFactoryMapper;

    /**
     * 查询工厂信息
     *
     * @param factoryId 工厂信息ID
     * @return 工厂信息
     */
    @Override
    public FactoryInfo selectFactoryInfoById(Long factoryId) {
        return factoryInfoMapper.selectFactoryInfoById(factoryId);
    }

    /**
     * 获取工厂信息
     *
     * @param factoryInfo 工厂信息
     * @return 工厂信息集合
     */
    @Override
    public List<FactoryInfo> selectFactoryInfoList(FactoryInfo factoryInfo) {
        return factoryInfoMapper.selectFactoryInfoList(factoryInfo);
    }

    /**
     * 获取工厂信息(分页)
     *
     * @param page        分页信息
     * @param factoryInfo 工厂信息
     * @return 工厂信息集合
     */
    @Override
    public IPage<FactoryInfo> selectFactoryInfoList(IPage<FactoryInfo> page, FactoryInfo factoryInfo) {
        return factoryInfoMapper.selectFactoryInfoList(page, factoryInfo);
    }

    /**
     * 检查工厂信息是否重复
     *
     * @param factoryInfo
     * @return
     */
    @Override
    public String checkFactoryInfoUnique(FactoryInfo factoryInfo) {
        Long factoryId = StringUtils.isNull(factoryInfo.getFactoryId()) ? -1L : factoryInfo.getFactoryId();
        FactoryInfo info = factoryInfoMapper.checkFactoryInfoUnique(factoryInfo);
        if (StringUtils.isNotNull(info) && info.getFactoryId().longValue() != factoryId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 新增工厂信息
     *
     * @param factoryInfo 工厂信息
     * @return 结果
     */
    @Override
    public int insertFactoryInfo(FactoryInfo factoryInfo) {
        return factoryInfoMapper.insertFactoryInfo(factoryInfo);
    }

    /**
     * 修改工厂信息
     *
     * @param factoryInfo 工厂信息
     * @return 结果
     */
    @Override
    public int updateFactoryInfo(FactoryInfo factoryInfo) {
        return factoryInfoMapper.updateFactoryInfo(factoryInfo);
    }

    /**
     * 批量删除工厂信息
     *
     * @param factoryIds 需要删除的工厂信息ID
     * @return 结果
     */
    @Override
    public int deleteFactoryInfoByIds(Long[] factoryIds) {
        return factoryInfoMapper.deleteFactoryInfoByIds(factoryIds);
    }

    /**
     * 删除工厂信息信息
     *
     * @param factoryId 工厂信息ID
     * @return 结果
     */
    @Override
    public int deleteFactoryInfoById(Long factoryId) {
        return factoryInfoMapper.deleteFactoryInfoById(factoryId);
    }

    /**
     * 根据角色id获取对应的工厂
     *
     * @param roleId
     * @return
     */
    public List<Long> selectFactoryIdListByRoleId(Long roleId) {
        return sysRoleFactoryMapper.selectFactoryIdListByRoleId(roleId);
    }

}
