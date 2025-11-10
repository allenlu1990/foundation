package com.demandplatform.project.system.service;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.demandplatform.project.system.domain.SysNotice;

/**
 * 公告 服务层
 *
 * @author ruoyi
 */
public interface ISysNoticeService extends IService<SysNotice> {

    /**
     * 查询公告列表
     *
     * @param notice 公告信息
     * @return 公告集合
     */
    public List<SysNotice> selectNoticeList(SysNotice notice);

    /**
     * 查询公告列表(分页)
     *
     * @param page   分页信息
     * @param notice 公告信息
     * @return 公告集合
     */
    public IPage<SysNotice> selectNoticeList(IPage<SysNotice> page, SysNotice notice);

}
